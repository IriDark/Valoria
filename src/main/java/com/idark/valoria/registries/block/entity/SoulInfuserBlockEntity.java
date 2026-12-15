package com.idark.valoria.registries.block.entity;

import com.idark.valoria.client.ui.menus.*;
import com.idark.valoria.registries.*;
import com.idark.valoria.registries.item.*;
import com.idark.valoria.registries.item.recipe.*;
import com.idark.valoria.util.*;
import net.minecraft.core.*;
import net.minecraft.core.particles.*;
import net.minecraft.nbt.*;
import net.minecraft.network.*;
import net.minecraft.network.chat.*;
import net.minecraft.network.protocol.game.*;
import net.minecraft.world.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.entity.*;
import net.minecraft.world.level.block.state.*;
import net.minecraftforge.api.distmarker.*;
import net.minecraftforge.common.capabilities.*;
import net.minecraftforge.common.util.*;
import net.minecraftforge.items.*;
import net.minecraftforge.items.wrapper.*;
import org.jetbrains.annotations.*;
import org.jetbrains.annotations.Nullable;
import pro.komaru.tridot.client.*;
import pro.komaru.tridot.client.gfx.*;
import pro.komaru.tridot.client.gfx.particle.*;
import pro.komaru.tridot.client.gfx.particle.data.*;
import pro.komaru.tridot.common.registry.block.entity.*;

import javax.annotation.*;
import java.util.*;

public class SoulInfuserBlockEntity extends BlockEntity implements MenuProvider, TickableBlockEntity{
    public final ItemStackHandler itemHandler = createHandler(2);
    public final LazyOptional<IItemHandler> handler = LazyOptional.of(() -> itemHandler);
    public final ItemStackHandler itemOutputHandler = createHandler(1);
    public final LazyOptional<IItemHandler> outputHandler = LazyOptional.of(() -> itemOutputHandler);
    public final LazyOptional<IItemHandler> combinedHandler = LazyOptional.of(() -> new CombinedInvWrapper(itemHandler, itemOutputHandler));
    public int progress = 0;
    public int progressMax = 0;
    public boolean startCraft = false;

    public SoulInfuserBlockEntity(BlockEntityType<?> pType, BlockPos pPos, BlockState pBlockState){
        super(pType, pPos, pBlockState);
    }

    public SoulInfuserBlockEntity(BlockPos pos, BlockState state){
        this(BlockEntitiesRegistry.SOUL_INFUSER_BLOCK_ENTITY.get(), pos, state);
    }

    private ItemStackHandler createHandler(int size){
        return new ItemStackHandler(size){
            @Override
            protected void onContentsChanged(int slot){
                setChanged();
            }

            @Override
            public boolean isItemValid(int slot, @Nonnull ItemStack stack){
                return true;
            }

            @Override
            public int getSlotLimit(int slot){
                return 64;
            }

            @Nonnull
            @Override
            public ItemStack insertItem(int slot, @Nonnull ItemStack stack, boolean simulate){
                if(!isItemValid(slot, stack)){
                    return stack;
                }

                return super.insertItem(slot, stack, simulate);
            }
        };
    }

    @Nonnull
    @Override
    public <T> LazyOptional<T> getCapability(@Nonnull Capability<T> cap, @Nullable Direction side){
        if(cap == ForgeCapabilities.ITEM_HANDLER){
            if(side == null){
                return combinedHandler.cast();
            }

            if (side == Direction.DOWN) return outputHandler.cast();
            else return handler.cast();
        }

        return super.getCapability(cap, side);
    }

    @Override
    public void invalidateCaps(){
        super.invalidateCaps();
        handler.invalidate();
        outputHandler.invalidate();
        combinedHandler.invalidate();
    }

    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket(){
        return ClientboundBlockEntityDataPacket.create(this, BlockEntity::getUpdateTag);
    }

