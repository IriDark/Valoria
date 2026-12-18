package com.idark.valoria.registries.level.tree;

import com.idark.valoria.registries.level.*;
import com.mojang.serialization.*;
import com.mojang.serialization.codecs.*;
import net.minecraft.core.*;
import net.minecraft.util.*;
import net.minecraft.util.valueproviders.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.levelgen.feature.*;
import net.minecraft.world.level.levelgen.feature.configurations.*;
import net.minecraft.world.level.levelgen.feature.foliageplacers.*;

public class EldritchFoliagePlacer extends FoliagePlacer {
    public static final MapCodec<EldritchFoliagePlacer> CODEC = RecordCodecBuilder.mapCodec(instance ->
            foliagePlacerParts(instance).and(instance.group(
                    IntProvider.CODEC.fieldOf("height").forGetter(p -> p.height),
                    Codec.floatRange(0.0F, 1.0F).fieldOf("corner_hole_chance").forGetter(p -> p.cornerHoleChance),
                    Codec.floatRange(0.0F, 1.0F).fieldOf("hanging_strand_chance").forGetter(p -> p.hangingStrandChance),
                    IntProvider.CODEC.fieldOf("max_strand_length").forGetter(p -> p.maxStrandLength)
            )).apply(instance, EldritchFoliagePlacer::new)
    );

    private final IntProvider height;
    private final float cornerHoleChance;
    private final float hangingStrandChance;
    private final IntProvider maxStrandLength;

    public EldritchFoliagePlacer(IntProvider radius, IntProvider offset, IntProvider height, float cornerHoleChance, float hangingStrandChance, IntProvider maxStrandLength) {
        super(radius, offset);
        this.height = height;
        this.cornerHoleChance = cornerHoleChance;
        this.hangingStrandChance = hangingStrandChance;
        this.maxStrandLength = maxStrandLength;
    }

    @Override
    protected FoliagePlacerType<?> type() {
        return LevelGen.ELDRITCH_FOLIAGE_PLACER.get();
    }

    @Override
    protected void createFoliage(LevelSimulatedReader level, FoliageSetter blockSetter, RandomSource random, TreeConfiguration config, int maxFreeTreeHeight, FoliageAttachment attachment, int foliageHeight, int foliageRadius, int offset) {
        boolean doubleTrunk = attachment.doubleTrunk();
        BlockPos basePos = attachment.pos().above(offset);
        int capRadius = Math.max(1, foliageRadius + attachment.radiusOffset());
        int actualHeight = attachment.radiusOffset() < 0 ? 1 : foliageHeight;
        this.placeLeavesRow(level, blockSetter, random, config, basePos, capRadius, 0, doubleTrunk);

        for (int layer = 1; layer < actualHeight; layer++) {
            int layerRadius = Math.max(0, capRadius - layer);
            this.placeLeavesRow(level, blockSetter, random, config, basePos, layerRadius, layer, doubleTrunk);
        }

        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        for (int dx = -capRadius; dx <= capRadius; dx++) {
            for (int dz = -capRadius; dz <= capRadius; dz++) {
                if (dx == 0 && dz == 0) {
                    continue;
                }

                int manhattan = Math.abs(dx) + Math.abs(dz);
                boolean rimCell = manhattan >= Math.max(2, capRadius);
                float chance = rimCell ? this.hangingStrandChance : this.hangingStrandChance * 0.28F;
                if (random.nextFloat() >= chance) {
                    continue;
                }

                cursor.set(basePos.getX() + dx, basePos.getY(), basePos.getZ() + dz);
                if (!blockSetter.isSet(cursor)) {
                    continue;
                }

                int length = Math.max(1, this.maxStrandLength.sample(random));
                if (!rimCell) {
                    length = Math.min(length, 2);
                }

                int maxNonDecaying = Math.max(1, 6 - manhattan);
                length = Math.min(length, maxNonDecaying);
                for (int step = 1; step <= length; step++) {
                    cursor.setY(basePos.getY() - step);
                    if (!TreeFeature.validTreePos(level, cursor)) {
                        break;
                    }

                    if (!tryPlaceLeaf(level, blockSetter, random, config, cursor)) {
                        break;
                    }
                }
            }
        }
    }

    @Override
    public int foliageHeight(RandomSource random, int height, TreeConfiguration config) {
        return this.height.sample(random);
    }

    @Override
    protected boolean shouldSkipLocation(RandomSource random, int localX, int localY, int localZ, int range, boolean large) {
        if (range == 0) {
            return false;
        }

        int distSq = localX * localX + localZ * localZ;
        if (distSq > range * range + (range >= 3 ? 1 : 0)) {
            return true;
        }

        if (range >= 2 && distSq >= range * range) {
            return random.nextFloat() < this.cornerHoleChance;
        }

        return false;
    }
}
