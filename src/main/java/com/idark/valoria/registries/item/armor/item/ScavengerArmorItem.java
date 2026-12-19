package com.idark.valoria.registries.item.armor.item;

import com.idark.valoria.*;
import net.minecraft.resources.*;
import net.minecraft.world.item.*;

public class ScavengerArmorItem extends Item{
    private final int protection;
    private final double toughness;
    private final double knockbackResistance;
    private final ResourceLocation texture;

    public ScavengerArmorItem(int protection, String textureName, Item.Properties properties){
        this(protection, 0.0D, 0.0D, textureName, properties);
    }

    public ScavengerArmorItem(int protection, ResourceLocation texture, Item.Properties properties){
        this(protection, 0.0D, 0.0D, texture, properties);
    }

    public ScavengerArmorItem(int protection, double toughness, double knockbackResistance, String textureName, Item.Properties properties){
        this(protection, toughness, knockbackResistance, Valoria.loc("textures/entity/" + textureName + ".png"), properties);
    }

    public ScavengerArmorItem(int protection, double toughness, double knockbackResistance, ResourceLocation texture, Item.Properties properties){
        super(properties.stacksTo(1));
        this.protection = protection;
        this.toughness = toughness;
        this.knockbackResistance = knockbackResistance;
        this.texture = texture;
    }

    public int getProtection(){
        return this.protection;
    }

    public double getToughness(){
        return this.toughness;
    }

    public double getKnockbackResistance(){
        return this.knockbackResistance;
    }

    public ResourceLocation getTexture(){
        return this.texture;
    }
}
