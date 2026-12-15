package com.idark.valoria.registries.entity.living.minions;

import com.idark.valoria.registries.entity.ai.attacks.*;
import net.minecraft.core.*;
import net.minecraft.nbt.*;
import net.minecraft.network.syncher.*;
import net.minecraft.sounds.*;
import net.minecraft.world.*;
import net.minecraft.world.damagesource.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.control.*;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.*;
import net.minecraft.world.entity.monster.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.level.pathfinder.*;
import net.minecraft.world.phys.*;
import org.jetbrains.annotations.*;
import pro.komaru.tridot.common.registry.entity.system.*;
import software.bernie.geckolib.animatable.*;
import software.bernie.geckolib.core.animatable.instance.*;
import software.bernie.geckolib.core.animation.*;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.object.*;
import software.bernie.geckolib.util.*;

public class Scorcher extends PathfinderMob implements GeoEntity, AttackSystemMob, Enemy{
    private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("IDLE");
    private static final RawAnimation WALK = RawAnimation.begin().thenLoop("WALK");
    private static final RawAnimation ATTACK = RawAnimation.begin().thenPlay("ATTACK");
    private static final RawAnimation ATTACK2 = RawAnimation.begin().thenPlay("ATTACK2");
    private static final RawAnimation ATTACK3 = RawAnimation.begin().thenPlay("ATTACK3");
    private static final RawAnimation SUMMON = RawAnimation.begin().thenPlay("SUMMON");

    private static final RawAnimation STATIC_IDLE = RawAnimation.begin().thenLoop("STATIC_IDLE");
    private static final RawAnimation IDLE_TRANSFORM_TO = RawAnimation.begin().thenPlay("IDLE_TRANSFORM_TO").thenPlayAndHold("STATIC_IDLE");
    private static final RawAnimation IDLE_TRANSFORM_OUT = RawAnimation.begin().thenPlay("IDLE_TRANSFORM_OUT");

    private final AnimatableInstanceCache geoCache = GeckoLibUtil.createInstanceCache(this);

    private final AttackSelector selector = new AttackSelector();
    private AttackInstance currentAttack;

    private int idleTicks; // used to indicate how long we doin nothing
    private int requiredIdleTicksToTransform = 240; // slightly randomized when spawned in the world
    private int transformingTicks;
    public static final EntityDataAccessor<Boolean> DATA_TRANSFORM_STATE = SynchedEntityData.defineId(Scorcher.class, EntityDataSerializers.BOOLEAN);

    public Scorcher(EntityType<? extends Scorcher> pEntityType, Level pLevel){
        super(pEntityType, pLevel);
        this.getNavigation().setCanFloat(false);
        this.setPathfindingMalus(BlockPathTypes.WATER, 15.0F);
        this.setPathfindingMalus(BlockPathTypes.DAMAGE_OTHER, 8.0F);
        this.setPathfindingMalus(BlockPathTypes.POWDER_SNOW, 15.0F);
        this.setPathfindingMalus(BlockPathTypes.DANGER_FIRE, 0.0F);
        this.setPathfindingMalus(BlockPathTypes.DAMAGE_FIRE, 0.0F);
        this.xpReward = 15;
        this.lookControl = new ScorcherLookControl(this);

        this.getAttackSelector().addAttack(new GeoMeleeAttack(this, 1, 2f, 23, 27, 30));
        this.getAttackSelector().addAttack(new ScorcherMeleeKickAttack(this, 1, 2f, 24, 21, 40));
        this.getAttackSelector().addAttack(new ScorcherMeleeDrillAttack(this, 1, 1.75f, 25, 55, 120));
        this.getAttackSelector().addAttack(new ScorcherSummonMinionsAttack(this, 1, 6f, 0, 100, 240));
    }

    public boolean isPushable(){
        return super.isPushable() && !isTransformed() && transformingTicks == 0;
    }

    @Override
    public boolean hurt(DamageSource pSource, float pAmount){
        float finalAmount = pAmount;
        if(this.isTransformed()) {
            finalAmount /= 2;
            this.markTransformation();
        } else if(transformingTicks > 0){
            finalAmount /= 2;
            transformingTicks = 0;
            this.stopTriggeredAnimation("MainController", "transformTo");
        }

        return super.hurt(pSource, finalAmount);
    }

    public void aiStep(){
        super.aiStep();
        if (!this.level().isClientSide){
            if(this.getTarget() == null){
                if(!isTransformed() && transformingTicks == 0 && idleTicks++ >= requiredIdleTicksToTransform){
                    this.markTransformation();
                    this.idleTicks = 0;
                }
            }

            if(transformingTicks > 0){
                if(--transformingTicks == 0) this.setTransform(!this.isTransformed());
            }else if(!isTransformed()){
                this.tickSystem();
                this.updateSwingTime();
            }
        }
    }

