package com.idark.valoria.registries.entity.living.elemental;

import com.idark.valoria.registries.*;
import com.idark.valoria.registries.entity.ai.attacks.*;
import net.minecraft.nbt.*;
import net.minecraft.sounds.*;
import net.minecraft.world.*;
import net.minecraft.world.damagesource.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.*;
import net.minecraft.world.entity.monster.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.pathfinder.*;
import org.jetbrains.annotations.*;
import pro.komaru.tridot.common.registry.entity.system.*;
import pro.komaru.tridot.util.*;
import software.bernie.geckolib.animatable.*;
import software.bernie.geckolib.core.animatable.instance.*;
import software.bernie.geckolib.core.animation.*;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.object.*;
import software.bernie.geckolib.util.*;

public class Imp extends PathfinderMob implements GeoEntity, AttackSystemMob, Enemy{
    private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("IDLE");
    private static final RawAnimation WALK = RawAnimation.begin().thenLoop("WALK");
    private static final RawAnimation FIREBALL = RawAnimation.begin().thenPlay("FIREBALL");
    private static final RawAnimation ATTACK = RawAnimation.begin().thenPlay("ATTACK");
    private static final RawAnimation ATTACK2 = RawAnimation.begin().thenPlay("ATTACK2");
    private static final RawAnimation ATTACK3 = RawAnimation.begin().thenPlay("ATTACK3");

    private final AnimatableInstanceCache geoCache = GeckoLibUtil.createInstanceCache(this);

    private final AttackSelector selector = new AttackSelector();
    private AttackInstance currentAttack;
    private boolean ranged;

    public Imp(EntityType<? extends Imp> pEntityType, Level pLevel){
        super(pEntityType, pLevel);
        this.setMaxUpStep(1.0F);
        this.setPathfindingMalus(BlockPathTypes.DAMAGE_OTHER, 8.0F);
        this.setPathfindingMalus(BlockPathTypes.POWDER_SNOW, 15.0F);
        this.setPathfindingMalus(BlockPathTypes.DANGER_FIRE, 0.0F);
        this.setPathfindingMalus(BlockPathTypes.DAMAGE_FIRE, 0.0F);
        this.xpReward = 10;

        this.getAttackSelector().addAttack(new ImpClawAttack(this, 1.1F, 2.35F, 19, 40, 25));
        this.getAttackSelector().addAttack(new ImpDoubleClawAttack(this, 1.1F, 2.35F, 22, 50, 50));
        this.getAttackSelector().addAttack(new ImpTailPierceAttack(this, 1.1F, 4.0F, 11, 40, 120));
        this.getAttackSelector().addAttack(new ImpFireballAttack(this, 7.0F, 16.0F, 45, 25, 130));
    }

    public boolean isRanged(){
        return this.ranged;
    }

    @Override
    protected float getStandingEyeHeight(Pose pPose, EntityDimensions pSize){
        return 1.75F;
    }

    @Override
    public @Nullable SpawnGroupData finalizeSpawn(ServerLevelAccessor pLevel, DifficultyInstance pDifficulty, MobSpawnType pReason, @Nullable SpawnGroupData pSpawnData, @Nullable CompoundTag pDataTag){
        this.ranged = Tmp.rnd.chance(0.15F);
        return super.finalizeSpawn(pLevel, pDifficulty, pReason, pSpawnData, pDataTag);
    }

    @Override
    protected @Nullable SoundEvent getAmbientSound(){
        return this.getTarget() != null ? SoundsRegistry.DEVIL_IDLE.get() : null;
    }

    @Override
    protected @Nullable SoundEvent getHurtSound(DamageSource pDamageSource){
        return SoundsRegistry.DEVIL_HURT.get();
    }

    @Override
    protected @Nullable SoundEvent getDeathSound(){
        return SoundsRegistry.DEVIL_DEATH.get();
    }

    public void aiStep(){
        super.aiStep();
        if(!this.level().isClientSide){
            this.tickSystem();
            this.updateSwingTime();
        }
    }

    @Override
    public boolean isAlliedTo(Entity pEntity){
        return super.isAlliedTo(pEntity) || pEntity instanceof Imp;
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers){
        controllers.add(new AnimationController<>(this, "MainController", 0, this::animationController)
        .triggerableAnim("fireball", FIREBALL)
        .triggerableAnim("attack", ATTACK)
        .triggerableAnim("attack2", ATTACK2)
        .triggerableAnim("attack3", ATTACK3)
        );
    }

    private PlayState animationController(AnimationState<Imp> state){
        if(state.isMoving()) return state.setAndContinue(WALK);
        return state.setAndContinue(IDLE);
    }

    public void addAdditionalSaveData(CompoundTag pCompound){
        super.addAdditionalSaveData(pCompound);
        this.writeAttackInfo(pCompound);
        pCompound.putBoolean("Ranged", this.ranged);
    }

    public void readAdditionalSaveData(CompoundTag pCompound){
        super.readAdditionalSaveData(pCompound);
        this.readAttackInfo(pCompound);
        if(pCompound.contains("Ranged")){
            this.ranged = pCompound.getBoolean("Ranged");
        }
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache(){
        return this.geoCache;
    }

    protected void registerGoals(){
        this.goalSelector.addGoal(0, new ExecuteAttackGoal(this));
        this.goalSelector.addGoal(1, new FloatGoal(this));
        this.goalSelector.addGoal(1, new MoveTowardsTargetGoal(this, 0.9D, 16.0F));
        this.goalSelector.addGoal(2, new LookAtPlayerGoal(this, Player.class, 12.0F));
        this.goalSelector.addGoal(4, new RandomStrollGoal(this, 0.8D));
        this.goalSelector.addGoal(6, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(0, new HurtByTargetGoal(this).setAlertOthers());
        this.targetSelector.addGoal(0, new NearestAttackableTargetGoal<>(this, Player.class, true));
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
}