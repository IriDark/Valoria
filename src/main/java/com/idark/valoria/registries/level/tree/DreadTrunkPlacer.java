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

public class DreadTrunkPlacer extends AbstractValoriaTrunkPlacer {
    public static final MapCodec<DreadTrunkPlacer> CODEC = RecordCodecBuilder.mapCodec(instance ->
            trunkPlacerParts(instance).and(instance.group(
                    BlockState.CODEC.fieldOf("bark_state").forGetter(p -> p.barkState),
                    Codec.floatRange(0.0F, 1.0F).fieldOf("shifted_chance").forGetter(p -> p.shiftedChance),
                    IntProvider.CODEC.fieldOf("spire_count").forGetter(p -> p.spireCount),
                    IntProvider.CODEC.fieldOf("root_count").forGetter(p -> p.rootCount)
            )).apply(instance, DreadTrunkPlacer::new)
    );

    private final BlockState barkState;
    private final float shiftedChance;
    private final IntProvider spireCount;
    private final IntProvider rootCount;

    public DreadTrunkPlacer(int baseHeight, int heightRandA, int heightRandB, BlockState barkState, float shiftedChance, IntProvider spireCount, IntProvider rootCount) {
        super(baseHeight, heightRandA, heightRandB);
        this.barkState = barkState;
        this.shiftedChance = shiftedChance;
        this.spireCount = spireCount;
        this.rootCount = rootCount;
    }

    @Override
    protected TrunkPlacerType<?> type() {
        return LevelGen.DREAD_TRUNK_PLACER.get();
    }

    @Override
    public List<FoliagePlacer.FoliageAttachment> placeTrunk(LevelSimulatedReader level, BiConsumer<BlockPos, BlockState> blockSetter, RandomSource random, int freeTreeHeight, BlockPos pos, TreeConfiguration config) {
        setDirtAt(level, blockSetter, random, pos.below(), config);
        int roots = Mth.clamp(this.rootCount.sample(random), 0, 5);
        placeSlopeRoots(level, blockSetter, random, pos, roots, 0.3F, 0.5F, 5, config);

        if (random.nextFloat() < this.shiftedChance) {
            placeShiftedThickMonolith(level, blockSetter, random, freeTreeHeight, pos, config);
        } else {
            placeSpikyBrokenMonolith(level, blockSetter, random, freeTreeHeight, pos, config);
        }

        return Collections.emptyList();
    }

    private void placeSpikyBrokenMonolith(LevelSimulatedReader level, BiConsumer<BlockPos, BlockState> blockSetter, RandomSource random, int height, BlockPos origin, TreeConfiguration config) {
        List<Direction> dirs = shuffledHorizontalDirs(random);
        BlockPos.MutableBlockPos cursor = origin.mutable();

        for (int y = 0; y < height - 2; y++) {
            placeAxisLog(level, blockSetter, random, cursor, config, Direction.Axis.Y);
            if (y < height - 3) {
                cursor.move(Direction.UP);
            }
        }

        Direction snapDir = dirs.get(0);
        placeStateLog(level, blockSetter, cursor, this.barkState);
        for (int step = 0; step < 2; step++) {
            cursor.move(Direction.UP);
            placeStateLog(level, blockSetter, cursor, this.barkState);
            cursor.move(snapDir);
            placeStateLog(level, blockSetter, cursor, this.barkState);
        }

        int spires = Math.max(2, this.spireCount.sample(random));
        int dirIdx = 0;
        for (int i = 0; i < spires; i++) {
            float t = (float) i / (float) Math.max(1, spires - 1);
            int y = Mth.clamp(Math.round(Mth.lerp(t, height * 0.32F, height * 0.72F)), 3, height - 3);
            Direction dir = dirs.get(dirIdx % dirs.size());
            dirIdx++;

            int beamLen = (i == spires - 1 && random.nextFloat() < 0.7F) ? 2 + random.nextInt(2) : 3 + random.nextInt(3);
            int spireHeight = (i == spires - 1) ? 5 + random.nextInt(4) : 3 + random.nextInt(4);
            placeBarbedBeamSpire(level, blockSetter, random, origin.above(y), dir, beamLen, spireHeight, config);
        }

        int trunkBarbs = 1 + random.nextInt(2);
        for (int i = 0; i < trunkBarbs; i++) {
            int y = Mth.clamp(Math.round(height * (0.28F + 0.42F * random.nextFloat())), 3, height - 4);
            Direction dir = dirs.get((dirIdx + i) % dirs.size());
            placeBarb(level, blockSetter, random, origin.above(y), dir, 1 + (random.nextFloat() < 0.35F ? 1 : 0), config);
        }
    }

