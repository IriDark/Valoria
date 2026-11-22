package com.idark.valoria.client.render.entity;

import com.idark.valoria.*;
import com.idark.valoria.client.model.entity.*;
import com.idark.valoria.registries.entity.living.minions.*;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.core.*;
import net.minecraft.resources.*;
import net.minecraftforge.api.distmarker.*;
import org.jetbrains.annotations.*;
import pro.komaru.tridot.client.model.render.entity.*;

@OnlyIn(Dist.CLIENT)
public class PixieRenderer extends MobRenderer<PixieEntity, PixieModel>{
    protected static final ResourceLocation TEXTURE = Valoria.loc("textures/entity/pixie.png");

    public PixieRenderer(EntityRendererProvider.Context ctx){
        super(ctx, new PixieModel(PixieModel.createBodyLayer().bakeRoot()), 0.3F);
        this.addLayer(new LuminescentLayer.Builder<>(this)
        .setTexture(Valoria.loc("textures/entity/pixie_bloom.png"))
        .setBloom(0.35f)
        .build());
    }

    @Override
    protected int getBlockLightLevel(PixieEntity pEntity, BlockPos pPos){
        return 15;
    }

    /**
     * Returns the location of an entity's texture.
     */
    public @NotNull ResourceLocation getTextureLocation(@NotNull PixieEntity pEntity){
        return TEXTURE;
    }
}