package com.idark.valoria.core.interfaces;

import net.minecraft.core.particles.*;
import net.minecraft.server.level.*;
import net.minecraft.sounds.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.item.*;

public interface IBreakableCurio{
    default void accessoryHurt(LivingEntity target, ItemStack stack){
        if(stack.isEmpty() || !(target.level() instanceof ServerLevel serverLevel)) return;
        stack.hurtAndBreak(1, serverLevel, target instanceof ServerPlayer serverPlayer ? serverPlayer : null, (item) -> {
            target.level().playSound(null, target.getX(), target.getY(), target.getZ(), SoundEvents.ITEM_BREAK, target.getSoundSource(), 0.8f, 0.8f + target.level().random.nextFloat() * 0.4f);
            ItemStack particleStack = new ItemStack(item);
            if(!particleStack.isEmpty()){
                serverLevel.sendParticles(new ItemParticleOption(ParticleTypes.ITEM, particleStack), target.getX(), target.getY() + 1.0, target.getZ(), 10, 0.2, 0.2, 0.2, 0.05);
            }
        });
    }
}
