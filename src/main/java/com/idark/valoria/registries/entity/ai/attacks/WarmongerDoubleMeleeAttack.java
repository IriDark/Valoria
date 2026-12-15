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

public class WarmongerDoubleMeleeAttack extends TridotMeleeAttack{
    private static final int SECOND_HIT_DELAY = 5;
    private int secondHitTicks = 0;

    public WarmongerDoubleMeleeAttack(PathfinderMob mob, float speedMod, float range, int attackDelay, int attackDuration, int cooldown){
        super(mob, speedMod, range, attackDelay, attackDuration, cooldown);
    }

    @Override
    public ResourceLocation getId(){
        return Valoria.loc("warmonger_double_melee_attack");
    }

    @Override
    public SoundEvent getAttackSound(){
        return SoundsRegistry.ELEMENTAL_GOLEM_ATTACK_1.get();
    }

    @Override
    public void start(AttackSystemMob systemMob){
        super.start(systemMob);
        this.secondHitTicks = 0;
        if(!mob.level().isClientSide() && mob instanceof GeoEntity geo){
            geo.triggerAnim("MainController", "attack2");
        }
    }

    @Override
    public void performAttack(){
        super.performAttack();
        this.secondHitTicks = SECOND_HIT_DELAY;
    }

    @Override
    public void tick(){
        super.tick();
        if(!mob.level().isClientSide() && secondHitTicks > 0 && --secondHitTicks == 0){
            LivingEntity target = mob.getTarget();
            if(target != null && target.isAlive() && canPerformAttack(target)){
                target.invulnerableTime = 0;
                mob.swing(InteractionHand.OFF_HAND);
                mob.doHurtTarget(target);
                if(getAttackSound() != null){
                    mob.level().playSound(null, mob.blockPosition(), getAttackSound(), SoundSource.HOSTILE, 1.0F, 1.0F);
                }
            }
        }
    }
}