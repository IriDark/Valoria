package com.idark.valoria.registries.level.tree;

import com.idark.valoria.registries.level.*;
import com.mojang.serialization.*;
import com.mojang.serialization.codecs.*;
import net.minecraft.core.*;
import net.minecraft.util.*;
import net.minecraft.util.valueproviders.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.levelgen.feature.configurations.*;
import net.minecraft.world.level.levelgen.feature.foliageplacers.*;

public class ShadeFoliagePlacer extends FoliagePlacer {
    public static final MapCodec<ShadeFoliagePlacer> CODEC = RecordCodecBuilder.mapCodec(instance ->
            foliagePlacerParts(instance).and(instance.group(
                    IntProvider.CODEC.fieldOf("height").forGetter(p -> p.height),
                    Codec.floatRange(0.0F, 1.0F).fieldOf("skirt_chance").forGetter(p -> p.skirtChance),
                    Codec.floatRange(0.0F, 1.0F).fieldOf("edge_hole_chance").forGetter(p -> p.edgeHoleChance)
            )).apply(instance, ShadeFoliagePlacer::new)
    );

    private final IntProvider height;
    private final float skirtChance;
    private final float edgeHoleChance;

    public ShadeFoliagePlacer(IntProvider radius, IntProvider offset, IntProvider height, float skirtChance, float edgeHoleChance) {
        super(radius, offset);
        this.height = height;
        this.skirtChance = skirtChance;
        this.edgeHoleChance = edgeHoleChance;
    }

    @Override
    protected FoliagePlacerType<?> type() {
        return LevelGen.SHADE_FOLIAGE_PLACER.get();
    }

    @Override
    protected void createFoliage(LevelSimulatedReader level, FoliageSetter blockSetter, RandomSource random, TreeConfiguration config, int maxFreeTreeHeight, FoliageAttachment attachment, int foliageHeight, int foliageRadius, int offset) {
        boolean doubleTrunk = attachment.doubleTrunk();
        BlockPos basePos = attachment.pos().above(offset);
        int capRadius = Math.max(2, foliageRadius + attachment.radiusOffset());

        if (capRadius >= 3 && this.skirtChance > 0.0F) {
            this.placeLeavesRow(level, blockSetter, random, config, basePos, capRadius, -1, doubleTrunk);
        }

        for (int layer = 0; layer < foliageHeight; layer++) {
            int layerRadius = Math.max(layer == foliageHeight - 1 ? 1 : 0, capRadius - layer);
            this.placeLeavesRow(level, blockSetter, random, config, basePos, layerRadius, layer, doubleTrunk);
        }
    }

    @Override
    public int foliageHeight(RandomSource random, int height, TreeConfiguration config) {
        return this.height.sample(random);
    }

    @Override
    protected boolean shouldSkipLocation(RandomSource random, int localX, int localY, int localZ, int range, boolean large) {
        int distSq = localX * localX + localZ * localZ;
        if (localY < 0) {
            if (distSq < (range - 1) * (range - 1) || distSq > range * range + 1) {
                return true;
            }

            return random.nextFloat() >= this.skirtChance;
        }

        if (range == 0) {
            return false;
        }

        if (distSq > range * range + (range >= 3 ? 1 : 0)) {
            return true;
        }

        if (range >= 2 && distSq >= range * range) {
            return random.nextFloat() < this.edgeHoleChance;
        }

        return false;
    }
}
