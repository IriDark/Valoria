package com.idark.valoria;

import com.google.common.collect.*;
import com.idark.valoria.client.event.*;
import com.idark.valoria.client.particle.*;
import com.idark.valoria.client.render.*;
import com.idark.valoria.client.ui.screen.book.*;
import com.idark.valoria.core.*;
import com.idark.valoria.core.capability.*;
import com.idark.valoria.core.command.arguments.*;
import com.idark.valoria.core.compat.*;
import com.idark.valoria.core.config.*;
import com.idark.valoria.core.datagen.*;
import com.idark.valoria.core.loot.conditions.*;
import com.idark.valoria.core.network.*;
import com.idark.valoria.core.proxy.*;
import com.idark.valoria.registries.*;
import com.idark.valoria.registries.block.types.*;
import com.idark.valoria.registries.entity.living.*;
import com.idark.valoria.registries.entity.living.elemental.*;
import com.idark.valoria.registries.item.ability.*;
import com.idark.valoria.registries.item.ability.components.*;
import com.idark.valoria.registries.item.recipe.*;
import com.idark.valoria.registries.item.skins.*;
import com.idark.valoria.registries.level.*;
import com.idark.valoria.registries.level.events.*;
import com.mojang.logging.*;
import net.mehvahdjukaar.dummmmmmy.*;
import net.minecraft.data.*;
import net.minecraft.resources.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.animal.*;
import net.minecraft.world.item.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.GameRules.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.properties.*;
import net.minecraft.world.level.levelgen.Heightmap.*;
import net.minecraftforge.api.distmarker.*;
import net.minecraftforge.common.*;
import net.minecraftforge.common.capabilities.*;
import net.minecraftforge.common.data.*;
import net.minecraftforge.data.event.*;
import net.minecraftforge.event.entity.*;
import net.minecraftforge.eventbus.api.*;
import net.minecraftforge.fml.*;
import net.minecraftforge.fml.common.*;
import net.minecraftforge.fml.config.ModConfig.Type;
import net.minecraftforge.fml.event.lifecycle.*;
import net.minecraftforge.fml.javafmlmod.*;
import net.minecraftforge.fml.loading.*;
import org.slf4j.*;
import pro.komaru.tridot.common.registry.item.skins.*;

import java.util.*;

import static com.idark.valoria.registries.EntityStatsRegistry.*;

@Mod(Valoria.ID)
public class Valoria{
    public static final String ID = "valoria";
    public static final Logger LOGGER = LogUtils.getLogger();
    public static final ResourceLocation FONT = loc("icons");
    public static final ISidedProxy proxy = DistExecutor.unsafeRunForDist(() -> ClientProxy::new, () -> ServerProxy::new);
    public static UUID BASE_ENTITY_REACH_UUID = UUID.fromString("c2e6b27c-fff1-4296-a6b2-7cfff13296cf");
    public static UUID BASE_DASH_DISTANCE_UUID = UUID.fromString("b0e5853a-d071-40db-a585-3ad07100db82");
    public static UUID BASE_ATTACK_RADIUS_UUID = UUID.fromString("49438567-6ad2-41bd-8385-676ad2a1bd5e");
    public static UUID BASE_NECROMANCY_COUNT_UUID = UUID.fromString("ed80691e-f153-4b5e-8069-1ef153bb5eed");

    public static UUID BASE_NATURE_DAMAGE_UUID = UUID.fromString("15171755-91d0-466e-9717-5591d0b66eba");
    public static UUID BASE_DEPTH_DAMAGE_UUID = UUID.fromString("ff1ed1ea-4a25-462e-9ed1-ea4a25862ef9");
    public static UUID BASE_INFERNAL_DAMAGE_UUID = UUID.fromString("780fa02c-8040-44c7-8fa0-2c804004c776");
    public static UUID BASE_NIHILITY_DAMAGE_UUID = UUID.fromString("8a7e1c44-e461-4692-be1c-44e4618692f6");
    public static UUID BASE_NATURE_RESISTANCE_UUID = UUID.fromString("38289748-ba5b-4ee1-a897-48ba5b3ee15a");
    public static UUID BASE_DEPTH_RESISTANCE_UUID = UUID.fromString("59a7d286-60fc-4a18-a7d2-8660fc9a1803");
    public static UUID BASE_INFERNAL_RESISTANCE_UUID = UUID.fromString("b3198f26-6e76-497b-998f-266e76097b48");
    public static UUID BASE_NIHILITY_RESISTANCE_UUID = UUID.fromString("d54e60fa-ef27-4181-8e60-faef2771814e");
    public static UUID BASE_ELEMENTAL_RESISTANCE_UUID = UUID.fromString("14e99f51-ad2a-4996-a99f-51ad2a0996a0");

