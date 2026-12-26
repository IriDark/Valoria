package com.idark.valoria.registries;

import com.idark.valoria.*;
import com.idark.valoria.registries.entity.*;
import com.idark.valoria.registries.entity.living.*;
import com.idark.valoria.registries.entity.living.boss.*;
import com.idark.valoria.registries.entity.living.boss.dryador.*;
import com.idark.valoria.registries.entity.living.boss.firron.*;
import com.idark.valoria.registries.entity.living.decoration.*;
import com.idark.valoria.registries.entity.living.elemental.*;
import com.idark.valoria.registries.entity.living.fish.*;
import com.idark.valoria.registries.entity.living.minions.*;
import com.idark.valoria.registries.entity.projectile.*;
import net.minecraft.core.registries.*;
import net.minecraft.world.entity.*;
import net.neoforged.bus.api.*;
import net.neoforged.neoforge.registries.*;
import pro.komaru.tridot.common.registry.entity.misc.*;

public class EntityTypeRegistry{
    public static DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(Registries.ENTITY_TYPE, Valoria.ID);
    public static final DeferredHolder<EntityType<?>, EntityType<ScourgeEntity>> SCOURGE = register("scourge", EntityType.Builder.of(ScourgeEntity::new, MobCategory.MONSTER).sized(0.6f, 1.55f).clientTrackingRange(8));
    public static final DeferredHolder<EntityType<?>, EntityType<SwampWandererEntity>> SWAMP_WANDERER = register("swamp_wanderer", EntityType.Builder.of(SwampWandererEntity::new, MobCategory.MONSTER).sized(0.6f, 1.95f).clientTrackingRange(8));
    public static final DeferredHolder<EntityType<?>, EntityType<Goblin>> GOBLIN = register("goblin", EntityType.Builder.of(Goblin::new, MobCategory.CREATURE).sized(0.6f, 1.25f).clientTrackingRange(8));
    public static final DeferredHolder<EntityType<?>, EntityType<Devil>> DEVIL = register("devil", EntityType.Builder.of(Devil::new, MobCategory.MONSTER).fireImmune().sized(0.6f, 2.0f).clientTrackingRange(8));
    public static final DeferredHolder<EntityType<?>, EntityType<Imp>> IMP = register("imp", EntityType.Builder.of(Imp::new, MobCategory.MONSTER).fireImmune().sized(0.75f, 2.0f).eyeHeight(1.75F).clientTrackingRange(8));
    public static final DeferredHolder<EntityType<?>, EntityType<Warmonger>> WARMONGER = register("warmonger", EntityType.Builder.of(Warmonger::new, MobCategory.MONSTER).fireImmune().sized(0.8f, 2.0f).clientTrackingRange(8));
    public static final DeferredHolder<EntityType<?>, EntityType<Warper>> WARPER = register("warper", EntityType.Builder.of(Warper::new, MobCategory.MONSTER).sized(0.6f, 2.9f).clientTrackingRange(8));
    public static final DeferredHolder<EntityType<?>, EntityType<Troll>> TROLL = register("troll", EntityType.Builder.of(Troll::new, MobCategory.MONSTER).sized(0.6f, 2.0f).clientTrackingRange(8));
    public static final DeferredHolder<EntityType<?>, EntityType<Troll>> CORRUPTED_TROLL = register("corrupted_troll", EntityType.Builder.of(Troll::new, MobCategory.MONSTER).sized(0.6f, 2.0f).clientTrackingRange(8));
    public static final DeferredHolder<EntityType<?>, EntityType<HauntedMerchant>> HAUNTED_MERCHANT = register("haunted_merchant", EntityType.Builder.of(HauntedMerchant::new, MobCategory.MISC).sized(0.75f, 2.35f).clientTrackingRange(8));
    public static final DeferredHolder<EntityType<?>, EntityType<DraugrEntity>> DRAUGR = register("draugr", EntityType.Builder.of(DraugrEntity::new, MobCategory.MONSTER).sized(0.6f, 2.0f).eyeHeight(1.74f).ridingOffset(-0.6f).clientTrackingRange(8));
    public static final DeferredHolder<EntityType<?>, EntityType<ShadewoodSpider>> SHADEWOOD_SPIDER = register("shadewood_spider", EntityType.Builder.of(ShadewoodSpider::new, MobCategory.MONSTER).sized(1.4f, 0.9f).eyeHeight(0.65f).passengerAttachments(0.45f).clientTrackingRange(8));
    public static final DeferredHolder<EntityType<?>, EntityType<MannequinEntity>> MANNEQUIN = register("mannequin", EntityType.Builder.of(MannequinEntity::new, MobCategory.MISC).sized(0.6f, 1.95f).clientTrackingRange(4).updateInterval(4));
    public static final DeferredHolder<EntityType<?>, EntityType<SorcererEntity>> SORCERER = register("sorcerer", EntityType.Builder.<SorcererEntity>of(SorcererEntity::new, MobCategory.MONSTER).sized(0.6f, 2.0f).clientTrackingRange(8));
    public static final DeferredHolder<EntityType<?>, EntityType<Ent>> ENT = register("ent", EntityType.Builder.of(Ent::new, MobCategory.MONSTER).sized(0.8f, 2.0f).clientTrackingRange(8));
    public static final DeferredHolder<EntityType<?>, EntityType<NatureGolem>> NATURE_GOLEM = register("nature_golem", EntityType.Builder.<NatureGolem>of(NatureGolem::new, MobCategory.CREATURE).sized(1.5f, 2.65f).clientTrackingRange(8));
    public static final DeferredHolder<EntityType<?>, EntityType<RiverGolem>> RIVER_GOLEM = register("river_golem", EntityType.Builder.<RiverGolem>of(RiverGolem::new, MobCategory.CREATURE).sized(1.5f, 2.65f).clientTrackingRange(8));
    public static final DeferredHolder<EntityType<?>, EntityType<MagmaticGolem>> MAGMATIC_GOLEM = register("magmatic_golem", EntityType.Builder.<MagmaticGolem>of(MagmaticGolem::new, MobCategory.CREATURE).sized(1.5f, 2.65f).fireImmune().clientTrackingRange(8));

