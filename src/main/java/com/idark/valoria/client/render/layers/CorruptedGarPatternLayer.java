package com.idark.valoria.client.render.layers;

import com.idark.valoria.client.*;
import com.idark.valoria.client.model.entity.fish.*;
import com.idark.valoria.registries.entity.living.fish.*;
import com.mojang.blaze3d.vertex.*;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.renderer.*;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.client.renderer.entity.layers.*;
import net.minecraft.client.renderer.texture.*;
import net.minecraft.resources.*;
import net.minecraftforge.api.distmarker.*;
import pro.komaru.tridot.client.gfx.postprocess.bloom.*;
import pro.komaru.tridot.client.render.*;

@OnlyIn(Dist.CLIENT)
public class CorruptedGarPatternLayer extends RenderLayer<CorruptedGar, CorruptedGarModel<CorruptedGar>> {
   private final CorruptedGarModel<CorruptedGar> model;
   private final float bloom;

   public CorruptedGarPatternLayer(RenderLayerParent<CorruptedGar, CorruptedGarModel<CorruptedGar>> pRenderer, EntityModelSet pModelSet) {
      this(pRenderer, pModelSet, 1.0F);
   }

   public CorruptedGarPatternLayer(RenderLayerParent<CorruptedGar, CorruptedGarModel<CorruptedGar>> pRenderer, EntityModelSet pModelSet, float bloom) {
      super(pRenderer);
      this.model = new CorruptedGarModel<>(pModelSet.bakeLayer(ValoriaLayers.CORRUPTED_GAR_PATTERN_LAYER));
      this.bloom = bloom;
   }

   @Override
   public void render(PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight, CorruptedGar pLivingEntity, float pLimbSwing, float pLimbSwingAmount, float pPartialTicks, float pAgeInTicks, float pNetHeadYaw, float pHeadPitch) {
      if (pLivingEntity.isInvisible()) {
         return;
      }

      ResourceLocation texture = pLivingEntity.getVariant().texture();
      float[] color = pLivingEntity.getPatternColor().getTextureDiffuseColors();

      this.getParentModel().copyPropertiesTo(this.model);
      this.model.prepareMobModel(pLivingEntity, pLimbSwing, pLimbSwingAmount, pPartialTicks);
      this.model.setupAnim(pLivingEntity, pLimbSwing, pLimbSwingAmount, pAgeInTicks, pNetHeadYaw, pHeadPitch);

      int overlay = LivingEntityRenderer.getOverlayCoords(pLivingEntity, 0.0F);
      VertexConsumer vertexConsumer = pBuffer.getBuffer(RenderType.entityTranslucentEmissive(texture));
      this.model.renderToBuffer(pPoseStack, vertexConsumer, LightTexture.FULL_BRIGHT, overlay, color[0], color[1], color[2], 1.0F);

      if (this.bloom > 0.0F && BloomRenderer.isActive()) {
         RenderType bloomType = TridotRenderTypes.bloom(texture, this.bloom);
         MultiBufferSource bloomBuffers = BloomRenderer.bufferSource();
         this.model.renderToBuffer(pPoseStack, bloomBuffers.getBuffer(bloomType), LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, color[0], color[1], color[2], 1.0F);
      }
   }
}
