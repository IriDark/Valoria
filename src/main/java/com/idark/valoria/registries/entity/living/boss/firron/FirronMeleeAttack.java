package com.idark.valoria.registries.entity.living.boss.firron;

import net.minecraft.util.*;
import net.minecraft.world.entity.*;
import pro.komaru.tridot.common.registry.entity.system.*;
import software.bernie.geckolib.animatable.*;

public abstract class FirronMeleeAttack extends AttackInstance{
    protected final Firron firron;
    private final float speedModifier;
    private final String animationName;
    private final float triggerRange;
    public int ticksUntilNextPathRecalc;
    public double lastTargetX, lastTargetY, lastTargetZ;
    protected boolean attacking;
    protected int elapsedTicks;

    public FirronMeleeAttack(Firron firron, float range, float speedMod, int attackDelay, int attackDuration, int cooldown, String animationName, float triggerRange){
        super(firron, 0, range, attackDelay, attackDuration, cooldown);
        this.firron = firron;
        this.speedModifier = speedMod;
        this.animationName = animationName;
        this.triggerRange = triggerRange;
    }

    @Override
    public void tick(){
        LivingEntity target = mob.getTarget();
        if(target != null){
            mob.getLookControl().setLookAt(target, 30.0F, 30.0F);

            if(--ticksUntilNextPathRecalc <= 0 && (distanceToStoredTargetSqr(target) >= 1.0D || mob.getRandom().nextFloat() < 0.05F)){
                storeTargetPosition(target);
                this.ticksUntilNextPathRecalc += 5;
                mob.getNavigation().moveTo(target, speedModifier);
            }

            double distSq = this.mob.getPerceivedTargetDistanceSquareForMeleeAttack(target);
            if(distSq > 1024.0D){
                this.ticksUntilNextPathRecalc += 10;
            }else if(distSq > 256.0D){
                this.ticksUntilNextPathRecalc += 5;
            }
        }

        if(!mob.level().isClientSide() && attacking){
            if(firron.isStunned || firron.isRushing() || firron.isPhaseAnimating() || !firron.hasSpawned()){
                attacking = false;
                return;
            }

            elapsedTicks++;
            onAttackTick(elapsedTicks);
        }
    }

    protected abstract void onAttackTick(int tick);

    private double distanceToStoredTargetSqr(LivingEntity target){
        return target.distanceToSqr(lastTargetX, lastTargetY, lastTargetZ);
    }

    private void storeTargetPosition(LivingEntity target){
        this.lastTargetX = target.getX();
        this.lastTargetY = target.getY();
        this.lastTargetZ = target.getZ();
    }

    @Override
    public void start(AttackSystemMob systemMob){
        super.start(systemMob);
        mob.setAggressive(true);
        this.attacking = false;
        this.elapsedTicks = 0;

        this.ticksUntilNextPathRecalc = 0;
        LivingEntity target = mob.getTarget();
        if(target != null){
            this.mob.getNavigation().moveTo(target, speedModifier);
            storeTargetPosition(target);
        }
    }

    @Override
    public void stop(){
        super.stop();
        this.attacking = false;
        this.elapsedTicks = 0;
        this.mob.setAggressive(false);
    }

    private void faceTargetSmooth(LivingEntity target, float maxTurn){
        double dx = target.getX() - mob.getX();
        double dz = target.getZ() - mob.getZ();
        float desiredYaw = (float)(Mth.atan2(dz, dx) * (180F / Math.PI)) - 90F;
        float currentYaw = mob.getYRot();

        float newYaw = Mth.approachDegrees(currentYaw, desiredYaw, maxTurn);
        mob.setYRot(newYaw);
        mob.yBodyRot = newYaw;
        mob.setYHeadRot(newYaw);
    }

    @Override
    public int preference(Entity entity){
        return 2;
    }

    @Override
    public boolean canPerformAttack(LivingEntity target){
        return isWithinAttackRange(target, triggerRange);
    }

    @Override
    public void performAttack(){
        LivingEntity target = mob.getTarget();
        if(target != null && target.isAlive() && isWithinAttackRange(target, triggerRange)){
            if(mob instanceof GeoEntity geo){
                geo.triggerAnim("AttackController", animationName);
            }

            faceTargetSmooth(target, 10f);
            this.attacking = true;
            this.elapsedTicks = 0;
        }
    }
}