    private void placeShiftedThickMonolith(LevelSimulatedReader level, BiConsumer<BlockPos, BlockState> blockSetter, RandomSource random, int height, BlockPos origin, TreeConfiguration config) {
        List<Direction> dirs = shuffledHorizontalDirs(random);
        Direction shiftDir = dirs.get(0);
        Direction sideDir = shiftDir.getClockWise();
        Direction oppSide = shiftDir.getCounterClockWise();

        int lowerH = Mth.clamp(Math.round(height * 0.28F), 3, Math.max(3, height - 7));
        BlockPos.MutableBlockPos cursor = origin.mutable();
        for (int y = 0; y < lowerH; y++) {
            placeAxisLog(level, blockSetter, random, cursor, config, Direction.Axis.Y);
            if (y < lowerH - 1) {
                cursor.move(Direction.UP);
            }
        }

        int shiftLen = 2 + random.nextInt(2);
        for (int i = 0; i < shiftLen; i++) {
            cursor.move(shiftDir);
            placeAxisLog(level, blockSetter, random, cursor, config, shiftDir.getAxis());
        }

        placeStateLog(level, blockSetter, cursor, this.barkState);

        int upperH = Math.max(6, height - lowerH);
        int thickStart = 1;
        int thickEnd = Math.max(3, upperH - 3);
        BlockPos shiftBase = cursor.immutable();

        for (int y = 0; y < upperH; y++) {
            if (y == upperH - 1) {
                placeStateLog(level, blockSetter, cursor, this.barkState);
            } else {
                placeAxisLog(level, blockSetter, random, cursor, config, Direction.Axis.Y);
            }
            if (y >= thickStart && y <= thickEnd) {
                BlockPos ribA = cursor.relative(shiftDir.getOpposite());
                placeStateLog(level, blockSetter, ribA, this.barkState);
                if (y <= thickEnd - 1 && random.nextFloat() < 0.75F) {
                    placeStateLog(level, blockSetter, cursor.relative(sideDir), this.barkState);
                }
            }

            cursor.move(Direction.UP);
        }

        int tallY = Mth.clamp(thickEnd - 1, 2, upperH - 3);
        placeBarbedBeamSpire(level, blockSetter, random, shiftBase.above(tallY), shiftDir.getOpposite(), 2 + random.nextInt(2), 4 + random.nextInt(4), config);

        int clawY = Mth.clamp(thickStart + 1, 1, upperH - 4);
        placeBarbedBeamSpire(level, blockSetter, random, shiftBase.above(clawY), shiftDir, 2, 2 + random.nextInt(2), config);

        if (this.spireCount.getMaxValue() >= 3 || random.nextFloat() < 0.55F) {
            int extraY = Mth.clamp(thickStart + 2, 2, upperH - 3);
            placeBarbedBeamSpire(level, blockSetter, random, shiftBase.above(extraY), oppSide, 2, 3 + random.nextInt(2), config);
        }
    }

    private void placeBarbedBeamSpire(LevelSimulatedReader level, BiConsumer<BlockPos, BlockState> blockSetter, RandomSource random, BlockPos start, Direction dir, int beamLen, int spireHeight, TreeConfiguration config) {
        BlockPos.MutableBlockPos cursor = start.mutable();
        for (int i = 0; i < beamLen; i++) {
            cursor.move(dir);
            if (i == beamLen - 1) {
                placeStateLog(level, blockSetter, cursor, this.barkState);
            } else {
                placeAxisLog(level, blockSetter, random, cursor, config, dir.getAxis());
            }
        }

        int barbY = spireHeight >= 4 ? 1 + random.nextInt(spireHeight - 2) : -1;
        Direction barbDir = random.nextFloat() < 0.75F ? dir : dir.getClockWise();
        for (int y = 0; y < spireHeight; y++) {
            cursor.move(Direction.UP);
            if (y == spireHeight - 1) {
                placeStateLog(level, blockSetter, cursor, this.barkState);
            } else {
                placeAxisLog(level, blockSetter, random, cursor, config, Direction.Axis.Y);
            }

            if (y == barbY) {
                placeBarb(level, blockSetter, random, cursor, barbDir, 1 + (random.nextFloat() < 0.45F ? 1 : 0), config);
            }
        }
    }

    private void placeBarb(LevelSimulatedReader level, BiConsumer<BlockPos, BlockState> blockSetter, RandomSource random, BlockPos start, Direction dir, int length, TreeConfiguration config) {
        BlockPos.MutableBlockPos cursor = start.mutable();
        for (int i = 0; i < length; i++) {
            cursor.move(dir);
            if (i == length - 1) {
                placeStateLog(level, blockSetter, cursor, this.barkState);
            } else {
                placeAxisLog(level, blockSetter, random, cursor, config, dir.getAxis());
            }
        }
    }
}
