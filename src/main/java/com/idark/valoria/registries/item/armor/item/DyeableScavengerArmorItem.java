package com.idark.valoria.registries.item.armor.item;

import net.minecraft.resources.*;
import net.minecraft.world.item.*;

public class DyeableScavengerArmorItem extends ScavengerArmorItem implements DyeableLeatherItem{
    public DyeableScavengerArmorItem(int protection, String textureName, Item.Properties properties){
        super(protection, textureName, properties);
    }

    public DyeableScavengerArmorItem(int protection, ResourceLocation texture, Item.Properties properties){
        super(protection, texture, properties);
    }
}
