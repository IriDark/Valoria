package com.idark.valoria.registries.entity.living.boss.firron;

import com.idark.valoria.*;
import com.idark.valoria.registries.*;
import net.minecraft.resources.*;

public class TripleSweepAttack extends FirronMeleeAttack{
    private static final int FIRST_SWEEP_TICK = 12;
    private static final int SECOND_SWEEP_TICK = 24;
    private static final int PIERCE_HIT_TICK = 40;

    public TripleSweepAttack(Firron mob, float range, float speedMod, int attackDelay, int attackDuration, int cooldown){
        super(mob, range, speedMod, attackDelay, attackDuration, cooldown, "triple_sweep", Firron.tripleSweepAttackRange);
    }

    @Override
    public ResourceLocation getId(){
        return Valoria.loc("firron_triple_sweep");
    }

    @Override
    protected void onAttackTick(int tick){
        if(tick == FIRST_SWEEP_TICK || tick == SECOND_SWEEP_TICK){
            firron.performSweepStrike(Firron.sweepAttackRange, SoundsRegistry.SWIFTSLICE.get());
        }else if(tick == PIERCE_HIT_TICK){
            firron.performPierceStrike(Firron.tripleSweepAttackRange, SoundsRegistry.SWIFTSLICE_LEGACY.get());
        }
    }
}