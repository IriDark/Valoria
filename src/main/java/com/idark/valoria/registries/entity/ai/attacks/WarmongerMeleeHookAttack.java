package com.idark.valoria.registries.entity.ai.attacks;

import com.idark.valoria.*;
import com.idark.valoria.registries.*;
import net.minecraft.resources.*;
import net.minecraft.sounds.*;
import net.minecraft.world.*;
import net.minecraft.world.entity.*;
import pro.komaru.tridot.common.registry.entity.system.*;
import pro.komaru.tridot.common.registry.entity.system.generic.*;
import software.bernie.geckolib.animatable.*;

public class WarmongerMeleeHookAttack extends TridotMeleeAttack{
    public WarmongerMeleeHookAttack(PathfinderMob mob, float speedMod, float range, int attackDelay, int attackDuration, int cooldown){
        super(mob, speedMod, range, attackDelay, attackDuration, cooldown);
    }

    @Override
    public ResourceLocation getId(){
        return Valoria.loc("warmoner_melee_hook_attack");
    }

    @Override
    public SoundEvent getAttackSound(){
        return SoundsRegistry.ELEMENTAL_GOLEM_ATTACK_3.get();
    }

    @Override
    public void start(AttackSystemMob systemMob){
        mob.setAggressive(true);
        if(!mob.level().isClientSide() && mob instanceof GeoEntity geo){
            geo.triggerAnim("MainController", "attack1");
        }

        this.ticksUntilNextPathRecalc = 0;
        this.mob.getNavigation().moveTo(mob.getTarget(), speedModifier);
        storeTargetPosition();
    }

    @Override
    public void performAttack(){
        LivingEntity target = mob.getTarget();
        if (target != null && target.isAlive()) {
            mob.swing(InteractionHand.MAIN_HAND);
            mob.doHurtTarget(target);
            target.knockback(1.2f, target.getX() - mob.getX(), target.getZ() - mob.getZ());
        }
    }
}