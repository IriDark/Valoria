package com.idark.valoria.registries.entity.living.fish;

import com.idark.valoria.*;
import com.idark.valoria.registries.*;
import net.minecraft.*;
import net.minecraft.nbt.*;
import net.minecraft.network.syncher.*;
import net.minecraft.resources.*;
import net.minecraft.sounds.*;
import net.minecraft.util.*;
import net.minecraft.world.*;
import net.minecraft.world.damagesource.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.*;
import net.minecraft.world.entity.animal.*;
import net.minecraft.world.item.*;
import net.minecraft.world.level.*;
import org.jetbrains.annotations.*;

import java.util.function.*;

public class CorruptedGar extends AbstractSchoolingFish implements VariantHolder<CorruptedGar.Pattern> {
   public static final String BUCKET_VARIANT_TAG = "BucketVariantTag";
   private static final EntityDataAccessor<Integer> DATA_ID_TYPE_VARIANT = SynchedEntityData.defineId(CorruptedGar.class, EntityDataSerializers.INT);
   private static final EntityDataAccessor<Boolean> DATA_HUNTING = SynchedEntityData.defineId(CorruptedGar.class, EntityDataSerializers.BOOLEAN);
   private int attackAnimationTick;

   public CorruptedGar(EntityType<? extends CorruptedGar> pEntityType, Level pLevel) {
      super(pEntityType, pLevel);
   }

   @Override
   protected void defineSynchedData() {
      super.defineSynchedData();
      this.entityData.define(DATA_ID_TYPE_VARIANT, 0);
      this.entityData.define(DATA_HUNTING, false);
   }

   @Override
   public void addAdditionalSaveData(CompoundTag pCompound) {
      super.addAdditionalSaveData(pCompound);
      pCompound.putInt("Variant", this.getPackedVariant());
   }

   @Override
   public void readAdditionalSaveData(CompoundTag pCompound) {
      super.readAdditionalSaveData(pCompound);
      if (pCompound.contains("Variant", Tag.TAG_INT)) {
         this.setPackedVariant(pCompound.getInt("Variant"));
      }
   }

   @Override
   public void saveToBucketTag(ItemStack pStack) {
      super.saveToBucketTag(pStack);
      pStack.getOrCreateTag().putInt(BUCKET_VARIANT_TAG, this.getPackedVariant());
   }

   @Override
   public void loadFromBucketTag(CompoundTag pTag) {
      super.loadFromBucketTag(pTag);
      if (pTag.contains(BUCKET_VARIANT_TAG, Tag.TAG_INT)) {
         this.setPackedVariant(pTag.getInt(BUCKET_VARIANT_TAG));
      }
   }

   @Override
   public @Nullable SpawnGroupData finalizeSpawn(ServerLevelAccessor pLevel, DifficultyInstance pDifficulty, MobSpawnType pReason, @Nullable SpawnGroupData pSpawnData, @Nullable CompoundTag pDataTag) {
      pSpawnData = super.finalizeSpawn(pLevel, pDifficulty, pReason, pSpawnData, pDataTag);
      if (pReason == MobSpawnType.BUCKET && pDataTag != null && pDataTag.contains(BUCKET_VARIANT_TAG, Tag.TAG_INT)) {
         this.setPackedVariant(pDataTag.getInt(BUCKET_VARIANT_TAG));
         return pSpawnData;
      }

      if (pDataTag == null || !pDataTag.contains("Variant", Tag.TAG_INT)) {
         RandomSource random = pLevel.getRandom();
         Pattern pattern = Util.getRandom(Pattern.values(), random);
         DyeColor color = Util.getRandom(DyeColor.values(), random);
         this.setPackedVariant(packVariant(pattern, color));
      }

      return pSpawnData;
   }

   public static int packVariant(Pattern pPattern, DyeColor pPatternColor) {
      return (pPattern.getId() & 0xFFFF) | ((pPatternColor.getId() & 0xFF) << 16);
   }

   public static Pattern getPattern(int pVariantId) {
      return Pattern.byId(pVariantId & 0xFFFF);
   }

   public static DyeColor getPatternColor(int pVariantId) {
      return DyeColor.byId((pVariantId >> 16) & 0xFF);
   }

