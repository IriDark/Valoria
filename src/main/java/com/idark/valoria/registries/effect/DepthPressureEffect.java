package com.idark.valoria.registries.effect;

import com.idark.valoria.*;
import com.idark.valoria.registries.*;
import net.minecraft.core.particles.*;
import net.minecraft.server.level.*;
import net.minecraft.world.damagesource.*;
import net.minecraft.world.effect.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.*;
import net.minecraft.world.item.*;
import net.minecraft.world.phys.*;
import pro.komaru.tridot.util.*;

import java.util.function.*;

public class DepthPressureEffect extends AbstractImmunityEffect {
    public DepthPressureEffect() {
        super(MobEffectCategory.HARMFUL, Col.hexToDecimal("2c6e91"));
        addAttributeModifier(Attributes.MOVEMENT_SPEED, Valoria.loc("depth_pressure_speed"), -0.20D, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
    }

    @Override
    public Predicate<ItemStack> getImmunityItem() {
        return (item) -> item.is(TagsRegistry.DEPTH_PRESSURE_IMMUNE);
    }

    @Override
    public boolean applyEffectTick(LivingEntity entity, int amplifier) {
        if (!super.applyEffectTick(entity, amplifier)) return false;
        if (effectRemoveReason(entity)) return false;

        DamageSource dmg = DamageSourceRegistry.depthPressure(entity.level());
        entity.hurt(dmg, 1.0F + amplifier * 0.5F);

        // Dampen movement briefly on each pressure tick
        Vec3 motion = entity.getDeltaMovement();
        entity.setDeltaMovement(motion.x * 0.6D, motion.y, motion.z * 0.6D);
        if (entity.isSprinting()) {
            entity.setSprinting(false);
        }

        if (entity.level() instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(ParticleTypes.BUBBLE_POP, entity.getX(), entity.getEyeY() - 0.2D, entity.getZ(), 5, 0.25D, 0.25D, 0.25D, 0.02D);
        }
        return true;
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        int interval = Math.max(10, 40 >> amplifier);
        return duration % interval == 0;
    }
}
