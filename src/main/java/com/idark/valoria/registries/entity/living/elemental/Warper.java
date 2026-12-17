package com.idark.valoria.registries.entity.living.elemental;

import com.idark.valoria.registries.entity.ai.attacks.*;
import net.minecraft.core.*;
import net.minecraft.core.particles.*;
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
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.level.gameevent.*;
import net.minecraft.world.level.pathfinder.*;
import net.minecraft.world.phys.*;
import net.minecraftforge.event.*;
import net.minecraftforge.event.entity.*;
import org.jetbrains.annotations.*;
import pro.komaru.tridot.common.registry.entity.system.*;
import software.bernie.geckolib.animatable.*;
import software.bernie.geckolib.core.animatable.instance.*;
import software.bernie.geckolib.core.animation.*;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.object.*;
import software.bernie.geckolib.util.*;

import java.util.*;

public class Warper extends PathfinderMob implements GeoEntity, AttackSystemMob, Enemy{
    private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("IDLE");
    private static final RawAnimation WALK = RawAnimation.begin().thenLoop("WALK");
    private static final RawAnimation PORTAL_JUMP = RawAnimation.begin().thenPlay("PORTAL_JUMP");
    private static final RawAnimation PORTAL_LANDING = RawAnimation.begin().thenPlay("PORTAL_LANDING");
    private static final RawAnimation RANGED = RawAnimation.begin().thenPlay("RANGED");

    private final AnimatableInstanceCache geoCache = GeckoLibUtil.createInstanceCache(this);

    private int fearPoints = 0; // main idea to increase these points on Warper hurt to teleport randomly away from target
    private int teleportTicks;
    private final int ticksRequiredToTeleport = 25;
    private int landingTicks;
    private final int ticksRequiredForLanding = 40;
    private int teleportationDelay;

    private final AttackSelector selector = new AttackSelector();
    private AttackInstance currentAttack;

    public Warper(EntityType<? extends Warper> pEntityType, Level pLevel){
        super(pEntityType, pLevel);
        this.setMaxUpStep(1.0F);
        this.setPathfindingMalus(BlockPathTypes.DAMAGE_OTHER, 8.0F);
        this.setPathfindingMalus(BlockPathTypes.POWDER_SNOW, 15.0F);
        this.setPathfindingMalus(BlockPathTypes.DANGER_FIRE, 0.0F);
        this.setPathfindingMalus(BlockPathTypes.DAMAGE_FIRE, 0.0F);
        this.xpReward = 10;

        this.getAttackSelector().addAttack(new WarperRangedAttack(this, 6, 8, 6, 1, 20, 26, 64, 120));
    }

    protected float getStandingEyeHeight(Pose pPose, EntityDimensions pSize) {
        return 2.55F;
    }

    public void aiStep(){
        super.aiStep();
        if (this.level().isClientSide) {
            for(int i = 0; i < 2; ++i) {
                this.level().addParticle(ParticleTypes.PORTAL, this.getRandomX(0.5D), this.getRandomY() - 0.25D, this.getRandomZ(0.5D), (this.random.nextDouble() - 0.5D) * 2.0D, -this.random.nextDouble(), (this.random.nextDouble() - 0.5D) * 2.0D);
            }
        }

        if(!this.level().isClientSide){
            this.tickSystem();
            this.updateSwingTime();
        }

        if(this.landingTicks > 0) landingTicks--;
        if(this.teleportationDelay > 0) teleportationDelay--;
    }

    @Override
    protected boolean isImmobile(){
        return super.isImmobile() || landingTicks > 0;
    }

    @Override
    public boolean hurt(DamageSource pSource, float pAmount){
        float missingRatio = 1.0F - (this.getHealth() / this.getMaxHealth());
        float fearGain = 7.0F * (1.0F + missingRatio * 1.5F);
        if(!this.level().isClientSide() && pSource.getEntity() instanceof LivingEntity && !pSource.isIndirect() && this.teleportTicks == 0 && this.landingTicks == 0) {
            this.fearPoints = (int)(this.fearPoints + fearGain);
        }

        return super.hurt(pSource, pAmount);
    }

