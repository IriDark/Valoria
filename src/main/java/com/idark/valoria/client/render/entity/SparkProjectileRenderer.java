package com.idark.valoria.client.render.entity;

import com.idark.valoria.registries.entity.projectile.*;
import com.mojang.blaze3d.vertex.*;
import com.mojang.math.*;
import net.minecraft.client.renderer.*;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.client.renderer.texture.*;
import net.minecraft.resources.*;
import net.minecraft.util.*;
import net.minecraftforge.api.distmarker.*;
import org.jetbrains.annotations.*;
import org.joml.*;
import pro.komaru.tridot.*;
import pro.komaru.tridot.client.gfx.postprocess.bloom.*;
import pro.komaru.tridot.client.render.*;
import pro.komaru.tridot.util.*;

@OnlyIn(Dist.CLIENT)
public class SparkProjectileRenderer extends EntityRenderer<SparkProjectile> {
    private static final ResourceLocation SPARKLE = Tridot.ofTridot("textures/particle/sparkle.png");
    private static final ResourceLocation WISP = Tridot.ofTridot("textures/particle/wisp.png");

    public SparkProjectileRenderer(EntityRendererProvider.Context pContext) {
        super(pContext);
    }

    @Override
    public void render(SparkProjectile pEntity, float pEntityYaw, float pPartialTicks, @NotNull PoseStack pMatrixStack, @NotNull MultiBufferSource pBuffer, int pPackedLight) {
        float age = pEntity.tickCount + pPartialTicks;
        float spawnScale = Mth.clamp(age / 4.0F, 0.15F, 1.0F);
        float pulse = 1.0F + 0.12F * Mth.sin(age * 0.35F);

        Col inner = pEntity.getFromCol();
        Col outer = pEntity.getToCol();
        boolean useBloom = BloomRenderer.isActive();

        pMatrixStack.pushPose();
        pMatrixStack.translate(0.0D, pEntity.getBbHeight() * 0.15D, 0.0D);
        pMatrixStack.mulPose(this.entityRenderDispatcher.cameraOrientation());
        pMatrixStack.mulPose(Axis.YP.rotationDegrees(180.0F));

        float haloRadius = 0.42F * spawnScale * pulse;
        drawBillboardQuad(pMatrixStack, pBuffer.getBuffer(RenderType.eyes(WISP)), haloRadius, haloRadius, 0.0F, outer, 0.1F * spawnScale);
        if (useBloom) {
            drawBillboardQuad(pMatrixStack, BloomRenderer.bufferSource().getBuffer(TridotRenderTypes.bloom(WISP, 0.85F)), haloRadius * 2.5F, haloRadius * 2.5F, 0.0F, outer, 0.25F * spawnScale);
        }

        float starRadius = 0.5F * spawnScale * pulse * pulse * pulse;
        drawBillboardQuad(pMatrixStack, pBuffer.getBuffer(RenderType.eyes(SPARKLE)), starRadius, starRadius, age * 4.5F, inner, 0.95F * spawnScale);

        float secondaryRx = 0.4F * spawnScale * (1.0F + 0.15F * Mth.cos(age * 0.45F));
        float secondaryRy = 0.25F * spawnScale;
        drawBillboardQuad(pMatrixStack, pBuffer.getBuffer(RenderType.eyes(SPARKLE)), secondaryRx, secondaryRy, 45.0F - age * 2.5F, outer, 0.72F * spawnScale);

        float coreRadius = 0.25F * spawnScale * (1.0F + 0.08F * Mth.cos(age * 0.5F));
        drawBillboardQuad(pMatrixStack, pBuffer.getBuffer(RenderType.eyes(SPARKLE)), coreRadius, coreRadius, -age * 6.0F, Col.white, 0.95F * spawnScale);
        if (useBloom) {
            drawBillboardQuad(pMatrixStack, BloomRenderer.bufferSource().getBuffer(TridotRenderTypes.bloom(SPARKLE, 1.1F)), coreRadius * 1.25F, coreRadius * 1.25F, -age * 6.0F, inner, 0.75F * spawnScale);
        }

        pMatrixStack.popPose();
        super.render(pEntity, pEntityYaw, pPartialTicks, pMatrixStack, pBuffer, pPackedLight);
    }

    private static void drawBillboardQuad(PoseStack poseStack, VertexConsumer consumer, float rx, float ry, float rollDeg, Col color, float alpha) {
        if (rx <= 0.0F || ry <= 0.0F || alpha <= 0.0F) return;
        poseStack.pushPose();
        if (rollDeg != 0.0F) {
            poseStack.mulPose(Axis.ZP.rotationDegrees(rollDeg));
        }

        PoseStack.Pose last = poseStack.last();
        Matrix4f pose = last.pose();
        Matrix3f normal = last.normal();

        float r = Mth.clamp(color.r, 0.0F, 1.0F);
        float g = Mth.clamp(color.g, 0.0F, 1.0F);
        float b = Mth.clamp(color.b, 0.0F, 1.0F);
        float a = Mth.clamp(alpha * color.a, 0.0F, 1.0F);

        vertex(consumer, pose, normal, -rx, -ry, r, g, b, a, 0.0F, 1.0F);
        vertex(consumer, pose, normal, rx, -ry, r, g, b, a, 1.0F, 1.0F);
        vertex(consumer, pose, normal, rx, ry, r, g, b, a, 1.0F, 0.0F);
        vertex(consumer, pose, normal, -rx, ry, r, g, b, a, 0.0F, 0.0F);

        poseStack.popPose();
    }

    private static void vertex(VertexConsumer consumer, Matrix4f pose, Matrix3f normal, float x, float y, float r, float g, float b, float a, float u, float v) {
        consumer.vertex(pose, x, y, 0.0F)
                .color(r, g, b, a)
                .uv(u, v)
                .overlayCoords(OverlayTexture.NO_OVERLAY)
                .uv2(LightTexture.FULL_BRIGHT)
                .normal(normal, 0.0F, 1.0F, 0.0F)
                .endVertex();
    }

    @Override
    public ResourceLocation getTextureLocation(@NotNull SparkProjectile pEntity) {
        return SPARKLE;
    }
}
