package com.idark.valoria.registries.entity.projectile;

import com.idark.valoria.registries.*;
import com.idark.valoria.util.*;
import net.minecraft.core.particles.*;
import net.minecraft.nbt.*;
import net.minecraft.network.syncher.*;
import net.minecraft.server.level.*;
import net.minecraft.sounds.*;
import net.minecraft.util.*;
import net.minecraft.world.damagesource.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.monster.*;
import net.minecraft.world.entity.projectile.*;
import net.minecraft.world.item.enchantment.*;
import net.minecraft.world.level.*;
import net.minecraft.world.phys.*;
import net.neoforged.api.distmarker.*;
import net.neoforged.neoforge.event.*;
import pro.komaru.tridot.client.gfx.*;
import pro.komaru.tridot.client.gfx.particle.*;
import pro.komaru.tridot.client.gfx.particle.data.*;
import pro.komaru.tridot.client.render.*;
import pro.komaru.tridot.common.registry.entity.system.*;
import pro.komaru.tridot.util.*;
import pro.komaru.tridot.util.math.*;

public class ImpFireball extends Projectile{
    private static final EntityDataAccessor<Float> DAMAGE = SynchedEntityData.defineId(ImpFireball.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Boolean> CHARGING = SynchedEntityData.defineId(ImpFireball.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> CHARGE_TICKS = SynchedEntityData.defineId(ImpFireball.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> MAX_CHARGE_TICKS = SynchedEntityData.defineId(ImpFireball.class, EntityDataSerializers.INT);

    private int flightTicks = 0;

    public ImpFireball(EntityType<? extends ImpFireball> type, Level level){
        super(type, level);
    }

    public ImpFireball(Level level, LivingEntity shooter, int maxChargeTicks){
        this(EntityTypeRegistry.IMP_FIREBALL.get(), level);
        this.setOwner(shooter);
        this.setCharging(true);
        this.setMaxChargeTicks(Math.max(1, maxChargeTicks));
        this.setChargeTicks(0);
        this.noPhysics = true;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder pBuilder){
        pBuilder.define(DAMAGE, 7.0F);
        pBuilder.define(CHARGING, false);
        pBuilder.define(CHARGE_TICKS, 0);
        pBuilder.define(MAX_CHARGE_TICKS, 35);
    }

    public void setDamage(float damage){
        this.entityData.set(DAMAGE, damage);
    }

    public float getDamage(){
        return this.entityData.get(DAMAGE);
    }

    public void setCharging(boolean charging){
        this.entityData.set(CHARGING, charging);
        this.noPhysics = charging;
    }

    public boolean isCharging(){
        return this.entityData.get(CHARGING);
    }

    public void setChargeTicks(int ticks){
        this.entityData.set(CHARGE_TICKS, ticks);
    }

    public int getChargeTicks(){
        return this.entityData.get(CHARGE_TICKS);
    }

    public void setMaxChargeTicks(int ticks){
        this.entityData.set(MAX_CHARGE_TICKS, Math.max(1, ticks));
    }

    public int getMaxChargeTicks(){
        return this.entityData.get(MAX_CHARGE_TICKS);
    }

    public float getFireballScale(float partialTicks){
        if(!isCharging()) return 1.0F;
        float progress = Mth.clamp((getChargeTicks() + partialTicks) / (float)getMaxChargeTicks(), 0.0F, 1.0F);
        return Mth.lerp(progress, 0.2F, 1.0F);
    }

    public void launch(double dx, double dy, double dz, float speed, float inaccuracy){
        this.setCharging(false);
        this.flightTicks = 0;
        this.shoot(dx, dy, dz, speed, inaccuracy);
        this.hurtMarked = true;
    }

    @Override
    public void tick(){
        super.tick();
        if(isCharging()){
            this.setDeltaMovement(Vec3.ZERO);
            if(!this.level().isClientSide){
                Entity owner = this.getOwner();
                if(owner == null || !owner.isAlive() || (owner instanceof AttackSystemMob asm && asm.getActiveAttack() == null)){
                    this.discard();
                    return;
                }

                int next = Math.min(getMaxChargeTicks(), getChargeTicks() + 1);
                setChargeTicks(next);
            }else{
                spawnChargeParticles();
            }

            return;
        }

        if(!this.level().isClientSide){
            if(++flightTicks > 120){
                this.discard();
                return;
            }
        }else{
            spawnFlightParticles();
        }

        HitResult hitResult = ProjectileUtil.getHitResultOnMoveVector(this, this::canHitEntity);
        if(hitResult.getType() != HitResult.Type.MISS && !EventHooks.onProjectileImpact(this, hitResult)){
            this.onHit(hitResult);
        }

        Vec3 motion = this.getDeltaMovement();
        this.setPos(this.getX() + motion.x, this.getY() + motion.y, this.getZ() + motion.z);
        this.updateRotation();
        this.checkInsideBlocks();
    }

    @OnlyIn(Dist.CLIENT)
    private void spawnChargeParticles(){
        if(Tmp.rnd.chance(0.45F)){
            float scale = getFireballScale(0.0F);
            ParticleBuilder.create(TridotParticles.WISP)
            .setRenderType(TridotRenderTypes.ADDITIVE_PARTICLE)
            .setColorData(ColorParticleData.create(Pal.pyratiteBright, Pal.infernal).build())
            .setTransparencyData(GenericParticleData.create(0.6F, 0.0F).setEasing(Interp.sineOut).build())
            .setScaleData(GenericParticleData.create(0.18F * scale, 0.02F).build())
            .randomOffset(0.35F * scale)
            .setGravity(0)
            .setLifetime(10)
            .spawn(this.level(), this.getX(), this.getY() + this.getBbHeight() * 0.5D, this.getZ());
        }
    }

    @OnlyIn(Dist.CLIENT)
    private void spawnFlightParticles(){
        ParticleBuilder.create(TridotParticles.WISP)
        .setRenderType(TridotRenderTypes.ADDITIVE_PARTICLE)
        .setColorData(ColorParticleData.create(Pal.infernalBright, Pal.strongRed).build())
        .setTransparencyData(GenericParticleData.create(0.75F, 0.0F).setEasing(Interp.sineOut).build())
        .setScaleData(GenericParticleData.create(0.32F, 0.05F).build())
        .randomOffset(0.12F)
        .setGravity(0)
        .setLifetime(12)
        .spawn(this.level(), this.getX(), this.getY() + this.getBbHeight() * 0.5D, this.getZ());

        if(Tmp.rnd.chance(0.35F)){
            this.level().addParticle(ParticleTypes.FLAME, this.getX(), this.getY() + this.getBbHeight() * 0.5D, this.getZ(), (this.random.nextDouble() - 0.5D) * 0.04D, (this.random.nextDouble() - 0.5D) * 0.04D, (this.random.nextDouble() - 0.5D) * 0.04D);
        }
    }

    @Override
    protected boolean canHitEntity(Entity target){
        if(!super.canHitEntity(target)) return false;
        Entity owner = this.getOwner();
        if(owner != null && (target == owner || target.isAlliedTo(owner) || (owner instanceof Enemy && target instanceof Enemy))){
            return false;
        }

        return true;
    }

    @Override
    protected void onHitEntity(EntityHitResult result){
        super.onHitEntity(result);
        if(!this.level().isClientSide){
            Entity target = result.getEntity();
            LivingEntity owner = this.getOwner() instanceof LivingEntity living ? living : null;
            target.igniteForSeconds(4);
            DamageSource damageSource = this.level().damageSources().mobProjectile(this, owner);
            if(owner != null && this.level() instanceof ServerLevel serverLevel){
                EnchantmentHelper.doPostAttackEffects(serverLevel, target, damageSource);
            }

            target.hurt(damageSource, this.getDamage());
        }
    }

    @Override
    protected void onHit(HitResult result){
        super.onHit(result);
        if(!this.level().isClientSide){
            if(this.level() instanceof ServerLevel serverLevel){
                serverLevel.sendParticles(ParticleTypes.FLAME, this.getX(), this.getY() + 0.2D, this.getZ(), 14, 0.25D, 0.25D, 0.25D, 0.08D);
                serverLevel.sendParticles(ParticleTypes.LARGE_SMOKE, this.getX(), this.getY() + 0.2D, this.getZ(), 6, 0.2D, 0.2D, 0.2D, 0.03D);
            }

            this.playSound(SoundEvents.FIRECHARGE_USE, 0.85F, 0.9F + this.random.nextFloat() * 0.2F);
            this.discard();
        }
    }

    @Override
    public boolean isPickable(){
        return false;
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag compound){
        super.addAdditionalSaveData(compound);
        compound.putFloat("Damage", this.getDamage());
        compound.putBoolean("Charging", this.isCharging());
        compound.putInt("ChargeTicks", this.getChargeTicks());
        compound.putInt("MaxChargeTicks", this.getMaxChargeTicks());
        compound.putInt("FlightTicks", this.flightTicks);
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag compound){
        super.readAdditionalSaveData(compound);
        if(compound.contains("Damage")) this.setDamage(compound.getFloat("Damage"));
        if(compound.contains("Charging")) this.setCharging(compound.getBoolean("Charging"));
        if(compound.contains("ChargeTicks")) this.setChargeTicks(compound.getInt("ChargeTicks"));
        if(compound.contains("MaxChargeTicks")) this.setMaxChargeTicks(compound.getInt("MaxChargeTicks"));
        if(compound.contains("FlightTicks")) this.flightTicks = compound.getInt("FlightTicks");
    }
}
