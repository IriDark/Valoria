package com.idark.valoria.registries.entity.ai.attacks;

import com.idark.valoria.*;
import com.idark.valoria.registries.*;
import com.idark.valoria.registries.entity.projectile.*;
import com.idark.valoria.util.*;
import net.minecraft.core.particles.*;
import net.minecraft.resources.*;
import net.minecraft.server.level.*;
import net.minecraft.sounds.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.targeting.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.phys.*;
import pro.komaru.tridot.common.registry.entity.system.*;
import pro.komaru.tridot.util.*;
import software.bernie.geckolib.animatable.*;

public class WarperRangedAttack extends AttackInstance{
    private final float damage;
    private final float heal;
    private final int projectileCount;
    private int elapsedTicks = 0;

    public WarperRangedAttack(PathfinderMob mob, float damage, float heal, int projectileCount, float speedMod, float range, int attackDelay, int attackDuration, int cooldown){
        super(mob, speedMod, range, attackDelay, attackDuration, cooldown);
        this.damage = damage;
        this.heal = heal;
        this.projectileCount = projectileCount;
    }

    @Override
    public ResourceLocation getId(){
        return Valoria.loc("warper_ranged_attack");
    }

    @Override
    public int preference(Entity target){
        return 0;
    }

    @Override
    public SoundEvent getAttackSound(){
        return SoundsRegistry.NECROMANCER_SUMMON_AIR.get();
    }

    @Override
    public void start(AttackSystemMob systemMob){
        super.start(systemMob);
        this.elapsedTicks = 0;
        mob.setAggressive(true);
        mob.getNavigation().stop();
        if(!mob.level().isClientSide() && mob instanceof GeoEntity geo){
            geo.triggerAnim("MainController", "ranged");
        }
    }

    @Override
    public void stop(){
        super.stop();
        this.elapsedTicks = 0;
    }

    @Override
    public boolean canPerformAttack(LivingEntity target){
        return mob.distanceToSqr(target) <= range * range && target instanceof Player;
    }

    @Override
    public boolean canUse(LivingEntity target){
        return !this.isOnCooldown() && mob.distanceToSqr(target) <= range * range && target instanceof Player;
    }

    public void launchProjectiles(LivingEntity target, int count){
        if(!(mob.level() instanceof ServerLevel serverLevel)) return;
        Vec3 forward = Vec3.directionFromRotation(0.0F, mob.yBodyRot);
        var allies = serverLevel.getEntitiesOfClass(LivingEntity.class, mob.getBoundingBox().inflate(16.0D), (e) -> e != mob && !(e instanceof Player) && e.getHealth() < e.getMaxHealth());
        int nearbyAllies = allies.size();

        double originX = mob.getX() + forward.x * 0.75D;
        double originY = mob.getY() + 5D;
        double originZ = mob.getZ() + forward.z * 0.75D;

        serverLevel.sendParticles(ParticleTypes.PORTAL, originX, originY, originZ, 12, 0.2D, 0.15D, 0.2D, 0.06D);
        mob.playSound(this.getAttackSound(), 0.15f, 0.75F + mob.getRandom().nextFloat() * 0.25F);
        for(int i = 0; i < count; i++){
            SparkProjectile spark = new SparkProjectile(serverLevel, mob);
            spark.setPos(originX, originY, originZ);
            spark.setDamage(this.damage);
            spark.setCol(Pal.majestyPurple, Pal.darkMagenta);
            if(nearbyAllies > 0 && Tmp.rnd.chance(0.25f)){
                LivingEntity allyTarget = serverLevel.getNearestEntity(allies, TargetingConditions.forNonCombat(), mob, mob.getX(), mob.getY(), mob.getZ());
                if(allyTarget != null){
                    spark.shoot(allyTarget.getX() - originX, allyTarget.getEyeY() - originY, allyTarget.getZ() - originZ, 0.5f, 15);
                    spark.setHeal(this.heal);
                } else {
                    spark.shoot(target.getX() - originX, target.getEyeY() - originY, target.getZ() - originZ, 0.5f, 25);
                }
            } else {
                spark.shoot(target.getX() - originX, target.getEyeY() - originY, target.getZ() - originZ, 0.5f, 25);
            }

            serverLevel.addFreshEntity(spark);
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
        if (elapsedTicks >= 26 && elapsedTicks <= 50 && (elapsedTicks - 26) % 20 == 0){
            launchProjectiles(target, this.projectileCount);
        }
    }

    @Override
    public void performAttack(){}
}