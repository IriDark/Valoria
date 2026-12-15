package com.idark.valoria.registries.entity.ai.attacks;

import com.idark.valoria.*;
import com.idark.valoria.registries.*;
import com.idark.valoria.registries.entity.living.*;
import net.minecraft.core.particles.*;
import net.minecraft.resources.*;
import net.minecraft.server.level.*;
import net.minecraft.sounds.*;
import net.minecraft.util.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.phys.*;
import pro.komaru.tridot.common.registry.entity.system.*;
import software.bernie.geckolib.animatable.*;

public class ScorcherSummonMinionsAttack extends AttackInstance{
    private int elapsedTicks = 0;

    public ScorcherSummonMinionsAttack(PathfinderMob mob, float attackDamage, float range, int attackDelay, int attackDuration, int cooldown){
        super(mob, attackDamage, range, attackDelay, attackDuration, cooldown);
    }

    @Override
    public ResourceLocation getId(){
        return Valoria.loc("scorcher_summon_minions_attack");
    }

    @Override
    public int preference(Entity target){
        return 0;
    }

    @Override
    public SoundEvent getAttackSound(){
        return SoundsRegistry.ELEMENTAL_GOLEM_ATTACK_3.get();
    }

    @Override
    public void start(AttackSystemMob systemMob){
        super.start(systemMob);
        this.elapsedTicks = 0;
        mob.setAggressive(true);
        mob.getNavigation().stop();
        if(!mob.level().isClientSide() && mob instanceof GeoEntity geo){
            geo.triggerAnim("MainController", "summon");
        }
    }

    @Override
    public boolean canUse(LivingEntity target){
        return super.canUse(target) && mob.distanceToSqr(target) > range && isWithinAttackRange(target, range) && target instanceof Player;
    }

    @Override
    public void stop(){
        super.stop();
        this.elapsedTicks = 0;
    }

    public void launchScorchlings(LivingEntity pTarget, float speedScale, int count){
        if(!(mob.level() instanceof ServerLevel serverLevel)) return;

        int nearby = serverLevel.getEntitiesOfClass(Scorchling.class, mob.getBoundingBox().inflate(16.0D)).size();
        int toSpawn = Math.min(count, Math.max(0, 12 - nearby));
        if(toSpawn <= 0) return;
        Vec3 forward = Vec3.directionFromRotation(0.0F, mob.yBodyRot);;

        double originX = mob.getX() + forward.x * 0.75D;
        double originY = mob.getY() + 1.25D;
        double originZ = mob.getZ() + forward.z * 0.75D;

        mob.playSound(SoundEvents.BLAZE_SHOOT, 1.0F, 0.75F + mob.getRandom().nextFloat() * 0.25F);
        serverLevel.sendParticles(ParticleTypes.FLAME, originX, originY, originZ, 12, 0.2D, 0.15D, 0.2D, 0.06D);

        for(int i = 0; i < toSpawn; i++){
            Scorchling scorchling = EntityTypeRegistry.SCORCHLING.get().create(serverLevel);
            if(scorchling == null) continue;

            double spawnX = originX + (mob.getRandom().nextDouble() - 0.5D) * 0.3D;
            double spawnZ = originZ + (mob.getRandom().nextDouble() - 0.5D) * 0.3D;
            float yaw = (float)(Mth.atan2(pTarget.getZ() - spawnZ, pTarget.getX() - spawnX) * (180.0D / Math.PI)) - 90.0F;
            scorchling.moveTo(spawnX, originY, spawnZ, yaw, 0.0F);
            scorchling.setTarget(pTarget);

            double dx = pTarget.getX() - spawnX;
            double dy = pTarget.getY(0.5D) - originY;
            double dz = pTarget.getZ() - spawnZ;
            double horizDist = Math.sqrt(dx * dx + dz * dz);
            double nx = horizDist > 1.0E-5D ? dx / horizDist : forward.x;
            double nz = horizDist > 1.0E-5D ? dz / horizDist : forward.z;

            double spread = count > 1 ? 0.28D : 0.1D;
            double horizSpeed = Mth.clamp(horizDist * 0.11D, 0.35D, 0.85D) * speedScale;
            double vx = nx * horizSpeed + (mob.getRandom().nextDouble() - 0.5D) * spread;
            double vy = Mth.clamp(0.32D + dy * 0.08D + horizDist * 0.025D, 0.28D, 0.55D);
            double vz = nz * horizSpeed + (mob.getRandom().nextDouble() - 0.5D) * spread;
            scorchling.setDeltaMovement(vx, vy, vz);
            serverLevel.addFreshEntity(scorchling);
        }
    }

    @Override
    public void tick(){
        super.tick();
        if(mob.level().isClientSide()) return;

        LivingEntity target = mob.getTarget();
        if(target == null || !target.isAlive()) return;
        mob.getLookControl().setLookAt(target, 30.0F, 30.0F);

        elapsedTicks++;
        if(elapsedTicks == 33 || elapsedTicks == 53){
            launchScorchlings(target, 1.0F, mob.getRandom().nextBoolean() ? 1 : 2);
        }else if(elapsedTicks == 73){
            launchScorchlings(target, 1.15F, 3);
        }
    }

    @Override
    public void performAttack(){}
}