    public static final GameRules.Key<GameRules.BooleanValue> DISABLE_BLOCK_BREAKING = GameRules.register("valoria:disableBossDungeonGriefing", Category.PLAYER, GameRules.BooleanValue.create(true));
    public static final GameRules.Key<GameRules.BooleanValue> TRAP_ACTIVATING = GameRules.register("valoria:trapActivating", Category.MISC, GameRules.BooleanValue.create(true));

    public Valoria(){
        ConfigMigrator.migrate();
        IEventBus eventBus = FMLJavaModLoadingContext.get().getModEventBus();
        EffectsRegistry.register(eventBus);
        EnchantmentsRegistry.register(eventBus);
        MiscRegistry.init(eventBus);
        AttributeReg.register(eventBus);
        PotionBrewery.register(eventBus);
        EntityTypeRegistry.register(eventBus);
        ItemsRegistry.load(eventBus);
        BlockRegistry.load(eventBus);
        LevelGen.init(eventBus);
        LootConditionsRegistry.init(eventBus);

        BlockEntitiesRegistry.register(eventBus);
        RecipesRegistry.register(eventBus);
        MenuRegistry.register(eventBus);
        ParticleRegistry.register(eventBus);
        ModArgumentTypes.register(eventBus);
        SkinRegistryManager.getInstance().registerSkinProvider(new SkinsRegistry());
        ItemTabRegistry.register(eventBus);
        SoundsRegistry.register(eventBus);

        IEventBus forgeBus = MinecraftForge.EVENT_BUS;
        ModLoadingContext.get().registerConfig(Type.SERVER, ServerConfig.SPEC, "valoria/server.toml");
        ModLoadingContext.get().registerConfig(Type.CLIENT, ClientConfig.SPEC, "valoria/client.toml");
        ModLoadingContext.get().registerConfig(Type.COMMON, CommonConfig.SPEC, "valoria/common.toml");
        DistExecutor.unsafeCallWhenOn(Dist.CLIENT, () -> () -> {
            forgeBus.addListener(KeyBindHandler::onInput);
            forgeBus.addListener(Events::onTooltip);
            forgeBus.addListener(AbilityOverlayHandler::onDrawScreenPost);

            return new Object();
        });

        eventBus.addListener(ItemTabRegistry::addCreative);
        eventBus.addListener(this::setup);
        eventBus.addListener(this::clientSetup);
        forgeBus.addListener(Events::onMissingMappings);

        forgeBus.register(this);
        forgeBus.register(new Events());
        forgeBus.register(new CapabilityEvents());
        forgeBus.register(new StructureEvents());
        if (FMLEnvironment.dist.isClient()) {
            forgeBus.register(ClientEvents.class);
            forgeBus.register(AbilityClientEvents.class);
        }
    }

    public static ResourceLocation loc(String path) {
        return new ResourceLocation(ID, path);
    }

    private void clientSetup(final FMLClientSetupEvent event){
        ValoriaClient.setupClient(event);
    }