    @Override
    public boolean isAlliedTo(Entity pEntity){
        return super.isAlliedTo(pEntity) || pEntity instanceof Warper;
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "MainController", 0, this::animationController)
        .triggerableAnim("portal_jump", PORTAL_JUMP)
        .triggerableAnim("portal_landing", PORTAL_LANDING)
        .triggerableAnim("ranged", RANGED)
        );
    }

    private PlayState animationController(AnimationState<Warper> state) {
        if (state.isMoving()) return state.setAndContinue(WALK);
        return state.setAndContinue(IDLE);
    }

    public void addAdditionalSaveData(CompoundTag pCompound){
        super.addAdditionalSaveData(pCompound);
        this.writeAttackInfo(pCompound);
        pCompound.putInt("FearPoints", this.fearPoints);
        pCompound.putInt("TeleportTicks", this.teleportTicks);
        pCompound.putInt("LandingTicks", this.landingTicks);
        pCompound.putInt("TeleportationDelay", this.teleportationDelay);
    }

    public void readAdditionalSaveData(CompoundTag pCompound){
        super.readAdditionalSaveData(pCompound);
        this.readAttackInfo(pCompound);
        this.fearPoints = pCompound.getInt("FearPoints");
        this.teleportTicks = pCompound.getInt("TeleportTicks");
        this.landingTicks = pCompound.getInt("LandingTicks");
        this.teleportationDelay = pCompound.getInt("TeleportationDelay");
    }

    @Override
    public @Nullable SpawnGroupData finalizeSpawn(ServerLevelAccessor pLevel, DifficultyInstance pDifficulty, MobSpawnType pReason, @Nullable SpawnGroupData pSpawnData, @Nullable CompoundTag pDataTag){
        this.teleportationDelay = this.random.nextInt(150, 600);
        return super.finalizeSpawn(pLevel, pDifficulty, pReason, pSpawnData, pDataTag);
    }

    /**
     * Teleport the Warper to a random nearby position
     */
    protected boolean teleport() {
        if (!this.level().isClientSide() && this.isAlive()) {
            for (int i = 0; i < 16; ++i) {
                double d0 = this.getX() + (this.random.nextDouble() - 0.5D) * 64.0D;
                double d1 = this.getY() + (double)(this.random.nextInt(64) - 32);
                double d2 = this.getZ() + (this.random.nextDouble() - 0.5D) * 64.0D;
                if (this.teleport(d0, d1, d2)) {
                    return true;
                }
            }
        }

        return false;
    }

    /**
     * Teleport the Warper to another entity
     */
    boolean teleportTowards(Entity pTarget) {
        Vec3 vec3 = new Vec3(this.getX() - pTarget.getX(), this.getY(0.5D) - pTarget.getEyeY(), this.getZ() - pTarget.getZ());
        vec3 = vec3.normalize();
        double d1 = this.getX() + (this.random.nextDouble() - 0.5D) * 8.0D - vec3.x * 16.0D;
        double d2 = this.getY() + (double)(this.random.nextInt(16) - 8) - vec3.y * 16.0D;
        double d3 = this.getZ() + (this.random.nextDouble() - 0.5D) * 8.0D - vec3.z * 16.0D;
        return this.teleport(d1, d2, d3);
    }

    /**
     * Teleport the Warper
     */
    private boolean teleport(double pX, double pY, double pZ) {
        BlockPos.MutableBlockPos blockpos$mutableblockpos = new BlockPos.MutableBlockPos(pX, pY, pZ);
        while(blockpos$mutableblockpos.getY() > this.level().getMinBuildHeight() && !this.level().getBlockState(blockpos$mutableblockpos).blocksMotion()) {
            blockpos$mutableblockpos.move(Direction.DOWN);
        }

        BlockState blockstate = this.level().getBlockState(blockpos$mutableblockpos);
        boolean flag = blockstate.blocksMotion();
        boolean flag1 = blockstate.liquid();
        if (flag && !flag1) {
            EntityTeleportEvent.EnderEntity event = ForgeEventFactory.onEnderTeleport(this, pX, pY, pZ);
            if (event.isCanceled()) return false;
            Vec3 vec3 = this.position();
            boolean flag2 = this.randomTeleport(event.getTargetX(), event.getTargetY(), event.getTargetZ(), true);
            if (flag2) {
                this.level().gameEvent(GameEvent.TELEPORT, vec3, GameEvent.Context.of(this));
                if (!this.isSilent()) {
                    this.level().playSound(null, this.xo, this.yo, this.zo, SoundEvents.ENDERMAN_TELEPORT, this.getSoundSource(), 1.0F, 1.0F);

                    this.teleportTicks = 0;
                    if(this.fearPoints >= 20) this.fearPoints = 0;
                    this.teleportationDelay = this.random.nextInt(300, 600);
                    this.landingTicks = this.ticksRequiredForLanding;
                    this.triggerAnim("MainController", "portal_landing");
                    this.playSound(SoundEvents.ENDERMAN_TELEPORT, 1.0F, 1.0F);
                }
            }

            return flag2;
        } else {
            return false;
        }
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.geoCache;
    }

    protected void registerGoals(){
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(0, new WarperTeleportGoal(this));
        this.goalSelector.addGoal(1, new ExecuteAttackGoal(this));
        this.goalSelector.addGoal(1, new AvoidEntityGoal<>(this, Player.class, 8.0F, 1.0D, 1.2D));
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

    static class WarperTeleportGoal extends Goal {
        private final Warper warper;
        private boolean isTeleported;

        public WarperTeleportGoal(Warper warper) {
            this.warper = warper;
            this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
        }

        @Override
        public void start(){
            super.start();
            this.isTeleported = false;
            if(this.warper != null) {
                this.warper.triggerAnim("MainController", "portal_jump");
            }
        }

        @Override
        public void stop() {
            this.warper.teleportTicks = 0;
            this.isTeleported = false;
        }

        @Override
        public void tick(){
            super.tick();
            if(!warper.level().isClientSide() && warper.teleportTicks++ >= warper.ticksRequiredToTeleport){
                this.warper.teleport();
                this.isTeleported = true;
            }
        }

        @Override
        public boolean canContinueToUse(){
            return !this.isTeleported;
        }

        /**
         * Returns whether execution should begin. You can also read and cache any state necessary for execution in this
         * method as well.
         */
        @Override
        public boolean canUse(){
            return (warper.getTarget() == null && warper.teleportationDelay <= 0) || this.warper.fearPoints >= 20;
        }
    }
}