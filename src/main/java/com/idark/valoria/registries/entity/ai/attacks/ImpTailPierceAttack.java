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

public class ImpTailPierceAttack extends TridotMeleeAttack{
    public ImpTailPierceAttack(PathfinderMob mob, float speedMod, float range, int attackDelay, int attackDuration, int cooldown){
        super(mob, speedMod, range, attackDelay, attackDuration, cooldown);
    }

    @Override
    public ResourceLocation getId(){
        return Valoria.loc("imp_tail_pierce_attack");
    }

    @Override
    public double getAttackRangeSqr(LivingEntity target, double range){
        double reach = range + target.getBbWidth() * 0.5D;
        return reach * reach;
    }

    @Override
    public int preference(Entity target){
        if(target == null) return 2;
        double distSqr = mob.distanceToSqr(target);
        if(mob instanceof Imp imp && imp.isRanged()){
            return distSqr <= 4.0D * 4.0D ? 3 : 1;
        }

        return distSqr >= 2.2D * 2.2D ? 5 : 2;
    }

    @Override
    public SoundEvent getAttackSound(){
        return SoundsRegistry.DEVIL_ATTACK.get();
    }

    @Override
    public void start(AttackSystemMob systemMob){
        super.start(systemMob);
        if(!mob.level().isClientSide() && mob instanceof GeoEntity geo){
            geo.triggerAnim("MainController", "attack3");
        }
    }

    @Override
    public void performAttack(){
        LivingEntity target = mob.getTarget();
        if(target != null && target.isAlive() && canPerformAttack(target)){
            mob.swing(InteractionHand.MAIN_HAND);
            if(mob.doHurtTarget(target)){
                target.addEffect(new MobEffectInstance(EffectsRegistry.BLEEDING.get(), 100, 0));
                target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 40, 0));
            }
        }
    }
}