    private void setup(final FMLCommonSetupEvent event){
        PatreonManager.fetchPatrons();
        AbilityRegistry.register(DescriptionAbility.TYPE);
        AbilityRegistry.register(DashAbility.TYPE);
        AbilityRegistry.register(ScytheAbility.TYPE);
        Valoria.LOGGER.debug("Item count: {}", ItemsRegistry.ITEMS.getEntries().size());
        Valoria.LOGGER.debug("Block count: {}", BlockRegistry.BLOCK.getEntries().size());
        Valoria.LOGGER.debug("Entity count: {}", EntityTypeRegistry.ENTITY_TYPES.getEntries().size());
        RegisterUnlockables.init();
        ItemsRegistry.setupBook();
        PacketHandler.init();
        PotionBrewery.bootStrap();
        DispenserBehaviours.bootStrap();
        event.enqueueWork(() -> {
            ModCompats.init();
            FireBlock fireblock = (FireBlock)Blocks.FIRE;
            fireblock.setFlammable(BlockRegistry.shadeLog.get(), 5, 20);
            fireblock.setFlammable(BlockRegistry.shadeWood.get(), 5, 20);
            fireblock.setFlammable(BlockRegistry.shadeLeaves.get(), 30, 60);
            fireblock.setFlammable(BlockRegistry.shadePlanksSlab.get(), 5, 40);
            fireblock.setFlammable(BlockRegistry.shadePlanksStairs.get(), 5, 40);
            fireblock.setFlammable(BlockRegistry.shadePlanks.get(), 5, 25);
            fireblock.setFlammable(BlockRegistry.strippedShadeLog.get(), 5, 30);
            fireblock.setFlammable(BlockRegistry.strippedShadeWood.get(), 5, 30);
            fireblock.setFlammable(BlockRegistry.eldritchLog.get(), 5, 20);
            fireblock.setFlammable(BlockRegistry.eldritchWood.get(), 5, 20);
            fireblock.setFlammable(BlockRegistry.eldritchLeaves.get(), 30, 60);
            fireblock.setFlammable(BlockRegistry.eldritchPlanksSlab.get(), 5, 40);
            fireblock.setFlammable(BlockRegistry.eldritchPlanksStairs.get(), 5, 40);
            fireblock.setFlammable(BlockRegistry.eldritchPlanks.get(), 5, 25);
            fireblock.setFlammable(BlockRegistry.strippedEldritchLog.get(), 5, 30);
            fireblock.setFlammable(BlockRegistry.strippedEldritchWood.get(), 5, 30);
            fireblock.setFlammable(BlockRegistry.dreadwoodLog.get(), 5, 20);
            fireblock.setFlammable(BlockRegistry.dreadWood.get(), 5, 20);
            fireblock.setFlammable(BlockRegistry.dreadwoodPlanksSlab.get(), 5, 40);
            fireblock.setFlammable(BlockRegistry.dreadwoodPlanksStairs.get(), 5, 40);
            fireblock.setFlammable(BlockRegistry.dreadwoodPlanks.get(), 5, 25);
            fireblock.setFlammable(BlockRegistry.strippedDreadwoodLog.get(), 5, 30);
            fireblock.setFlammable(BlockRegistry.strippedDreadWood.get(), 5, 30);

            AxeItem.STRIPPABLES = new ImmutableMap.Builder<Block, Block>().putAll(AxeItem.STRIPPABLES)
            .put(BlockRegistry.shadeLog.get(), BlockRegistry.strippedShadeLog.get())
            .put(BlockRegistry.shadeWood.get(), BlockRegistry.strippedShadeWood.get())
            .put(BlockRegistry.dreadwoodLog.get(), BlockRegistry.strippedDreadwoodLog.get())
            .put(BlockRegistry.dreadWood.get(), BlockRegistry.strippedDreadWood.get())
            .put(BlockRegistry.eldritchLog.get(), BlockRegistry.strippedEldritchLog.get())
            .put(BlockRegistry.eldritchWood.get(), BlockRegistry.strippedEldritchWood.get()).build();

            WoodType.register(ModWoodTypes.ELDRITCH);
            WoodType.register(ModWoodTypes.SHADEWOOD);
            WoodType.register(ModWoodTypes.DREADWOOD);
        });
    }

    @Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
    public static class RegistryEvents{

        @SubscribeEvent
        public static void registerCaps(RegisterCapabilitiesEvent event){
            event.register(IUnlockable.class);
            event.register(INihilityLevel.class);
            event.register(IMagmaLevel.class);
            event.register(PlayerAbilityTracker.class);
        }

