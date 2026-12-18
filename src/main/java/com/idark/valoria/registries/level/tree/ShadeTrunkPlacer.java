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

public class ShadeTrunkPlacer extends AbstractValoriaTrunkPlacer {
    public static final MapCodec<ShadeTrunkPlacer> CODEC = RecordCodecBuilder.mapCodec(instance ->
            trunkPlacerParts(instance).and(instance.group(
                    Codec.intRange(1, 2).fieldOf("trunk_thickness").forGetter(p -> p.trunkThickness),
                    IntProvider.CODEC.fieldOf("bough_count").forGetter(p -> p.boughCount),
                    IntProvider.CODEC.fieldOf("root_count").forGetter(p -> p.rootCount)
            )).apply(instance, ShadeTrunkPlacer::new)
    );

    private final int trunkThickness;
    private final IntProvider boughCount;
    private final IntProvider rootCount;

    public ShadeTrunkPlacer(int baseHeight, int heightRandA, int heightRandB, int trunkThickness, IntProvider boughCount, IntProvider rootCount) {
        super(baseHeight, heightRandA, heightRandB);
        this.trunkThickness = trunkThickness;
        this.boughCount = boughCount;
        this.rootCount = rootCount;
    }

    @Override
    protected TrunkPlacerType<?> type() {
        return LevelGen.SHADE_TRUNK_PLACER.get();
    }

    @Override
    public List<FoliagePlacer.FoliageAttachment> placeTrunk(LevelSimulatedReader level, BiConsumer<BlockPos, BlockState> blockSetter, RandomSource random, int freeTreeHeight, BlockPos pos, TreeConfiguration config) {
        if (this.trunkThickness >= 2) {
            return placeMegaCanopyTrunk(level, blockSetter, random, freeTreeHeight, pos, config);
        }

        return placeSingleCanopyTrunk(level, blockSetter, random, freeTreeHeight, pos, config);
    }

    private List<FoliagePlacer.FoliageAttachment> placeSingleCanopyTrunk(LevelSimulatedReader level, BiConsumer<BlockPos, BlockState> blockSetter, RandomSource random, int height, BlockPos origin, TreeConfiguration config) {
        setDirtAt(level, blockSetter, random, origin.below(), config);
        int roots = Mth.clamp(this.rootCount.sample(random), 0, 5);
        placeSlopeRoots(level, blockSetter, random, origin, roots, 0.35F, 0.55F, 5, config);

        List<Direction> dirs = shuffledHorizontalDirs(random);
        Direction swayDir = dirs.get(0);
        int swayY = Mth.clamp(height / 3 + random.nextInt(2), 2, Math.max(3, height - 5));

        BlockPos.MutableBlockPos cursor = origin.mutable();
        for (int y = 0; y < height; y++) {
            placeAxisLog(level, blockSetter, random, cursor, config, Direction.Axis.Y);
            if (y == swayY) {
                cursor.move(swayDir);
                placeAxisLog(level, blockSetter, random, cursor, config, swayDir.getAxis());
            }

            if (y < height - 1) {
                cursor.move(Direction.UP);
            }
        }

        BlockPos crownPos = cursor.immutable();
        List<FoliagePlacer.FoliageAttachment> attachments = new ArrayList<>();
        attachments.add(new FoliagePlacer.FoliageAttachment(crownPos.above(), 0, false));

        int splitBaseY = Mth.clamp(Math.round(height * 0.58F), 4, height - 3);
        BlockPos splitOrigin = origin.offset(cursor.getX() - origin.getX(), splitBaseY, cursor.getZ() - origin.getZ());
        int boughs = Mth.clamp(this.boughCount.sample(random), 2, 5);
        for (int i = 0; i < boughs; i++) {
            Direction primary = dirs.get(i % dirs.size());
            Direction secondary = random.nextFloat() < 0.45F ? (random.nextBoolean() ? primary.getClockWise() : primary.getCounterClockWise()) : null;

            int yOffset = i - (boughs / 2);
            BlockPos start = splitOrigin.above(Mth.clamp(yOffset, -1, 2));
            int reach = 3 + random.nextInt(2);
            int rise = 3 + random.nextInt(2);
            BlockPos tip = placeArchingBough(level, blockSetter, random, start, primary, secondary, reach, rise, false, config);
            attachments.add(new FoliagePlacer.FoliageAttachment(tip.above(), -1, false));
        }

        return attachments;
    }

