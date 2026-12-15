package com.idark.valoria.registries.item.types.curio.charm;

import com.google.common.collect.*;
import com.idark.valoria.core.interfaces.*;
import com.idark.valoria.registries.*;
import com.idark.valoria.registries.item.types.curio.*;
import net.minecraft.core.particles.*;
import net.minecraft.network.chat.*;
import net.minecraft.server.level.*;
import net.minecraft.sounds.*;
import net.minecraft.tags.*;
import net.minecraft.world.damagesource.*;
import net.minecraft.world.effect.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.*;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.item.*;
import net.minecraft.world.level.*;
import net.minecraftforge.api.distmarker.*;
import net.minecraftforge.common.*;
import pro.komaru.tridot.api.*;
import top.theillusivec4.curios.api.*;

import java.util.*;

public class GolemCoreItem extends ValoriaCurioItem implements CurioOnAttackItem {
    public enum Type{
        NATURE(EffectApplier.of(MobEffects.POISON, 100).withChance(0.15f)),
        RIVER(EffectApplier.of(EffectsRegistry.DEPTH_PRESSURE.get(), 100).withChance(0.15f)),
        MAGMATIC(),
        ELEMENTAL(EffectApplier.of(MobEffects.POISON, 100).withChance(0.15f), EffectApplier.of(EffectsRegistry.DEPTH_PRESSURE.get(), 100).withChance(0.15f));

        private final ImmutableList<EffectApplier> appliers;
        Type(EffectApplier... appliers) {
            this.appliers = ImmutableList.copyOf(appliers);
        }

        public ImmutableList<EffectApplier> getAppliers(){
            return appliers;
        }
    }

    private final Type type;
    public GolemCoreItem(Type type, Properties properties) {
        super(properties);
        this.type = type;
    }

    public Type getType() {
        return this.type;
    }

    @Override
    public Multimap<Attribute, AttributeModifier> getAttributeModifiers(SlotContext slotContext, UUID uuid, ItemStack stack) {
        Multimap<Attribute, AttributeModifier> modifiers = LinkedHashMultimap.create();
        switch (this.type) {
            case NATURE -> {
                modifiers.put(AttributeReg.NATURE_RESISTANCE.get(), new AttributeModifier(
                        uuid, "Golem core nature resistance", 25.0D, Operation.ADDITION));
                modifiers.put(AttributeReg.INFERNAL_RESISTANCE.get(), new AttributeModifier(
                        new UUID(uuid.getMostSignificantBits() + 1L, uuid.getLeastSignificantBits()),
                        "Golem core fire weakness", -15.0D, Operation.ADDITION));
                modifiers.put(Attributes.KNOCKBACK_RESISTANCE, new AttributeModifier(
                        new UUID(uuid.getMostSignificantBits() + 2L, uuid.getLeastSignificantBits()),
                        "Golem core knockback resistance", 0.15D, Operation.ADDITION));
            }
            case RIVER -> {
                modifiers.put(AttributeReg.DEPTH_RESISTANCE.get(), new AttributeModifier(
                        uuid, "Golem core depth resistance", 25.0D, Operation.ADDITION));
                modifiers.put(AttributeReg.INFERNAL_RESISTANCE.get(), new AttributeModifier(
                        new UUID(uuid.getMostSignificantBits() + 1L, uuid.getLeastSignificantBits()),
                        "Golem core fire weakness", -15.0D, Operation.ADDITION));
                modifiers.put(Attributes.KNOCKBACK_RESISTANCE, new AttributeModifier(
                        new UUID(uuid.getMostSignificantBits() + 2L, uuid.getLeastSignificantBits()),
                        "Golem core knockback resistance", 0.15D, Operation.ADDITION));
                modifiers.put(ForgeMod.SWIM_SPEED.get(), new AttributeModifier(
                        new UUID(uuid.getMostSignificantBits() + 3L, uuid.getLeastSignificantBits()),
                        "Golem core swim speed", 0.05D, Operation.MULTIPLY_TOTAL));
            }
            case MAGMATIC -> {
                modifiers.put(AttributeReg.INFERNAL_RESISTANCE.get(), new AttributeModifier(
                        uuid, "Golem core infernal resistance", 25.0D, Operation.ADDITION));
                modifiers.put(AttributeReg.DEPTH_RESISTANCE.get(), new AttributeModifier(
                        new UUID(uuid.getMostSignificantBits() + 1L, uuid.getLeastSignificantBits()),
                        "Golem core water weakness", -15.0D, Operation.ADDITION));
                modifiers.put(Attributes.KNOCKBACK_RESISTANCE, new AttributeModifier(
                        new UUID(uuid.getMostSignificantBits() + 2L, uuid.getLeastSignificantBits()),
                        "Golem core knockback resistance", 0.15D, Operation.ADDITION));
            }
            case ELEMENTAL -> {
                modifiers.put(AttributeReg.NATURE_RESISTANCE.get(), new AttributeModifier(
                        uuid, "Elemental core nature resistance", 25.0D, Operation.ADDITION));
                modifiers.put(AttributeReg.DEPTH_RESISTANCE.get(), new AttributeModifier(
                        new UUID(uuid.getMostSignificantBits() + 1L, uuid.getLeastSignificantBits()),
                        "Elemental core depth resistance", 25.0D, Operation.ADDITION));
                modifiers.put(AttributeReg.INFERNAL_RESISTANCE.get(), new AttributeModifier(
                        new UUID(uuid.getMostSignificantBits() + 2L, uuid.getLeastSignificantBits()),
                        "Elemental core infernal resistance", 25.0D, Operation.ADDITION));
                modifiers.put(AttributeReg.ELEMENTAL_RESISTANCE.get(), new AttributeModifier(
                        new UUID(uuid.getMostSignificantBits() + 3L, uuid.getLeastSignificantBits()),
                        "Elemental core elemental resistance", 25.0D, Operation.ADDITION));
                modifiers.put(Attributes.KNOCKBACK_RESISTANCE, new AttributeModifier(
                        new UUID(uuid.getMostSignificantBits() + 4L, uuid.getLeastSignificantBits()),
                        "Elemental core knockback resistance", 0.35D, Operation.ADDITION));
                modifiers.put(Attributes.ARMOR_TOUGHNESS, new AttributeModifier(
                        new UUID(uuid.getMostSignificantBits() + 5L, uuid.getLeastSignificantBits()),
                        "Elemental core toughness", 2.0D, Operation.ADDITION));
            }
        }

        return modifiers;
    }

