package com.idark.valoria.registries.level.tree;

import net.minecraft.core.*;
import net.minecraft.util.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.level.levelgen.feature.*;
import net.minecraft.world.level.levelgen.feature.configurations.*;
import net.minecraft.world.level.levelgen.feature.trunkplacers.*;

import java.util.*;
import java.util.function.*;

public abstract class AbstractValoriaTrunkPlacer extends TrunkPlacer {
    protected AbstractValoriaTrunkPlacer(int baseHeight, int heightRandA, int heightRandB) {
        super(baseHeight, heightRandA, heightRandB);
    }

    protected void placeAxisLog(LevelSimulatedReader level, BiConsumer<BlockPos, BlockState> blockSetter, RandomSource random, BlockPos pos, TreeConfiguration config, Direction.Axis axis) {
        this.placeLog(level, blockSetter, random, pos, config, state -> state.hasProperty(RotatedPillarBlock.AXIS) ? state.setValue(RotatedPillarBlock.AXIS, axis) : state);
    }

    protected void placeStateLog(LevelSimulatedReader level, BiConsumer<BlockPos, BlockState> blockSetter, BlockPos pos, BlockState state) {
        if (TreeFeature.validTreePos(level, pos)) {
            blockSetter.accept(pos.immutable(), state);
        }
    }

    protected void placeSlopeRoots(LevelSimulatedReader level, BiConsumer<BlockPos, BlockState> blockSetter, RandomSource random, BlockPos origin, int count, float diagonalChance, float doubleExtendChance, int maxDepth, TreeConfiguration config) {
        if (count <= 0) {
            return;
        }

        List<Direction> dirs = shuffledHorizontalDirs(random);
        for (int i = 0; i < count; i++) {
            Direction dir = dirs.get(i % dirs.size());
            boolean diagonal = i >= 4 || random.nextFloat() < diagonalChance;
            Direction secondDir = diagonal ? (random.nextBoolean() ? dir.getClockWise() : dir.getCounterClockWise()) : null;

            BlockPos firstStep = origin.relative(dir);
            placeAxisLog(level, blockSetter, random, firstStep, config, dir.getAxis());
            if (random.nextFloat() < 0.55F) {
                placeAxisLog(level, blockSetter, random, origin.above().relative(dir), config, Direction.Axis.Y);
            }

            BlockPos kneePos = secondDir != null ? firstStep.relative(secondDir) : firstStep;
            BlockPos.MutableBlockPos drop = kneePos.mutable();
            if (!kneePos.equals(firstStep)) {
                placeAxisLog(level, blockSetter, random, drop, config, dir.getAxis());
            }

            if (random.nextFloat() < doubleExtendChance) {
                BlockPos outer = drop.relative(dir);
                placeAxisLog(level, blockSetter, random, outer, config, dir.getAxis());
                drop = outer.mutable();
            }

            for (int depth = 0; depth < maxDepth; depth++) {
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
    }

    protected static List<Direction> shuffledHorizontalDirs(RandomSource random) {
        List<Direction> dirs = new ArrayList<>(Arrays.asList(Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST));
        for (int i = dirs.size() - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            Direction tmp = dirs.get(i);
            dirs.set(i, dirs.get(j));
            dirs.set(j, tmp);
        }

        return dirs;
    }
}
