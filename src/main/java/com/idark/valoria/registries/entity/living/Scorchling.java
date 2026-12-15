package com.idark.valoria.registries.entity.living;

import com.google.common.annotations.*;
import com.idark.valoria.registries.entity.living.minions.*;
import net.minecraft.core.*;
import net.minecraft.core.particles.*;
import net.minecraft.nbt.*;
import net.minecraft.network.syncher.*;
import net.minecraft.server.level.*;
import net.minecraft.sounds.*;
import net.minecraft.util.*;
import net.minecraft.world.*;
import net.minecraft.world.damagesource.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.*;
import net.minecraft.world.entity.ai.control.*;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.*;
import net.minecraft.world.entity.animal.*;
import net.minecraft.world.entity.monster.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.item.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.level.pathfinder.*;
import net.minecraftforge.event.*;
import software.bernie.geckolib.animatable.*;
import software.bernie.geckolib.core.animatable.instance.*;
import software.bernie.geckolib.core.animation.*;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.object.*;
import software.bernie.geckolib.util.*;

import javax.annotation.*;

public class Scorchling extends Monster implements GeoEntity{
    private static final int MAX_IGNITES = 2;
    private static final int FIRE_SECONDS = 4;
    private static final float BONUS_BURNING_DAMAGE = 2.0F;

    private static final EntityDataAccessor<Float> ID_SIZE = SynchedEntityData.defineId(Scorchling.class, EntityDataSerializers.FLOAT);
    public float targetSquish;
    public float squish;
    public float oSquish;
    private boolean wasOnGround;

    private final AnimatableInstanceCache geoCache = GeckoLibUtil.createInstanceCache(this);
    private int igniteCount = 0;

    public Scorchling(EntityType<? extends Scorchling> pEntityType, Level pLevel){
        super(pEntityType, pLevel);
        this.xpReward = 2;
        this.setPathfindingMalus(BlockPathTypes.WATER, -1.0F);
        this.setPathfindingMalus(BlockPathTypes.WATER_BORDER, 8.0F);
        this.setPathfindingMalus(BlockPathTypes.LAVA, 0.0F);
        this.setPathfindingMalus(BlockPathTypes.DANGER_FIRE, 0.0F);
        this.setPathfindingMalus(BlockPathTypes.DAMAGE_FIRE, 0.0F);

        this.fixupDimensions();
        this.moveControl = new ScorchlingMoveControl(this);
    }
    
    @Override
    public boolean isAlliedTo(Entity pEntity){
        return super.isAlliedTo(pEntity) || pEntity instanceof Scorcher || pEntity instanceof Scorchling;
    }

    @Override
    public boolean causeFallDamage(float pFallDistance, float pMultiplier, DamageSource pSource){
        return false;
    }
    
    @Override
    public boolean doHurtTarget(Entity pEntity){
        float baseDamage = (float)this.getAttributeValue(Attributes.ATTACK_DAMAGE);
        boolean wasOnFire = pEntity.isOnFire();
        float totalDamage = wasOnFire ? baseDamage + BONUS_BURNING_DAMAGE : baseDamage;

        boolean hurt = pEntity.hurt(this.damageSources().mobAttack(this), totalDamage);
        if(hurt){
            if(pEntity instanceof LivingEntity livingTarget){
                float knockback = (float)this.getAttributeValue(Attributes.ATTACK_KNOCKBACK);
                if(knockback > 0.0F){
                    livingTarget.knockback(knockback * 0.5F, Mth.sin(this.getYRot() * ((float)Math.PI / 180F)), -Mth.cos(this.getYRot() * ((float)Math.PI / 180F)));
                    this.setDeltaMovement(this.getDeltaMovement().multiply(0.6D, 1.0D, 0.6D));
                }

                this.doEnchantDamageEffects(this, livingTarget);
            }

            this.setLastHurtMob(pEntity);
            pEntity.setSecondsOnFire(FIRE_SECONDS);
            this.igniteCount++;
            if(this.level() instanceof ServerLevel serverLevel){
                serverLevel.sendParticles(ParticleTypes.FLAME, pEntity.getX(), pEntity.getY(0.5D), pEntity.getZ(), 10, 0.25D, 0.25D, 0.25D, 0.04D);
            }

            this.playSound(SoundEvents.BLAZE_SHOOT, 0.6F, 1.6F);
            if(this.igniteCount >= MAX_IGNITES){
                this.vanish();
            }
        }

        return hurt;
    }