    public static final DeferredHolder<EntityType<?>, EntityType<MaggotEntity>> MAGGOT = register("maggot", EntityType.Builder.<MaggotEntity>of(MaggotEntity::new, MobCategory.MONSTER).sized(0.4F, 0.3F).eyeHeight(0.13f).ridingOffset(0.1f).clientTrackingRange(8));
    public static final DeferredHolder<EntityType<?>, EntityType<Corrupted>> CORRUPTED = register("corrupted", EntityType.Builder.of(Corrupted::new, MobCategory.MONSTER).sized(0.6f, 1.95f).clientTrackingRange(8));
    public static final DeferredHolder<EntityType<?>, EntityType<KingCrabEntity>> KING_CRAB = register("king_crab", EntityType.Builder.of(KingCrabEntity::new, MobCategory.MONSTER).sized(2, 1.5f).eyeHeight(0.65f).passengerAttachments(1.125f).clientTrackingRange(8));
    public static final DeferredHolder<EntityType<?>, EntityType<WickedScorpion>> WICKED_SCORPION = register("wicked_scorpion", EntityType.Builder.of(WickedScorpion::new, MobCategory.MONSTER).sized(1.5f, 0.8f).eyeHeight(0.65f).passengerAttachments(0.6f).clientTrackingRange(8));
    public static final DeferredHolder<EntityType<?>, EntityType<Scavenger>> SCAVENGER = register("scavenger", EntityType.Builder.of(Scavenger::new, MobCategory.CREATURE).sized(1.5f, 2f).passengerAttachments(1.5f).clientTrackingRange(8));
    public static final DeferredHolder<EntityType<?>, EntityType<Scorchling>> SCORCHLING = register("scorchling", EntityType.Builder.of(Scorchling::new, MobCategory.MONSTER).fireImmune().sized(0.5f, 0.6f).clientTrackingRange(8));
    public static final DeferredHolder<EntityType<?>, EntityType<Scorcher>> SCORCHER = register("scorcher", EntityType.Builder.of(Scorcher::new, MobCategory.MONSTER).fireImmune().sized(1.0f, 2.75f).clientTrackingRange(8));

    // Fish
    public static final DeferredHolder<EntityType<?>, EntityType<CorruptedGar>> CORRUPTED_GAR = register("corrupted_gar", EntityType.Builder.of(CorruptedGar::new, MobCategory.WATER_AMBIENT).sized(0.75f, 0.3f).clientTrackingRange(4));

