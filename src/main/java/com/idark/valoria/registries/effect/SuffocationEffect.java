package com.idark.valoria.registries.effect;

import com.idark.valoria.registries.*;
import com.idark.valoria.util.*;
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

public class SuffocationEffect extends AbstractImmunityEffect {
    public SuffocationEffect() {
        super(MobEffectCategory.HARMFUL, Col.hexToDecimal("3b829e"));
        addAttributeModifier(Attributes.MOVEMENT_SPEED, "8e6c2b4a-5d31-4f92-9c1e-7a4b8d10e2f1", -0.20D, AttributeModifier.Operation.MULTIPLY_TOTAL);
    }

    @Override
    public Predicate<ItemStack> getImmunityItem() {
        return (item) -> item.is(TagsRegistry.SUFFOCATION_IMMUNE);
    }

    @Override
    public void applyEffectTick(LivingEntity entity, int amplifier) {
        super.applyEffectTick(entity, amplifier);
        if (effectRemoveReason(entity)) return;

        DamageSource dmg = DamageSourceRegistry.suffocation(entity.level());
        entity.hurt(dmg, 1.0F + amplifier * 0.5F);

        // Dampen movement briefly on each suffocation tick
        Vec3 motion = entity.getDeltaMovement();
        entity.setDeltaMovement(motion.x * 0.6D, motion.y, motion.z * 0.6D);
        if (entity.isSprinting()) {
            entity.setSprinting(false);
        }

        if (entity.level() instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(ParticleTypes.BUBBLE_POP, entity.getX(), entity.getEyeY() - 0.2D, entity.getZ(), 5, 0.25D, 0.25D, 0.25D, 0.02D);
        }
    }

    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        int interval = Math.max(10, 40 >> amplifier);
        return duration % interval == 0;
    }
}
