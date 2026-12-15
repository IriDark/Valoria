package com.idark.valoria.registries.item.types.curio;

import com.google.common.collect.*;
import com.idark.valoria.*;
import com.idark.valoria.core.capability.*;
import com.idark.valoria.registries.*;
import com.idark.valoria.registries.item.*;
import com.idark.valoria.registries.level.*;
import net.minecraft.*;
import net.minecraft.nbt.*;
import net.minecraft.network.chat.*;
import net.minecraft.world.*;
import net.minecraft.world.damagesource.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.item.*;
import net.minecraft.world.level.*;
import pro.komaru.tridot.util.*;
import top.theillusivec4.curios.api.*;

import java.util.*;

public class VoidCrystalItem extends ValoriaCurioItem implements ISoulItem{
    public static final int MAX_SOULS = 25;
    private static final String NEXT_DRAIN_TAG = "NextSoulDrain";

    public VoidCrystalItem(Properties pProperties){
        super(pProperties);
    }

    @Override
    public ItemStack getDefaultInstance(){
        return setSoulItem(super.getDefaultInstance());
    }

    @Override
    public Multimap<Attribute, AttributeModifier> getAttributeModifiers(SlotContext slotContext, UUID uuid, ItemStack stack){
        Multimap<Attribute, AttributeModifier> atts = LinkedHashMultimap.create();
        if (getCurrentSouls(stack) > 0) {
            atts.put(AttributeReg.NIHILITY_RESISTANCE.get(), new AttributeModifier(uuid, "bonus", 35, AttributeModifier.Operation.ADDITION));
        }

        return atts;
    }

    @Override
    public void curioTick(SlotContext slotContext, ItemStack stack){
        super.curioTick(slotContext, stack);
        if(!(slotContext.entity() instanceof Player player) || player.level().isClientSide()) return;
        if(player.isCreative() || player.isSpectator() || getCurrentSouls(stack) <= 0) return;
        if(player.tickCount % 20 != 0) return;

        player.getCapability(INihilityLevel.INSTANCE).ifPresent(nihilityLevel -> {
            Level level = player.level();
            boolean inValoria = level.dimension() == LevelGen.VALORIA_KEY
                    && level.getDifficulty() != Difficulty.PEACEFUL
                    && !player.hasEffect(EffectsRegistry.NIHILITY_PROTECTION.get());
            if(!inValoria && nihilityLevel.getAmount() <= 0) return;

            long gameTime = level.getGameTime();
            CompoundTag tag = stack.getOrCreateTag();
            long nextDrain = tag.getLong(NEXT_DRAIN_TAG);
            if(nextDrain <= 0 || nextDrain - gameTime > 300){
                tag.putLong(NEXT_DRAIN_TAG, gameTime + Tmp.rnd.nextInt(200, 301));
                return;
            }

            if(gameTime >= nextDrain){
                consumeSouls(1, stack);
                if(getCurrentSouls(stack) > 0){
                    tag.putLong(NEXT_DRAIN_TAG, gameTime + Tmp.rnd.nextInt(200, 301));
                }else{
                    tag.remove(NEXT_DRAIN_TAG);
                }
            }
        });
    }

    @Override
    public void onHurt(ItemStack stack, LivingEntity target, DamageSource source, float damage){
        // Uses souls instead of durability
    }

    @Override
    public void appendHoverText(ItemStack stack, Level world, List<Component> tooltip, TooltipFlag flags){
        tooltip.add(Component.translatable("tooltip.valoria.souls", getCurrentSouls(stack)).append(" / ").append(String.valueOf(getMaxSouls())).withStyle(ChatFormatting.GRAY).append("\uE253").withStyle(style -> style.withFont(Valoria.FONT)));
        super.appendHoverText(stack, world, tooltip, flags);
    }

    public boolean isBarVisible(ItemStack pStack){
        return barVisible(pStack);
    }

    public int getBarWidth(ItemStack pStack){
        return barWidth(pStack);
    }

    public int getBarColor(ItemStack pStack){
        return barColor();
    }

    @Override
    public int getBaseSouls(){
        return 0;
    }

    @Override
    public int getMaxSouls(){
        return MAX_SOULS;
    }
}
