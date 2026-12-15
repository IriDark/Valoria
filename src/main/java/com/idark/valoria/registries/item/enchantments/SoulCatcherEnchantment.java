package com.idark.valoria.registries.item.enchantments;

import com.idark.valoria.registries.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.item.enchantment.*;

public class SoulCatcherEnchantment extends Enchantment{
    public SoulCatcherEnchantment(){
        super(Rarity.RARE, EnchantmentsRegistry.SWORD_AND_AXE, new EquipmentSlot[]{EquipmentSlot.MAINHAND});
    }

    @Override
    public int getMaxLevel(){
        return 3;
    }

    @Override
    public int getMinCost(int pEnchantmentLevel){
        return 12 + 9 * (pEnchantmentLevel - 1);
    }

    @Override
    public int getMaxCost(int pEnchantmentLevel){
        return super.getMinCost(pEnchantmentLevel) + 30;
    }
}