        @SubscribeEvent
        public static void onPlacementRegistry(SpawnPlacementRegisterEvent event){
            event.register(EntityTypeRegistry.GOBLIN.get(), SpawnPlacements.Type.ON_GROUND, Types.MOTION_BLOCKING_NO_LEAVES, Goblin::checkGoblinSpawnRules, SpawnPlacementRegisterEvent.Operation.OR);
            event.register(EntityTypeRegistry.DRAUGR.get(), SpawnPlacements.Type.ON_GROUND, Types.MOTION_BLOCKING_NO_LEAVES, DraugrEntity::checkMonsterSpawnRules, SpawnPlacementRegisterEvent.Operation.OR);
            event.register(EntityTypeRegistry.SWAMP_WANDERER.get(), SpawnPlacements.Type.ON_GROUND, Types.MOTION_BLOCKING_NO_LEAVES, SwampWandererEntity::checkMonsterSpawnRules, SpawnPlacementRegisterEvent.Operation.OR);
            event.register(EntityTypeRegistry.SCOURGE.get(), SpawnPlacements.Type.ON_GROUND, Types.MOTION_BLOCKING_NO_LEAVES, ScourgeEntity::checkMonsterSpawnRules, SpawnPlacementRegisterEvent.Operation.OR);
            event.register(EntityTypeRegistry.SHADEWOOD_SPIDER.get(), SpawnPlacements.Type.ON_GROUND, Types.MOTION_BLOCKING_NO_LEAVES, ShadewoodSpider::checkMonsterSpawnRules, SpawnPlacementRegisterEvent.Operation.OR);
            event.register(EntityTypeRegistry.DEVIL.get(), SpawnPlacements.Type.ON_GROUND, Types.MOTION_BLOCKING_NO_LEAVES, Devil::checkMonsterSpawnRules, SpawnPlacementRegisterEvent.Operation.OR);
            event.register(EntityTypeRegistry.HAUNTED_MERCHANT.get(), SpawnPlacements.Type.ON_GROUND, Types.MOTION_BLOCKING_NO_LEAVES, HauntedMerchant::checkMonsterSpawnRules, SpawnPlacementRegisterEvent.Operation.OR);
            event.register(EntityTypeRegistry.TROLL.get(), SpawnPlacements.Type.ON_GROUND, Types.MOTION_BLOCKING_NO_LEAVES, Troll::checkMonsterSpawnRules, SpawnPlacementRegisterEvent.Operation.OR);
            event.register(EntityTypeRegistry.CORRUPTED_TROLL.get(), SpawnPlacements.Type.ON_GROUND, Types.MOTION_BLOCKING_NO_LEAVES, Troll::checkMonsterSpawnRules, SpawnPlacementRegisterEvent.Operation.OR);
            event.register(EntityTypeRegistry.SORCERER.get(), SpawnPlacements.Type.ON_GROUND, Types.MOTION_BLOCKING_NO_LEAVES, SorcererEntity::checkMonsterSpawnRules, SpawnPlacementRegisterEvent.Operation.OR);
            event.register(EntityTypeRegistry.ENT.get(), SpawnPlacements.Type.ON_GROUND, Types.MOTION_BLOCKING_NO_LEAVES, Ent::checkEntSpawnRules, SpawnPlacementRegisterEvent.Operation.OR);
            event.register(EntityTypeRegistry.NATURE_GOLEM.get(), SpawnPlacements.Type.ON_GROUND, Types.MOTION_BLOCKING_NO_LEAVES, NatureGolem::checkMobSpawnRules, SpawnPlacementRegisterEvent.Operation.OR);
            event.register(EntityTypeRegistry.RIVER_GOLEM.get(), SpawnPlacements.Type.ON_GROUND, Types.MOTION_BLOCKING_NO_LEAVES, RiverGolem::checkMobSpawnRules, SpawnPlacementRegisterEvent.Operation.OR);
            event.register(EntityTypeRegistry.MAGGOT.get(), SpawnPlacements.Type.ON_GROUND, Types.MOTION_BLOCKING_NO_LEAVES, MaggotEntity::checkMonsterSpawnRules, SpawnPlacementRegisterEvent.Operation.OR);
            event.register(EntityTypeRegistry.CORRUPTED.get(), SpawnPlacements.Type.ON_GROUND, Types.MOTION_BLOCKING_NO_LEAVES, Corrupted::checkMonsterSpawnRules, SpawnPlacementRegisterEvent.Operation.OR);
            event.register(EntityTypeRegistry.KING_CRAB.get(), SpawnPlacements.Type.ON_GROUND, Types.MOTION_BLOCKING_NO_LEAVES, KingCrabEntity::checkMonsterSpawnRules, SpawnPlacementRegisterEvent.Operation.OR);
            event.register(EntityTypeRegistry.WICKED_SCORPION.get(), SpawnPlacements.Type.ON_GROUND, Types.MOTION_BLOCKING_NO_LEAVES, WickedScorpion::checkMonsterSpawnRules, SpawnPlacementRegisterEvent.Operation.OR);
            event.register(EntityTypeRegistry.SCAVENGER.get(), SpawnPlacements.Type.ON_GROUND, Types.MOTION_BLOCKING_NO_LEAVES, Scavenger::checkAnimalSpawnRules, SpawnPlacementRegisterEvent.Operation.OR);
            event.register(EntityTypeRegistry.CORRUPTED_GAR.get(), SpawnPlacements.Type.IN_WATER, Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules, SpawnPlacementRegisterEvent.Operation.OR);
        }

        @SubscribeEvent
        public static void registerAttributes(EntityAttributeCreationEvent event){
            event.put(EntityTypeRegistry.MANNEQUIN.get(), MANNEQUIN);
            event.put(EntityTypeRegistry.GOBLIN.get(), GOBLIN);
            event.put(EntityTypeRegistry.DRAUGR.get(), DRAUGR);
            event.put(EntityTypeRegistry.NECROMANCER.get(), NECROMANCER);
            event.put(EntityTypeRegistry.SCOURGE.get(), SCOURGE);
            event.put(EntityTypeRegistry.SWAMP_WANDERER.get(), SWAMP_WANDERER);
            event.put(EntityTypeRegistry.UNDEAD.get(), UNDEAD);
            event.put(EntityTypeRegistry.SHADEWOOD_SPIDER.get(), SHADEWOOD_SPIDER);
            event.put(EntityTypeRegistry.DEVIL.get(), DEVIL);
            event.put(EntityTypeRegistry.TROLL.get(), TROLL);
            event.put(EntityTypeRegistry.CORRUPTED_TROLL.get(), CORRUPTED_TROLL);
            event.put(EntityTypeRegistry.SORCERER.get(), SORCERER);
            event.put(EntityTypeRegistry.WICKED_SCORPION.get(), WICKED_SCORPION);
            event.put(EntityTypeRegistry.WICKED_CRYSTAL.get(), WICKED_CRYSTAL);
            event.put(EntityTypeRegistry.WICKED_SHIELD.get(), WICKED_SHIELD);
            event.put(EntityTypeRegistry.CRYSTAL.get(), CRYSTAL);
            event.put(EntityTypeRegistry.ENT.get(), ENT);
            event.put(EntityTypeRegistry.NATURE_GOLEM.get(), NATURE_GOLEM);
            event.put(EntityTypeRegistry.RIVER_GOLEM.get(), RIVER_GOLEM);
            event.put(EntityTypeRegistry.MAGMATIC_GOLEM.get(), MAGMATIC_GOLEM);
            event.put(EntityTypeRegistry.MAGGOT.get(), MAGGOT);
            event.put(EntityTypeRegistry.DRYADOR.get(), DRYADOR);
            event.put(EntityTypeRegistry.PIXIE.get(), PIXIE);
            event.put(EntityTypeRegistry.CORRUPTED.get(), CORRUPTED);
            event.put(EntityTypeRegistry.KING_CRAB.get(), KING_CRAB);
            event.put(EntityTypeRegistry.SCAVENGER.get(), SCAVENGER);
            event.put(EntityTypeRegistry.SCORCHLING.get(), SCORCHLING);
            event.put(EntityTypeRegistry.SCORCHER.get(), SCORCHER);
            event.put(EntityTypeRegistry.FIRRON.get(), FIRRON);
            event.put(EntityTypeRegistry.IMP.get(), IMP);
            event.put(EntityTypeRegistry.WARMONGER.get(), WARMONGER);
            event.put(EntityTypeRegistry.WARPER.get(), WARPER);

            event.put(EntityTypeRegistry.HAUNTED_MERCHANT.get(), HAUNTED_MERCHANT);
            event.put(EntityTypeRegistry.FLESH_SENTINEL.get(), FLESH_SENTINEL);
            event.put(EntityTypeRegistry.CORRUPTED_GAR.get(), CORRUPTED_GAR);
        }

