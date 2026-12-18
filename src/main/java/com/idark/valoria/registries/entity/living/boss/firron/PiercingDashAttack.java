package com.idark.valoria.registries.entity.living.boss.firron;

import com.idark.valoria.*;
import com.idark.valoria.registries.*;
import net.minecraft.resources.*;

public class PiercingDashAttack extends FirronMeleeAttack{
    private static final int PIERCE_HIT_TICK = 15;

    public PiercingDashAttack(Firron mob, float range, float speedMod, int attackDelay, int attackDuration, int cooldown){
        super(mob, range, speedMod, attackDelay, attackDuration, cooldown, "pierce", Firron.pierceAttackRange);
    }

    @Override
    public ResourceLocation getId(){
        return Valoria.loc("firron_pierce");
    }

    @Override
    protected void onAttackTick(int tick){
        if(tick == PIERCE_HIT_TICK){
            firron.performPierceStrike(Firron.tripleSweepAttackRange, SoundsRegistry.SWIFTSLICE_LEGACY.get());
        }
    }
}
