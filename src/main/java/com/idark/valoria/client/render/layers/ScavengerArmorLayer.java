package com.idark.valoria.client.render.layers;

import com.idark.valoria.*;
import com.idark.valoria.core.interfaces.*;
import com.idark.valoria.registries.entity.living.elemental.*;
import com.idark.valoria.registries.item.armor.item.*;
import com.mojang.blaze3d.vertex.*;
import net.minecraft.client.renderer.*;
import net.minecraft.resources.*;
import net.minecraft.util.*;
import net.minecraft.world.item.*;
import org.jetbrains.annotations.*;
import software.bernie.geckolib.cache.object.*;
import software.bernie.geckolib.renderer.*;
import software.bernie.geckolib.renderer.layer.*;

public class ScavengerArmorLayer extends GeoRenderLayer<Scavenger>{
    private static final ResourceLocation ARMOR_MODEL = Valoria.loc("geo/entity/scavenger_armor_layer.geo.json");
    private static final ResourceLocation DIAMOND_ARMOR_TEXTURE = Valoria.loc("textures/entity/diamond_scavenger_armor.png");

    public ScavengerArmorLayer(GeoRenderer<Scavenger> renderer){
        super(renderer);
    }

    @Override
    public void render(PoseStack poseStack, Scavenger animatable, BakedGeoModel bakedModel, RenderType renderType, MultiBufferSource bufferSource, VertexConsumer buffer, float partialTick, int packedLight, int packedOverlay){
        ItemStack armor = animatable.getArmor();
        if(armor.isEmpty()) return;

        ResourceLocation texture = this.getArmorTexture(armor);
        if(texture == null) return;

        BakedGeoModel armorModel = this.getGeoModel().getBakedModel(ARMOR_MODEL);
        this.syncBones(bakedModel, armorModel);

        int renderColor = -1;
        if(armor.getItem() instanceof DyeableItem dyeable){
            renderColor = FastColor.ARGB32.opaque(dyeable.getColor(armor));
        }

        RenderType armorRenderType = RenderType.entityCutoutNoCull(texture);
        VertexConsumer vertexConsumer = bufferSource.getBuffer(armorRenderType);
        this.getRenderer().reRender(armorModel, poseStack, bufferSource, animatable, armorRenderType, vertexConsumer, partialTick, packedLight, packedOverlay, renderColor);
    }

    @Nullable
    protected ResourceLocation getArmorTexture(ItemStack armor){
        if(armor.getItem() instanceof ScavengerArmorItem scavengerArmor){
            return scavengerArmor.getTexture();
        }
        if(armor.is(Items.DIAMOND_HORSE_ARMOR)){
            return DIAMOND_ARMOR_TEXTURE;
        }
        return null;
    }

    private void syncBones(BakedGeoModel sourceModel, BakedGeoModel targetModel){
        for(GeoBone targetBone : targetModel.topLevelBones()){
            this.syncBoneRecursive(sourceModel, targetBone);
        }
    }

    private void syncBoneRecursive(BakedGeoModel sourceModel, GeoBone targetBone){
        sourceModel.getBone(targetBone.getName()).ifPresent(src -> {
            targetBone.setRotX(src.getRotX());
            targetBone.setRotY(src.getRotY());
            targetBone.setRotZ(src.getRotZ());
            targetBone.setPosX(src.getPosX());
            targetBone.setPosY(src.getPosY());
            targetBone.setPosZ(src.getPosZ());
            targetBone.setScaleX(src.getScaleX());
            targetBone.setScaleY(src.getScaleY());
            targetBone.setScaleZ(src.getScaleZ());
            targetBone.setHidden(src.isHidden());
        });
        for(GeoBone child : targetBone.getChildBones()){
            this.syncBoneRecursive(sourceModel, child);
        }
    }
}
