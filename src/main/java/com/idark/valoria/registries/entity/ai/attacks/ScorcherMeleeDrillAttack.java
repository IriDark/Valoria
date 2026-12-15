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

public class ScorcherMeleeDrillAttack extends TridotMeleeAttack{
    public ScorcherMeleeDrillAttack(PathfinderMob mob, float speedMod, float range, int attackDelay, int attackDuration, int cooldown){
        super(mob, speedMod, range, attackDelay, attackDuration, cooldown);
    }

    @Override
    public int preference(Entity entity){
        return 2;
    }

    @Override
    public ResourceLocation getId(){
        return Valoria.loc("scorcher_melee_drill_attack");
    }

    @Override
    public SoundEvent getAttackSound(){
        return SoundsRegistry.ELEMENTAL_GOLEM_ATTACK_3.get();
    }

    @Override
    public void start(AttackSystemMob systemMob){
        mob.setAggressive(true);
        if(!mob.level().isClientSide() && mob instanceof GeoEntity geo){
            geo.triggerAnim("MainController", "attack3");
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
            target.invulnerableTime = 0;
        }
    }
}