    @Override
    public @Nullable SpawnGroupData finalizeSpawn(ServerLevelAccessor pLevel, DifficultyInstance pDifficulty, MobSpawnType pReason, @Nullable SpawnGroupData pSpawnData, @Nullable CompoundTag pDataTag){
        this.setTransform(pLevel.getRandom().nextBoolean());
        this.requiredIdleTicksToTransform += pLevel.getRandom().nextInt(10, 80);
        return super.finalizeSpawn(pLevel, pDifficulty, pReason, pSpawnData, pDataTag);
    }

    @Override
    protected boolean isImmobile(){
        return this.isTransformed() || transformingTicks > 0 || super.isImmobile();
    }

    public void markTransformation() {
        if(transformingTicks > 0) return;
        Vec3 forward = Vec3.directionFromRotation(0.0F, this.yBodyRot);
        this.lookControl.setLookAt(this.getX() + forward.x, this.getEyeY(), this.getZ() + forward.z);
        this.transformingTicks = 60; // animation ticks
        this.triggerAnim("MainController", this.isTransformed() ? "transformOut" : "transformTo");
    }

    public void setTransform(boolean bool) {
        this.entityData.set(DATA_TRANSFORM_STATE, bool);
    }

    public boolean isTransformed() {
        return this.entityData.get(DATA_TRANSFORM_STATE);
    }

    @Override
    public boolean isAlliedTo(Entity pEntity){
        return super.isAlliedTo(pEntity) || pEntity instanceof Scorcher;
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "MainController", 0, this::animationController)
        .triggerableAnim("attack", ATTACK)
        .triggerableAnim("attack2", ATTACK2)
        .triggerableAnim("attack3", ATTACK3)
        .triggerableAnim("summon", SUMMON)
        .triggerableAnim("transformTo", IDLE_TRANSFORM_TO)
        .triggerableAnim("transformOut", IDLE_TRANSFORM_OUT)
        );
    }

    private PlayState animationController(AnimationState<Scorcher> state) {
        if (this.isTransformed()) return state.setAndContinue(STATIC_IDLE);
        if (state.isMoving()) return state.setAndContinue(WALK);
        return state.setAndContinue(IDLE);
    }

    public void addAdditionalSaveData(CompoundTag pCompound){
        super.addAdditionalSaveData(pCompound);
        this.writeAttackInfo(pCompound);
        pCompound.putInt("IdleTicks", this.idleTicks);
        pCompound.putInt("TransformingTicks", this.transformingTicks);
        pCompound.putBoolean("IsTransformed", this.isTransformed());
    }

    public void readAdditionalSaveData(CompoundTag pCompound){
        super.readAdditionalSaveData(pCompound);
        this.readAttackInfo(pCompound);
        idleTicks = pCompound.getInt("IdleTicks");
        transformingTicks = pCompound.getInt("TransformingTicks");
        this.setTransform(pCompound.getBoolean("IsTransformed"));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.geoCache;
    }

    protected void registerGoals(){
        this.goalSelector.addGoal(0, new ExecuteAttackGoal(this));
        this.goalSelector.addGoal(1, new MoveTowardsTargetGoal(this, 1.0D, 24.0F));
        this.goalSelector.addGoal(2, new LookAtPlayerGoal(this, Player.class, 12.0F));
        this.goalSelector.addGoal(4, new RandomStrollGoal(this, 0.8D));
        this.goalSelector.addGoal(6, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(0, new ScorcherNearestAttackableTargetGoal<>(this, Player.class, true));
        this.targetSelector.addGoal(0, new HurtByTargetGoal(this).setAlertOthers());
    }

    /**
     * Returns the Y offset from the entity's position for any entity riding this one.
     */
    public double getPassengersRidingOffset(){
        return this.getBbHeight() * 0.75F;
    }

    protected void playStepSound(BlockPos pPos, BlockState pBlock){
        this.playSound(SoundEvents.RAVAGER_STEP, 0.35F, 1.0F);
    }

    @Override
    public AttackSelector getAttackSelector(){
        return selector;
    }

    @Override
    public AttackInstance getActiveAttack(){
        return currentAttack;
    }

    @Override
    public void setActiveAttack(AttackInstance attack){
        currentAttack = attack;
    }

    protected void defineSynchedData(){
        super.defineSynchedData();
        this.entityData.define(DATA_TRANSFORM_STATE, false);
    }

    public class ScorcherLookControl extends LookControl{
        public ScorcherLookControl(Scorcher pMob){
            super(pMob);
        }

        /**
         * Updates look
         */
        public void tick() {
            if (!Scorcher.this.isTransformed() && Scorcher.this.transformingTicks == 0) {
                super.tick();
            }
        }
    }

    public class ScorcherNearestAttackableTargetGoal<T extends LivingEntity> extends NearestAttackableTargetGoal<T> {
        public ScorcherNearestAttackableTargetGoal(Mob pMob, Class pTargetType, boolean pMustSee){
            super(pMob, pTargetType, pMustSee);
        }

        @Override
        public boolean canUse(){
            return super.canUse() && !Scorcher.this.isTransformed() && Scorcher.this.transformingTicks == 0;
        }
    }
}