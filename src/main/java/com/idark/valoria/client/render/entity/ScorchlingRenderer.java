package com.idark.valoria.client.render.entity;

import com.idark.valoria.*;
import com.idark.valoria.client.model.entity.*;
import com.idark.valoria.registries.entity.living.*;
import com.mojang.blaze3d.vertex.*;
import net.minecraft.client.renderer.*;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.core.*;
import net.minecraft.resources.*;
import net.minecraft.util.*;
import software.bernie.geckolib.cache.object.*;
import software.bernie.geckolib.renderer.*;

public class ScorchlingRenderer extends GeoEntityRenderer<Scorchling>{
    protected static final ResourceLocation TEXTURE = Valoria.loc("textures/entity/scorchling.png");

    public ScorchlingRenderer(EntityRendererProvider.Context context){
        super(context, new ScorchlingModel());
    }

    @Override
    public void render(Scorchling entity, float entityYaw, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight){
        this.shadowRadius = 0.25F * entity.getSize();
        super.render(entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
    }

    @Override
    public void scaleModelForRender(float widthScale, float heightScale, PoseStack poseStack, Scorchling animatable, BakedGeoModel model, boolean isReRender, float partialTick, int packedLight, int packedOverlay){
        poseStack.scale(0.999F, 0.999F, 0.999F);
        poseStack.translate(0.0F, 0.001F, 0.0F);
        float f1 = animatable.getSize();
        float f2 = Mth.lerp(partialTick, animatable.oSquish, animatable.squish) / (f1 * 0.15F + 1.0F);
        float f3 = 1.0F / (f2 + 1.0F);
        poseStack.scale(f3 * f1, 1.0F / f3 * f1, f3 * f1);
    }

    @Override
    protected int getBlockLightLevel(Scorchling pEntity, BlockPos pPos){
        return 15;
    }

    @Override
    public ResourceLocation getTextureLocation(Scorchling pEntity){
        return TEXTURE;
    }
}