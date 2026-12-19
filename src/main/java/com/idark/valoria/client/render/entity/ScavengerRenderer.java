package com.idark.valoria.client.render.entity;

import com.idark.valoria.*;
import com.idark.valoria.client.model.entity.*;
import com.idark.valoria.client.render.layers.*;
import com.idark.valoria.registries.entity.living.elemental.*;
import com.mojang.blaze3d.vertex.*;
import net.minecraft.client.renderer.*;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.resources.*;
import software.bernie.geckolib.renderer.*;

public class ScavengerRenderer extends GeoEntityRenderer<Scavenger> {
    protected static final ResourceLocation TEXTURE = Valoria.loc("textures/entity/scavenger.png");

    public ScavengerRenderer(EntityRendererProvider.Context context) {
        super(context, new ScavengerModel());
        this.shadowRadius = 0.75f;
        this.addRenderLayer(new ScavengerArmorLayer(this));
    }

    @Override
    public void render(Scavenger pEntity, float pEntityYaw, float pPartialTicks, PoseStack pMatrixStack, MultiBufferSource pBuffer, int pPackedLight) {
        pMatrixStack.pushPose();
        if (pEntity.isBaby()) {
            pMatrixStack.scale(0.5f, 0.5f, 0.5f);
        }

        super.render(pEntity, pEntityYaw, pPartialTicks, pMatrixStack, pBuffer, pPackedLight);
        pMatrixStack.popPose();
    }

    @Override
    public ResourceLocation getTextureLocation(Scavenger pEntity) {
        return TEXTURE;
    }
}