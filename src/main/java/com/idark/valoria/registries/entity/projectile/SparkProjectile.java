package com.idark.valoria.registries.entity.projectile;

import com.idark.valoria.registries.*;
import com.idark.valoria.util.*;
import net.minecraft.nbt.*;
import net.minecraft.network.syncher.*;
import net.minecraft.server.level.*;
import net.minecraft.util.*;
import net.minecraft.world.damagesource.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.monster.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.entity.projectile.*;
import net.minecraft.world.item.enchantment.*;
import net.minecraft.world.level.*;
import net.minecraft.world.phys.*;
import net.neoforged.api.distmarker.*;
import net.neoforged.neoforge.event.*;
import pro.komaru.tridot.client.gfx.*;
import pro.komaru.tridot.client.gfx.particle.*;
import pro.komaru.tridot.client.gfx.particle.behavior.*;
import pro.komaru.tridot.client.gfx.particle.data.*;
import pro.komaru.tridot.client.render.*;
import pro.komaru.tridot.util.*;
import pro.komaru.tridot.util.math.*;
import pro.komaru.tridot.util.phys.*;

import java.util.*;
import java.util.function.*;

public class SparkProjectile extends Projectile{
    private static final EntityDataAccessor<Float> DAMAGE = SynchedEntityData.defineId(SparkProjectile.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> HEAL = SynchedEntityData.defineId(SparkProjectile.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Integer> FROM_COLOR = SynchedEntityData.defineId(SparkProjectile.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> TO_COLOR = SynchedEntityData.defineId(SparkProjectile.class, EntityDataSerializers.INT);

    public SparkProjectile(EntityType type, Level worldIn) {
        super(type, worldIn);
    }

    public SparkProjectile(EntityType type, double x, double y, double z, Level worldIn) {
        this(type, worldIn);
        this.setPos(x, y, z);
    }

    public SparkProjectile(Level worldIn, LivingEntity shooter) {
        this(EntityTypeRegistry.SPARK.get(), shooter.getX(), shooter.getEyeY(), shooter.getZ(), worldIn);
        this.setOwner(shooter);
    }

    public void setCol(Col from, Col to) {
        this.entityData.set(FROM_COLOR, from.rgba8888());
        this.entityData.set(TO_COLOR, to.rgba8888());
    }

    public Col getFromCol() {
        return new Col(this.entityData.get(FROM_COLOR));
    }

    public Col getToCol() {
        return new Col(this.entityData.get(TO_COLOR));
    }

    @OnlyIn(Dist.CLIENT)
    public void spawnParticlesTrail(){
        Vec3 delta = this.getDeltaMovement().normalize();
        Vec3 pos = new Vec3(this.getX() + delta.x() * 0.00015, this.getY() + delta.y() * 0.00015, this.getZ() + delta.z() * 0.00015);
        final Vec3[] cachePos = {new Vec3(pos.x, pos.y  + 0.5f, pos.z)};
        final Consumer<GenericParticle> target = p -> {
            Vec3 arrowPos = new Vec3(getX(), getY(), getZ());
            float lenBetweenArrowAndParticle = (float)(arrowPos.subtract(cachePos[0])).length();
            Vec3 vector = (arrowPos.subtract(cachePos[0]));
            if(lenBetweenArrowAndParticle > 0){
                cachePos[0] = cachePos[0].add(vector);
                p.setPosition(cachePos[0]);
            }
        };

        ParticleBuilder.create(TridotParticles.TRAIL)
        .setRenderType(TridotRenderTypes.ADDITIVE_PARTICLE_TEXTURE)
        .setBehavior(TrailParticleBehavior.create().build())
        .setColorData(ColorParticleData.create(getFromCol(), getToCol()).build())
        .setTransparencyData(GenericParticleData.create(0.65f, 0.35f, 0).setEasing(Interp.sineOut).build())
        .setScaleData(GenericParticleData.create(1.45f).setEasing(Interp.exp5In).build())
        .addTickActor(target)
        .setGravity(0)
        .setLifetime(20)
        .spawn(this.level(), pos.x, pos.y, pos.z);

        if(Tmp.rnd.chance(0.15f)){
            ParticleBuilder.create(TridotParticles.WISP)
            .setRenderType(TridotRenderTypes.ADDITIVE_PARTICLE)
            .setColorData(ColorParticleData.create(getFromCol(), getToCol()).build())
            .setTransparencyData(GenericParticleData.create(0.45f, 0.15f, 0).setEasing(Interp.sineOut).build())
            .setScaleData(GenericParticleData.create(0.75f, 0.25f, 0f).setEasing(Interp.sine).build())
            .addTickActor(target)
            .randomOffset(1)
            .setGravity(0)
            .setLifetime(40)
            .spawn(this.level(), pos.x, pos.y, pos.z);
        }
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag pCompound){
        super.addAdditionalSaveData(pCompound);
        pCompound.putFloat("Damage", this.getDamage());
        pCompound.putFloat("Heal", this.getHealValue());

        Col from = this.getFromCol();
        Col to = this.getToCol();
        pCompound.putFloat("FromR", from.r);
        pCompound.putFloat("FromG", from.g);
        pCompound.putFloat("FromB", from.b);
        pCompound.putFloat("FromA", from.a);

        pCompound.putFloat("ToR", to.r);
        pCompound.putFloat("ToG", to.g);
        pCompound.putFloat("ToB", to.b);
        pCompound.putFloat("ToA", to.a);
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag pCompound){
        super.readAdditionalSaveData(pCompound);
        if(pCompound.contains("Damage")){
            this.setDamage(pCompound.getFloat("Damage"));
        }
        if(pCompound.contains("Heal")){
            this.entityData.set(HEAL, pCompound.getFloat("Heal"));
        }
        if(pCompound.contains("FromR")){
            Col from = new Col(
                pCompound.getFloat("FromR"),
                pCompound.getFloat("FromG"),
                pCompound.getFloat("FromB"),
                pCompound.getFloat("FromA")
            );
            Col to = new Col(
                pCompound.getFloat("ToR"),
                pCompound.getFloat("ToG"),
                pCompound.getFloat("ToB"),
                pCompound.getFloat("ToA")
            );
            this.setCol(from, to);
        }
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(DAMAGE, 0f);
        builder.define(HEAL, 0f);
        builder.define(FROM_COLOR, Col.white.rgba8888());
        builder.define(TO_COLOR, Col.gray.rgba8888());
    }

    @Override
    protected boolean canHitEntity(Entity pTarget) {
        if (!super.canHitEntity(pTarget)) return false;
        Entity owner = this.getOwner();
        boolean isAlly = isFriendlyTarget(owner, pTarget);
        return this.getHealValue() > 0 ? (isAlly && !(pTarget instanceof Player)) : !isAlly;
    }

    private boolean isFriendlyTarget(Entity owner, Entity target) {
        if (owner == null) return false;
        return target.isAlliedTo(owner) || (owner instanceof Enemy && target instanceof Enemy);
    }

    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);
        if (!this.level().isClientSide) {
            Entity entity = result.getEntity();
            LivingEntity owner = this.getOwner() instanceof LivingEntity living ? living : null;
            if (this.getHealValue() > 0) {
                if (entity instanceof LivingEntity livingEntity && !(entity instanceof Player) && isFriendlyTarget(owner, entity)) {
                    livingEntity.heal(this.getHealValue());
                }
                return;
            }

            DamageSource damageSource = this.level().damageSources().mobProjectile(this, owner);
            entity.hurt(damageSource, getDamage());
            if (owner != null && this.level() instanceof ServerLevel sl) {
                EnchantmentHelper.doPostAttackEffects(sl, entity, damageSource);
            }
        }
    }

    @Override
    protected void onHit(HitResult result) {
        super.onHit(result);
        if (!this.level().isClientSide) {
            this.discard();
        }
    }

    public void homingTo(float strength, Level level, Entity pOwner, AABB boundingBox) {
        if (level.isClientSide) return;

        List<LivingEntity> targets = level.getEntitiesOfClass(LivingEntity.class, boundingBox);
        LivingEntity nearest = null;
        double nearestDist = Double.MAX_VALUE;
        for (LivingEntity target : targets) {
            if (target == pOwner || !target.isAlive()) continue;
            boolean isAlly = isFriendlyTarget(pOwner, target);
            if (this.getHealValue() > 0) {
                if (!isAlly || target instanceof Player) continue;
            } else {
                if (isAlly) continue;
            }

            double dist = this.distanceToSqr(target);
            if (dist < nearestDist) {
                nearest = target;
                nearestDist = dist;
            }
        }

        if (nearest != null) {
            Vec3 vel = this.getDeltaMovement();
            float speed = (float) vel.length();

            Vec3f dir = Tmp.vec3f.take().set((float) (nearest.getX() - this.getX()), (float) (nearest.getY() + 1.0 - this.getY()), (float) (nearest.getZ() - this.getZ())).nor();
            Vec3f newVel = Tmp.vec3f.take().set((float) vel.x, (float) vel.y, (float) vel.z)
            .add(dir.scale(strength))
            .nor()
            .scale(speed);

            this.setDeltaMovement(newVel.x, newVel.y, newVel.z);
            this.hurtMarked = true;
        }
    }

    public void tick() {
        AABB box = this.getBoundingBox().inflate(8);
        this.homingTo(0.1f, this.level(), this.getOwner(), box);
        if(this.level().isClientSide()){
            this.spawnParticlesTrail();
        }

        Entity entity = this.getOwner();
        if (this.level().isClientSide || (entity == null || !entity.isRemoved()) && this.level().hasChunkAt(this.blockPosition())) {
            super.tick();

            HitResult hitresult = ProjectileUtil.getHitResultOnMoveVector(this, this::canHitEntity);
            if (hitresult.getType() != HitResult.Type.MISS && !EventHooks.onProjectileImpact(this, hitresult)) {
                this.onHit(hitresult);
            }

            this.checkInsideBlocks();
            Vec3 vec3 = this.getDeltaMovement();
            if (this.xRotO == 0.0F && this.yRotO == 0.0F) {
                double d0 = vec3.horizontalDistance();
                this.setYRot((float) (Mth.atan2(vec3.x, vec3.z) * (double) (180F / (float) Math.PI)));
                this.setXRot((float) (Mth.atan2(vec3.y, d0) * (double) (180F / (float) Math.PI)));
                this.yRotO = this.getYRot();
                this.xRotO = this.getXRot();
            }

            double d5 = vec3.x;
            double d6 = vec3.y;
            double d1 = vec3.z;

            double d7 = this.getX() + d5;
            double d2 = this.getY() + d6;
            double d3 = this.getZ() + d1;
            double d4 = vec3.horizontalDistance();

            this.setYRot((float) (Mth.atan2(d5, d1) * (double) (180F / (float) Math.PI)));
            this.setXRot((float) (Mth.atan2(d6, d4) * (double) (180F / (float) Math.PI)));
            this.setXRot(lerpRotation(this.xRotO, this.getXRot()));
            this.setYRot(lerpRotation(this.yRotO, this.getYRot()));
            float f = 0.99F;
            float sqrt = (float)this.getDeltaMovement().length();
            if (sqrt < 0.1F) {
                this.discard();
            }

            this.setDeltaMovement(vec3.scale(f));
            this.setPos(d7, d2, d3);
        } else {
            this.discard();
        }
    }

    public float getHealValue() {
        return entityData.get(HEAL);
    }

    public void setHeal(float heal) {
        entityData.set(HEAL, heal);
        this.setCol(Pal.nature, Col.green);
    }

    public float getDamage() {
        return entityData.get(DAMAGE);
    }

    public void setDamage(float damage) {
        entityData.set(DAMAGE, damage);
    }

    public boolean hurt(DamageSource damageSource, float damage) {
        return false;
    }

}