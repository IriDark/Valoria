package com.idark.valoria.registries.entity.living.elemental;

import com.idark.valoria.*;
import com.idark.valoria.registries.*;
import com.idark.valoria.registries.entity.living.*;
import com.idark.valoria.registries.item.armor.item.*;
import net.minecraft.core.*;
import net.minecraft.nbt.*;
import net.minecraft.network.syncher.*;
import net.minecraft.resources.*;
import net.minecraft.server.level.*;
import net.minecraft.sounds.*;
import net.minecraft.tags.*;
import net.minecraft.util.*;
import net.minecraft.util.valueproviders.*;
import net.minecraft.world.*;
import net.minecraft.world.damagesource.*;
import net.minecraft.world.effect.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.*;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.*;
import net.minecraft.world.entity.animal.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.entity.vehicle.*;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.level.pathfinder.*;
import net.minecraft.world.phys.*;
import net.minecraftforge.common.*;
import net.minecraftforge.event.*;
import net.minecraftforge.fluids.*;
import org.jetbrains.annotations.*;
import pro.komaru.tridot.client.gfx.*;
import pro.komaru.tridot.client.gfx.particle.*;
import pro.komaru.tridot.client.gfx.particle.data.*;
import pro.komaru.tridot.client.gfx.particle.options.*;
import pro.komaru.tridot.common.registry.entity.system.*;
import pro.komaru.tridot.common.registry.entity.system.generic.*;
import pro.komaru.tridot.util.*;
import pro.komaru.tridot.util.math.*;
import software.bernie.geckolib.animatable.*;
import software.bernie.geckolib.core.animatable.instance.*;
import software.bernie.geckolib.core.animation.*;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.object.*;
import software.bernie.geckolib.util.*;

import java.util.*;

public class Scavenger extends TamableAnimal implements NeutralMob, GeoEntity, AttackSystemMob, Saddleable, PlayerRideableJumping, HasCustomInventoryScreen{
    private static final RawAnimation IDLE_DEFAULT = RawAnimation.begin().thenLoop("IDLE_DEFAULT");
    private static final RawAnimation IDLE_EATING = RawAnimation.begin().thenLoop("IDLE_EATING");
    private static final RawAnimation IDLE_DIG = RawAnimation.begin().thenLoop("IDLE_DIG");
    private static final RawAnimation WALK = RawAnimation.begin().thenLoop("WALK");
    private static final RawAnimation RUN = RawAnimation.begin().thenLoop("RUN");
    private static final RawAnimation AGRESSIVE = RawAnimation.begin().thenLoop("AGRESSIVE");
    private static final RawAnimation ATTACK = RawAnimation.begin().thenPlay("ATTACK");

    private final AnimatableInstanceCache geoCache = GeckoLibUtil.createInstanceCache(this);
    private final AttackSelector selector = new AttackSelector();
    private AttackInstance currentAttack;

    private static final int IDLE_NONE = 0;
    private static final int IDLE_EAT = 1;
    private static final int IDLE_DIG_STATE = 2;
    private int idleVariant = IDLE_NONE;

    private boolean warningPlayer = false;
    private int idleAnimationTimeout = 0;

    protected boolean isJumping;
    protected float playerJumpPendingScale;

    protected final SimpleContainer chestInventory = new SimpleContainer(27){
        @Override
        public boolean stillValid(Player pPlayer){
            return Scavenger.this.isAlive() && !Scavenger.this.isRemoved() && Scavenger.this.hasChest() && pPlayer.distanceTo(Scavenger.this) < 8.0F;
        }
    };

