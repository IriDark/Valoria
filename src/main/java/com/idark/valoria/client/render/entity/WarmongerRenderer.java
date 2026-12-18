package com.idark.valoria.client.render.entity;

import com.idark.valoria.*;
import com.idark.valoria.client.model.entity.*;
import com.idark.valoria.registries.entity.living.elemental.*;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.resources.*;
import software.bernie.geckolib.renderer.*;

public class WarmongerRenderer extends GeoEntityRenderer<Warmonger>{
    protected static final ResourceLocation TEXTURE = Valoria.loc("textures/entity/warmonger.png");
    protected static final ResourceLocation TEXTURE_NOARMOR = Valoria.loc("textures/entity/warmonger_noarmor.png");

    public WarmongerRenderer(EntityRendererProvider.Context context){
        super(context, new WarmongerModel());
        this.shadowRadius = 0.75f;
    }

    @Override
    public ResourceLocation getTextureLocation(Warmonger pEntity){
        return pEntity.isArmored() ? TEXTURE : TEXTURE_NOARMOR;
    }
}
