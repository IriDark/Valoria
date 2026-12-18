package com.idark.valoria.registries.block.types;

import com.idark.valoria.core.capability.*;
import com.idark.valoria.registries.*;
import com.idark.valoria.util.*;
import net.minecraft.advancements.*;
import net.minecraft.core.*;
import net.minecraft.core.registries.*;
import net.minecraft.resources.*;
import net.minecraft.server.level.*;
import net.minecraft.sounds.*;
import net.minecraft.util.*;
import net.minecraft.world.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.item.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.level.block.state.properties.*;
import net.minecraft.world.level.gameevent.*;
import net.minecraft.world.level.pathfinder.*;
import net.minecraft.world.phys.*;
import pro.komaru.tridot.client.gfx.*;
import pro.komaru.tridot.client.gfx.particle.*;
import pro.komaru.tridot.client.gfx.particle.data.*;
import pro.komaru.tridot.client.render.*;
import pro.komaru.tridot.util.*;
import pro.komaru.tridot.util.math.*;

import javax.annotation.*;
import java.util.*;

public class CleansingAnchorBlock extends Block{
   public static final IntegerProperty CHARGE = BlockStateProperties.RESPAWN_ANCHOR_CHARGES;
   public static final Col from = Col.fromHex("4c8eb0");
   public static final Col to = Col.fromHex("442b64");
   public CleansingAnchorBlock(BlockBehaviour.Properties pProperties) {
      super(pProperties);
      this.registerDefaultState(this.stateDefinition.any().setValue(CHARGE, 0));
   }

   @Override
   protected InteractionResult useWithoutItem(BlockState pState, Level pLevel, BlockPos pPos, Player pPlayer, BlockHitResult pHit) {
      return interact(pState, pLevel, pPos, pPlayer, InteractionHand.MAIN_HAND);
   }

   @Override
   protected ItemInteractionResult useItemOn(ItemStack pStack, BlockState pState, Level pLevel, BlockPos pPos, Player pPlayer, InteractionHand pHand, BlockHitResult pHit) {
      return BlockInteraction.toItemResult(interact(pState, pLevel, pPos, pPlayer, pHand));
   }

   private InteractionResult interact(BlockState pState, Level pLevel, BlockPos pPos, Player pPlayer, InteractionHand pHand) {
      ItemStack itemstack = pPlayer.getItemInHand(pHand);
      if (pHand == InteractionHand.MAIN_HAND && !isCleansingFuel(itemstack) && isCleansingFuel(pPlayer.getItemInHand(InteractionHand.OFF_HAND))) {
         return InteractionResult.PASS;
      } else if (isCleansingFuel(itemstack) && canBeCharged(pState)) {
         charge(pPlayer, pLevel, pPos, pState);
         if (!pPlayer.getAbilities().instabuild) {
            itemstack.shrink(1);
         }

         return InteractionResult.sidedSuccess(pLevel.isClientSide);
      } else if (pState.getValue(CHARGE) == 0) {
         return InteractionResult.PASS;
      } else {
         if (!pLevel.isClientSide) {
            ServerPlayer serverplayer = (ServerPlayer)pPlayer;
            if (itemstack.is(ItemsRegistry.rot.get())) {
               ResourceLocation originalLoc = itemstack.get(DataComponentsRegistry.ORIGINAL_ITEM);
               Optional<Item> itemOpt = originalLoc == null ? Optional.empty() : BuiltInRegistries.ITEM.getOptional(originalLoc);
               if (itemOpt.isPresent() && itemOpt.get() != Items.AIR) {
                  int remaining = itemstack.getCount();
                  if (!serverplayer.getAbilities().instabuild) {
                     itemstack.shrink(remaining);
                  }

                  Item originalItem = itemOpt.get();
                  int maxStack = Math.max(1, new ItemStack(originalItem).getMaxStackSize());
                  if (remaining <= maxStack && pPlayer.getItemInHand(pHand).isEmpty()) {
                     pPlayer.setItemInHand(pHand, new ItemStack(originalItem, remaining));
                  } else {
                     while (remaining > 0) {
                        int stackCount = Math.min(remaining, maxStack);
                        ItemStack purified = new ItemStack(originalItem, stackCount);
                        if (!serverplayer.getInventory().add(purified)) {
                           serverplayer.drop(purified, false);
                        }

                        remaining -= stackCount;
                     }
                  }

                  dischargeWithSound(serverplayer, pLevel, pPos, pState);
                  return InteractionResult.SUCCESS;
               }

               return InteractionResult.PASS;
            }

            INihilityLevel.of(serverplayer).ifPresent(nihilityLevel -> {
               if (nihilityLevel.getAmount() <= 0) return;

               nihilityLevel.decrease(serverplayer, nihilityLevel.getMaxAmount(serverplayer));
               dischargeWithSound(serverplayer, pLevel, pPos, pState);
            });

            return InteractionResult.SUCCESS;
         }

         return InteractionResult.CONSUME;
      }
   }