    // Minions
    public static final DeferredHolder<EntityType<?>, EntityType<UndeadEntity>> UNDEAD = register("undead", EntityType.Builder.of(UndeadEntity::new, MobCategory.MONSTER).sized(0.4f, 0.8f).eyeHeight(0.51875f).ridingOffset(0.4f).clientTrackingRange(8));
    public static final DeferredHolder<EntityType<?>, EntityType<FleshSentinel>> FLESH_SENTINEL = register("flesh_sentinel", EntityType.Builder.of(FleshSentinel::new, MobCategory.MONSTER).sized(0.6f, 0.6f).eyeHeight(0.31875f).ridingOffset(0.4f).clientTrackingRange(8));
    public static final DeferredHolder<EntityType<?>, EntityType<WickedShield>> WICKED_SHIELD = register("wicked_shield", EntityType.Builder.<WickedShield>of(WickedShield::new, MobCategory.MISC).sized(1f, 1.75f).clientTrackingRange(8));
    public static final DeferredHolder<EntityType<?>, EntityType<CrystalEntity>> CRYSTAL = register("crystal", EntityType.Builder.of(CrystalEntity::new, MobCategory.MISC).sized(1f, 1f).clientTrackingRange(8));
    public static final DeferredHolder<EntityType<?>, EntityType<PixieEntity>> PIXIE = register("pixie", EntityType.Builder.of(PixieEntity::new, MobCategory.MISC).sized(1f, 1f).eyeHeight(0.71875f).ridingOffset(0.4f).clientTrackingRange(8));

    // Projectiles
    public static final DeferredHolder<EntityType<?>, EntityType<PyratiteArrow>> PYRATITE_ARROW = register("pyratite_arrow", EntityType.Builder.<PyratiteArrow>of(PyratiteArrow::new, MobCategory.MISC).sized(0.5F, 0.5F).clientTrackingRange(4).updateInterval(20));
    public static final DeferredHolder<EntityType<?>, EntityType<NatureArrow>> NATURE_ARROW = register("nature_arrow", EntityType.Builder.<NatureArrow>of(NatureArrow::new, MobCategory.MISC).sized(0.5F, 0.5F).clientTrackingRange(4).updateInterval(20));
    public static final DeferredHolder<EntityType<?>, EntityType<AquariusArrow>> AQUARIUS_ARROW = register("aquarius_arrow", EntityType.Builder.<AquariusArrow>of(AquariusArrow::new, MobCategory.MISC).sized(0.5F, 0.5F).clientTrackingRange(4).updateInterval(20));
    public static final DeferredHolder<EntityType<?>, EntityType<InfernalArrow>> INFERNAL_ARROW = register("infernal_arrow", EntityType.Builder.<InfernalArrow>of(InfernalArrow::new, MobCategory.MISC).sized(0.5F, 0.5F).clientTrackingRange(4).updateInterval(20));
    public static final DeferredHolder<EntityType<?>, EntityType<WickedArrow>> WICKED_ARROW = register("wicked_arrow", EntityType.Builder.<WickedArrow>of(WickedArrow::new, MobCategory.MISC).sized(0.5F, 0.5F).clientTrackingRange(4).updateInterval(20));
    public static final DeferredHolder<EntityType<?>, EntityType<StructureLocatorEntity>> LOCATOR = register("structure_locator", EntityType.Builder.<StructureLocatorEntity>of(StructureLocatorEntity::new, MobCategory.MISC).sized(0.25F, 0.25F).clientTrackingRange(4).updateInterval(4));

