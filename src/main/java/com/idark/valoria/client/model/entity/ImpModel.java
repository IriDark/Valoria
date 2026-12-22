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

public class ImpModel extends GeoModel<Imp>{
    @Override
    public ResourceLocation getModelResource(Imp animatable){
        return Valoria.loc("geo/entity/imp.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(Imp animatable){
        return Valoria.loc("textures/entity/imp.png");
    }

    @Override
    public ResourceLocation getAnimationResource(Imp animatable){
        return Valoria.loc("animations/entity/imp.animation.json");
    }

    @Override
    public void setCustomAnimations(Imp animatable, long instanceId, AnimationState<Imp> animationState){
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
