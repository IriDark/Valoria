package com.idark.valoria.client.model.entity;

import com.idark.valoria.*;
import com.idark.valoria.registries.entity.living.elemental.*;
import net.minecraft.resources.*;
import net.minecraft.util.*;
import software.bernie.geckolib.animation.*;
import software.bernie.geckolib.animation.state.*;
import software.bernie.geckolib.cache.object.*;
import software.bernie.geckolib.constant.*;
import software.bernie.geckolib.model.*;
import software.bernie.geckolib.model.data.*;

public class ScavengerModel extends GeoModel<Scavenger> {

    @Override
    public ResourceLocation getModelResource(Scavenger animatable) {
        return Valoria.loc("geo/entity/scavenger.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(Scavenger animatable) {
        return Valoria.loc("textures/entity/scavenger.png");
    }

    @Override
    public ResourceLocation getAnimationResource(Scavenger animatable) {
        return Valoria.loc("animations/entity/scavenger.animation.json");
    }

    @Override
    public void setCustomAnimations(Scavenger animatable, long instanceId, AnimationState<Scavenger> animationState) {
        GeoBone head = getAnimationProcessor().getBone("head");
        if (head != null) {
            EntityModelData entityData = animationState.getData(DataTickets.ENTITY_MODEL_DATA);
            if (entityData != null) {
                head.setRotX(head.getRotX() + entityData.headPitch() * Mth.DEG_TO_RAD);
                head.setRotY(head.getRotY() + entityData.netHeadYaw() * Mth.DEG_TO_RAD);
            }
        }

        boolean saddled = animatable.isSaddled();
        boolean ridden = saddled && animatable.isVehicle();

        setBoneHidden("saddle", !saddled);
        setBoneHidden("head_saddle", !saddled);
        setBoneHidden("left_saddle_line", !ridden);
        setBoneHidden("right_saddle_line", !ridden);

        setBoneHidden("left_chest", !animatable.hasChest());
        setBoneHidden("right_chest", !animatable.hasChest());
    }

    private void setBoneHidden(String boneName, boolean hidden) {
        CoreGeoBone bone = getAnimationProcessor().getBone(boneName);
        if (bone != null) {
            bone.setHidden(hidden);
        }
    }
}