    public boolean isOnFire() {
        return false;
    }

    private void vanish(){
        if(this.level() instanceof ServerLevel serverLevel){
            serverLevel.sendParticles(ParticleTypes.FLAME, this.getX(), this.getY(0.5D), this.getZ(), 18, 0.25D, 0.25D, 0.25D, 0.06D);
            serverLevel.sendParticles(ParticleTypes.LARGE_SMOKE, this.getX(), this.getY(0.5D), this.getZ(), 8, 0.2D, 0.2D, 0.2D, 0.02D);
        }

        this.playSound(SoundEvents.FIRE_EXTINGUISH, 0.6F, 1.4F);
        this.discard();
    }

    @Override
    public float getVoicePitch(){
        return 1.65F + (this.random.nextFloat() - 0.5F) * 0.2F;
    }

    @Nullable
    @Override
    protected SoundEvent getAmbientSound(){
        return SoundEvents.BLAZE_BURN;
    }
    
    @Override
    protected void playStepSound(BlockPos pPos, BlockState pBlock){
        this.playSound(SoundEvents.BASALT_STEP, 0.25F, 1.5F);
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers){
        controllers.add(new AnimationController<>(this, "MainController", 2, this::animationController));
    }

    private PlayState animationController(AnimationState<Scorchling> state){
        return PlayState.STOP;
    }

    protected void registerGoals() {
        this.goalSelector.addGoal(1, new ScorchlingPursueTarget(this, 1.2f, false));
        this.goalSelector.addGoal(2, new WaterAvoidingRandomStrollGoal(this, 1f));
        this.goalSelector.addGoal(5, new LookAtPlayerGoal(this, Player.class, 8));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(ID_SIZE, 1.0F);
    }

