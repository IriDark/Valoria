package com.idark.valoria.client.model.entity;

import com.idark.valoria.*;
import com.idark.valoria.registries.entity.living.minions.*;
import net.minecraft.resources.*;
import net.minecraft.util.*;
import software.bernie.geckolib.constant.*;
import software.bernie.geckolib.core.animatable.model.*;
import software.bernie.geckolib.core.animation.*;
import software.bernie.geckolib.model.*;
import software.bernie.geckolib.model.data.*;

public class ScorcherModel extends GeoModel<Scorcher>{

    @Override
    public ResourceLocation getModelResource(Scorcher animatable){
        return Valoria.loc("geo/entity/scorcher.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(Scorcher animatable){
        return Valoria.loc("textures/entity/scorcher.png");
    }

    @Override
    public ResourceLocation getAnimationResource(Scorcher animatable){
        return Valoria.loc("animations/entity/scorcher.animation.json");
    }

    @Override
    public void setCustomAnimations(Scorcher animatable, long instanceId, AnimationState<Scorcher> animationState){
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
