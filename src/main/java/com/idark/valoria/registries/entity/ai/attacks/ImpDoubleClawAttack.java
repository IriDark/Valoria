package com.idark.valoria.registries.entity.ai.attacks;

import com.idark.valoria.*;
import com.idark.valoria.registries.*;
import com.idark.valoria.registries.entity.living.elemental.*;
import net.minecraft.resources.*;
import net.minecraft.sounds.*;
import net.minecraft.world.*;
import net.minecraft.world.effect.*;
import net.minecraft.world.entity.*;
import pro.komaru.tridot.common.registry.entity.system.*;
import pro.komaru.tridot.common.registry.entity.system.generic.*;
import software.bernie.geckolib.animatable.*;

public class ImpDoubleClawAttack extends TridotMeleeAttack{
    private static final int SECOND_HIT_DELAY = 4;
    private static final int BLEEDING_TICKS = 100;
    private int secondHitTicks = 0;

    public ImpDoubleClawAttack(PathfinderMob mob, float speedMod, float range, int attackDelay, int attackDuration, int cooldown){
        super(mob, speedMod, range, attackDelay, attackDuration, cooldown);
    }

    @Override
    public ResourceLocation getId(){
        return Valoria.loc("imp_double_claw_attack");
    }

    @Override
    public int preference(Entity target){
        if(mob instanceof Imp imp && imp.isRanged()) return 1;
        if(target instanceof LivingEntity living && living.hasEffect(EffectsRegistry.BLEEDING.get())){
            return 2;
        }

        return 4;
    }

    @Override
    public SoundEvent getAttackSound(){
        return SoundsRegistry.DEVIL_ATTACK.get();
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
    public void stop(){
        super.stop();
        this.secondHitTicks = 0;
    }

    @Override
    public void performAttack(){
        LivingEntity target = mob.getTarget();
        if(target != null && target.isAlive() && canPerformAttack(target)){
            mob.swing(InteractionHand.MAIN_HAND);
            if(mob.doHurtTarget(target)){
                target.addEffect(new MobEffectInstance(EffectsRegistry.BLEEDING.get(), BLEEDING_TICKS, 0));
            }

            this.secondHitTicks = SECOND_HIT_DELAY;
        }
    }

    @Override
    public void tick(){
        super.tick();
        if(!mob.level().isClientSide() && secondHitTicks > 0 && --secondHitTicks == 0){
            LivingEntity target = mob.getTarget();
            if(target != null && target.isAlive() && canPerformAttack(target)){
                target.invulnerableTime = 0;
                mob.swing(InteractionHand.OFF_HAND);
                if(mob.doHurtTarget(target)){
                    target.addEffect(new MobEffectInstance(EffectsRegistry.BLEEDING.get(), BLEEDING_TICKS, 0));
                }

                if(getAttackSound() != null){
                    mob.level().playSound(null, mob.blockPosition(), getAttackSound(), SoundSource.HOSTILE, 1.0F, 1.15F);
                }
            }
        }
    }
}