    @Override
    public void onAttack(ItemStack stack, LivingEntity target, DamageSource source, float damage) {
        if (target.level().isClientSide() || !(target.level() instanceof ServerLevel serverLevel)) return;
        if (target == source.getEntity()) return;
        if (source.is(DamageTypes.THORNS) || source.is(DamageTypeTags.IS_FIRE)) return;
        if (source.getDirectEntity() instanceof Player player && player.getAttackStrengthScale(0.5F) <= 0.75F) return;

        Utils.Entities.apply(target, this.type.getAppliers());
    }

    @Override
    public void onHurt(ItemStack stack, LivingEntity target, DamageSource source, float damage) {
        super.onHurt(stack, target, source, damage);
        if (target.level().isClientSide() || !(target.level() instanceof ServerLevel serverLevel)) return;

        Entity directAttacker = source.getEntity();
        if (!(directAttacker instanceof LivingEntity attacker) || attacker == target) return;

        if (this.type == Type.MAGMATIC || this.type == Type.ELEMENTAL) {
            attacker.setSecondsOnFire(4);
            attacker.hurt(target.damageSources().inFire(), 2.5F);
            serverLevel.sendParticles(ParticleTypes.FLAME, attacker.getX(), attacker.getY(0.5), attacker.getZ(), 12, 0.25, 0.25, 0.25, 0.05);
            serverLevel.playSound(null, target.getX(), target.getY(), target.getZ(), SoundEvents.FIRECHARGE_USE, SoundSource.PLAYERS, 0.6F, 1.2F);
        }

        if (this.type == Type.RIVER || this.type == Type.ELEMENTAL) {
            double dx = target.getX() - attacker.getX();
            double dz = target.getZ() - attacker.getZ();
            attacker.knockback(0.8D, dx, dz);
            attacker.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 80, 0));
            serverLevel.sendParticles(ParticleTypes.SPLASH, attacker.getX(), attacker.getY(0.5), attacker.getZ(), 16, 0.3, 0.3, 0.3, 0.1);
            serverLevel.playSound(null, target.getX(), target.getY(), target.getZ(), SoundEvents.GENERIC_SPLASH, SoundSource.PLAYERS, 0.7F, 1.0F);
        }

        if (this.type == Type.NATURE || this.type == Type.ELEMENTAL) {
            attacker.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 80, 1));
            attacker.hurt(target.damageSources().thorns(target), 2.5F);
            serverLevel.sendParticles(ParticleTypes.COMPOSTER, attacker.getX(), attacker.getY(0.5), attacker.getZ(), 10, 0.2, 0.2, 0.2, 0.05);
            serverLevel.playSound(null, target.getX(), target.getY(), target.getZ(), SoundEvents.THORNS_HIT, SoundSource.PLAYERS, 0.6F, 1.0F);
        }
    }

    @OnlyIn(Dist.CLIENT)
    @Override
    public void appendHoverText(ItemStack stack, Level world, List<Component> tooltip, TooltipFlag flags) {
        super.appendHoverText(stack, world, tooltip, flags);
        Utils.Items.effectTargetTooltip(type.getAppliers(), tooltip, 1);
    }
}
