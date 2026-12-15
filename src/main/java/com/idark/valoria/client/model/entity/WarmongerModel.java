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

public class WarmongerModel extends GeoModel<Warmonger>{

    @Override
    public ResourceLocation getModelResource(Warmonger animatable){
        return Valoria.loc("geo/entity/warmonger.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(Warmonger animatable){
        return Valoria.loc("textures/entity/warmonger.png");
    }

    @Override
    public ResourceLocation getAnimationResource(Warmonger animatable){
        return Valoria.loc("animations/entity/warmonger.animation.json");
    }

    @Override
    public void setCustomAnimations(Warmonger animatable, long instanceId, AnimationState<Warmonger> animationState){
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
