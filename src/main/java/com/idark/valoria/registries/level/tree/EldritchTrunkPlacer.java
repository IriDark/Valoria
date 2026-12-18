package com.idark.valoria.registries.level.tree;

import com.idark.valoria.registries.level.*;
import com.mojang.serialization.*;
import com.mojang.serialization.codecs.*;
import net.minecraft.core.*;
import net.minecraft.util.*;
import net.minecraft.util.valueproviders.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.level.levelgen.feature.configurations.*;
import net.minecraft.world.level.levelgen.feature.foliageplacers.*;
import net.minecraft.world.level.levelgen.feature.trunkplacers.*;

import java.util.*;
import java.util.function.*;

public class EldritchTrunkPlacer extends AbstractValoriaTrunkPlacer {
    public static final MapCodec<EldritchTrunkPlacer> CODEC = RecordCodecBuilder.mapCodec(instance ->
            trunkPlacerParts(instance).and(instance.group(
                    Codec.floatRange(0.0F, 1.0F).fieldOf("split_chance").forGetter(p -> p.splitChance),
                    IntProvider.CODEC.fieldOf("branch_count").forGetter(p -> p.branchCount),
                    IntProvider.CODEC.fieldOf("shelf_count").forGetter(p -> p.shelfCount),
                    Codec.floatRange(0.0F, 1.0F).fieldOf("hook_chance").forGetter(p -> p.hookChance),
                    IntProvider.CODEC.fieldOf("root_count").forGetter(p -> p.rootCount)
            )).apply(instance, EldritchTrunkPlacer::new)
    );

    private final float splitChance;
    private final IntProvider branchCount;
    private final IntProvider shelfCount;
    private final float hookChance;
    private final IntProvider rootCount;

    public EldritchTrunkPlacer(int baseHeight, int heightRandA, int heightRandB, float splitChance, IntProvider branchCount, IntProvider shelfCount, float hookChance, IntProvider rootCount) {
        super(baseHeight, heightRandA, heightRandB);
        this.splitChance = splitChance;
        this.branchCount = branchCount;
        this.shelfCount = shelfCount;
        this.hookChance = hookChance;
        this.rootCount = rootCount;
    }

    @Override
    protected TrunkPlacerType<?> type() {
        return LevelGen.ELDRITCH_TRUNK_PLACER.get();
    }

    @Override
    public List<FoliagePlacer.FoliageAttachment> placeTrunk(LevelSimulatedReader level, BiConsumer<BlockPos, BlockState> blockSetter, RandomSource random, int freeTreeHeight, BlockPos pos, TreeConfiguration config) {
        setDirtAt(level, blockSetter, random, pos.below(), config);
        int roots = Mth.clamp(this.rootCount.sample(random), 0, 6);
        placeSlopeRoots(level, blockSetter, random, pos, roots, 0.35F, 0.6F, 6, config);

        List<FoliagePlacer.FoliageAttachment> attachments = new ArrayList<>();
        if (freeTreeHeight >= 11 && random.nextFloat() < this.splitChance) {
            placeForkedArcTrunk(level, blockSetter, random, freeTreeHeight, pos, config, attachments);
        } else {
            placeCandelabrumSpineTrunk(level, blockSetter, random, freeTreeHeight, pos, config, attachments);
        }

        return attachments;
    }