    public static final DeferredHolder<EntityType<?>, EntityType<SoulArrow>> SOUL_ARROW = register("soul_arrow", EntityType.Builder.<SoulArrow>of(SoulArrow::new, MobCategory.MISC).sized(0.5F, 0.5F).clientTrackingRange(4).updateInterval(20));
    public static final DeferredHolder<EntityType<?>, EntityType<PhantomArrow>> PHANTOM_ARROW = register("phantom_arrow", EntityType.Builder.<PhantomArrow>of(PhantomArrow::new, MobCategory.MISC).sized(0.5F, 0.5F).clientTrackingRange(4).updateInterval(20));
    public static final DeferredHolder<EntityType<?>, EntityType<ThrowableBomb>> THROWABLE_BOMB = register("throwable_bomb", EntityType.Builder.<ThrowableBomb>of(ThrowableBomb::new, MobCategory.MISC).sized(0.5F, 0.5F).clientTrackingRange(4).updateInterval(20));
    public static final DeferredHolder<EntityType<?>, EntityType<MeatBlockEntity>> MEAT = register("meat", EntityType.Builder.<MeatBlockEntity>of(MeatBlockEntity::new, MobCategory.MISC).sized(1, 1f).clientTrackingRange(4).updateInterval(20));
    public static final DeferredHolder<EntityType<?>, EntityType<SpectralBladeEntity>> SPECTRAL_BLADE = register("spectral_blade", EntityType.Builder.<SpectralBladeEntity>of(SpectralBladeEntity::new, MobCategory.MISC).sized(0.35f, 0.35f).clientTrackingRange(4).updateInterval(20));
    public static final DeferredHolder<EntityType<?>, EntityType<ThrownSpearEntity>> SPEAR = register("spear", EntityType.Builder.<ThrownSpearEntity>of(ThrownSpearEntity::new, MobCategory.MISC).sized(0.5f, 0.35f).clientTrackingRange(4).updateInterval(20));
    public static final DeferredHolder<EntityType<?>, EntityType<KunaiProjectile>> KUNAI = register("kunai", EntityType.Builder.<KunaiProjectile>of(KunaiProjectile::new, MobCategory.MISC).sized(0.35f, 0.35f).clientTrackingRange(4).updateInterval(20));
    public static final DeferredHolder<EntityType<?>, EntityType<SpellProjectile>> SPELL = register("spell", EntityType.Builder.<SpellProjectile>of(SpellProjectile::new, MobCategory.MISC).sized(0.5F, 0.5F).clientTrackingRange(4).updateInterval(20));
    public static final DeferredHolder<EntityType<?>, EntityType<CrystalShard>> CRYSTAL_SHARD = register("crystal_shard", EntityType.Builder.<CrystalShard>of(CrystalShard::new, MobCategory.MISC).sized(0.5F, 0.5F).clientTrackingRange(4).updateInterval(20));
    public static final DeferredHolder<EntityType<?>, EntityType<PyratiteShard>> PYRATITE_SHARD = register("pyratitel_shard", EntityType.Builder.<PyratiteShard>of(PyratiteShard::new, MobCategory.MISC).sized(0.5F, 0.5F).clientTrackingRange(4).updateInterval(20));
    public static final DeferredHolder<EntityType<?>, EntityType<AcornProjectile>> ACORN = register("acorn", EntityType.Builder.<AcornProjectile>of(AcornProjectile::new, MobCategory.MISC).sized(0.5F, 0.5F).clientTrackingRange(4).updateInterval(20));
    public static final DeferredHolder<EntityType<?>, EntityType<ShurikenProjectile>> SHURIKEN = register("shuriken", EntityType.Builder.<ShurikenProjectile>of(ShurikenProjectile::new, MobCategory.MISC).sized(0.5F, 0.5F).clientTrackingRange(4).updateInterval(20));
    public static final DeferredHolder<EntityType<?>, EntityType<AcidSpit>> ACID_SPIT = register("acid_spit", EntityType.Builder.<AcidSpit>of(AcidSpit::new, MobCategory.MISC).sized(0.5F, 0.5F).clientTrackingRange(4).updateInterval(20));
    public static final DeferredHolder<EntityType<?>, EntityType<ClawEntity>> CLAW = register("claw", EntityType.Builder.<ClawEntity>of(ClawEntity::new, MobCategory.MISC).sized(0.5F, 0.5F).clientTrackingRange(4).updateInterval(20));

    public static final DeferredHolder<EntityType<?>, EntityType<LaserEntity>> LASER = register("laser", EntityType.Builder.<LaserEntity>of(LaserEntity::new, MobCategory.MISC).sized(0.5F, 0.5F).clientTrackingRange(4).updateInterval(20));
    public static final DeferredHolder<EntityType<?>, EntityType<SparkProjectile>> SPARK = register("spark", EntityType.Builder.<SparkProjectile>of(SparkProjectile::new, MobCategory.MISC).sized(0.5F, 0.5F).clientTrackingRange(8).updateInterval(2));
    public static final DeferredHolder<EntityType<?>, EntityType<ImpFireball>> IMP_FIREBALL = register("imp_fireball", EntityType.Builder.<ImpFireball>of(ImpFireball::new, MobCategory.MISC).sized(0.6F, 0.6F).clientTrackingRange(8).updateInterval(1));

