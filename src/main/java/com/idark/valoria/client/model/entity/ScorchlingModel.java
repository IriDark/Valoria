package com.idark.valoria.client.model.entity;

import com.idark.valoria.*;
import com.idark.valoria.registries.entity.living.*;
import net.minecraft.resources.*;
import software.bernie.geckolib.model.*;

public class ScorchlingModel extends GeoModel<Scorchling>{

    @Override
    public ResourceLocation getModelResource(Scorchling animatable){
        return Valoria.loc("geo/entity/scorchling.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(Scorchling animatable){
        return Valoria.loc("textures/entity/scorchling.png");
    }

    @Override
    public ResourceLocation getAnimationResource(Scorchling animatable){
        return Valoria.loc("animations/entity/scorchling.animation.json");
    }
}