    @Override
    public void tick() {
        if (this.level == null) return;
        Optional<SoulInfuserRecipe> recipeOpt = getCurrentRecipe();
        if (recipeOpt.isEmpty()) {
            this.resetProgress();
            return;
        }

        SoulInfuserRecipe recipe = recipeOpt.get();
        ItemStack input = this.itemHandler.getStackInSlot(0);
        ItemStack soulCollector = this.itemHandler.getStackInSlot(1);
        if (this.canCraft(recipe) && this.hasEnoughSouls(recipe, input, soulCollector)){
            if(level.isClientSide && progressMax > 0){
                double targetX = 0.5;
                double targetY = 1.75;
                double targetZ = 0.5;
                double angle = (ClientTick.partialTicks + progress * Math.PI) * 0.4925;
                double y = angle * 0.00125;
                for(int a = 0; a < 3; a++){
                    double radius = 1 * (1 - ((double)progress / progressMax)) * (1 - ((double)a * 2.5f));
                    double x = Math.cos(angle) * radius;
                    double z = Math.sin(angle) * radius;

                    double dx = targetX - x;
                    double dy = targetY - y;
                    double dz = targetZ - z;

                    double speed = 0.05;
                    double motionX = dx * speed;
                    double motionY = dy * speed;
                    double motionZ = dz * speed;

                    ParticleBuilder.create(TridotParticles.WISP)
                    .setColorData(ColorParticleData.create(Pal.crystalBlue, Pal.softBlue).build())
                    .setTransparencyData(GenericParticleData.create(0, 0.21f, 0f).build())
                    .setScaleData(GenericParticleData.create(((float)a * 0.125f), 0.1f, 0).build())
                    .setLifetime(25)
                    .setVelocity(motionX, motionY, motionZ)
                    .spawn(this.level, (this.worldPosition.getX() + targetX) + x, (this.worldPosition.getY() + y), (this.worldPosition.getZ() + targetZ) + z);
                }

                ParticleBuilder.create(TridotParticles.WISP)
                .setColorData(ColorParticleData.create(Pal.crystalBlue, Pal.softBlue).build())
                .setTransparencyData(GenericParticleData.create(0, 0.15f, 0f).build())
                .setScaleData(GenericParticleData.create(1, 0.1f, 0).build())
                .setLifetime(10)
                .spawn(this.level, (this.worldPosition.getX() + targetX), (this.worldPosition.getY() + targetY), (this.worldPosition.getZ() + targetZ));
            }

            if(!level.isClientSide){
                this.setMaxProgress(recipe, input, soulCollector);
                this.increaseCraftingProgress();
                this.setChanged();
                if(this.hasProgressFinished()){
                    this.craftItem(recipe);
                    this.resetProgress();
                }
            }
        } else resetProgress();
    }

    private boolean canCraft(SoulInfuserRecipe recipe) {
        ItemStack recipeOutput = recipe.assemble(this.itemHandler, this.level.registryAccess());
        ItemStack outputSlot = this.itemOutputHandler.getStackInSlot(0);

        if (outputSlot.isEmpty()) return true;
        if (!ItemStack.isSameItem(outputSlot, recipeOutput)) return false;
        if (!ItemStack.isSameItemSameTags(outputSlot, recipeOutput)) return false;
        return outputSlot.getCount() + recipeOutput.getCount() <= outputSlot.getMaxStackSize();
    }

    private boolean hasEnoughSouls(SoulInfuserRecipe recipe, ItemStack input, ItemStack soulCollector) {
        int available = this.getSouls(soulCollector);
        if (input.getItem() instanceof ISoulItem) {
            return available > 0 && this.getSouls(input) < this.getMaxSouls(input);
        }

        return available >= recipe.getSouls(input);
    }

    private int getSoulsToConsume(SoulInfuserRecipe recipe, ItemStack input, ItemStack soulCollector) {
        if (input.getItem() instanceof ISoulItem) {
            int missing = Math.max(0, this.getMaxSouls(input) - this.getSouls(input));
            return Math.min(this.getSouls(soulCollector), missing);
        }

        return recipe.getSouls(input);
    }

    private int getTargetTime(SoulInfuserRecipe recipe, ItemStack input, ItemStack soulCollector) {
        if (input.getItem() instanceof ISoulItem soulItem) {
            int transferred = getSoulsToConsume(recipe, input, soulCollector);
            return Math.max(20, Math.round((float) recipe.getTime() * transferred / Math.max(1, soulItem.getMaxSouls())));
        }

        return recipe.getTime();
    }

    //todo
    @OnlyIn(Dist.CLIENT)
    public void playSound(){
//        SoundManager soundManager = Minecraft.getInstance().getSoundManager();
//        if(getCurrentRecipe().isPresent() && ValoriaClient.MANIPULATOR_LOOP != null && soundManager.isActive(ValoriaClient.MANIPULATOR_LOOP)){
//            return;
//        }
//
//        if(getCurrentRecipe().isPresent() && progress > 0){
//            ValoriaClient.MANIPULATOR_LOOP = ElementalManipulatorSoundInstance.getSound(this);
//            soundManager.play(ValoriaClient.MANIPULATOR_LOOP);
//            if(!soundManager.isActive(ValoriaClient.MANIPULATOR_LOOP)){
//                ValoriaClient.MANIPULATOR_LOOP = null;
//            }
//        }else{
//            if(soundManager.isActive(ValoriaClient.MANIPULATOR_LOOP) && ValoriaClient.MANIPULATOR_LOOP != null){
//                ValoriaClient.MANIPULATOR_LOOP.stopSound();
//            }
//
//            ValoriaClient.MANIPULATOR_LOOP = null;
//        }
    }