    public static final DeferredHolder<EntityType<?>, EntityType<Devourer>> DEVOURER = register("devourer", EntityType.Builder.<Devourer>of(Devourer::new, MobCategory.MISC).sized(1, 1f).clientTrackingRange(6).updateInterval(2));
    public static final DeferredHolder<EntityType<?>, EntityType<CrystalSpikes>> CRYSTAL_SPIKES = register("crystal_spikes", EntityType.Builder.<CrystalSpikes>of(CrystalSpikes::new, MobCategory.MISC).sized(1, 1f).clientTrackingRange(6).updateInterval(2));
    public static final DeferredHolder<EntityType<?>, EntityType<WaterBubble>> WATER_BUBBLE = register("water_bubble", EntityType.Builder.<WaterBubble>of(WaterBubble::new, MobCategory.MISC).sized(1, 1f).clientTrackingRange(6).updateInterval(2));
    public static final DeferredHolder<EntityType<?>, EntityType<RiftEntity>> RIFT = register("rift", EntityType.Builder.<RiftEntity>of(RiftEntity::new, MobCategory.MISC).sized(1, 2).clientTrackingRange(6).updateInterval(2));

    // Boss
    public static final DeferredHolder<EntityType<?>, EntityType<NecromancerEntity>> NECROMANCER = register("necromancer", EntityType.Builder.of(NecromancerEntity::new, MobCategory.MONSTER).sized(0.6f, 2.0f).eyeHeight(1.74f).ridingOffset(-0.6f).clientTrackingRange(8));
    public static final DeferredHolder<EntityType<?>, EntityType<WickedCrystal>> WICKED_CRYSTAL = register("wicked_crystal", EntityType.Builder.of(WickedCrystal::new, MobCategory.MONSTER).sized(1.4f, 5.0f).clientTrackingRange(8));
    public static final DeferredHolder<EntityType<?>, EntityType<DryadorEntity>> DRYADOR = register("dryador", EntityType.Builder.of(DryadorEntity::new, MobCategory.MONSTER).sized(1.2f, 3.5f).clientTrackingRange(8));
    public static final DeferredHolder<EntityType<?>, EntityType<Firron>> FIRRON = register("firron", EntityType.Builder.of(Firron::new, MobCategory.MONSTER).fireImmune().sized(2.35f, 4.5f).clientTrackingRange(8));

    public static final DeferredHolder<EntityType<?>, EntityType<CustomBoatEntity>> SHADEWOOD_BOAT = register("shade_boat", EntityType.Builder.<CustomBoatEntity>of((t, l) -> (new CustomBoatEntity(t, l, ItemsRegistry.shadeBoat, false)), MobCategory.MISC).sized(1.375f, 0.5625f));
    public static final DeferredHolder<EntityType<?>, EntityType<CustomChestBoatEntity>> SHADEWOOD_CHEST_BOAT = register("shade_chest_boat", EntityType.Builder.<CustomChestBoatEntity>of((t, l) -> (new CustomChestBoatEntity(t, l, ItemsRegistry.shadeChestBoat, false)), MobCategory.MISC).sized(1.375f, 0.5625f));
    public static final DeferredHolder<EntityType<?>, EntityType<CustomBoatEntity>> ELDRITCH_BOAT = register("eldritch_boat", EntityType.Builder.<CustomBoatEntity>of((t, l) -> (new CustomBoatEntity(t, l, ItemsRegistry.eldritchBoat, false)), MobCategory.MISC).sized(1.375f, 0.5625f));
    public static final DeferredHolder<EntityType<?>, EntityType<CustomChestBoatEntity>> ELDRITCH_CHEST_BOAT = register("eldritch_chest_boat", EntityType.Builder.<CustomChestBoatEntity>of((t, l) -> (new CustomChestBoatEntity(t, l, ItemsRegistry.eldritchChestBoat, false)), MobCategory.MISC).sized(1.375f, 0.5625f));
    public static final DeferredHolder<EntityType<?>, EntityType<CustomBoatEntity>> DREADWOOD_BOAT = register("dreadwood_boat", EntityType.Builder.<CustomBoatEntity>of((t, l) -> (new CustomBoatEntity(t, l, ItemsRegistry.dreadwoodBoat, false)), MobCategory.MISC).sized(1.375f, 0.5625f));
    public static final DeferredHolder<EntityType<?>, EntityType<CustomChestBoatEntity>> DREADWOOD_CHEST_BOAT = register("dreadwood_chest_boat", EntityType.Builder.<CustomChestBoatEntity>of((t, l) -> (new CustomChestBoatEntity(t, l, ItemsRegistry.dreadwoodChestBoat, false)), MobCategory.MISC).sized(1.375f, 0.5625f));

    public static <T extends Entity> DeferredHolder<EntityType<?>, EntityType<T>> register(String name, EntityType.Builder<T> builder){
        return ENTITY_TYPES.register(name, () -> builder.build(Valoria.loc(name).toString()));
    }

    public static void register(IEventBus eventBus){
        ENTITY_TYPES.register(eventBus);
    }
}