   private int getPackedVariant() {
      return this.entityData.get(DATA_ID_TYPE_VARIANT);
   }

   private void setPackedVariant(int pPackedVariant) {
      this.entityData.set(DATA_ID_TYPE_VARIANT, pPackedVariant);
   }

   @Override
   public Pattern getVariant() {
      return getPattern(this.getPackedVariant());
   }

   @Override
   public void setVariant(Pattern pVariant) {
      this.setPackedVariant(packVariant(pVariant, this.getPatternColor()));
   }

   public DyeColor getPatternColor() {
      return getPatternColor(this.getPackedVariant());
   }

   public void setPatternColor(DyeColor pPatternColor) {
      this.setPackedVariant(packVariant(this.getVariant(), pPatternColor));
   }

   @Override
   protected void registerGoals() {
      super.registerGoals();
      this.goalSelector.addGoal(3, new MeleeAttackGoal(this, 1.5D, false));
      this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, AbstractFish.class, 40, true, false, target -> !(target instanceof CorruptedGar) && target.isInWater()));
   }

   @Override
   public void aiStep() {
      super.aiStep();
      if (this.attackAnimationTick > 0) {
         --this.attackAnimationTick;
      }

      if (!this.level().isClientSide) {
         boolean hunting = this.getTarget() != null && this.getTarget().isAlive();
         if (this.isHunting() != hunting) {
            this.entityData.set(DATA_HUNTING, hunting);
         }
      }
   }

   @Override
   public boolean doHurtTarget(Entity pEntity) {
      boolean hurt = super.doHurtTarget(pEntity);
      if (hurt) {
         this.level().broadcastEntityEvent(this, (byte) 4);
         this.playSound(SoundEvents.FOX_BITE, 0.5F, 1.3F);
      }

      return hurt;
   }

   @Override
   public void handleEntityEvent(byte pId) {
      if (pId == 4) {
         this.attackAnimationTick = 10;
      } else {
         super.handleEntityEvent(pId);
      }
   }

   public boolean isHunting() {
      return this.entityData.get(DATA_HUNTING);
   }

   public int getAttackAnimationTick() {
      return this.attackAnimationTick;
   }

   @Override
   public ItemStack getBucketItemStack() {
      return new ItemStack(ItemsRegistry.corruptedGarBucket.get());
   }

   @Override
   protected SoundEvent getAmbientSound() {
      return SoundEvents.COD_AMBIENT;
   }

   @Override
   protected SoundEvent getDeathSound() {
      return SoundEvents.COD_DEATH;
   }

   @Override
   protected SoundEvent getHurtSound(DamageSource pDamageSource) {
      return SoundEvents.COD_HURT;
   }

   @Override
   protected SoundEvent getFlopSound() {
      return SoundEvents.COD_FLOP;
   }

   public enum Pattern implements StringRepresentable {
      PATTERN_1(0, "pattern_1", Valoria.loc("textures/entity/fish/corrupted_gar_pattern_1.png")),
      PATTERN_2(1, "pattern_2", Valoria.loc("textures/entity/fish/corrupted_gar_pattern_2.png")),
      PATTERN_3(2, "pattern_3", Valoria.loc("textures/entity/fish/corrupted_gar_pattern_3.png")),
      PATTERN_4(3, "pattern_4", Valoria.loc("textures/entity/fish/corrupted_gar_pattern_4.png")),
      PATTERN_5(4, "pattern_5", Valoria.loc("textures/entity/fish/corrupted_gar_pattern_5.png"));

      private static final IntFunction<Pattern> BY_ID = ByIdMap.continuous(Pattern::getId, values(), ByIdMap.OutOfBoundsStrategy.ZERO);
      private final int id;
      private final String name;
      private final ResourceLocation texture;

      Pattern(int pId, String pName, ResourceLocation pTexture) {
         this.id = pId;
         this.name = pName;
         this.texture = pTexture;
      }

      public int getId() {
         return this.id;
      }

      public ResourceLocation texture() {
         return this.texture;
      }

      @Override
      public String getSerializedName() {
         return this.name;
      }

      public static Pattern byId(int pId) {
         return BY_ID.apply(pId);
      }
   }
}
