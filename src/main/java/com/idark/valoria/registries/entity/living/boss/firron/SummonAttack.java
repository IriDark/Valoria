package com.idark.valoria.registries.entity.living.boss.firron;

import com.idark.valoria.*;
import net.minecraft.resources.*;
import net.minecraft.world.entity.*;
import pro.komaru.tridot.common.registry.entity.system.*;

public class SummonAttack extends AttackInstance{
    private final Firron entity;

    public SummonAttack(Firron mob, int attackDelay, int attackDuration, int cooldown){
        super(mob, 0, 24, attackDelay, attackDuration, cooldown);
        this.entity = mob;
    }

    @Override
    public ResourceLocation getId(){
        return Valoria.loc("firron_summon");
    }

    @Override
    public boolean canUse(LivingEntity target){
        return super.canUse(target) && this.mob.distanceToSqr(target) > 6 && this.entity.getNearbyMinionCount() < Firron.maxSummons;
    }

    @Override
    public boolean isFinished() {
        return !this.entity.isSummoning();
    }

    @Override
    public void stop(){
        super.stop();
        this.setAttackOnCooldown();
        this.entity.stopSummoning();
        if(this.mob instanceof AttackSystemMob sm) sm.setActiveAttack(null);
    }

    @Override
    public void start(AttackSystemMob systemMob){
        super.start(systemMob);
        this.entity.startSummoning();
    }

    @Override
    public void tick(){
        super.tick();
    }

    @Override
    public int preference(Entity entity){
        return 0;
    }

    @Override
    public void performAttack(){
    }
}