    private void placeCandelabrumSpineTrunk(LevelSimulatedReader level, BiConsumer<BlockPos, BlockState> blockSetter, RandomSource random, int height, BlockPos origin, TreeConfiguration config, List<FoliagePlacer.FoliageAttachment> attachments) {
        List<Direction> dirs = shuffledHorizontalDirs(random);
        int jogY = height >= 9 && random.nextBoolean() ? Mth.clamp(height / 2 + random.nextInt(3) - 1, 3, height - 4) : -1;
        Direction jogDir = dirs.get(0);

        BlockPos.MutableBlockPos cursor = origin.mutable();
        Map<Integer, BlockPos> spineAtY = new HashMap<>();
        for (int y = 0; y < height; y++) {
            placeAxisLog(level, blockSetter, random, cursor, config, Direction.Axis.Y);
            spineAtY.put(y, cursor.immutable());
            if (y == jogY) {
                cursor.move(jogDir);
                placeAxisLog(level, blockSetter, random, cursor, config, jogDir.getAxis());
            }

            if (y < height - 1) {
                cursor.move(Direction.UP);
            }
        }

        attachments.add(new FoliagePlacer.FoliageAttachment(cursor.above().immutable(), 0, false));

        int spires = Math.max(0, this.branchCount.sample(random));
        int minSpireY = Math.max(2, height / 4);
        int maxSpireY = Math.max(minSpireY + 1, height - 3);
        int dirIdx = 1;
        for (int i = 0; i < spires; i++) {
            float t = spires == 1 ? 0.5F : (float) i / (float) (spires - 1);
            int y = Mth.clamp(Math.round(Mth.lerp(t, minSpireY, maxSpireY)) + random.nextInt(2) - 1, 2, height - 3);
            BlockPos start = spineAtY.getOrDefault(y, origin.above(y));
            Direction dir = dirs.get(dirIdx % dirs.size());
            dirIdx++;

            int horiz = 2 + random.nextInt(2);
            boolean slightClimb = random.nextFloat() < 0.45F;
            int vert = 3 + random.nextInt(Math.max(2, Math.min(4, height - y + 1)));
            BlockPos elbowTip = placeElbowSpire(level, blockSetter, random, start, dir, horiz, slightClimb, vert, config);
            int radiusOffset = vert >= 4 ? 0 : -1;
            attachments.add(new FoliagePlacer.FoliageAttachment(elbowTip.above(), radiusOffset, false));
        }

        if (random.nextFloat() < this.hookChance && height >= 7) {
            int hookY = Mth.clamp(Math.round(height * (0.48F + random.nextFloat() * 0.25F)), 4, height - 3);
            BlockPos hookStart = spineAtY.getOrDefault(hookY, origin.above(hookY));
            Direction hookDir = dirs.get(dirIdx % dirs.size());
            dirIdx++;
            int hookReach = 2 + (random.nextFloat() < 0.35F ? 1 : 0);
            int hookDrop = 2 + random.nextInt(2);
            placeDownwardHook(level, blockSetter, random, hookStart, hookDir, hookReach, hookDrop, config);
        }

        int shelves = Math.max(0, this.shelfCount.sample(random));
        for (int i = 0; i < shelves; i++) {
            int shelfY = Mth.clamp(Math.round(height * (0.35F + 0.45F * random.nextFloat())), 3, height - 2);
            BlockPos shelfStart = spineAtY.getOrDefault(shelfY, origin.above(shelfY));
            Direction shelfDir = dirs.get(dirIdx % dirs.size());
            dirIdx++;
            int reach = 1 + random.nextInt(2);
            BlockPos shelfEnd = placeHorizontalArm(level, blockSetter, random, shelfStart, shelfDir, reach, config);
            if (reach >= 2 || random.nextFloat() < 0.5F) {
                attachments.add(new FoliagePlacer.FoliageAttachment(shelfEnd.above(), -1, false));
            }
        }
    }

