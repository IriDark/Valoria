package com.idark.valoria.registries.entity.living.elemental;

import com.idark.valoria.registries.*;
import com.idark.valoria.registries.entity.ai.attacks.*;
import net.minecraft.core.*;
import net.minecraft.nbt.*;
import net.minecraft.network.syncher.*;
import net.minecraft.sounds.*;
import net.minecraft.world.damagesource.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.*;
import net.minecraft.world.entity.monster.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.level.pathfinder.*;
import org.jetbrains.annotations.*;
import pro.komaru.tridot.client.render.screenshake.*;
import pro.komaru.tridot.common.registry.entity.system.*;
import pro.komaru.tridot.util.comps.phys.*;
import pro.komaru.tridot.util.math.*;
import software.bernie.geckolib.animatable.*;
import software.bernie.geckolib.core.animatable.instance.*;
import software.bernie.geckolib.core.animation.*;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.object.*;
import software.bernie.geckolib.util.*;

public class Warmonger extends PathfinderMob implements GeoEntity, AttackSystemMob, Enemy{
    private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("IDLE");
    private static final RawAnimation WALK = RawAnimation.begin().thenLoop("WALK");
    private static final RawAnimation ATTACK = RawAnimation.begin().thenPlay("ATTACK");
    private static final RawAnimation ATTACK1 = RawAnimation.begin().thenPlay("ATTACK1");
    private static final RawAnimation ATTACK2 = RawAnimation.begin().thenPlay("ATTACK2");
    private static final RawAnimation ATTACK3 = RawAnimation.begin().thenPlay("ATTACK3");

    private final AnimatableInstanceCache geoCache = GeckoLibUtil.createInstanceCache(this);

    private final AttackSelector selector = new AttackSelector();
    private AttackInstance currentAttack;

    private int armorDeflects = 0;
    private final int armorDurability = 3;
    public static final EntityDataAccessor<Boolean> DATA_ARMORED_STATE = SynchedEntityData.defineId(Warmonger.class, EntityDataSerializers.BOOLEAN);

    public Warmonger(EntityType<? extends Warmonger> pEntityType, Level pLevel){
        super(pEntityType, pLevel);
        this.setPathfindingMalus(BlockPathTypes.DAMAGE_OTHER, 8.0F);
        this.setPathfindingMalus(BlockPathTypes.POWDER_SNOW, 15.0F);
        this.setPathfindingMalus(BlockPathTypes.DANGER_FIRE, 0.0F);
        this.setPathfindingMalus(BlockPathTypes.DAMAGE_FIRE, 0.0F);
        this.xpReward = 10;

        this.getAttackSelector().addAttack(new GeoMeleeAttack(this, 1, 2f, 18, 25, 30));
        this.getAttackSelector().addAttack(new WarmongerDoubleMeleeAttack(this, 1, 1.75f, 25, 45, 40));
        this.getAttackSelector().addAttack(new WarmongerMeleeHookAttack(this, 1, 2.4f, 30, 50, 80));
        this.getAttackSelector().addAttack(new WarmongerGroundPunchAttack(this, 1, 6f, 25, 50, 240));
    }

    @Override
    public boolean hurt(DamageSource pSource, float pAmount){
        float finalAmount = pAmount;
        if(isArmored()) {
            finalAmount *= 0.75f;
            if(++armorDeflects >= armorDurability) {
                this.setArmored(false);
                ScreenshakeHandler.add(this.level(), new PositionedScreenshakeInstance(5, Pos3.init(this.getBlockX(), this.getBlockY(), this.getBlockZ()), 0, 5).intensity(1f).interp(Interp.bounce));
            }
        }

        return super.hurt(pSource, finalAmount);
    }

    @Override
    protected @Nullable SoundEvent getHurtSound(DamageSource pDamageSource){
        return this.isArmored() ? SoundsRegistry.SHIELD_PARRY.get() : SoundsRegistry.DEVIL_HURT.get();
    }

    public void setArmored(boolean bool) {
        this.entityData.set(DATA_ARMORED_STATE, bool);
    }

    public boolean isArmored() {
        return this.entityData.get(DATA_ARMORED_STATE);
    }

    protected void defineSynchedData(){
        super.defineSynchedData();
        this.entityData.define(DATA_ARMORED_STATE, true);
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
        return super.isAlliedTo(pEntity) || pEntity instanceof Warmonger;
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "MainController", 0, this::animationController)
        .triggerableAnim("attack", ATTACK)
        .triggerableAnim("attack1", ATTACK1)
        .triggerableAnim("attack2", ATTACK2)
        .triggerableAnim("attack3", ATTACK3)
        );
    }

    private PlayState animationController(AnimationState<Warmonger> state) {
        if (state.isMoving()) return state.setAndContinue(WALK);
        return state.setAndContinue(IDLE);
    }

    public void addAdditionalSaveData(CompoundTag pCompound){
        super.addAdditionalSaveData(pCompound);
        this.writeAttackInfo(pCompound);
        pCompound.putBoolean("IsArmored", this.isArmored());
        pCompound.putInt("ArmorDeflections", this.armorDeflects);
    }

    public void readAdditionalSaveData(CompoundTag pCompound){
        super.readAdditionalSaveData(pCompound);
        this.readAttackInfo(pCompound);
        this.setArmored(pCompound.getBoolean("IsArmored"));
        this.armorDeflects = pCompound.getInt("ArmorDeflections");
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.geoCache;
    }

    protected void registerGoals(){
        this.goalSelector.addGoal(0, new ExecuteAttackGoal(this));
        this.goalSelector.addGoal(1, new FloatGoal(this));
        this.goalSelector.addGoal(1, new MoveTowardsTargetGoal(this, 1.0D, 24.0F));
        this.goalSelector.addGoal(2, new LookAtPlayerGoal(this, Player.class, 12.0F));
        this.goalSelector.addGoal(4, new RandomStrollGoal(this, 0.8D));
        this.goalSelector.addGoal(6, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(0, new HurtByTargetGoal(this).setAlertOthers());
        this.targetSelector.addGoal(0, new NearestAttackableTargetGoal<>(this, Player.class, true));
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
}