package com.idark.valoria.client.model.entity;

import com.idark.valoria.*;
import com.idark.valoria.registries.entity.living.elemental.*;
import net.minecraft.resources.*;
import net.minecraft.util.*;
import software.bernie.geckolib.constant.*;
import software.bernie.geckolib.core.animatable.model.*;
import software.bernie.geckolib.core.animation.*;
import software.bernie.geckolib.model.*;
import software.bernie.geckolib.model.data.*;

public class WarperModel extends GeoModel<Warper>{

    @Override
    public ResourceLocation getModelResource(Warper animatable){
        return Valoria.loc("geo/entity/warper.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(Warper animatable){
        return Valoria.loc("textures/entity/warper.png");
    }

    @Override
    public ResourceLocation getAnimationResource(Warper animatable){
        return Valoria.loc("animations/entity/warper.animation.json");
    }

    @Override
    public void setCustomAnimations(Warper animatable, long instanceId, AnimationState<Warper> animationState){
        CoreGeoBone head = getAnimationProcessor().getBone("head");
        if(head != null){
            EntityModelData entityData = animationState.getData(DataTickets.ENTITY_MODEL_DATA);
            if(entityData != null){
                head.setRotX(head.getRotX() + entityData.headPitch() * Mth.DEG_TO_RAD);
                head.setRotY(head.getRotY() + entityData.netHeadYaw() * Mth.DEG_TO_RAD);
            }
        }
    }
}