        @SubscribeEvent
        public static void attachAttribute(EntityAttributeModificationEvent event){
            event.add(EntityType.PLAYER, AttributeReg.DASH_DISTANCE.get());
            event.add(EntityType.PLAYER, AttributeReg.ATTACK_RADIUS.get());
            event.add(EntityType.PLAYER, AttributeReg.SUMMON_DAMAGE.get());
            event.add(EntityType.PLAYER, AttributeReg.NECROMANCY_COUNT.get());
            event.add(EntityType.PLAYER, AttributeReg.MAX_NIHILITY.get());
            event.add(EntityType.PLAYER, AttributeReg.NIHILITY_RESILIENCE.get());
            event.add(EntityType.PLAYER, AttributeReg.MISS_CHANCE.get());
            event.add(EntityType.PLAYER, AttributeReg.DODGE_CHANCE.get());
            event.add(EntityType.PLAYER, AttributeReg.EXCAVATION_SPEED.get());

            event.add(EntityType.PLAYER, AttributeReg.INFERNAL_DAMAGE.get());
            event.add(EntityType.PLAYER, AttributeReg.DEPTH_DAMAGE.get());
            event.add(EntityType.PLAYER, AttributeReg.NATURE_DAMAGE.get());
            event.add(EntityType.PLAYER, AttributeReg.NIHILITY_DAMAGE.get());
            event.add(EntityType.PLAYER, AttributeReg.INFERNAL_RESISTANCE.get());
            event.add(EntityType.PLAYER, AttributeReg.DEPTH_RESISTANCE.get());
            event.add(EntityType.PLAYER, AttributeReg.NATURE_RESISTANCE.get());
            event.add(EntityType.PLAYER, AttributeReg.NIHILITY_RESISTANCE.get());
            event.add(EntityType.PLAYER, AttributeReg.ELEMENTAL_RESISTANCE.get());
            if(ModList.get().isLoaded("dummmmmmy")) {
                event.add(Dummmmmmy.TARGET_DUMMY.get(), AttributeReg.INFERNAL_RESISTANCE.get());
                event.add(Dummmmmmy.TARGET_DUMMY.get(), AttributeReg.DEPTH_RESISTANCE.get());
                event.add(Dummmmmmy.TARGET_DUMMY.get(), AttributeReg.NATURE_RESISTANCE.get());
                event.add(Dummmmmmy.TARGET_DUMMY.get(), AttributeReg.NIHILITY_RESISTANCE.get());
                event.add(Dummmmmmy.TARGET_DUMMY.get(), AttributeReg.ELEMENTAL_RESISTANCE.get());
            }

            event.add(EntityTypeRegistry.WICKED_CRYSTAL.get(), AttributeReg.NIHILITY_RESISTANCE.get(), 45);
            event.add(EntityTypeRegistry.WICKED_CRYSTAL.get(), AttributeReg.ELEMENTAL_RESISTANCE.get(), 15);
            event.add(EntityTypeRegistry.DRYADOR.get(), AttributeReg.INFERNAL_RESISTANCE.get(), -25);
            event.add(EntityTypeRegistry.DRYADOR.get(), AttributeReg.NATURE_RESISTANCE.get(), 50);
            event.add(EntityTypeRegistry.DRYADOR.get(), AttributeReg.NATURE_DAMAGE.get(), 2);
            event.add(EntityTypeRegistry.NECROMANCER.get(), AttributeReg.INFERNAL_RESISTANCE.get(), -25);
            event.add(EntityTypeRegistry.NECROMANCER.get(), AttributeReg.NIHILITY_RESISTANCE.get(), 15);
            event.add(EntityTypeRegistry.DEVIL.get(), AttributeReg.DEPTH_RESISTANCE.get(), -15);
            event.add(EntityTypeRegistry.DEVIL.get(), AttributeReg.INFERNAL_RESISTANCE.get(), 25);
            event.add(EntityTypeRegistry.DEVIL.get(), AttributeReg.INFERNAL_DAMAGE.get(), 2);
            event.add(EntityTypeRegistry.IMP.get(), AttributeReg.DEPTH_RESISTANCE.get(), -15);
            event.add(EntityTypeRegistry.IMP.get(), AttributeReg.INFERNAL_RESISTANCE.get(), 20);
            event.add(EntityTypeRegistry.IMP.get(), AttributeReg.INFERNAL_DAMAGE.get(), 2);
            event.add(EntityTypeRegistry.WARMONGER.get(), AttributeReg.DEPTH_RESISTANCE.get(), -5);
            event.add(EntityTypeRegistry.WARMONGER.get(), AttributeReg.INFERNAL_RESISTANCE.get(), 10);
            event.add(EntityTypeRegistry.SCORCHER.get(), AttributeReg.DEPTH_RESISTANCE.get(), -45);
            event.add(EntityTypeRegistry.SCORCHER.get(), AttributeReg.INFERNAL_RESISTANCE.get(), 35);
            event.add(EntityTypeRegistry.SCORCHER.get(), AttributeReg.INFERNAL_DAMAGE.get(), 4);
            event.add(EntityTypeRegistry.MAGMATIC_GOLEM.get(), AttributeReg.DEPTH_RESISTANCE.get(), -15);
            event.add(EntityTypeRegistry.MAGMATIC_GOLEM.get(), AttributeReg.INFERNAL_RESISTANCE.get(), 50);
            event.add(EntityTypeRegistry.MAGMATIC_GOLEM.get(), AttributeReg.INFERNAL_DAMAGE.get(), 4);
            event.add(EntityTypeRegistry.SHADEWOOD_SPIDER.get(), AttributeReg.NATURE_RESISTANCE.get(), 15);
            event.add(EntityTypeRegistry.SHADEWOOD_SPIDER.get(), AttributeReg.NIHILITY_RESISTANCE.get(), 25);
            event.add(EntityTypeRegistry.SHADEWOOD_SPIDER.get(), AttributeReg.NIHILITY_DAMAGE.get(), 1);
            event.add(EntityTypeRegistry.PIXIE.get(), AttributeReg.NATURE_RESISTANCE.get(), 15);
            event.add(EntityTypeRegistry.PIXIE.get(), AttributeReg.NIHILITY_RESISTANCE.get(), -25);
            event.add(EntityTypeRegistry.TROLL.get(), AttributeReg.NATURE_RESISTANCE.get(), 15);
            event.add(EntityTypeRegistry.TROLL.get(), AttributeReg.INFERNAL_RESISTANCE.get(), -15);
            event.add(EntityTypeRegistry.CORRUPTED_TROLL.get(), AttributeReg.NATURE_RESISTANCE.get(), -25);
            event.add(EntityTypeRegistry.CORRUPTED_TROLL.get(), AttributeReg.NIHILITY_RESISTANCE.get(), 35);
            event.add(EntityTypeRegistry.CORRUPTED_TROLL.get(), AttributeReg.NIHILITY_DAMAGE.get(), 3);
            event.add(EntityTypeRegistry.ENT.get(), AttributeReg.NATURE_RESISTANCE.get(), 35);
            event.add(EntityTypeRegistry.ENT.get(), AttributeReg.NATURE_DAMAGE.get(), 2);
            event.add(EntityTypeRegistry.ENT.get(), AttributeReg.INFERNAL_RESISTANCE.get(), -25);
            event.add(EntityTypeRegistry.NATURE_GOLEM.get(), AttributeReg.NATURE_RESISTANCE.get(), 50);
            event.add(EntityTypeRegistry.NATURE_GOLEM.get(), AttributeReg.INFERNAL_RESISTANCE.get(), -15);
            event.add(EntityTypeRegistry.RIVER_GOLEM.get(), AttributeReg.NATURE_RESISTANCE.get(), 15);
            event.add(EntityTypeRegistry.RIVER_GOLEM.get(), AttributeReg.DEPTH_RESISTANCE.get(), 50);
            event.add(EntityTypeRegistry.RIVER_GOLEM.get(), AttributeReg.DEPTH_DAMAGE.get(), 2);
            event.add(EntityTypeRegistry.RIVER_GOLEM.get(), AttributeReg.INFERNAL_RESISTANCE.get(), -65);
            event.add(EntityTypeRegistry.SORCERER.get(), AttributeReg.ELEMENTAL_RESISTANCE.get(), 25);
            event.add(EntityTypeRegistry.CORRUPTED.get(), AttributeReg.INFERNAL_RESISTANCE.get(), -45);
            event.add(EntityTypeRegistry.CORRUPTED.get(), AttributeReg.NIHILITY_RESISTANCE.get(), 35);
            event.add(EntityTypeRegistry.CORRUPTED.get(), AttributeReg.NIHILITY_DAMAGE.get(), 2);
            event.add(EntityTypeRegistry.WICKED_SCORPION.get(), AttributeReg.INFERNAL_RESISTANCE.get(), -45);
            event.add(EntityTypeRegistry.WICKED_SCORPION.get(), AttributeReg.NIHILITY_RESISTANCE.get(), 65);
            event.add(EntityTypeRegistry.WICKED_SCORPION.get(), AttributeReg.NIHILITY_DAMAGE.get(), 6);
            event.add(EntityTypeRegistry.FLESH_SENTINEL.get(), AttributeReg.INFERNAL_RESISTANCE.get(), -45);
            event.add(EntityTypeRegistry.FLESH_SENTINEL.get(), AttributeReg.NIHILITY_RESISTANCE.get(), 35);
            event.add(EntityTypeRegistry.UNDEAD.get(), AttributeReg.INFERNAL_RESISTANCE.get(), -25);
            event.add(EntityTypeRegistry.UNDEAD.get(), AttributeReg.NIHILITY_RESISTANCE.get(), -25);
            event.add(EntityTypeRegistry.SCOURGE.get(), AttributeReg.NIHILITY_RESISTANCE.get(), -25);
            event.add(EntityTypeRegistry.SCOURGE.get(), AttributeReg.DEPTH_RESISTANCE.get(), 25);
            event.add(EntityTypeRegistry.SCOURGE.get(), AttributeReg.DEPTH_DAMAGE.get(), 2);
            event.add(EntityTypeRegistry.SWAMP_WANDERER.get(), AttributeReg.NIHILITY_RESISTANCE.get(), -25);
            event.add(EntityTypeRegistry.SWAMP_WANDERER.get(), AttributeReg.DEPTH_RESISTANCE.get(), 25);
            event.add(EntityTypeRegistry.SWAMP_WANDERER.get(), AttributeReg.DEPTH_DAMAGE.get(), 2);
            event.add(EntityTypeRegistry.DRAUGR.get(), AttributeReg.INFERNAL_RESISTANCE.get(), -15);
            event.add(EntityTypeRegistry.KING_CRAB.get(), AttributeReg.INFERNAL_RESISTANCE.get(), -25);
            event.add(EntityTypeRegistry.KING_CRAB.get(), AttributeReg.DEPTH_RESISTANCE.get(), 50);
            event.add(EntityTypeRegistry.KING_CRAB.get(), AttributeReg.DEPTH_DAMAGE.get(), 2);

            event.add(EntityType.DROWNED, AttributeReg.DEPTH_RESISTANCE.get(), 25);
            event.add(EntityType.DROWNED, AttributeReg.INFERNAL_RESISTANCE.get(), -25);
            event.add(EntityType.HUSK, AttributeReg.INFERNAL_RESISTANCE.get(), -15);
            event.add(EntityType.ZOMBIE, AttributeReg.INFERNAL_RESISTANCE.get(), -15);
            event.add(EntityType.ZOMBIE_HORSE, AttributeReg.INFERNAL_RESISTANCE.get(), -15);
            event.add(EntityType.ZOMBIE_VILLAGER, AttributeReg.INFERNAL_RESISTANCE.get(), -15);
            event.add(EntityType.ZOMBIFIED_PIGLIN, AttributeReg.INFERNAL_RESISTANCE.get(), 35);
            event.add(EntityType.SKELETON, AttributeReg.INFERNAL_RESISTANCE.get(), -15);
            event.add(EntityType.SKELETON_HORSE, AttributeReg.INFERNAL_RESISTANCE.get(), -15);
            event.add(EntityType.CREEPER, AttributeReg.NATURE_RESISTANCE.get(), 35); // plant theory
            event.add(EntityType.SPIDER, AttributeReg.NATURE_RESISTANCE.get(), 15);
            event.add(EntityType.CAVE_SPIDER, AttributeReg.NATURE_RESISTANCE.get(), 15);
            event.add(EntityType.SLIME, AttributeReg.DEPTH_RESISTANCE.get(), 35);
            event.add(EntityType.MAGMA_CUBE, AttributeReg.DEPTH_RESISTANCE.get(), -50);
            event.add(EntityType.MAGMA_CUBE, AttributeReg.INFERNAL_RESISTANCE.get(), 25);
            event.add(EntityType.MAGMA_CUBE, AttributeReg.NIHILITY_RESISTANCE.get(), -25);
            event.add(EntityType.WITHER, AttributeReg.INFERNAL_RESISTANCE.get(), 100);
            event.add(EntityType.WITHER_SKELETON, AttributeReg.INFERNAL_RESISTANCE.get(), 50);
            event.add(EntityType.WITHER_SKELETON, AttributeReg.NATURE_RESISTANCE.get(), -15);
            event.add(EntityType.SNOW_GOLEM, AttributeReg.INFERNAL_RESISTANCE.get(), -35);
            event.add(EntityType.SNOW_GOLEM, AttributeReg.NIHILITY_RESISTANCE.get(), -25);
            event.add(EntityType.IRON_GOLEM, AttributeReg.NIHILITY_RESISTANCE.get(), -25);
            event.add(EntityType.STRIDER, AttributeReg.INFERNAL_RESISTANCE.get(), 50);
            event.add(EntityType.GUARDIAN, AttributeReg.INFERNAL_RESISTANCE.get(), -25);
            event.add(EntityType.ELDER_GUARDIAN, AttributeReg.INFERNAL_RESISTANCE.get(), -50);
            event.add(EntityType.GUARDIAN, AttributeReg.DEPTH_RESISTANCE.get(), 25);
            event.add(EntityType.ELDER_GUARDIAN, AttributeReg.DEPTH_RESISTANCE.get(), 50);
            event.add(EntityType.STRAY, AttributeReg.ELEMENTAL_RESISTANCE.get(), -15);
            event.add(EntityType.STRAY, AttributeReg.INFERNAL_RESISTANCE.get(), -15);
            event.add(EntityType.PHANTOM, AttributeReg.NIHILITY_RESISTANCE.get(), -35);
            event.add(EntityType.PHANTOM, AttributeReg.INFERNAL_RESISTANCE.get(), -15);
            event.add(EntityType.GHAST, AttributeReg.INFERNAL_RESISTANCE.get(), 25);
            event.add(EntityType.GHAST, AttributeReg.DEPTH_RESISTANCE.get(), 25);
            event.add(EntityType.GHAST, AttributeReg.NIHILITY_RESISTANCE.get(), -25);
            event.add(EntityType.BLAZE, AttributeReg.INFERNAL_RESISTANCE.get(), 45);
            event.add(EntityType.BLAZE, AttributeReg.DEPTH_RESISTANCE.get(), -25);
            event.add(EntityType.VEX, AttributeReg.ELEMENTAL_RESISTANCE.get(), -25);
            event.add(EntityType.WARDEN, AttributeReg.ELEMENTAL_RESISTANCE.get(), 45);
            event.add(EntityType.WITCH, AttributeReg.ELEMENTAL_RESISTANCE.get(), 25);
            event.add(EntityType.WITCH, AttributeReg.NIHILITY_RESISTANCE.get(), -35);
            event.add(EntityType.ENDERMAN, AttributeReg.ELEMENTAL_RESISTANCE.get(), 15);
            event.add(EntityType.ENDERMAN, AttributeReg.NIHILITY_RESISTANCE.get(), -15);
            event.add(EntityType.SHULKER, AttributeReg.ELEMENTAL_RESISTANCE.get(), 15);
            event.add(EntityType.SHULKER, AttributeReg.NIHILITY_RESISTANCE.get(), -35);
            event.add(EntityType.ALLAY, AttributeReg.ELEMENTAL_RESISTANCE.get(), 15);
        }

