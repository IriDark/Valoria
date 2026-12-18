package com.idark.valoria.client.render.layers;

import com.mojang.blaze3d.vertex.*;
import net.minecraft.client.renderer.*;
import net.minecraft.client.renderer.texture.*;
import net.minecraft.resources.*;
import net.minecraft.util.*;
import org.jetbrains.annotations.*;
import pro.komaru.tridot.client.gfx.postprocess.bloom.*;
import pro.komaru.tridot.client.render.*;
import software.bernie.geckolib.animatable.*;
import software.bernie.geckolib.cache.object.*;
import software.bernie.geckolib.renderer.*;
import software.bernie.geckolib.renderer.layer.*;

import java.awt.*;

public class LuminescentGeoLayer<T extends GeoAnimatable> extends GeoRenderLayer<T> {
    public final ResourceLocation location;
    private final float alpha;
    private final float r;
    private final float g;
    private final float b;
    /** 0 = no bloom. Can go above 1. */
    private final float bloom;

    protected LuminescentGeoLayer(ResourceLocation texture, float alpha, float r, float g, float b, float bloom, GeoRenderer<T> renderer) {
        super(renderer);
        this.location = texture;
        this.alpha = alpha;
        this.r = r;
        this.g = g;
        this.b = b;
        this.bloom = bloom;
    }

    @Override
    public void render(PoseStack poseStack, T animatable, BakedGeoModel bakedModel, RenderType renderType, MultiBufferSource bufferSource, VertexConsumer buffer, float partialTick, int packedLight, int packedOverlay) {
        VertexConsumer vertexConsumer = bufferSource.getBuffer(this.renderType());
        int color = FastColor.ARGB32.colorFromFloat(this.alpha, this.r, this.g, this.b);
        this.getRenderer().reRender(bakedModel, poseStack, bufferSource, animatable, this.renderType(), vertexConsumer, partialTick, 15728640, OverlayTexture.NO_OVERLAY, color);
        if (this.bloom > 0.0F && BloomRenderer.isActive()) {
            RenderType bloomType = TridotRenderTypes.bloom(this.location, this.bloom);
            MultiBufferSource bloomBuffers = BloomRenderer.bufferSource();
            this.getRenderer().reRender(bakedModel, poseStack, bloomBuffers, animatable, bloomType, bloomBuffers.getBuffer(bloomType), partialTick, 15728640, OverlayTexture.NO_OVERLAY, color);
        }
    }

    @NotNull
    public RenderType renderType() {
        return RenderType.entityTranslucentEmissive(this.location);
    }

    public static class Builder<T extends GeoAnimatable> {
        private ResourceLocation texture;
        private final GeoRenderer<T> renderer;
        private float alpha = 1.0F;
        private float r = 1.0F;
        private float g = 1.0F;
        private float b = 1.0F;
        private float bloom = 0.0F;

        public Builder(GeoRenderer<T> renderer) {
            this.renderer = renderer;
        }

        public Builder<T> setTexture(ResourceLocation texture) {
            this.texture = texture;
            return this;
        }

        public Builder<T> setColor(Color color) {
            this.r = color.getRed() / 255.0F;
            this.g = color.getGreen() / 255.0F;
            this.b = color.getBlue() / 255.0F;
            this.alpha = color.getAlpha() / 255.0F;
            return this;
        }

        /**
         * @param alpha 0f - 1f
         */
        public Builder<T> setAlpha(float alpha) {
            this.alpha = alpha;
            return this;
        }

        /**
         * @param red 0f - 1f
         */
        public Builder<T> setRed(float red) {
            this.r = red;
            return this;
        }

        /**
         * @param green 0f - 1f
         */
        public Builder<T> setGreen(float green) {
            this.g = green;
            return this;
        }

        /**
         * @param blue 0f - 1f
         */
        public Builder<T> setBlue(float blue) {
            this.b = blue;
            return this;
        }

        /**
         * Makes the emissive texture bloom.
         * @param intensity glow strength, 1f is a good start, can go above 1f
         */
        public Builder<T> setBloom(float intensity) {
            this.bloom = intensity;
            return this;
        }

        public Builder<T> setBloom() {
            return setBloom(1.0F);
        }

        public LuminescentGeoLayer<T> build() {
            return new LuminescentGeoLayer<>(this.texture, this.alpha, this.r, this.g, this.b, this.bloom, this.renderer);
        }
    }
}