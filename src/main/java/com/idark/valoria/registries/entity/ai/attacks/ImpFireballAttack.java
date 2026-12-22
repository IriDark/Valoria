package com.idark.valoria.registries.entity.ai.attacks;

import com.idark.valoria.*;
import com.idark.valoria.registries.*;
import com.idark.valoria.registries.entity.living.elemental.*;
import com.idark.valoria.registries.entity.projectile.*;
import net.minecraft.resources.*;
import net.minecraft.sounds.*;
import net.minecraft.util.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.phys.*;
import pro.komaru.tridot.common.registry.entity.system.*;
import software.bernie.geckolib.animatable.*;

public class ImpFireballAttack extends AttackInstance{
    private static final int SPAWN_TICK = 10;
    private static final float MIN_RANGE = 2.25F;

    private final float damage;
    private int elapsedTicks = 0;
    private boolean launched = false;
    private ImpFireball activeFireball;

    public ImpFireballAttack(PathfinderMob mob, float damage, float range, int attackDelay, int attackDuration, int cooldown){
        super(mob, 0.0F, range, attackDelay, attackDuration, cooldown);
        this.damage = damage;
    }

    @Override
    public ResourceLocation getId(){
        return Valoria.loc("imp_fireball_attack");
    }

    @Override
    public int preference(Entity target){
        if(target == null) return 2;
        double distSqr = mob.distanceToSqr(target);
        if(distSqr > 4.2D * 4.2D) return 6;
        if(mob instanceof Imp imp && imp.isRanged()) return 6;
        return 2;
    }

    @Override
    public SoundEvent getPrepareSound(){
        return SoundsRegistry.CRYSTAL_FIRE_PREPARE.get();
    }

    @Override
    public SoundEvent getAttackSound(){
        return SoundEvents.BLAZE_SHOOT;
    }

    @Override
    public boolean canUse(LivingEntity target){
        if(target == null || !target.isAlive()) return false;
        double distSqr = mob.distanceToSqr(target);
        boolean isCurrent = mob instanceof AttackSystemMob asm && asm.getActiveAttack() == this;
        if(isCurrent){
            return distSqr <= (range + 4.0F) * (range + 4.0F);
        }

        return !this.isOnCooldown() && distSqr >= MIN_RANGE * MIN_RANGE && distSqr <= range * range && mob.hasLineOfSight(target);
    }

    @Override
    public boolean canPerformAttack(LivingEntity target){
        return target != null && target.isAlive() && mob.distanceToSqr(target) <= (range + 4.0F) * (range + 4.0F);
    }

    @Override
    public void start(AttackSystemMob systemMob){
        super.start(systemMob);
        this.elapsedTicks = 0;
        this.launched = false;
        this.discardFireball();
        mob.setAggressive(true);
        mob.getNavigation().stop();
        if(!mob.level().isClientSide() && mob instanceof GeoEntity geo){
            geo.triggerAnim("MainController", "fireball");
        }
    }

    @Override
    public void stop(){
        super.stop();
        if(!this.launched){
            this.discardFireball();
        }

        this.activeFireball = null;
        this.elapsedTicks = 0;
        this.launched = false;
    }

    private void discardFireball(){
        if(this.activeFireball != null && this.activeFireball.isAlive()){
            this.activeFireball.discard();
        }

        this.activeFireball = null;
    }

    private Vec3 getFireballAnchorPos(){
        Vec3 forward = Vec3.directionFromRotation(0.0F, mob.yBodyRot);
        double liftT = elapsedTicks > 40 ? Mth.clamp((elapsedTicks - 40) / 5.0D, 0.0D, 1.0D) : 0.0D;
        double yOffset = Mth.lerp(liftT, 1.15D, 1.85D);
        double forwardDist = Mth.lerp(liftT, 0.85D, 0.45D);
        return new Vec3(mob.getX() + forward.x * forwardDist, mob.getY() + yOffset, mob.getZ() + forward.z * forwardDist);
    }

    @Override
    public void tick(){
        super.tick();
        if(mob.level().isClientSide()) return;

        LivingEntity target = mob.getTarget();
        if(target == null || !target.isAlive()) return;

        mob.getNavigation().stop();
        mob.setZza(0.0F);
        mob.setXxa(0.0F);
        mob.getLookControl().setLookAt(target, 30.0F, 30.0F);
        elapsedTicks++;
        if(!launched && elapsedTicks == SPAWN_TICK){
            Vec3 pos = getFireballAnchorPos();
            ImpFireball fireball = new ImpFireball(mob.level(), mob, Math.max(1, this.attackDelay - SPAWN_TICK));
            fireball.setDamage(this.damage);
            fireball.setPos(pos.x, pos.y, pos.z);
            mob.level().addFreshEntity(fireball);
            this.activeFireball = fireball;
        }

        if(!launched && this.activeFireball != null && this.activeFireball.isAlive()){
            Vec3 pos = getFireballAnchorPos();
            this.activeFireball.setPos(pos.x, pos.y, pos.z);
        }
    }

    @Override
    public void performAttack(){
        if(mob.level().isClientSide()) return;

        LivingEntity target = mob.getTarget();
        if(target == null || !target.isAlive()){
            this.discardFireball();
            return;
        }

        if(this.activeFireball == null || !this.activeFireball.isAlive()){
            Vec3 pos = getFireballAnchorPos();
            ImpFireball fireball = new ImpFireball(mob.level(), mob, 1);
            fireball.setDamage(this.damage);
            fireball.setPos(pos.x, pos.y, pos.z);
            mob.level().addFreshEntity(fireball);
            this.activeFireball = fireball;
        }

        double fx = this.activeFireball.getX();
        double fy = this.activeFireball.getY() + this.activeFireball.getBbHeight() * 0.5D;
        double fz = this.activeFireball.getZ();
        double dx = target.getX() - fx;
        double dy = target.getY(0.5D) - fy;
        double dz = target.getZ() - fz;

        this.activeFireball.setDamage(this.damage);
        this.activeFireball.launch(dx, dy, dz, 1.15F, 2.0F);
        this.launched = true;
        this.activeFireball = null;
    }
}