        @SubscribeEvent
        public static void gatherData(GatherDataEvent event){
            DataGenerator generator = event.getGenerator();
            PackOutput packOutput = generator.getPackOutput();
            ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
            java.util.concurrent.CompletableFuture<net.minecraft.core.HolderLookup.Provider> lookupProvider = event.getLookupProvider();

            ModBlockTagsProvider blockTagsProvider = new ModBlockTagsProvider(packOutput, lookupProvider, existingFileHelper);
            generator.addProvider(event.includeServer(), blockTagsProvider);
            generator.addProvider(event.includeServer(), new ModItemTagsProvider(packOutput, lookupProvider, blockTagsProvider.contentsGetter(), existingFileHelper));
            generator.addProvider(event.includeServer(), LootTableGen.create(packOutput));
            generator.addProvider(event.includeServer(), new RecipeGen(packOutput));
            
            generator.addProvider(event.includeServer(), new ModWorldGenProvider(packOutput, lookupProvider));
            generator.addProvider(event.includeServer(), new net.minecraftforge.common.data.ForgeAdvancementProvider(packOutput, lookupProvider, existingFileHelper, java.util.List.of(new ModAdvancements())));
            
            generator.addProvider(event.includeClient(), new BlockStateGen(packOutput, existingFileHelper));
            generator.addProvider(event.includeClient(), new ModItemModelProvider(packOutput, existingFileHelper));
            generator.addProvider(event.includeClient(), new ModSoundProvider(packOutput, existingFileHelper));
        }
    }
}