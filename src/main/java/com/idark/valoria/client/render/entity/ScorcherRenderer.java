package com.idark.valoria.client.render.entity;

import com.idark.valoria.*;
import com.idark.valoria.client.model.entity.*;
import com.idark.valoria.client.render.layers.*;
import com.idark.valoria.registries.entity.living.minions.*;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.resources.*;
import software.bernie.geckolib.renderer.*;

public class ScorcherRenderer extends GeoEntityRenderer<Scorcher>{
    protected static final ResourceLocation TEXTURE = Valoria.loc("textures/entity/scorcher.png");

    public ScorcherRenderer(EntityRendererProvider.Context context){
        super(context, new ScorcherModel());
        this.addRenderLayer(new LuminescentGeoLayer.Builder<>(this)
        .setTexture(Valoria.loc("textures/entity/scorcher_e.png")).setBloom(1.15f)
        .build());

        this.shadowRadius = 0.75f;
    }

    @Override
    public ResourceLocation getTextureLocation(Scorcher pEntity){
        return TEXTURE;
    }
}
