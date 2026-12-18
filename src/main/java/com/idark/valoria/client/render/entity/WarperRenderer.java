package com.idark.valoria.client.render.entity;

import com.idark.valoria.*;
import com.idark.valoria.client.model.entity.*;
import com.idark.valoria.registries.entity.living.elemental.*;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.resources.*;
import software.bernie.geckolib.renderer.*;

public class WarperRenderer extends GeoEntityRenderer<Warper>{
    protected static final ResourceLocation TEXTURE = Valoria.loc("textures/entity/warper.png");

    public WarperRenderer(EntityRendererProvider.Context context){
        super(context, new WarperModel());
        this.shadowRadius = 0.5f;
    }

    @Override
    public ResourceLocation getTextureLocation(Warper pEntity){
        return TEXTURE;
    }
}
