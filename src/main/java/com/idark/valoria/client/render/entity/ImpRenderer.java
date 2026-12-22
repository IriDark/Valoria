package com.idark.valoria.client.render.entity;

import com.idark.valoria.*;
import com.idark.valoria.client.model.entity.*;
import com.idark.valoria.registries.entity.living.elemental.*;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.resources.*;
import software.bernie.geckolib.renderer.*;

public class ImpRenderer extends GeoEntityRenderer<Imp>{
    protected static final ResourceLocation TEXTURE = Valoria.loc("textures/entity/imp.png");

    public ImpRenderer(EntityRendererProvider.Context context){
        super(context, new ImpModel());
        this.shadowRadius = 0.6F;
    }

    @Override
    public ResourceLocation getTextureLocation(Imp entity){
        return TEXTURE;
    }
}