   private static void dischargeWithSound(ServerPlayer player, Level level, BlockPos pos, BlockState state) {
      discharge(player, level, pos, state);
      level.playSound(null, pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D, SoundEvents.RESPAWN_ANCHOR_SET_SPAWN, SoundSource.BLOCKS, 1.0F, 1.0F);
   }

   private static boolean isCleansingFuel(ItemStack pStack) {
      return pStack.is(ItemsRegistry.cleansingOrb.get());
   }

   private static boolean canBeCharged(BlockState pState) {
      return pState.getValue(CHARGE) < 4;
   }

   public static void charge(@Nullable Entity pEntity, Level pLevel, BlockPos pPos, BlockState pState) {
      BlockState blockstate = pState.setValue(CHARGE, pState.getValue(CHARGE) + 1);
      pLevel.setBlock(pPos, blockstate, 3);
      pLevel.gameEvent(GameEvent.BLOCK_CHANGE, pPos, GameEvent.Context.of(pEntity, blockstate));
      pLevel.playSound(null, (double)pPos.getX() + 0.5D, (double)pPos.getY() + 0.5D, (double)pPos.getZ() + 0.5D, SoundEvents.RESPAWN_ANCHOR_CHARGE, SoundSource.BLOCKS, 1.0F, 1.0F);
      if (blockstate.getValue(CHARGE) >= 4 && pEntity instanceof ServerPlayer sp) {
         CriteriaTriggers.ITEM_USED_ON_BLOCK.trigger(sp, pPos, new ItemStack(ItemsRegistry.cleansingOrb.get()));
      }
   }

   public static void discharge(@Nullable Entity pEntity, Level pLevel, BlockPos pPos, BlockState pState) {
      BlockState blockstate = pState.setValue(CHARGE, pState.getValue(CHARGE) - 1);
      pLevel.setBlock(pPos, blockstate, 3);
      pLevel.gameEvent(GameEvent.BLOCK_CHANGE, pPos, GameEvent.Context.of(pEntity, blockstate));
      pLevel.playSound(null, (double)pPos.getX() + 0.5D, (double)pPos.getY() + 0.5D, (double)pPos.getZ() + 0.5D, SoundEvents.RESPAWN_ANCHOR_DEPLETE.value(), SoundSource.BLOCKS, 1.0F, 1.0F);
   }

   /**
    * Called periodically clientside on blocks near the player to show effects (like furnace fire particles).
    */
   public void animateTick(BlockState pState, Level pLevel, BlockPos pPos, RandomSource pRandom) {
      if (pState.getValue(CHARGE) != 0) {
         if (pRandom.nextInt(100) == 0) {
            pLevel.playSound(null, (double)pPos.getX() + 0.5D, (double)pPos.getY() + 0.5D, (double)pPos.getZ() + 0.5D, SoundEvents.RESPAWN_ANCHOR_AMBIENT, SoundSource.BLOCKS, 1.0F, 1.0F);
         }

         double d0 = (double)pPos.getX() + 0.5D + (0.5D - pRandom.nextDouble());
         double d1 = (double)pPos.getY() + 1.0D;
         double d2 = (double)pPos.getZ() + 0.5D + (0.5D - pRandom.nextDouble());
         double d3 = (double)pRandom.nextFloat() * 0.04D;
         ParticleBuilder.create(TridotParticles.SQUARE).setRenderType(TridotRenderTypes.TRANSLUCENT_PARTICLE)
         .setFriction(0.9f)
         .setLifetime(25)
         .setColorData(ColorParticleData.create(from, to).build())
         .setTransparencyData(GenericParticleData.create(1, 0).setEasing(Interp.pow2In).build())
         .setScaleData(GenericParticleData.create(0.05f, 0).setEasing(Interp.pow2In).build())
         .setVelocity(0, d3, 0)
         .spawn(pLevel, d0, d1, d2);
      }
   }

   protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> pBuilder) {
      pBuilder.add(CHARGE);
   }

   /**
    * @deprecated call via {@link
    * net.minecraft.world.level.block.state.BlockBehaviour.BlockStateBase#hasAnalogOutputSignal} whenever possible.
    * Implementing/overriding is fine.
    */
   public boolean hasAnalogOutputSignal(BlockState pState) {
      return true;
   }

   public static int getScaledChargeLevel(BlockState pState, int pScale) {
      return Mth.floor((float)(pState.getValue(CHARGE)) / 4.0F * (float)pScale);
   }

   /**
    * Returns the analog signal this block emits. This is the signal a comparator can read from it.
    * 
    * @deprecated call via {@link
    * net.minecraft.world.level.block.state.BlockBehaviour.BlockStateBase#getAnalogOutputSignal} whenever possible.
    * Implementing/overriding is fine.
    */
   public int getAnalogOutputSignal(BlockState pBlockState, Level pLevel, BlockPos pPos) {
      return getScaledChargeLevel(pBlockState, 15);
   }

   @Override
   protected boolean isPathfindable(BlockState pState, PathComputationType pType) {
      return false;
   }
}