    @Nullable
    public UUID persistentAngerTarget;
    public static final EntityDataAccessor<Integer> DATA_REMAINING_ANGER_TIME = SynchedEntityData.defineId(Scavenger.class, EntityDataSerializers.INT);
    public static final UniformInt PERSISTENT_ANGER_TIME = TimeUtil.rangeOfSeconds(20, 80);
    private static final EntityDataAccessor<Boolean> DATA_SADDLED = SynchedEntityData.defineId(Scavenger.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> DATA_CHEST = SynchedEntityData.defineId(Scavenger.class, EntityDataSerializers.BOOLEAN);
    private static final Ingredient FOOD_ITEMS = Ingredient.of(Items.ROTTEN_FLESH, ItemsRegistry.taintedBerries.get(), Items.BEEF, Items.CHICKEN, Items.COD, Items.MUTTON, Items.PORKCHOP, Items.RABBIT);
    private static final UUID ARMOR_MODIFIER_UUID = UUID.fromString("556E1665-8B10-40C8-8F9D-CF9B1667F295");
    private static final UUID ARMOR_TOUGHNESS_MODIFIER_UUID = UUID.fromString("8C3E571A-4E2A-4D87-A14B-7D6C8A5E1B02");
    private static final UUID KNOCKBACK_RESISTANCE_MODIFIER_UUID = UUID.fromString("9F12D4B8-7B91-4932-B4C5-2E8F1A0D6C44");

    public Scavenger(EntityType<? extends Scavenger> pEntityType, Level pLevel){
        super(pEntityType, pLevel);
        this.setMaxUpStep(1.0F);
        this.setPathfindingMalus(BlockPathTypes.LAVA, -1.0F);
        this.setPathfindingMalus(BlockPathTypes.DAMAGE_FIRE, 8.0F);
        this.setPathfindingMalus(BlockPathTypes.DAMAGE_OTHER, 8.0F);
        this.setPathfindingMalus(BlockPathTypes.POWDER_SNOW, 8.0F);

        this.xpReward = 5;
        this.getAttackSelector().addAttack(new ScavengerMeleeAttack(this, 1.0f, 2.0f, 15, 10, 20));
    }

    @Override
    public boolean isAlliedTo(Entity pEntity){
        return super.isAlliedTo(pEntity) || pEntity instanceof Scavenger;
    }

    public final boolean isLowHP(){
        return this.getHealth() < this.getMaxHealth() * 0.35f;
    }

    public boolean isSneakingWithFood(Player pPlayer){
        return pPlayer.isShiftKeyDown() && (this.isFood(pPlayer.getMainHandItem()) || this.isFood(pPlayer.getOffhandItem()));
    }

    private boolean isFriendlyPlayer(Player pPlayer){
        return pPlayer.isCreative() || pPlayer.isSpectator() || this.isSneakingWithFood(pPlayer);
    }

    @Override
    public void aiStep(){
        super.aiStep();
        if(this.level() instanceof ServerLevel serverLevel){
            this.tickSystem();
            this.updateSwingTime();
            this.updatePersistentAnger(serverLevel, true);
            LivingEntity livingentity = this.getTarget();
            UUID uuid = this.getPersistentAngerTarget();
            if((livingentity instanceof Player plr && (plr.isCreative() || isLowHP() || this.isOwnedBy(plr))) && uuid != null && serverLevel.getEntity(uuid) instanceof LivingEntity){
                this.stopBeingAngry();
            }
        }
    }

    @Override
    public void tick(){
        super.tick();
        if(walkAnimation.isMoving() || this.warningPlayer) this.idleVariant = IDLE_NONE;
        if(walkAnimation.isMoving() || this.getTarget() != null || this.isTame() || this.isVehicle()){ // prevents bone flying
            this.idleVariant = IDLE_NONE;
            this.warningPlayer = false;
        }else{
            Player player = this.level().getNearestPlayer(this, 12d);
            if(player != null && !this.isFriendlyPlayer(player) && !this.warningPlayer){
                this.warningPlayer = true;
                this.lookAt(player, 180, 360);
                this.getNavigation().stop();
            }else if((player == null || this.isFriendlyPlayer(player)) && this.warningPlayer){
                this.warningPlayer = false;
            }
        }

        if(this.getActiveAttack() != null && this.getTarget() != null && !this.isVehicle()){
            this.lookAt(this.getTarget(), 180, 360);
        }

        if(this.level().isClientSide()){
            setupAnimationStates();
        }
    }

    @Override
    public InteractionResult mobInteract(Player pPlayer, InteractionHand pHand){
        ItemStack stack = pPlayer.getItemInHand(pHand);
        if(!this.isTame()){
            if(this.isFood(stack)){
                if(!pPlayer.getAbilities().instabuild){
                    stack.shrink(1);
                }

                if(!this.level().isClientSide){
                    if(this.random.nextInt(3) == 0 && !ForgeEventFactory.onAnimalTame(this, pPlayer)){
                        this.tame(pPlayer);
                        this.navigation.stop();
                        this.setTarget(null);
                        this.stopBeingAngry();
                        this.level().broadcastEntityEvent(this, (byte)7);
                    }else{
                        this.level().broadcastEntityEvent(this, (byte)6);
                    }
                }

                return InteractionResult.sidedSuccess(this.level().isClientSide);
            }

            return super.mobInteract(pPlayer, pHand);
        } else {
            if(this.isBaby()){
                return super.mobInteract(pPlayer, pHand);
            }
        }

        if(this.isFood(stack)){
            if(this.getHealth() < this.getMaxHealth()){
                if(!pPlayer.getAbilities().instabuild){
                    stack.shrink(1);
                }

                this.heal(4.0F);
                this.playSound(SoundEvents.GENERIC_EAT, 0.8F, 1.0F);
                return InteractionResult.sidedSuccess(this.level().isClientSide);
            }

            InteractionResult breedResult = super.mobInteract(pPlayer, pHand);
            if(breedResult.consumesAction()){
                return breedResult;
            }
        }

        boolean canManageGear = this.isOwnedBy(pPlayer) || this.getOwnerUUID() == null;
        if(canManageGear){
            if(stack.is(Items.SHEARS)){
                if(this.unequipGear(pPlayer)){
                    return InteractionResult.sidedSuccess(this.level().isClientSide);
                }
            }

            if(pPlayer.isSecondaryUseActive()){
                if(this.hasChest()){
                    this.openCustomInventoryScreen(pPlayer);
                    return InteractionResult.sidedSuccess(this.level().isClientSide);
                }

                if(stack.isEmpty() && this.unequipGear(pPlayer)){
                    return InteractionResult.sidedSuccess(this.level().isClientSide);
                }
            }else{
                if(stack.is(Items.CHEST) && !this.hasChest()){
                    if(!this.level().isClientSide){
                        this.setChest(true);
                        if(!pPlayer.getAbilities().instabuild){
                            stack.shrink(1);
                        }

                        this.playSound(SoundEvents.DONKEY_CHEST, 1.0F, (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F);
                    }

                    return InteractionResult.sidedSuccess(this.level().isClientSide);
                }

                if(stack.is(Items.SADDLE) && this.isSaddleable() && !this.isSaddled()){
                    if(!this.level().isClientSide){
                        this.equipSaddle(SoundSource.NEUTRAL);
                        if(!pPlayer.getAbilities().instabuild){
                            stack.shrink(1);
                        }
                    }

                    return InteractionResult.sidedSuccess(this.level().isClientSide);
                }

                if(this.isArmor(stack)){
                    if(!this.level().isClientSide){
                        if(this.isWearingArmor()){
                            this.giveOrDropItem(pPlayer, this.getArmor().copy());
                        }

                        this.setArmorEquipment(stack.copyWithCount(1));
                        if(!pPlayer.getAbilities().instabuild){
                            stack.shrink(1);
                        }

                        this.playSound(SoundEvents.HORSE_ARMOR, 0.8F, 1.0F);
                    }

                    return InteractionResult.sidedSuccess(this.level().isClientSide);
                }
            }
        }

        if(this.isSaddled()){
            if (this.getPassengers().size() < 2 && !this.isBaby()) {
                this.doPlayerRide(pPlayer);
            }

            return InteractionResult.sidedSuccess(this.level().isClientSide);
        }

        return super.mobInteract(pPlayer, pHand);
    }

    private boolean unequipGear(Player pPlayer){
        if(this.isWearingArmor()){
            if(!this.level().isClientSide){
                this.giveOrDropItem(pPlayer, this.getArmor().copy());
                this.setArmorEquipment(ItemStack.EMPTY);
                this.playSound(SoundEvents.ARMOR_EQUIP_GENERIC, 0.8F, 1.0F);
            }

            return true;
        }

        if(this.isSaddled()){
            if(!this.level().isClientSide){
                this.setSaddled(false);
                this.giveOrDropItem(pPlayer, new ItemStack(Items.SADDLE));
                this.playSound(this.getSaddleSoundEvent(), 0.5F, 1.0F);
            }

            return true;
        }

        if(this.hasChest()){
            if(!this.level().isClientSide){
                this.setChest(false);
                this.dropChestContents();
                this.giveOrDropItem(pPlayer, new ItemStack(Items.CHEST));
                this.playSound(SoundEvents.DONKEY_CHEST, 0.8F, 1.0F);
            }

            return true;
        }

        return false;
    }

    public boolean hasChest(){
        return this.entityData.get(DATA_CHEST);
    }

    public void setChest(boolean chested){
        this.entityData.set(DATA_CHEST, chested);
    }

    public SimpleContainer getChestInventory(){
        return this.chestInventory;
    }

    private void dropChestContents(){
        for(ItemStack item : this.chestInventory.removeAllItems()){
            if(!item.isEmpty()){
                this.spawnAtLocation(item);
            }
        }
    }

    @Override
    public void openCustomInventoryScreen(Player pPlayer){
        if(!this.level().isClientSide && this.hasChest() && this.isTame() && (!this.isVehicle() || this.hasPassenger(pPlayer))){
            pPlayer.openMenu(new SimpleMenuProvider(
                (windowId, playerInv, plr) -> ChestMenu.threeRows(windowId, playerInv, this.chestInventory),
                this.getDisplayName()
            ));
            this.playSound(SoundEvents.CHEST_OPEN, 0.5F, 1.0F);
        }
    }

    private void giveOrDropItem(Player pPlayer, ItemStack pStack){
        if(pStack.isEmpty()) return;
        if(!pPlayer.addItem(pStack)){
            this.spawnAtLocation(pStack);
        }
    }

    public ItemStack getArmor(){
        return this.getItemBySlot(EquipmentSlot.CHEST);
    }

    public boolean isWearingArmor(){
        return !this.getArmor().isEmpty();
    }

    public boolean isArmor(ItemStack pStack){
        return pStack.getItem() instanceof ScavengerArmorItem;
    }

    protected int getArmorProtection(ItemStack pStack){
        if(pStack.getItem() instanceof ScavengerArmorItem scavengerArmor){
            return scavengerArmor.getProtection();
        }
        
        return 0;
    }

    public void setArmorEquipment(ItemStack pStack){
        this.setItemSlot(EquipmentSlot.CHEST, pStack);
        this.setDropChance(EquipmentSlot.CHEST, 0.0F);
        this.updateArmorModifier();
    }

    protected void updateArmorModifier(){
        if(this.level().isClientSide) return;
        ItemStack armor = this.getArmor();
        double protection = this.getArmorProtection(armor);
        double toughness = armor.getItem() instanceof ScavengerArmorItem scavengerArmor ? scavengerArmor.getToughness() : 0.0D;
        double knockbackRes = armor.getItem() instanceof ScavengerArmorItem scavengerArmor ? scavengerArmor.getKnockbackResistance() : 0.0D;

        this.applyArmorAttribute(Attributes.ARMOR, ARMOR_MODIFIER_UUID, "Scavenger armor bonus", protection);
        this.applyArmorAttribute(Attributes.ARMOR_TOUGHNESS, ARMOR_TOUGHNESS_MODIFIER_UUID, "Scavenger armor toughness", toughness);
        this.applyArmorAttribute(Attributes.KNOCKBACK_RESISTANCE, KNOCKBACK_RESISTANCE_MODIFIER_UUID, "Scavenger armor knockback resistance", knockbackRes);
    }

    private void applyArmorAttribute(Attribute pAttribute, UUID pUuid, String pName, double pValue){
        AttributeInstance instance = this.getAttribute(pAttribute);
        if(instance == null) return;

        instance.removeModifier(pUuid);
        if(pValue != 0.0D){
            instance.addTransientModifier(new AttributeModifier(pUuid, pName, pValue, AttributeModifier.Operation.ADDITION));
        }
    }

    @Override
    protected void dropEquipment(){
        super.dropEquipment();
        if(this.isSaddled()){
            this.spawnAtLocation(Items.SADDLE);
            this.setSaddled(false);
        }

        if(this.isWearingArmor()){
            this.spawnAtLocation(this.getArmor().copy());
            this.setArmorEquipment(ItemStack.EMPTY);
        }

        if(this.hasChest()){
            this.spawnAtLocation(Items.CHEST);
            this.dropChestContents();
            this.setChest(false);
        }
    }

    @Override
    public boolean isSaddleable(){
        return this.isAlive() && !this.isBaby() && this.isTame();
    }

    @Override
    public void equipSaddle(@Nullable SoundSource pSource){
        this.setSaddled(true);
        if(pSource != null){
            this.level().playSound(null, this, this.getSaddleSoundEvent(), pSource, 0.5F, 1.0F);
        }
    }

    @Override
    public boolean isSaddled(){
        return this.entityData.get(DATA_SADDLED);
    }

    public void setSaddled(boolean saddled){
        this.entityData.set(DATA_SADDLED, saddled);
    }

    protected float getSinglePassengerXOffset() {
        return 0.0F;
    }

    protected void positionRider(Entity pPassenger, Entity.MoveFunction pCallback) {
        if (this.hasPassenger(pPassenger)) {
            float f = this.getSinglePassengerXOffset();
            float f1 = (float)((this.isRemoved() ? (double)0.01F : this.getPassengersRidingOffset()) + pPassenger.getMyRidingOffset());
            if (this.getPassengers().size() > 1) {
                int i = this.getPassengers().indexOf(pPassenger);
                if (i == 0) {
                    f = 0.2F;
                } else {
                    f = -0.6F;
                }

                if (pPassenger instanceof Animal) {
                    f += 0.2F;
                }
            }

            Vec3 vec3 = (new Vec3(0.0D, 0.0D, f)).yRot(-this.yBodyRot * ((float)Math.PI / 180F));
            pCallback.accept(pPassenger, this.getX() + vec3.x, this.getY() + (double)f1, this.getZ() + vec3.z);
            this.clampRotation(pPassenger);
            if (pPassenger instanceof Animal && this.getPassengers().size() == 2) {
                int j = pPassenger.getId() % 2 == 0 ? 90 : 270;
                pPassenger.setYBodyRot(((Animal)pPassenger).yBodyRot + (float)j);
                pPassenger.setYHeadRot(pPassenger.getYHeadRot() + (float)j);
            }
        }
    }

    @Override
    protected void addPassenger(Entity passenger) {
        super.addPassenger(passenger);
        if (this.isControlledByLocalInstance() && this.lerpSteps > 0) {
            this.lerpSteps = 0;
            this.absMoveTo(this.lerpX, this.lerpY, this.lerpZ, (float)this.lerpYRot, (float)this.lerpXRot);
        }
    }

    /**
     * Applies this entity's orientation to another entity. Used to update passenger orientation.
     */
    public void onPassengerTurned(Entity pEntityToUpdate) {
        if (this.getControllingPassenger() != pEntityToUpdate) {
            this.clampRotation(pEntityToUpdate);
        }
    }

    protected void clampRotation(Entity pEntity) {
        pEntity.setYBodyRot(this.getYRot());
        float f = pEntity.getYRot();
        float f1 = Mth.wrapDegrees(f - this.getYRot());
        float f2 = Mth.clamp(f1, -160.0F, 160.0F);
        pEntity.yRotO += f2 - f1;
        float f3 = f + f2 - f1;
        pEntity.setYRot(f3);
        pEntity.setYHeadRot(f3);
    }

    protected void doPlayerRide(Player pPlayer){
        this.setOrderedToSit(false);
        if(!this.level().isClientSide){
            pPlayer.setYRot(this.getYRot());
            pPlayer.setXRot(this.getXRot());
            pPlayer.startRiding(this);
        }
    }

    @Nullable
    @Override
    public LivingEntity getControllingPassenger(){
        if(this.isSaddled() && this.getFirstPassenger() instanceof Player player){
            return player;
        }
        return null;
    }

    @Override
    protected void tickRidden(Player pPlayer, Vec3 pTravelVector){
        super.tickRidden(pPlayer, pTravelVector);
        Vec2 rot = this.getRiddenRotation(pPlayer);
        this.setRot(rot.y, rot.x);
        this.yRotO = this.yBodyRot = this.yHeadRot = this.getYRot();

        if(this.isControlledByLocalInstance()){
            if(this.isInWater() && this.getFluidHeight(FluidTags.WATER) > this.getFluidJumpThreshold() && this.getDeltaMovement().y < 0.04D){
                this.jumpInLiquid(FluidTags.WATER);
            }

            if(this.onGround()){
                this.setIsJumping(false);
                if(this.playerJumpPendingScale > 0.0F && !this.isJumping()){
                    this.executeRidersJump(this.playerJumpPendingScale, pTravelVector);
                }

                this.playerJumpPendingScale = 0.0F;
            }
        }
    }

    @Override
    public boolean dismountsUnderwater(){
        return false;
    }

    @Override
    public boolean canBeRiddenUnderFluidType(FluidType pType, Entity pRider){
        return pType == ForgeMod.WATER_TYPE.get() || super.canBeRiddenUnderFluidType(pType, pRider);
    }

    @Override
    protected float getWaterSlowDown(){
        return 0.88F;
    }

    protected Vec2 getRiddenRotation(LivingEntity pEntity){
        return new Vec2(pEntity.getXRot() * 0.5F, pEntity.getYRot());
    }

    @Override
    protected Vec3 getRiddenInput(Player pPlayer, Vec3 pTravelVector){
        float strafe = pPlayer.xxa * 0.5F;
        float forward = pPlayer.zza;
        if(forward <= 0.0F){
            forward *= 0.25F;
        }

        return new Vec3(strafe, 0.0D, forward);
    }

    @Override
    protected float getRiddenSpeed(Player pPlayer){
        return (float)this.getAttributeValue(Attributes.MOVEMENT_SPEED);
    }

    public boolean isJumping(){
        return this.isJumping;
    }

    public void setIsJumping(boolean jumping){
        this.isJumping = jumping;
    }

    public double getCustomJump(){
        return 0.7D;
    }

    protected void executeRidersJump(float pPlayerJumpPendingScale, Vec3 pTravelVector){
        if(isInWaterOrBubble()) return;
        double jump = this.getCustomJump() * (double)pPlayerJumpPendingScale * (double)this.getBlockJumpFactor() + (double)this.getJumpBoostPower();
        Vec3 motion = this.getDeltaMovement();
        this.setDeltaMovement(motion.x, jump, motion.z);
        this.setIsJumping(true);
        this.hasImpulse = true;
        ForgeHooks.onLivingJump(this);
        if(pTravelVector.z > 0.0D){
            float sin = Mth.sin(this.getYRot() * ((float)Math.PI / 180F));
            float cos = Mth.cos(this.getYRot() * ((float)Math.PI / 180F));
            this.setDeltaMovement(this.getDeltaMovement().add(-0.4F * sin * pPlayerJumpPendingScale, 0.0D, 0.4F * cos * pPlayerJumpPendingScale));
        }
    }

    @Override
    public void onPlayerJump(int pJumpPower){
        if(isInWaterOrBubble()) return;
        int power = Math.max(0, pJumpPower);
        this.playerJumpPendingScale = power >= 90 ? 1.0F : 0.4F + 0.4F * (float)power / 90.0F;
    }

    @Override
    public boolean canJump(){
        return this.isSaddled();
    }

    @Override
    public void handleStartJump(int pJumpPower){
        this.playSound(SoundEvents.HORSE_JUMP, 0.4F, 1.0F);
    }

    @Override
    public void handleStopJump(){}

    @Override
    protected int calculateFallDamage(float pDistance, float pDamageMultiplier){
        return Mth.ceil((pDistance * 0.5F - 3.0F) * pDamageMultiplier);
    }

    @Override
    public boolean causeFallDamage(float pFallDistance, float pMultiplier, DamageSource pSource){
        int dmg = this.calculateFallDamage(pFallDistance, pMultiplier);
        if(dmg <= 0){
            return false;
        }

        return super.causeFallDamage(pFallDistance, pMultiplier, pSource);
    }

    @Override
    public Vec3 getDismountLocationForPassenger(LivingEntity pPassenger){
        Direction dir = this.getMotionDirection();
        if(dir.getAxis() == Direction.Axis.Y){
            return super.getDismountLocationForPassenger(pPassenger);
        }

        int[][] offsets = DismountHelper.offsetsForDirection(dir);
        BlockPos origin = this.blockPosition();
        BlockPos.MutableBlockPos mutable = new BlockPos.MutableBlockPos();

        for(Pose pose : pPassenger.getDismountPoses()){
            AABB aabb = pPassenger.getLocalBoundsForPose(pose);
            for(int[] offset : offsets){
                mutable.set(origin.getX() + offset[0], origin.getY(), origin.getZ() + offset[1]);
                double floorY = this.level().getBlockFloorHeight(mutable);
                if(DismountHelper.isBlockFloorValid(floorY)){
                    Vec3 candidate = Vec3.upFromBottomCenterOf(mutable, floorY);
                    if(DismountHelper.canDismountTo(this.level(), pPassenger, aabb.move(candidate))){
                        pPassenger.setPose(pose);
                        return candidate;
                    }
                }
            }
        }

        return super.getDismountLocationForPassenger(pPassenger);
    }

    @Override
    public int getRemainingPersistentAngerTime(){
        return this.entityData.get(DATA_REMAINING_ANGER_TIME);
    }

    @Override
    public void setRemainingPersistentAngerTime(int pTime){
        this.entityData.set(DATA_REMAINING_ANGER_TIME, pTime);
    }

    @Override
    public void startPersistentAngerTimer(){
        this.setRemainingPersistentAngerTime(PERSISTENT_ANGER_TIME.sample(this.random));
    }

    @Override
    @Nullable
    public UUID getPersistentAngerTarget(){
        return this.persistentAngerTarget;
    }

    @Override
    public void setPersistentAngerTarget(@Nullable UUID pTarget){
        this.persistentAngerTarget = pTarget;
    }

    @Override
    protected void defineSynchedData(){
        super.defineSynchedData();
        this.entityData.define(DATA_REMAINING_ANGER_TIME, 0);
        this.entityData.define(DATA_SADDLED, false);
        this.entityData.define(DATA_CHEST, false);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag pCompound){
        super.addAdditionalSaveData(pCompound);
        this.writeAttackInfo(pCompound);
        this.addPersistentAngerSaveData(pCompound);
        pCompound.putBoolean("Saddled", this.isSaddled());
        pCompound.putBoolean("Chested", this.hasChest());
        if(this.hasChest()){
            ListTag listTag = new ListTag();
            for(int i = 0; i < this.chestInventory.getContainerSize(); ++i){
                ItemStack stack = this.chestInventory.getItem(i);
                if(!stack.isEmpty()){
                    CompoundTag itemTag = new CompoundTag();
                    itemTag.putByte("Slot", (byte)i);
                    stack.save(itemTag);
                    listTag.add(itemTag);
                }
            }

            pCompound.put("Items", listTag);
        }
    }

    @Override
    public void readAdditionalSaveData(CompoundTag pCompound){
        super.readAdditionalSaveData(pCompound);
        this.readAttackInfo(pCompound);
        this.readPersistentAngerSaveData(this.level(), pCompound);
        this.setSaddled(pCompound.getBoolean("Saddled"));
        this.setChest(pCompound.getBoolean("Chested"));
        this.chestInventory.clearContent();
        if(this.hasChest() && pCompound.contains("Items", Tag.TAG_LIST)){
            ListTag listTag = pCompound.getList("Items", Tag.TAG_COMPOUND);
            for(int i = 0; i < listTag.size(); ++i){
                CompoundTag itemTag = listTag.getCompound(i);
                int slot = itemTag.getByte("Slot") & 255;
                if(slot < this.chestInventory.getContainerSize()){
                    this.chestInventory.setItem(slot, ItemStack.of(itemTag));
                }
            }
        }

        this.updateArmorModifier();
    }

    @Override
    public float getScale(){
        return this.isBaby() ? 1f : 1.45F;
    }

    @Override
    public boolean isFood(ItemStack pStack){
        return FOOD_ITEMS.test(pStack);
    }

    @Nullable
    @Override
    public AgeableMob getBreedOffspring(ServerLevel pLevel, AgeableMob pOtherParent){
        Scavenger baby = EntityTypeRegistry.SCAVENGER.get().create(pLevel);
        if(baby != null && this.isTame()){
            UUID owner = this.getOwnerUUID();
            if(owner != null){
                baby.setOwnerUUID(owner);
                baby.setTame(true);
            }
        }

        return baby;
    }

    private void setupAnimationStates(){
        if(this.idleAnimationTimeout <= 0){
            if(Tmp.rnd.chance(0.25)){
                this.idleAnimationTimeout = 180;
                this.idleVariant = IDLE_EAT;
            }else if(Tmp.rnd.chance(0.4)){
                this.idleAnimationTimeout = 120;
                this.idleVariant = IDLE_DIG_STATE;
            }else{
                this.idleAnimationTimeout = 60;
                this.idleVariant = IDLE_NONE;
            }
        }else{
            --this.idleAnimationTimeout;
        }
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers){
        controllers.add(new AnimationController<>(this, "MainController", 4, this::animationController).triggerableAnim("attack", ATTACK));
    }

    private PlayState animationController(AnimationState<Scavenger> state){
        if(state.isMoving()) return this.getControllingPassenger() != null ? state.setAndContinue(RUN) : state.setAndContinue(WALK);
        if(this.warningPlayer) return state.setAndContinue(AGRESSIVE);
        return switch(this.idleVariant){
            case IDLE_EAT -> state.setAndContinue(IDLE_EATING);
            case IDLE_DIG_STATE -> state.setAndContinue(IDLE_DIG);
            default -> state.setAndContinue(IDLE_DEFAULT);
        };
    }

    protected boolean canAddPassenger(Entity pPassenger) {
        return this.getPassengers().size() < 2;
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache(){
        return this.geoCache;
    }

    @Override
    public void handleEntityEvent(byte pId){
        if(pId == 4){
            this.warningPlayer = false;
        }else if(pId == 64){
            var blockParticle = new BlockParticleOptions(TridotParticles.BLOCK.get(), this.level().getBlockState(this.blockPosition().below()));

            ParticleBuilder.create(blockParticle)
            .setGravity(0.75f)
            .setLifetime(15)
            .setScaleData(GenericParticleData.create(0.35f, 0, 0).build())
            .setTransparencyData(GenericParticleData.create(1, 0, 0).setEasing(Interp.exp5Out).build())
            .randomVelocity(0.15f, 0.75f, 0.15f)
            .repeat(this.level(), this.getX(), this.getY(), this.getZ(), 4);
        }else{
            super.handleEntityEvent(pId);
        }
    }

    public static boolean checkAnimalSpawnRules(EntityType<? extends Animal> pAnimal, LevelAccessor pLevel, MobSpawnType pSpawnType, BlockPos pPos, RandomSource pRandom){
        return isBrightEnoughToSpawn(pLevel, pPos);
    }

    protected static boolean isBrightEnoughToSpawn(BlockAndTintGetter pLevel, BlockPos pPos){
        return pLevel.getRawBrightness(pPos, 0) > 8;
    }

    @Override
    public boolean doHurtTarget(Entity pEntity){
        if(pEntity instanceof LivingEntity entity){
            entity.addEffect(new MobEffectInstance(EffectsRegistry.BLEEDING.get(), 60, 0));
        }

        return super.doHurtTarget(pEntity);
    }

    @Override
    protected void registerGoals(){
        this.goalSelector.addGoal(0, new AngryGoal(this));
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new ExecuteAttackGoal(this));
        this.goalSelector.addGoal(2, new BreedGoal(this, 1.0D));
        this.goalSelector.addGoal(2, new MoveTowardsTargetGoal(this, 1.0D, 24.0F));
        this.goalSelector.addGoal(3, new TemptGoal(this, 1.25D, FOOD_ITEMS, false));
        this.goalSelector.addGoal(4, new RandomStrollGoal(this, 0.8D));
        this.goalSelector.addGoal(5, new LookAtPlayerGoal(this, Player.class, 12.0F));
        this.goalSelector.addGoal(6, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(4, new ResetUniversalAngerTargetGoal<>(this, true));
        this.goalSelector.addGoal(0, new AvoidEntityGoal<>(this, WickedScorpion.class, 6, 1.25, 1.4));
        this.goalSelector.addGoal(0, new AvoidEntityGoal<>(this, ShadewoodSpider.class, 6, 1.25, 1.4));
        this.goalSelector.addGoal(0, new ReasonableAvoidEntityGoal<>(this, Player.class, 8, 1.25, 1.4));
        this.goalSelector.addGoal(0, new ReasonablePanicGoal(this, 1.45f));
        this.targetSelector.addGoal(0, (new HurtByTargetGoal(this)).setAlertOthers());
    }

    @Override
    public double getPassengersRidingOffset(){
        return this.getBbHeight() * 0.75F;
    }

    @Override
    protected void playStepSound(BlockPos pPos, BlockState pBlock){
        this.playSound(SoundEvents.SNIFFER_STEP, 0.15F, 1.0F);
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

    public class ReasonablePanicGoal extends PanicGoal{
        public ReasonablePanicGoal(PathfinderMob mob, double pSpeedModifier){
            super(mob, pSpeedModifier);
        }

        @Override
        protected boolean shouldPanic(){
            if(Scavenger.this.isVehicle()) return false;
            return this.mob.isFreezing() || this.mob.isOnFire() || (!Scavenger.this.isTame() && Scavenger.this.isLowHP());
        }
    }

    public class ReasonableAvoidEntityGoal<T extends LivingEntity> extends AvoidEntityGoal<T>{
        public ReasonableAvoidEntityGoal(PathfinderMob pMob, Class<T> pEntityClassToAvoid, float pMaxDistance, double pWalkSpeedModifier, double pSprintSpeedModifier){
            super(pMob, pEntityClassToAvoid, pMaxDistance, pWalkSpeedModifier, pSprintSpeedModifier);
        }

        @Override
        public boolean canUse(){
            return super.canUse() && !Scavenger.this.isTame() && Scavenger.this.isLowHP();
        }
    }

    public class AngryGoal extends Goal{
        private final Scavenger scavenger;
        private @Nullable Player targetPlayer;

        public AngryGoal(Scavenger scavenger){
            this.scavenger = scavenger;
            this.setFlags(EnumSet.of(Goal.Flag.TARGET));
        }

        @Override
        public boolean canUse(){
            if(scavenger.isTame() || scavenger.isVehicle() || scavenger.getTarget() != null || isLowHP()) return false;
            this.targetPlayer = scavenger.level().getNearestPlayer(scavenger, 6.0D);
            return this.targetPlayer != null && !scavenger.isFriendlyPlayer(this.targetPlayer);
        }

        @Override
        public void start(){
            this.scavenger.setTarget(this.targetPlayer);
            this.scavenger.setPersistentAngerTarget(this.targetPlayer.getUUID());
            this.scavenger.getNavigation().stop();
        }
    }

    public class ScavengerMeleeAttack extends TridotMeleeAttack{
        public ScavengerMeleeAttack(Scavenger mob, float speedMod, float range, int attackDelay, int attackDuration, int cooldown){
            super(mob, speedMod, range, attackDelay, attackDuration, cooldown);
        }

        @Override
        public ResourceLocation getId(){
            return Valoria.loc("scavenger_melee");
        }

        @Override
        public boolean canUse(LivingEntity target){
            return super.canUse(target) && !Scavenger.this.isLowHP() && !Scavenger.this.isVehicle();
        }

        @Override
        public SoundEvent getAttackSound(){
            return SoundEvents.PHANTOM_BITE;
        }

        @Override
        public void start(AttackSystemMob systemMob){
            super.start(systemMob);
            if(!mob.level().isClientSide()){
                Scavenger.this.triggerAnim("MainController", "attack");
            }
        }
    }
}