    private void placeForkedArcTrunk(LevelSimulatedReader level, BiConsumer<BlockPos, BlockState> blockSetter, RandomSource random, int height, BlockPos origin, TreeConfiguration config, List<FoliagePlacer.FoliageAttachment> attachments) {
        List<Direction> dirs = shuffledHorizontalDirs(random);
        Direction rightDir = dirs.get(0);
        Direction leftDir = random.nextFloat() < 0.72F ? rightDir.getOpposite() : rightDir.getClockWise();
        Direction sideDir = rightDir.getClockWise();

        int forkHeight = Mth.clamp(Math.round(height * (0.24F + random.nextFloat() * 0.14F)), 3, Math.max(4, height - 7));
        BlockPos.MutableBlockPos cursor = origin.mutable();
        for (int y = 0; y < forkHeight; y++) {
            placeAxisLog(level, blockSetter, random, cursor, config, Direction.Axis.Y);
            if (y < forkHeight - 1) {
                cursor.move(Direction.UP);
            }
        }

        BlockPos forkPos = cursor.immutable();
        BlockPos lowShelf = placeHorizontalArm(level, blockSetter, random, forkPos, leftDir, 2, config);
        attachments.add(new FoliagePlacer.FoliageAttachment(lowShelf.above(), -1, false));

        int sweepOut = 3 + (height >= 17 ? 1 : 0);
        BlockPos.MutableBlockPos armA = forkPos.mutable();
        for (int step = 1; step <= sweepOut; step++) {
            armA.move(rightDir);
            placeAxisLog(level, blockSetter, random, armA, config, rightDir.getAxis());
            if (step >= 2) {
                armA.move(Direction.UP);
                placeAxisLog(level, blockSetter, random, armA, config, Direction.Axis.Y);
            }
        }

        int armAVert = Math.max(4, height - forkHeight - 2 - random.nextInt(3));
        int shelfStepA = Math.max(2, armAVert / 2);
        for (int y = 0; y < armAVert; y++) {
            armA.move(Direction.UP);
            placeAxisLog(level, blockSetter, random, armA, config, Direction.Axis.Y);
            if (y == shelfStepA) {
                BlockPos shelfA = placeHorizontalArm(level, blockSetter, random, armA, rightDir, 2, config);
                attachments.add(new FoliagePlacer.FoliageAttachment(shelfA.above(), -1, false));
            }
        }

        attachments.add(new FoliagePlacer.FoliageAttachment(armA.above().immutable(), 0, false));

        BlockPos.MutableBlockPos armB = forkPos.above().mutable();
        placeAxisLog(level, blockSetter, random, armB, config, Direction.Axis.Y);
        armB.move(leftDir);
        placeAxisLog(level, blockSetter, random, armB, config, leftDir.getAxis());
        armB.move(Direction.UP);
        placeAxisLog(level, blockSetter, random, armB, config, Direction.Axis.Y);
        armB.move(leftDir);
        placeAxisLog(level, blockSetter, random, armB, config, leftDir.getAxis());

        int bowlRise = Math.max(3, (height - forkHeight) / 2);
        for (int y = 0; y < bowlRise; y++) {
            armB.move(Direction.UP);
            placeAxisLog(level, blockSetter, random, armB, config, Direction.Axis.Y);
        }

        armB.move(rightDir);
        placeAxisLog(level, blockSetter, random, armB, config, rightDir.getAxis());
        int upperB = Math.max(3, height - forkHeight - bowlRise);
        int highShelfY = Math.max(1, upperB - 2);
        for (int y = 0; y < upperB; y++) {
            armB.move(Direction.UP);
            placeAxisLog(level, blockSetter, random, armB, config, Direction.Axis.Y);
            if (y == highShelfY) {
                BlockPos highShelf = placeHorizontalArm(level, blockSetter, random, armB, leftDir, 2 + random.nextInt(2), config);
                attachments.add(new FoliagePlacer.FoliageAttachment(highShelf.above(), -1, false));
            }
        }

        attachments.add(new FoliagePlacer.FoliageAttachment(armB.above().immutable(), 0, false));
        if (random.nextFloat() < this.hookChance) {
            BlockPos hookOrigin = forkPos.above(2);
            placeDownwardHook(level, blockSetter, random, hookOrigin, sideDir, 2, 2 + random.nextInt(2), config);
        } else if (this.branchCount.getMaxValue() > 0 && random.nextFloat() < 0.65F) {
            BlockPos spireTip = placeElbowSpire(level, blockSetter, random, forkPos.above(2), sideDir, 2, true, 4, config);
            attachments.add(new FoliagePlacer.FoliageAttachment(spireTip.above(), -1, false));
        }
    }

    private BlockPos placeElbowSpire(LevelSimulatedReader level, BiConsumer<BlockPos, BlockState> blockSetter, RandomSource random, BlockPos start, Direction dir, int horizLen, boolean climbAtEnd, int vertLen, TreeConfiguration config) {
        BlockPos.MutableBlockPos cursor = start.mutable();
        for (int i = 0; i < horizLen; i++) {
            cursor.move(dir);
            placeAxisLog(level, blockSetter, random, cursor, config, dir.getAxis());
            if (climbAtEnd && i == horizLen - 1) {
                cursor.move(Direction.UP);
                placeAxisLog(level, blockSetter, random, cursor, config, Direction.Axis.Y);
            }
        }

        for (int i = 0; i < vertLen; i++) {
            cursor.move(Direction.UP);
            placeAxisLog(level, blockSetter, random, cursor, config, Direction.Axis.Y);
        }

        return cursor.immutable();
    }

    private void placeDownwardHook(LevelSimulatedReader level, BiConsumer<BlockPos, BlockState> blockSetter, RandomSource random, BlockPos start, Direction dir, int reach, int dropLen, TreeConfiguration config) {
        BlockPos.MutableBlockPos cursor = start.mutable();
        for (int i = 0; i < reach; i++) {
            cursor.move(dir);
            placeAxisLog(level, blockSetter, random, cursor, config, dir.getAxis());
        }

        for (int i = 0; i < dropLen; i++) {
            cursor.move(Direction.DOWN);
            if (!validTreePos(level, cursor)) {
                break;
            }

            placeAxisLog(level, blockSetter, random, cursor, config, Direction.Axis.Y);
        }
    }

    private BlockPos placeHorizontalArm(LevelSimulatedReader level, BiConsumer<BlockPos, BlockState> blockSetter, RandomSource random, BlockPos start, Direction dir, int reach, TreeConfiguration config) {
        BlockPos.MutableBlockPos cursor = start.mutable();
        for (int i = 0; i < reach; i++) {
            cursor.move(dir);
            placeAxisLog(level, blockSetter, random, cursor, config, dir.getAxis());
        }

        return cursor.immutable();
    }
}
