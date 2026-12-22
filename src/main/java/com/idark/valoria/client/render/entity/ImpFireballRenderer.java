package com.idark.valoria.client.render.entity;

import com.idark.valoria.registries.entity.projectile.*;
import com.idark.valoria.util.*;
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
public class ImpFireballRenderer extends EntityRenderer<ImpFireball>{
    private static final ResourceLocation SPARKLE = Tridot.ofTridot("textures/particle/sparkle.png");
    private static final ResourceLocation WISP = Tridot.ofTridot("textures/particle/wisp.png");

    public ImpFireballRenderer(EntityRendererProvider.Context context){
        super(context);
    }

    @Override
    public void render(ImpFireball entity, float entityYaw, float partialTicks, @NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight){
        float age = entity.tickCount + partialTicks;
        float chargeScale = entity.getFireballScale(partialTicks);
        float pulse = 1.0F + 0.08F * Mth.sin(age * 0.55F);
        float scale = chargeScale * pulse;
        boolean useBloom = BloomRenderer.isActive();

        poseStack.pushPose();
        poseStack.translate(0.0D, entity.getBbHeight() * 0.5D, 0.0D);
        poseStack.mulPose(this.entityRenderDispatcher.cameraOrientation());
        poseStack.mulPose(Axis.YP.rotationDegrees(180.0F));

        float outerRadius = 0.65F * scale;
        drawBillboardQuad(poseStack, buffer.getBuffer(RenderType.eyes(WISP)), outerRadius, outerRadius, 0.0F, Pal.strongRed, 0.55F);
        if(useBloom){
            drawBillboardQuad(poseStack, BloomRenderer.bufferSource().getBuffer(TridotRenderTypes.bloom(WISP, 0.9F)), outerRadius * 1.9F, outerRadius * 1.9F, 0.0F, Pal.infernal, 0.4F);
        }

        float midRadius = 0.48F * scale;
        drawBillboardQuad(poseStack, buffer.getBuffer(RenderType.eyes(WISP)), midRadius, midRadius, age * 5.0F, Pal.infernalBright, 0.85F);
        drawBillboardQuad(poseStack, buffer.getBuffer(RenderType.eyes(SPARKLE)), midRadius * 1.15F, midRadius * 1.15F, -age * 4.0F, Pal.infernalBright, 0.85F);

        float coreRadius = 0.28F * scale;
        drawBillboardQuad(poseStack, buffer.getBuffer(RenderType.eyes(SPARKLE)), coreRadius, coreRadius, age * 7.0F, Pal.pyratiteBright, 0.95F);
        if(useBloom){
            drawBillboardQuad(poseStack, BloomRenderer.bufferSource().getBuffer(TridotRenderTypes.bloom(SPARKLE, 1.1F)), coreRadius * 1.4F, coreRadius * 1.4F, age * 7.0F, Pal.pyratiteBright, 0.8F);
        }

        poseStack.popPose();
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }

    private void drawBillboardQuad(PoseStack poseStack, VertexConsumer consumer, float rx, float ry, float rotDeg, Col col, float alpha){
        poseStack.pushPose();
        if(rotDeg != 0.0F) poseStack.mulPose(Axis.ZP.rotationDegrees(rotDeg));
        Matrix4f matrix = poseStack.last().pose();
        Matrix3f normal = poseStack.last().normal();
        int r = Mth.clamp((int)(col.r * 255.0F), 0, 255);
        int g = Mth.clamp((int)(col.g * 255.0F), 0, 255);
        int b = Mth.clamp((int)(col.b * 255.0F), 0, 255);
        int a = Mth.clamp((int)(alpha * 255.0F), 0, 255);

        consumer.vertex(matrix, -rx, -ry, 0.0F).color(r, g, b, a).uv(0.0F, 1.0F).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(15728880).normal(normal, 0.0F, 1.0F, 0.0F).endVertex();
        consumer.vertex(matrix, rx, -ry, 0.0F).color(r, g, b, a).uv(1.0F, 1.0F).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(15728880).normal(normal, 0.0F, 1.0F, 0.0F).endVertex();
        consumer.vertex(matrix, rx, ry, 0.0F).color(r, g, b, a).uv(1.0F, 0.0F).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(15728880).normal(normal, 0.0F, 1.0F, 0.0F).endVertex();
        consumer.vertex(matrix, -rx, ry, 0.0F).color(r, g, b, a).uv(0.0F, 0.0F).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(15728880).normal(normal, 0.0F, 1.0F, 0.0F).endVertex();
        poseStack.popPose();
    }

    @Override
    public ResourceLocation getTextureLocation(ImpFireball entity){
        return WISP;
    }
}
