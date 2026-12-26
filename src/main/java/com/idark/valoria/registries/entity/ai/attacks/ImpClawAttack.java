package com.idark.valoria.registries.entity.ai.attacks;

import com.idark.valoria.*;
import com.idark.valoria.registries.*;
import com.idark.valoria.registries.entity.living.elemental.*;
import net.minecraft.resources.*;
import net.minecraft.sounds.*;
import net.minecraft.world.*;
import net.minecraft.world.entity.*;
import pro.komaru.tridot.common.registry.entity.system.*;
import pro.komaru.tridot.common.registry.entity.system.generic.*;
import software.bernie.geckolib.animatable.*;

public class ImpClawAttack extends TridotMeleeAttack{
    public ImpClawAttack(PathfinderMob mob, float speedMod, float range, int attackDelay, int attackDuration, int cooldown){
        super(mob, speedMod, range, attackDelay, attackDuration, cooldown);
    }

    @Override
    public ResourceLocation getId(){
        return Valoria.loc("imp_claw_attack");
    }

    @Override
    public int preference(Entity target){
        if(mob instanceof Imp imp && imp.isRanged()) return 2;
        return 4;
    }

    @Override
    public SoundEvent getAttackSound(){
        return SoundsRegistry.DEVIL_ATTACK.get();
    }

    @Override
    public void start(AttackSystemMob systemMob){
        super.start(systemMob);
        if(!mob.level().isClientSide() && mob instanceof GeoEntity geo){
            geo.triggerAnim("MainController", "attack");
        }
    }

    @Override
    public void performAttack(){
        LivingEntity target = mob.getTarget();
        if(target != null && target.isAlive() && canPerformAttack(target)){
            mob.swing(InteractionHand.MAIN_HAND);
            mob.doHurtTarget(target);
        }
    }
}