    public Optional<SoulInfuserRecipe> getCurrentRecipe(){
        SimpleContainer inventory = new SimpleContainer(itemHandler.getSlots());
        for(int i = 0; i < itemHandler.getSlots(); i++){
            inventory.setItem(i, itemHandler.getStackInSlot(i));
        }

        return this.level.getRecipeManager().getRecipeFor(SoulInfuserRecipe.Type.INSTANCE, inventory, level);
    }

    private void craftItem(SoulInfuserRecipe recipe) {
        if(level instanceof net.minecraft.server.level.ServerLevel serverLevel){
            serverLevel.sendParticles(ParticleTypes.POOF, this.worldPosition.getX() + 0.5, this.worldPosition.getY() + 1.55, this.worldPosition.getZ() + 0.5, 8, 0.05, 0.05, 0.05, 0.05);
        }

        ItemStack infusableItem = this.itemHandler.getStackInSlot(0);
        ItemStack soulCollector = this.itemHandler.getStackInSlot(1);

        int soulsToConsume = this.getSoulsToConsume(recipe, infusableItem, soulCollector);
        ItemStack recipeResult = recipe.assemble(this.itemHandler, this.level.registryAccess());
        this.consumeSouls(soulCollector, soulsToConsume);

        ItemStack outputSlot = this.itemOutputHandler.getStackInSlot(0);
        if (outputSlot.isEmpty()) this.itemOutputHandler.setStackInSlot(0, recipeResult);
        else outputSlot.grow(recipeResult.getCount());

        if(getSouls(soulCollector) == 0){
            this.itemHandler.setStackInSlot(1, ItemsRegistry.soulCollectorEmpty.get().getDefaultInstance());
        }else{
            this.itemHandler.setStackInSlot(1, soulCollector);
        }

        this.itemHandler.extractItem(0, 1, false);
    }

    private boolean hasProgressFinished() {
        return this.progress >= this.progressMax;
    }

    private void increaseCraftingProgress(){
        startCraft = true;
        if(progress < progressMax){
            progress++;
        }
    }

    private void setMaxProgress(SoulInfuserRecipe recipe, ItemStack input, ItemStack soulCollector){
        int targetTime = getTargetTime(recipe, input, soulCollector);
        if(progressMax != targetTime){
            progress = 0;
            progressMax = targetTime;
        }
    }

    private void resetProgress() {
        if (this.progress != 0 || this.startCraft) {
            this.progress = 0;
            this.progressMax = 0;
            this.startCraft = false;
            this.setChanged();
        }
    }

    public int getMaxSouls(ItemStack stack){
        if(stack.getItem() instanceof ISoulItem soulItem){
            return soulItem.getMaxSouls();
        }

        return 0;
    }

    public int getSouls(ItemStack stack){
        if(stack.getItem() instanceof ISoulItem soulItem){
            return soulItem.getCurrentSouls(stack);
        }

        return 0;
    }

    public void setSouls(ItemStack stack, int souls){
        if(stack.getItem() instanceof ISoulItem soulItem){
            soulItem.setSouls(souls, stack);
        }
    }

    public void consumeSouls(ItemStack stack, int souls){
        if(stack.getItem() instanceof ISoulItem soulItem){
            soulItem.consumeSouls(souls, stack);
        }
    }

    @Override
    public void saveAdditional(CompoundTag pTag){
        pTag.put("inv", itemHandler.serializeNBT());
        pTag.put("output", itemOutputHandler.serializeNBT());
        pTag.putInt("progress", progress);
        pTag.putInt("progressMax", progressMax);
        super.saveAdditional(pTag);
    }

    @Override
    public void load(@NotNull CompoundTag pTag){
        super.load(pTag);
        itemHandler.deserializeNBT(pTag.getCompound("inv"));
        itemOutputHandler.deserializeNBT(pTag.getCompound("output"));
        progress = pTag.getInt("progress");
        progressMax = pTag.getInt("progressMax");
    }

    @Override
    public void onDataPacket(Connection net, ClientboundBlockEntityDataPacket pkt){
        super.onDataPacket(net, pkt);
        handleUpdateTag(pkt.getTag());
    }

    @NotNull
    @Override
    public final CompoundTag getUpdateTag(){
        var tag = new CompoundTag();
        saveAdditional(tag);
        return tag;
    }

    @Override
    public void setChanged(){
        super.setChanged();
        if(level != null && !level.isClientSide){
            ValoriaUtils.SUpdateTileEntityPacket(this);
        }
    }

    @Override
    public @NotNull Component getDisplayName(){
        return Component.translatable("menu.valoria.soul_infuser");
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int pContainerId, Inventory pPlayerInventory, Player pPlayer){
        return new SoulInfuserMenu(pContainerId, this.level, this.getBlockPos(), pPlayerInventory, pPlayer);
    }
}