    private List<FoliagePlacer.FoliageAttachment> placeMegaCanopyTrunk(LevelSimulatedReader level, BiConsumer<BlockPos, BlockState> blockSetter, RandomSource random, int height, BlockPos origin, TreeConfiguration config) {
        for (int dx = 0; dx <= 1; dx++) {
            for (int dz = 0; dz <= 1; dz++) {
                setDirtAt(level, blockSetter, random, origin.offset(dx, -1, dz), config);
            }
        }

        int[][] corners = {{0, 0}, {1, 0}, {0, 1}, {1, 1}};
        Direction[] cornerDirA = {Direction.WEST, Direction.EAST, Direction.WEST, Direction.EAST};
        Direction[] cornerDirB = {Direction.NORTH, Direction.NORTH, Direction.SOUTH, Direction.SOUTH};
        int roots = Mth.clamp(this.rootCount.sample(random), 2, 6);
        for (int i = 0; i < roots; i++) {
            int c = i % 4;
            BlockPos rootBase = origin.offset(corners[c][0], 0, corners[c][1]);
            Direction outDir = (i % 2 == 0) ? cornerDirA[c] : cornerDirB[c];
            BlockPos step1 = rootBase.relative(outDir);
            placeAxisLog(level, blockSetter, random, step1, config, outDir.getAxis());
            placeAxisLog(level, blockSetter, random, rootBase.above().relative(outDir), config, Direction.Axis.Y);
            BlockPos.MutableBlockPos drop = step1.relative(outDir).mutable();
            placeAxisLog(level, blockSetter, random, drop, config, outDir.getAxis());
            for (int depth = 0; depth < 6; depth++) {
                if (!validTreePos(level, drop)) {
                    if (depth > 0) {
                        setDirtAt(level, blockSetter, random, drop.immutable(), config);
                    }

                    break;
                }

                placeAxisLog(level, blockSetter, random, drop, config, Direction.Axis.Y);
                drop.move(Direction.DOWN);
            }
        }

        int coreHeight = Math.max(8, height - 2);
        for (int y = 0; y < coreHeight; y++) {
            for (int dx = 0; dx <= 1; dx++) {
                for (int dz = 0; dz <= 1; dz++) {
                    placeAxisLog(level, blockSetter, random, origin.offset(dx, y, dz), config, Direction.Axis.Y);
                }
            }
        }

        List<FoliagePlacer.FoliageAttachment> attachments = new ArrayList<>();
        attachments.add(new FoliagePlacer.FoliageAttachment(origin.offset(0, coreHeight, 0), 1, true));

        List<Direction> dirs = shuffledHorizontalDirs(random);
        int boughs = Mth.clamp(this.boughCount.sample(random), 4, 6);
        int branchStartY = Math.max(5, Math.round(coreHeight * 0.68F));

        for (int i = 0; i < boughs; i++) {
            Direction primary = dirs.get(i % dirs.size());
            Direction secondary = (i >= 4 || random.nextFloat() < 0.65F) ? (i % 2 == 0 ? primary.getClockWise() : primary.getCounterClockWise()) : null;

            int cornerX = primary == Direction.EAST ? 1 : (primary == Direction.WEST ? 0 : (secondary == Direction.EAST ? 1 : 0));
            int cornerZ = primary == Direction.SOUTH ? 1 : (primary == Direction.NORTH ? 0 : (secondary == Direction.SOUTH ? 1 : 0));
            int startY = Mth.clamp(branchStartY + (i % 3) - 1, 5, coreHeight - 2);
            BlockPos start = origin.offset(cornerX, startY, cornerZ);

            int reach = 4 + random.nextInt(3);
            int rise = 3 + random.nextInt(3);
            BlockPos tip = placeArchingBough(level, blockSetter, random, start, primary, secondary, reach, rise, true, config);
            attachments.add(new FoliagePlacer.FoliageAttachment(tip.above(), 0, false));
        }

        return attachments;
    }

    private BlockPos placeArchingBough(LevelSimulatedReader level, BiConsumer<BlockPos, BlockState> blockSetter, RandomSource random, BlockPos start, Direction primary, Direction secondary, int reach, int rise, boolean thickenedBase, TreeConfiguration config) {
        BlockPos.MutableBlockPos cursor = start.mutable();
        for (int step = 0; step < reach; step++) {
            Direction stepDir = (secondary != null && step % 2 == 1) ? secondary : primary;
            cursor.move(stepDir);
            placeAxisLog(level, blockSetter, random, cursor, config, stepDir.getAxis());
            if (thickenedBase && step < 2) {
                placeAxisLog(level, blockSetter, random, cursor.below(), config, stepDir.getAxis());
            }

            int targetY = Math.round((float) (step + 1) / (float) reach * rise);
            int currentRelY = cursor.getY() - start.getY();
            while (currentRelY < targetY) {
                cursor.move(Direction.UP);
                placeAxisLog(level, blockSetter, random, cursor, config, Direction.Axis.Y);
                currentRelY++;
            }
        }

        return cursor.immutable();
    }
}