    @Override
    @Nullable
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor pLevel, DifficultyInstance pDifficulty, MobSpawnType pReason, @Nullable SpawnGroupData pSpawnData, @Nullable CompoundTag pDataTag) {
        if (pDataTag == null || !pDataTag.contains("Size", Tag.TAG_ANY_NUMERIC)) {
            float randomSize = Math.round((0.6F + this.random.nextFloat() * 0.9F) * 20.0F) / 20.0F;
            this.setSize(randomSize, true);
        }
        return super.finalizeSpawn(pLevel, pDifficulty, pReason, pSpawnData, pDataTag);
    }

    @VisibleForTesting
    public void setSize(float pSize, boolean pResetHealth) {
        float size = Mth.clamp(pSize, 0.25F, 4.0F);
        this.entityData.set(ID_SIZE, size);
        this.reapplyPosition();
        this.refreshDimensions();
        this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(Math.max(1.0D, Math.round(5.0D * size * size)));
        this.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(0.14D + 0.08D * size);
        this.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(Math.max(0.5D, 1.5D * size));
        if (pResetHealth) {
            this.setHealth(this.getMaxHealth());
        }

        this.xpReward = Math.max(1, Math.round(2.0F * size));
    }
    
    public void addAdditionalSaveData(CompoundTag pCompound) {
        super.addAdditionalSaveData(pCompound);
        pCompound.putInt("IgniteCount", this.igniteCount);
        pCompound.putFloat("Size", this.getSize());
        pCompound.putBoolean("wasOnGround", this.wasOnGround);
    }

    /**
     * (abstract) Protected helper method to read subclass entity data from NBT.
     */
    public void readAdditionalSaveData(CompoundTag pCompound) {
        super.readAdditionalSaveData(pCompound);
        this.igniteCount = pCompound.getInt("IgniteCount");
        if (pCompound.contains("Size", Tag.TAG_ANY_NUMERIC)) {
            this.setSize(pCompound.getFloat("Size"), false);
        }

        this.wasOnGround = pCompound.getBoolean("wasOnGround");
    }

    protected SoundEvent getHurtSound(DamageSource pDamageSource) {
        return this.isTiny() ? SoundEvents.MAGMA_CUBE_HURT_SMALL : SoundEvents.MAGMA_CUBE_HURT;
    }

    protected SoundEvent getDeathSound() {
        return this.isTiny() ? SoundEvents.MAGMA_CUBE_DEATH_SMALL : SoundEvents.MAGMA_CUBE_DEATH;
    }

    protected SoundEvent getSquishSound() {
        return this.isTiny() ? SoundEvents.MAGMA_CUBE_SQUISH_SMALL : SoundEvents.MAGMA_CUBE_SQUISH;
    }

    public float getSize() {
        return this.entityData.get(ID_SIZE);
    }

    protected float getSoundVolume() {
        return Mth.clamp(0.4F * this.getSize(), 0.2F, 1.6F);
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache(){
        return this.geoCache;
    }

    protected SoundEvent getJumpSound(){
        return SoundEvents.MAGMA_CUBE_JUMP;
    }

    public boolean isTiny() {
        return this.getSize() <= 0.7F;
    }

    protected ParticleOptions getParticleType() {
        return new ItemParticleOption(ParticleTypes.ITEM, Items.COAL.getDefaultInstance());
    }

    public void tick() {
        if(this.level().isClientSide() && this.random.nextFloat() < 0.3F){
            this.level().addParticle(this.random.nextBoolean() ? ParticleTypes.FLAME : ParticleTypes.SMOKE, this.getRandomX(0.5D), this.getY(0.55D), this.getRandomZ(0.5D), 0.0D, 0.03D, 0.0);
        }

        if(isInWaterOrBubble()) {
            this.vanish();
        } else if (isInLava()) {
            var mob = this.convertTo(EntityType.MAGMA_CUBE, false);
            if(mob != null) {
                mob.setSize(Math.max(1, Math.round(this.getSize() / 0.25F)), true);
                ForgeEventFactory.onLivingConvert(this, mob);
                if(this.level() instanceof ServerLevel serverLevel){
                    serverLevel.sendParticles(ParticleTypes.FLAME, this.getX(), this.getY(0.5D), this.getZ(), 18, 0.25D, 0.25D, 0.25D, 0.06D);
                    serverLevel.sendParticles(ParticleTypes.LARGE_SMOKE, this.getX(), this.getY(0.5D), this.getZ(), 8, 0.2D, 0.2D, 0.2D, 0.02D);
                }

                this.playSound(SoundEvents.BLAZE_DEATH, 0.6F, 1.14F);
            }
        }

        this.squish += (this.targetSquish - this.squish) * 0.5F;
        this.oSquish = this.squish;
        super.tick();
        if (this.onGround() && !this.wasOnGround) {
            float size = this.getSize();
            int particleCount = Math.max(4, Mth.ceil(size * 8.0F));

            // Forge: Don't spawn particles if it's handled by the implementation itself
            if (!spawnCustomParticles())
                for(int j = 0; j < particleCount; ++j) {
                    float f = this.random.nextFloat() * ((float)Math.PI * 2F);
                    float f1 = this.random.nextFloat() * 0.5F + 0.5F;
                    float f2 = Mth.sin(f) * size * 0.5F * f1;
                    float f3 = Mth.cos(f) * size * 0.5F * f1;
                    this.level().addParticle(this.getParticleType(), this.getX() + (double)f2, this.getY(), this.getZ() + (double)f3, 0.0D, 0.0D, 0.0D);
                }

            this.playSound(this.getSquishSound(), this.getSoundVolume(), ((this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F) / 0.8F);
            this.targetSquish = -0.5F;
        } else if (!this.onGround() && this.wasOnGround) {
            this.targetSquish = 1.0F;
        }

        this.wasOnGround = this.onGround();
        this.decreaseSquish();
    }

    protected boolean doPlayJumpSound() {
        return this.getSize() > 0.0F;
    }

    float getSoundPitch() {
        float f = this.isTiny() ? 1.4F : 0.8F;
        return ((this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F) * f;
    }

    public void onSyncedDataUpdated(EntityDataAccessor<?> pKey) {
        if (ID_SIZE.equals(pKey)) {
            this.refreshDimensions();
            this.setYRot(this.yHeadRot);
            this.yBodyRot = this.yHeadRot;
        }

        super.onSyncedDataUpdated(pKey);
    }

    protected void decreaseSquish() {
        this.targetSquish *= 0.6F;
    }

    /**
     * Gets the amount of time the scorchling needs to wait between jumps.
     */
    protected int getJumpDelay() {
        return this.random.nextInt(20) + 5;
    }

    public void refreshDimensions() {
        double d0 = this.getX();
        double d1 = this.getY();
        double d2 = this.getZ();
        super.refreshDimensions();
        this.setPos(d0, d1, d2);
    }
    
    public void push(Entity pEntity) {
        super.push(pEntity);
        if (pEntity instanceof IronGolem golem && this.isDealsDamage()) {
            this.dealDamage(golem);
        }
    }

    public void playerTouch(Player pEntity) {
        if (this.isDealsDamage()) {
            this.dealDamage(pEntity);
        }
    }

    protected boolean isDealsDamage() {
        return this.isEffectiveAi();
    }

    protected void dealDamage(LivingEntity pLivingEntity) {
        if (this.isAlive()) {
            double reach = (this.getBbWidth() + pLivingEntity.getBbWidth()) * 0.6D + 0.15D;
            if (this.distanceToSqr(pLivingEntity) < reach * reach && this.hasLineOfSight(pLivingEntity) && this.doHurtTarget(pLivingEntity)) {
                this.playSound(SoundEvents.SLIME_ATTACK, 1.0F, (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F);
            }
        }
    }

    protected float getStandingEyeHeight(Pose pPose, EntityDimensions pSize) {
        return 0.625F * pSize.height;
    }
    
    public EntityDimensions getDimensions(Pose pPose) {
        return super.getDimensions(pPose).scale(this.getSize());
    }

    /**
     * Called when the scorchling spawns particles on landing, see onUpdate.
     * Return true to prevent the spawning of the default particles.
     */
    protected boolean spawnCustomParticles() { return false; }

    static class ScorchlingPursueTarget extends MeleeAttackGoal {
        public ScorchlingPursueTarget(PathfinderMob pMob, double pSpeedModifier, boolean pFollowingTargetEvenIfNotSeen){
            super(pMob, pSpeedModifier, pFollowingTargetEvenIfNotSeen);
        }

        @Override
        protected void checkAndPerformAttack(LivingEntity pEnemy, double pDistToEnemySqr){}
    }

    static class ScorchlingMoveControl extends MoveControl {
        private int jumpDelay;
        private final Scorchling scorchling;

        public ScorchlingMoveControl(Scorchling pScorchling) {
            super(pScorchling);
            this.scorchling = pScorchling;
        }

        public void tick() {
            if (this.operation != MoveControl.Operation.MOVE_TO) {
                this.mob.setZza(0.0F);
                this.mob.setSpeed(0.0F);
            } else {
                this.operation = MoveControl.Operation.WAIT;
                double dx = this.wantedX - this.mob.getX();
                double dz = this.wantedZ - this.mob.getZ();
                if(dx * dx + dz * dz < 2.5E-7D) {
                    this.mob.setZza(0.0F);
                    return;
                }

                float targetYaw = (float)(Mth.atan2(dz, dx) * (180F / Math.PI)) - 90.0F;
                this.mob.setYRot(this.rotlerp(this.mob.getYRot(), targetYaw, 90.0F));
                this.mob.yHeadRot = this.mob.getYRot();
                this.mob.yBodyRot = this.mob.getYRot();
                if (this.mob.onGround()) {
                    this.mob.setSpeed((float)(this.speedModifier * this.mob.getAttributeValue(Attributes.MOVEMENT_SPEED)));
                    if (this.jumpDelay-- <= 0) {
                        this.jumpDelay = this.scorchling.getJumpDelay();
                        if(this.mob.getTarget() != null) {
                            this.jumpDelay /= 3;
                        }

                        this.scorchling.getJumpControl().jump();
                        if (this.scorchling.doPlayJumpSound()) {
                            this.scorchling.playSound(this.scorchling.getJumpSound(), this.scorchling.getSoundVolume(), this.scorchling.getSoundPitch());
                        }
                    } else {
                        this.scorchling.xxa = 0.0F;
                        this.scorchling.zza = 0.0F;
                        this.mob.setSpeed(0.0F);
                    }
                } else {
                    this.mob.setSpeed((float)(this.speedModifier * this.mob.getAttributeValue(Attributes.MOVEMENT_SPEED)));
                }
            }
        }
    }
}