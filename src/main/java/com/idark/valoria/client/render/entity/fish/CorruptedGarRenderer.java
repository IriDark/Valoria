package com.idark.valoria.client.render.entity.fish;

import com.idark.valoria.*;
import com.idark.valoria.client.*;
import com.idark.valoria.client.model.entity.fish.*;
import com.idark.valoria.client.render.layers.*;
import com.idark.valoria.registries.entity.living.fish.*;
import com.mojang.blaze3d.vertex.*;
import com.mojang.math.*;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.resources.*;
import net.minecraft.util.*;
import net.neoforged.api.distmarker.*;

@OnlyIn(Dist.CLIENT)
public class CorruptedGarRenderer extends MobRenderer<CorruptedGar, CorruptedGarModel<CorruptedGar>>{
   private static final ResourceLocation TEX = Valoria.loc("textures/entity/fish/corrupted_gar.png");

   public CorruptedGarRenderer(EntityRendererProvider.Context ctx) {
      super(ctx, new CorruptedGarModel<>(ctx.bakeLayer(ValoriaLayers.CORRUPTED_GAR_LAYER)), 0.3F);
      this.addLayer(new CorruptedGarPatternLayer(this, ctx.getModelSet()));
   }

   @Override
   public ResourceLocation getTextureLocation(CorruptedGar pEntity) {
      return TEX;
   }

   @Override
   protected void setupRotations(CorruptedGar pEntityLiving, PoseStack pPoseStack, float pAgeInTicks, float pRotationYaw, float pPartialTicks, float pScale) {
      super.setupRotations(pEntityLiving, pPoseStack, pAgeInTicks, pRotationYaw, pPartialTicks, pScale);
      float f = 4.3F * Mth.sin(0.6F * pAgeInTicks);
      pPoseStack.mulPose(Axis.YP.rotationDegrees(f));
      if (!pEntityLiving.isInWater()) {
         pPoseStack.translate(0.1F, 0.1F, -0.1F);
         pPoseStack.mulPose(Axis.ZP.rotationDegrees(90.0F));
      }
   }
}