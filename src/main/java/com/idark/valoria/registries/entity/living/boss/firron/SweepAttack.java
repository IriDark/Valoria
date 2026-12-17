package com.idark.valoria.registries.entity.living.boss.firron;

import com.idark.valoria.*;
import com.idark.valoria.registries.*;
import net.minecraft.resources.*;

public class SweepAttack extends FirronMeleeAttack{
    private static final int SWEEP_HIT_TICK = 18;

    public SweepAttack(Firron mob, float range, float speedMod, int attackDelay, int attackDuration, int cooldown){
        super(mob, range, speedMod, attackDelay, attackDuration, cooldown, "sweep", Firron.sweepAttackRange);
    }

    @Override
    public ResourceLocation getId(){
        return Valoria.loc("firron_sweep");
    }

    @Override
    protected void onAttackTick(int tick){
        if(tick == SWEEP_HIT_TICK){
            firron.performSweepStrike(Firron.sweepAttackRange, SoundsRegistry.SWIFTSLICE.get());
        }
    }
}
