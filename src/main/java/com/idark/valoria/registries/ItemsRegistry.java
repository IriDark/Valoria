package com.idark.valoria.registries;

import com.idark.valoria.*;
import com.idark.valoria.client.particle.*;
import com.idark.valoria.core.network.*;
import com.idark.valoria.core.network.packets.particle.*;
import com.idark.valoria.registries.item.*;
import com.idark.valoria.registries.item.armor.*;
import com.idark.valoria.registries.item.armor.item.*;
import com.idark.valoria.registries.item.skins.*;
import com.idark.valoria.registries.item.types.*;
import com.idark.valoria.registries.item.types.KatanaItem.*;
import com.idark.valoria.registries.item.types.consumables.*;
import com.idark.valoria.registries.item.types.curio.*;
import com.idark.valoria.registries.item.types.curio.charm.*;
import com.idark.valoria.registries.item.types.curio.charm.rune.*;
import com.idark.valoria.registries.item.types.curio.hands.*;
import com.idark.valoria.registries.item.types.elemental.*;
import com.idark.valoria.registries.item.types.ranged.*;
import com.idark.valoria.registries.item.types.ranged.bows.*;
import com.idark.valoria.registries.item.types.shield.*;
import com.idark.valoria.util.*;
import net.minecraft.*;
import net.minecraft.client.resources.language.*;
import net.minecraft.core.*;
import net.minecraft.core.component.*;
import net.minecraft.core.particles.*;
import net.minecraft.core.registries.*;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.*;
import net.minecraft.server.level.*;
import net.minecraft.sounds.*;
import net.minecraft.util.*;
import net.minecraft.world.effect.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.*;
import net.minecraft.world.entity.ai.attributes.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.food.*;
import net.minecraft.world.inventory.tooltip.*;
import net.minecraft.world.item.ArmorItem.*;
import net.minecraft.world.item.*;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.component.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.material.*;
import net.minecraft.world.phys.*;
import net.neoforged.api.distmarker.*;
import net.neoforged.bus.api.*;
import net.neoforged.neoforge.common.*;
import net.neoforged.neoforge.registries.*;
import org.jetbrains.annotations.*;
import org.joml.*;
import pro.komaru.tridot.api.*;
import pro.komaru.tridot.client.gfx.particle.data.*;
import pro.komaru.tridot.common.registry.book.*;
import pro.komaru.tridot.common.registry.item.armor.*;
import pro.komaru.tridot.common.registry.item.builders.AbstractArmorBuilder.*;
import pro.komaru.tridot.common.registry.item.components.*;
import pro.komaru.tridot.common.registry.item.components.TextComponent;
import pro.komaru.tridot.common.registry.item.skins.*;
import pro.komaru.tridot.common.registry.item.types.*;
import pro.komaru.tridot.util.*;
import pro.komaru.tridot.util.struct.data.*;

import java.awt.*;
import java.lang.Math;
import java.util.List;
import java.util.function.*;

public class ItemsRegistry{
    public static final DeferredRegister<Item> BLOCK_ITEMS = DeferredRegister.create(Registries.ITEM, Valoria.ID);
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(Registries.ITEM, Valoria.ID);
    public static DeferredHolder<Item, Item>
    // Block items
    shadeBoat, shadeChestBoat,
    eldritchBoat, eldritchChestBoat,
    dreadwoodBoat, dreadwoodChestBoat,

    // armor
    fallenCollectorHood, fallenCollectorCoat, fallenCollectorLeggings, fallenCollectorBoots,
    blackGoldHelmet, blackGoldChestplate, blackGoldLeggings, blackGoldBoots,
    cobaltHelmet, cobaltChestplate, cobaltLeggings, cobaltBoots,
    samuraiKabuto, samuraiChestplate, samuraiLeggings, samuraiBoots,
    marshHelmet, marshChestplate, marshLeggings, marshBoots,
    etherealHelmet, etherealChestplate, etherealLeggings, etherealBoots,
    spiderHelmet, spiderChestplate, spiderLeggings, spiderBoots,
    crimtaneHelmet, crimtaneChestplate, crimtaneLeggings, crimtaneBoots,
    pyratiteHelmet, pyratiteChestplate, pyratiteLeggings, pyratiteBoots,
    natureHelmet, natureChestplate, natureLeggings, natureBoots,
    depthHelmet, depthChestplate, depthLeggings, depthBoots,
    infernalHelmet, infernalChestplate, infernalLeggings, infernalBoots,
    awakenedVoidHelmet, awakenedVoidChestplate, awakenedVoidLeggings, awakenedVoidBoots,
    phantasmHelmet, phantasmChestplate, phantasmLeggings, phantasmBoots,

    // materials
    wornFabric, rawCobalt, runicDust, amberGem, amethystGem, rubyGem, sapphireGem, wickedAmethyst, soulShard, unchargedShard, spiderFang, spiderChitin, remains, crimtaneIngot,
    natureGift, oceanicShell, oceanicPearl, infernalStone, rottenBone, marshCloth, painCrystal, nihilityShard, illusionStone, elementalCrystal,
    natureCore, aquariusCore, infernalCore, voidCore, unstableCore, cleansingOrb,
    valoriaPortalFrameShard, blackGoldUpgrade, natureUpgrade, aquariusUpgrade, infernalUpgrade, voidUpgrade,
    gaibRoot, karusakanRoot, shadeBlossomLeaf, shadeBlossomSeeds, aloePiece, crabClaw, crabShell,
    dunestoneBrick, tombstoneBrick, ambaneStoneBrick, limestoneBrick, crystalStoneBrick, voidStoneBrick,
    bronzeIngot, bronzeNugget, pearliumIngot, cobaltIngot, cobaltNugget, etherealShard, blackGold, blackGoldNugget, ancientIngot, natureIngot, aquariusIngot, infernalIngot, voidIngot, jade, pyratite, pyratitePlate, relicGold, ancientShard,
    emptyGazer, emptyWinglet, emptyTotem,

    // skin
    arcaneTrim, icyScytheFragment, lotusScytheFragment, deathOfCrabsFragment, muramasaFragment, murasameFragment, fishFragment, neroFragment, cyberpunkQunatumFragment, midnightQunatumFragment, theFallenTrim, starDivider,

    // loot bags
    starterBundle, minersBag, gemBag, necromancerTreasureBag, crystalTreasureBag, dryadorTreasureBag, firronTreasureBag, dirtGeode, stoneGeode,

    // locators
    cryptLocator, fortressLocator,

    // boss summonables
    necromancerGrimoire, suspiciousGem, harmonyCrown, obsidianHeart,

    // misc
    debugItem, summonBook, soulCollectorEmpty, soulCollector, voidKey, spectralBladeThrown, pick,
    codex, page, rot,

    // weapons
    flameSword,
    club, clawhook, bronzeSword, spectralBlade, corpseCleaver, boneShuriken,
    blackGoldHammer, bronzeHammer, infernalHammer, voidHammer,
    samuraiKunai, samuraiPoisonedKunai, samuraiKatana, samuraiLongBow,
    samuraiPickaxe, samuraiAxe, samuraiShovel, samuraiHoe, samuraiMultiTool,
    silkenBlade, silkenKunai, silkenWakizashi, meatCutter, quantumReaper, bloodHound,
    blazeReap, gunpowderCharge, pyratiteCharge,
    ironKatana, goldenKatana, diamondKatana, netheriteKatana, murasama,
    ironScythe, goldenScythe, diamondScythe, netheriteScythe, beast,
    woodenSpear, stoneSpear, ironSpear, goldenSpear, diamondSpear, netheriteSpear, pyratiteSpear, glaive,
    woodenRapier, stoneRapier, ironRapier, goldenRapier, diamondRapier, netheriteRapier,
    throwableBomb, dynamite, acorn, poisonedAcorn, crystalShard,

    // tools
    jadeSword, jadeKatana, jadeScythe, jadeSpear, jadePickaxe, jadeAxe, jadeShovel, jadeHoe, jadeBow, jadeCrossbow, jadeMultiTool,
    pearliumSword, pearliumPickaxe, pearliumAxe, pearliumShovel, pearliumHoe, pearliumMultiTool,
    cobaltSword, cobaltPickaxe, cobaltAxe, cobaltShovel, cobaltHoe, cobaltMultiTool,
    etherealSword, etherealSpear, etherealPickaxe, etherealAxe, etherealMultiTool,
    crimtaneSword, crimtaneScythe, crimtanePickaxe, crimtaneAxe, crimtaneShovel, crimtaneHoe, crimtaneMultiTool,
    ent, natureScythe, naturePickaxe, natureAxe, natureShovel, natureHoe, natureMultiTool, natureBow, natureCrossbow, natureSpear, natureArrow,
    coralReef, aquariusScythe, aquariusPickaxe, aquariusAxe, aquariusShovel, aquariusHoe, aquariusMultiTool, aquariusBow, aquariusCrossbow, aquariusSpear, aquariusArrow,
    infernalSword, infernalScythe, infernalPickaxe, infernalAxe, infernalShovel, infernalHoe, infernalMultiTool, infernalBow, infernalCrossbow, infernalSpear, infernalArrow,
    voidEdge, voidScythe, voidPickaxe, voidAxe, voidShovel, voidHoe, voidMultiTool, voidBow, voidCrossbow, voidSpear, wickedArrow,
    phantom, phantasmBow, phantasmCrossbow, eternity, pyratiteArrow, soulArrow,

    // event
    holidayCandy, holidayKatana, holidayPickaxe, holidayAxe, candyCorn, pumpkinBomb, wraithKatana, reaperScythe, dreadAxe, soulReaver,
    redEnvelopeCommon, redEnvelopeUncommon, redEnvelopeRare, redEnvelopeEpic, lunarSword, lunarKatana, lunarScythe, lunarSpear, lunarPickaxe, lunarAxe, lunarBow,

    // accessories
    ironChain, ironNecklaceAmber, ironNecklaceDiamond, ironNecklaceEmerald, ironNecklaceRuby, ironNecklaceSapphire, ironNecklaceHealth, ironNecklaceArmor, ironNecklaceWealth, ironRogueNecklace,
    goldenChain, goldenNecklaceAmber, goldenNecklaceDiamond, goldenNecklaceEmerald, goldenNecklaceRuby, goldenNecklaceSapphire, goldenNecklaceHealth, goldenNecklaceArmor, goldenNecklaceWealth, goldenRogueNecklace,
    netheriteChain, netheriteNecklaceAmber, netheriteNecklaceDiamond, netheriteNecklaceEmerald, netheriteNecklaceRuby, netheriteNecklaceSapphire, netheriteNecklaceHealth, netheriteNecklaceArmor, netheriteNecklaceWealth, netheriteRogueNecklace,
    ironEyeNecklace, goldenEyeNecklace, netheriteEyeNecklace, ironSunNecklace, goldenSunNecklace, netheriteSunNecklace, ironMoonNecklace, goldenMoonNecklace, netheriteMoonNecklace, ironCelestialNecklace, goldenCelestialNecklace, netheriteCelestialNecklace,
    leatherBelt, samuraiBelt,
    ironRing, ironRingAmber, ironRingDiamond, ironRingRuby, ironRingEmerald, ironRingSapphire,
    goldenRing, goldenRingAmber, goldenRingDiamond, goldenRingRuby, goldenRingEmerald, goldenRingSapphire,
    netheriteRing, netheriteRingAmber, netheriteRingDiamond, netheriteRingRuby, netheriteRingEmerald, netheriteRingSapphire, riftRing,
    leatherGloves, ironGloves, goldenGloves, diamondGloves, netheriteGloves,
    voidCrystal, amberTotem, amberWinglet, amberGazer, emeraldTotem, emeraldWinglet, emeraldGazer, amethystTotem, amethystWinglet, amethystGazer, rubyTotem, rubyWinglet, rubyGazer,
    theFallenCollectorCrown, brokenMonocle, monocle, jewelryBag, pickNecklace,
    bandage, harmonyHeart, depthHeart, devilHeart, nihiltiyHeart, medicatedHarmonyHeart, medicatedDepthHeart, medicatedDevilHeart, medicatedNihilityHeart, elementalHeart, elementalCharm,
    skeletalVambrace, magmaticVambrace, magmaticGauntlet,
    natureGolemCore, riverGolemCore, magmaticGolemCore, elementalGolemCore,

    leatherScavengerArmor, ironScavengerArmor, goldScavengerArmor, diamondScavengerArmor, netheriteScavengerArmor,

    nihilityMonitor, respirator, gasMask,

    // pets
    //pixiePet,

    // runes
    lithicRune, lithicRuneVision, lithicRuneWealth, lithicRuneCurses, lithicRuneStrength, lithicRuneAccuracy, lithicRuneDeep,
    rune, runeVision, runeWealth, runeCurses, runeStrength, runeAccuracy, runeDeep, runePyro, runeCold,
    voidSlateRune, voidSlateRuneVision, voidSlateRuneWealth, voidSlateRuneCurses, voidSlateRuneStrength, voidSlateRuneAccuracy, voidSlateRuneDeep, voidSlateRunePyro, sacredVoidSlateRune, voidSlateRuneNihility, voidSlateRuneVampiric,
    aloeBandage, aloeBandageUpgraded, shadeBlossomBandage,

    // consumables
    healingVial, healingFlask, healingElixir, cleansingVial, cleansingFlask, cleansingElixir, clarityVial, halloweenElixir,
    applePie, eyeChunk, taintedBerries, scavengerMeat, scavengerCookedMeat, cookedGlowVioletSprout, cookedAbyssalGlowfern, goblinMeat, cookedGoblinMeat, crabLeg, cookedCrablLeg, devilMeat, cookedDevilMeat, corruptedGar, cookedCorruptedGar, cup, cacaoCup, coffeeCup, teaCup, greenTeaCup, woodenCup, beerCup, rumCup, bottle, kvassBottle, wineBottle, akvavitBottle, sakeBottle, liquorBottle, rumBottle, meadBottle, cognacBottle, whiskeyBottle, cokeBottle, toxinsBottle,

    necromancerMusicDisc,
    draugrShield, bronzeShield, natureShield, aquariusShield, infernalShield, voidShield, phantasmShield, crimtaneShield, spiderShield, pyratiteShield, crabBuckler, wickedShield,

    // spawn eggs
    corruptedGarBucket,
    pumpkinContract, goblin, firron, pixie, entMob, natureGolem, dryador, riverGolem, kingCrab, draugr, swampWanderer, scourge, maggot, sorcerer, necromancer, undead, magmaticGolem, devil, imp, warmonger, warper, troll, shadeSpider, scavenger, scorchling, scorcher, scorpion, corruptedTroll, corrupted, fleshSentinel, wickedCrystal, crystal, mannequin;

    public static void load(IEventBus eventBus){
        blackGoldHelmet = registerItem("black_gold_helmet", () -> new PercentageArmorItem(ArmorRegistry.BLACK_GOLD.material(), Type.HELMET, new Properties().durability(Type.HELMET.getDurability(55))));
        blackGoldChestplate = registerItem("black_gold_chestplate", () -> new PercentageArmorItem(ArmorRegistry.BLACK_GOLD.material(), Type.CHESTPLATE, new Properties().durability(Type.CHESTPLATE.getDurability(55))));
        blackGoldLeggings = registerItem("black_gold_leggings", () -> new PercentageArmorItem(ArmorRegistry.BLACK_GOLD.material(), Type.LEGGINGS, new Properties().durability(Type.LEGGINGS.getDurability(55))));
        blackGoldBoots = registerItem("black_gold_boots", () -> new PercentageArmorItem(ArmorRegistry.BLACK_GOLD.material(), Type.BOOTS,  new Properties().durability(Type.BOOTS.getDurability(55))));
        fallenCollectorHood = registerItem("the_fallen_collector_hood", () -> new FallenCollectorArmorItem(ArmorRegistry.FALLEN_COLLECTOR.material(), Type.HELMET, new Properties().durability(Type.HELMET.getDurability(45))));
        fallenCollectorCoat = registerItem("the_fallen_collector_coat", () -> new FallenCollectorArmorItem(ArmorRegistry.FALLEN_COLLECTOR.material(), Type.CHESTPLATE, new Properties().durability(Type.CHESTPLATE.getDurability(45))));
        fallenCollectorLeggings = registerItem("the_fallen_collector_leggings", () -> new FallenCollectorArmorItem(ArmorRegistry.FALLEN_COLLECTOR.material(), Type.LEGGINGS, new Properties().durability(Type.LEGGINGS.getDurability(45))));
        fallenCollectorBoots = registerItem("the_fallen_collector_boots", () -> new FallenCollectorArmorItem(ArmorRegistry.FALLEN_COLLECTOR.material(), Type.BOOTS,  new Properties().durability(Type.BOOTS.getDurability(45))));
        cobaltHelmet = registerItem("cobalt_helmet", () -> new SkinableArmorItem(ArmorRegistry.COBALT.material(), Type.HELMET, new Item.Properties().durability(Type.HELMET.getDurability(46))));
        cobaltChestplate = registerItem("cobalt_chestplate", () -> new SkinableArmorItem(ArmorRegistry.COBALT.material(), Type.CHESTPLATE, new Item.Properties().durability(Type.CHESTPLATE.getDurability(46))));
        cobaltLeggings = registerItem("cobalt_leggings", () -> new SkinableArmorItem(ArmorRegistry.COBALT.material(), Type.LEGGINGS, new Item.Properties().durability(Type.LEGGINGS.getDurability(46))));
        cobaltBoots = registerItem("cobalt_boots", () -> new SkinableArmorItem(ArmorRegistry.COBALT.material(), Type.BOOTS, new Item.Properties().durability(Type.BOOTS.getDurability(46))));
        samuraiKabuto = registerItem("samurai_kabuto", () -> new SamuraiArmorItem(ArmorRegistry.SAMURAI.material(), Type.HELMET, new Item.Properties().durability(Type.HELMET.getDurability(55))));
        samuraiChestplate = registerItem("samurai_chestplate", () -> new SamuraiArmorItem(ArmorRegistry.SAMURAI.material(), Type.CHESTPLATE, new Item.Properties().durability(Type.CHESTPLATE.getDurability(55))));
        samuraiLeggings = registerItem("samurai_leggings", () -> new SamuraiArmorItem(ArmorRegistry.SAMURAI.material(), Type.LEGGINGS, new Item.Properties().durability(Type.LEGGINGS.getDurability(55))));
        samuraiBoots = registerItem("samurai_boots", () -> new SamuraiArmorItem(ArmorRegistry.SAMURAI.material(), Type.BOOTS, new Item.Properties().durability(Type.BOOTS.getDurability(55))));
        marshHelmet = registerItem("marsh_helmet", () -> new SkinableArmorItem(ArmorRegistry.MARSH.material(), Type.HELMET, new Item.Properties().durability(Type.HELMET.getDurability(58)).rarity(RarityRegistry.MARSH)));
        marshChestplate = registerItem("marsh_chestplate", () -> new SkinableArmorItem(ArmorRegistry.MARSH.material(), Type.CHESTPLATE, new Item.Properties().durability(Type.CHESTPLATE.getDurability(58)).rarity(RarityRegistry.MARSH)));
        marshLeggings = registerItem("marsh_leggings", () -> new SkinableArmorItem(ArmorRegistry.MARSH.material(), Type.LEGGINGS, new Item.Properties().durability(Type.LEGGINGS.getDurability(58)).rarity(RarityRegistry.MARSH)));
        marshBoots = registerItem("marsh_boots", () -> new SkinableArmorItem(ArmorRegistry.MARSH.material(), Type.BOOTS, new Item.Properties().durability(Type.BOOTS.getDurability(58)).rarity(RarityRegistry.MARSH)));
        etherealHelmet = registerEffectArmor("ethereal_helmet", Type.HELMET, ArmorRegistry.ETHEREAL.material(), new Item.Properties().durability(Type.HELMET.getDurability(60)).rarity(RarityRegistry.ETHEREAL));
        etherealChestplate = registerEffectArmor("ethereal_chestplate", Type.CHESTPLATE, ArmorRegistry.ETHEREAL.material(), new Item.Properties().durability(Type.CHESTPLATE.getDurability(60)).rarity(RarityRegistry.ETHEREAL));
        etherealLeggings = registerEffectArmor("ethereal_leggings", Type.LEGGINGS, ArmorRegistry.ETHEREAL.material(), new Item.Properties().durability(Type.LEGGINGS.getDurability(60)).rarity(RarityRegistry.ETHEREAL));
        etherealBoots = registerEffectArmor("ethereal_boots", Type.BOOTS, ArmorRegistry.ETHEREAL.material(), new Item.Properties().durability(Type.BOOTS.getDurability(60)).rarity(RarityRegistry.ETHEREAL));
        spiderHelmet = registerItem("spider_helmet", () -> new SpiderArmor(ArmorRegistry.SPIDER.material(), Type.HELMET, new Item.Properties().durability(Type.HELMET.getDurability(68)).rarity(RarityRegistry.SPIDER), 0.5f, new MobEffectInstance(MobEffects.WEAKNESS, 60)));
        spiderChestplate = registerItem("spider_chestplate", () -> new SpiderArmor(ArmorRegistry.SPIDER.material(), Type.CHESTPLATE, new Item.Properties().durability(Type.CHESTPLATE.getDurability(68)).rarity(RarityRegistry.SPIDER), 0.5f, new MobEffectInstance(MobEffects.BLINDNESS, 60)));
        spiderLeggings = registerItem("spider_leggings", () -> new SpiderArmor(ArmorRegistry.SPIDER.material(), Type.LEGGINGS, new Item.Properties().durability(Type.LEGGINGS.getDurability(68)).rarity(RarityRegistry.SPIDER), 0.5f, new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60)));
        spiderBoots = registerItem("spider_boots", () -> new SpiderArmor(ArmorRegistry.SPIDER.material(), Type.BOOTS, new Item.Properties().durability(Type.BOOTS.getDurability(68)).rarity(RarityRegistry.SPIDER), 0.5f, new MobEffectInstance(MobEffects.CONFUSION, 60)));
        pyratiteHelmet = registerItem("pyratite_helmet",  () -> new PyratiteArmorItem(Type.HELMET, ArmorRegistry.PYRATITE.material(), new Item.Properties().durability(Type.HELMET.getDurability(72)).rarity(RarityRegistry.PYRATITE)));
        pyratiteChestplate = registerItem("pyratite_chestplate",  () -> new PyratiteArmorItem(Type.CHESTPLATE, ArmorRegistry.PYRATITE.material(), new Item.Properties().durability(Type.CHESTPLATE.getDurability(72)).rarity(RarityRegistry.PYRATITE)));
        pyratiteLeggings = registerItem("pyratite_leggings",  () -> new PyratiteArmorItem(Type.LEGGINGS, ArmorRegistry.PYRATITE.material(), new Item.Properties().durability(Type.LEGGINGS.getDurability(72)).rarity(RarityRegistry.PYRATITE)));
        pyratiteBoots = registerItem("pyratite_boots",  () -> new PyratiteArmorItem(Type.BOOTS, ArmorRegistry.PYRATITE.material(), new Item.Properties().durability(Type.BOOTS.getDurability(72)).rarity(RarityRegistry.PYRATITE)));
        crimtaneHelmet = registerItem("crimtane_helmet",  () -> new CrimtaneArmor(Type.HELMET, ArmorRegistry.CRIMTANE.material(), new Item.Properties().durability(Type.HELMET.getDurability(72)).rarity(RarityRegistry.BLOODY)));
        crimtaneChestplate = registerItem("crimtane_chestplate",  () -> new CrimtaneArmor(Type.CHESTPLATE, ArmorRegistry.CRIMTANE.material(), new Item.Properties().durability(Type.CHESTPLATE.getDurability(72)).rarity(RarityRegistry.BLOODY)));
        crimtaneLeggings = registerItem("crimtane_leggings",  () -> new CrimtaneArmor(Type.LEGGINGS, ArmorRegistry.CRIMTANE.material(), new Item.Properties().durability(Type.LEGGINGS.getDurability(72)).rarity(RarityRegistry.BLOODY)));
        crimtaneBoots = registerItem("crimtane_boots",  () -> new CrimtaneArmor(Type.BOOTS, ArmorRegistry.CRIMTANE.material(), new Item.Properties().durability(Type.BOOTS.getDurability(72)).rarity(RarityRegistry.BLOODY)));

        // elemental
        natureHelmet = registerEffectArmor("nature_helmet", Type.HELMET, ArmorRegistry.NATURE.material(), new Item.Properties().durability(Type.HELMET.getDurability(66)).rarity(RarityRegistry.NATURE));
        natureChestplate = registerEffectArmor("nature_chestplate", Type.CHESTPLATE, ArmorRegistry.NATURE.material(), new Item.Properties().durability(Type.CHESTPLATE.getDurability(66)).rarity(RarityRegistry.NATURE));
        natureLeggings = registerEffectArmor("nature_leggings", Type.LEGGINGS, ArmorRegistry.NATURE.material(), new Item.Properties().durability(Type.LEGGINGS.getDurability(66)).rarity(RarityRegistry.NATURE));
        natureBoots = registerEffectArmor("nature_boots", Type.BOOTS, ArmorRegistry.NATURE.material(), new Item.Properties().durability(Type.BOOTS.getDurability(66)).rarity(RarityRegistry.NATURE));
        depthHelmet = registerEffectArmor("depth_helmet", Type.HELMET, ArmorRegistry.DEPTH.material(), new Item.Properties().durability(Type.HELMET.getDurability(72)).rarity(RarityRegistry.AQUARIUS));
        depthChestplate = registerEffectArmor("depth_chestplate", Type.CHESTPLATE, ArmorRegistry.DEPTH.material(), new Item.Properties().durability(Type.CHESTPLATE.getDurability(72)).rarity(RarityRegistry.AQUARIUS));
        depthLeggings = registerEffectArmor("depth_leggings", Type.LEGGINGS, ArmorRegistry.DEPTH.material(), new Item.Properties().durability(Type.LEGGINGS.getDurability(72)).rarity(RarityRegistry.AQUARIUS));
        depthBoots = registerEffectArmor("depth_boots", Type.BOOTS, ArmorRegistry.DEPTH.material(), new Item.Properties().durability(Type.BOOTS.getDurability(72)).rarity(RarityRegistry.AQUARIUS));
        infernalHelmet = registerItem("infernal_helmet", () -> new InfernalArmorItem(Type.HELMET, ArmorRegistry.INFERNAL.material(), new Item.Properties().durability(Type.HELMET.getDurability(76)).rarity(RarityRegistry.INFERNAL).fireResistant()));
        infernalChestplate = registerItem("infernal_chestplate", () -> new InfernalArmorItem(Type.CHESTPLATE, ArmorRegistry.INFERNAL.material(), new Item.Properties().durability(Type.CHESTPLATE.getDurability(76)).rarity(RarityRegistry.INFERNAL).fireResistant()));
        infernalLeggings = registerItem("infernal_leggings", () -> new InfernalArmorItem(Type.LEGGINGS, ArmorRegistry.INFERNAL.material(), new Item.Properties().durability(Type.LEGGINGS.getDurability(76)).rarity(RarityRegistry.INFERNAL).fireResistant()));
        infernalBoots = registerItem("infernal_boots", () -> new InfernalArmorItem(Type.BOOTS, ArmorRegistry.INFERNAL.material(), new Item.Properties().durability(Type.BOOTS.getDurability(76)).rarity(RarityRegistry.INFERNAL).fireResistant()));
        awakenedVoidHelmet = registerItem("awakened_void_helmet", () -> new VoidArmorItem(Type.HELMET, ArmorRegistry.VOID.material(), new Item.Properties().durability(Type.HELMET.getDurability(80)).rarity(RarityRegistry.VOID).fireResistant()));
        awakenedVoidChestplate = registerItem("awakened_void_chestplate", () -> new VoidArmorItem(Type.CHESTPLATE, ArmorRegistry.VOID.material(), new Item.Properties().durability(Type.CHESTPLATE.getDurability(80)).rarity(RarityRegistry.VOID).fireResistant()));
        awakenedVoidLeggings = registerItem("awakened_void_leggings", () -> new VoidArmorItem(Type.LEGGINGS, ArmorRegistry.VOID.material(), new Item.Properties().durability(Type.LEGGINGS.getDurability(80)).rarity(RarityRegistry.VOID).fireResistant()));
        awakenedVoidBoots = registerItem("awakened_void_boots", () -> new VoidArmorItem(Type.BOOTS, ArmorRegistry.VOID.material(), new Item.Properties().durability(Type.BOOTS.getDurability(80)).rarity(RarityRegistry.VOID).fireResistant()));
        phantasmHelmet = registerItem("phantasm_helmet", () -> new PhantasmArmor(ArmorRegistry.PHANTASM.material(), Type.HELMET, new Item.Properties().durability(Type.HELMET.getDurability(85)).rarity(RarityRegistry.PHANTASM).fireResistant()));
        phantasmChestplate = registerItem("phantasm_chestplate", () -> new PhantasmArmor(ArmorRegistry.PHANTASM.material(), Type.CHESTPLATE, new Item.Properties().durability(Type.CHESTPLATE.getDurability(85)).rarity(RarityRegistry.PHANTASM).fireResistant()));
        phantasmLeggings = registerItem("phantasm_leggings", () -> new PhantasmArmor(ArmorRegistry.PHANTASM.material(), Type.LEGGINGS, new Item.Properties().durability(Type.LEGGINGS.getDurability(85)).rarity(RarityRegistry.PHANTASM).fireResistant()));
        phantasmBoots = registerItem("phantasm_boots", () -> new PhantasmArmor(ArmorRegistry.PHANTASM.material(), Type.BOOTS, new Item.Properties().durability(Type.BOOTS.getDurability(85)).rarity(RarityRegistry.PHANTASM).fireResistant()));

        //materials
        gaibRoot = registerItem("gaib_root", () -> new Item(new Item.Properties().stacksTo(16)) {
            public void appendHoverText(ItemStack pStack, Item.TooltipContext pLevel, List<Component> pTooltipComponents, TooltipFlag pIsAdvanced){
                super.appendHoverText(pStack, pLevel, pTooltipComponents, pIsAdvanced);
                pTooltipComponents.add(Component.translatable("tooltip.valoria.gaib_roots").withStyle(ChatFormatting.GRAY));
            }
        });

        karusakanRoot = registerItem("karusakan_root", () -> new Item(new Item.Properties().stacksTo(16)));
        aloePiece = registerItem("aloe_piece");
        shadeBlossomLeaf = registerItem("shade_blossom_leaf");
        shadeBlossomSeeds = registerItem("shade_blossom_seeds", () -> new ItemNameBlockItem(BlockRegistry.shadeBlossom.get(), new Item.Properties()));

        crabClaw = registerItem("crab_claw");
        crabShell = registerItem("crab_shell");
        runicDust = registerItem("runic_dust");
        amberGem = registerItem("amber_gem", () -> new CrushableItem(new Item.Properties()));
        amethystGem = registerItem("amethyst_gem", () -> new CrushableItem(new Item.Properties()));
        rubyGem = registerItem("ruby_gem", () -> new CrushableItem(new Item.Properties()));
        sapphireGem = registerItem("sapphire_gem", () -> new CrushableItem(new Item.Properties()));
        wickedAmethyst = registerItem("wicked_amethyst", () -> new TransformShardItem(new Item.Properties().rarity(RarityRegistry.VOID)));
        soulShard = registerItem("soul_shard", () -> new TransformShardItem(new Item.Properties().rarity(RarityRegistry.SOUL)));
        unchargedShard = registerItem("uncharged_shard");
        wornFabric = registerItem("worn_fabric", Rarity.UNCOMMON);
        rawCobalt = registerItem("raw_cobalt");
        relicGold = registerItem("relic_gold", Rarity.EPIC);
        ancientShard = registerItem("ancient_shard", Rarity.EPIC);
        etherealShard = registerItem("ethereal_shard", RarityRegistry.ETHEREAL);
        spiderFang = registerItem("spider_fang", RarityRegistry.SPIDER);
        spiderChitin = registerItem("spider_chitin", RarityRegistry.SPIDER);
        remains = registerItem("remains", RarityRegistry.BLOODY);
        dunestoneBrick = registerItem("dunestone_brick");
        tombstoneBrick = registerItem("tombstone_brick");
        ambaneStoneBrick = registerItem("ambane_stone_brick");
        limestoneBrick = registerItem("limestone_brick");
        crystalStoneBrick = registerItem("crystal_stone_brick");
        voidStoneBrick = registerItem("void_stone_brick");
        bronzeNugget = registerItem("bronze_nugget");
        cobaltNugget = registerItem("cobalt_nugget");
        blackGoldNugget = registerItem("black_gold_nugget");
        bronzeIngot = registerItem("bronze_ingot");
        pearliumIngot = registerItem("pearlium_ingot");
        cobaltIngot = registerItem("cobalt_ingot");
        blackGold = registerItem("black_gold_ingot");
        ancientIngot = registerItem("ancient_ingot");
        crimtaneIngot = registerItem("crimtane_ingot", RarityRegistry.BLOODY);
        natureIngot = registerItem("nature_ingot", RarityRegistry.NATURE);
        aquariusIngot = registerItem("aquarius_ingot", RarityRegistry.AQUARIUS);
        infernalIngot = registerItem("infernal_ingot", () -> new Item(new Item.Properties().fireResistant().rarity(RarityRegistry.INFERNAL)));
        voidIngot = registerItem("void_ingot", RarityRegistry.VOID);
        pyratite = registerItem("pyratite", () -> new Item(new Item.Properties().fireResistant().rarity(RarityRegistry.PYRATITE)));
        pyratitePlate = registerItem("pyratite_plate", () -> new Item(new Item.Properties().fireResistant().rarity(RarityRegistry.PYRATITE)));
        jade = registerItem("jade");
        natureGift = registerItem("nature_gift", () -> new ParticleMaterialItem(new Item.Properties().rarity(RarityRegistry.NATURE), 0.35f, ColorParticleData.create(Pal.nature, Pal.vividCyan).build(), ParticleRegistry.SPHERE));
        rottenBone = registerItem("rotten_bone", () -> new ParticleMaterialItem(new Item.Properties().rarity(RarityRegistry.MARSH), 0.35f, ColorParticleData.create(Pal.vividGreen, Pal.cyan).build(), ParticleRegistry.SPHERE));
        marshCloth = registerItem("marsh_cloth", () -> new Item(new Item.Properties().rarity(RarityRegistry.MARSH)));
        oceanicShell = registerItem("oceanic_shell", () -> new ParticleMaterialItem(new Item.Properties().rarity(RarityRegistry.AQUARIUS), 0.35f, ColorParticleData.create(Pal.oceanic, Pal.magmatic).build(), ParticleRegistry.SPHERE));
        oceanicPearl = registerItem("oceanic_pearl");
        infernalStone = registerItem("infernal_stone", () -> new ParticleMaterialItem(new Item.Properties().fireResistant().rarity(RarityRegistry.INFERNAL), 0.35f, ColorParticleData.create(Pal.infernalBright, Pal.magmatic).build(), ParticleRegistry.SPHERE));
        painCrystal = registerItem("pain_crystal", () -> new ParticleMaterialItem(new Item.Properties().rarity(RarityRegistry.BLOODY), 0.35f, ColorParticleData.create(Pal.strongRed, Pal.moderateViolet).build(), ParticleRegistry.SPHERE));
        nihilityShard = registerItem("nihility_shard", () -> new ParticleMaterialItem(new Item.Properties().rarity(RarityRegistry.VOID), 0.35f, ColorParticleData.create(Pal.softMagenta).build(), ParticleRegistry.SPHERE));
        illusionStone = registerItem("illusion_stone", () -> new ParticleMaterialItem(new Item.Properties().rarity(RarityRegistry.PHANTASM), 0.35f, ColorParticleData.create(Pal.softBlue, Col.white).build(), ParticleRegistry.SPHERE));
        elementalCrystal = registerItem("elemental_crystal", () -> new ParticleMaterialItem(new Item.Properties().rarity(RarityRegistry.ELEMENTAL), 0.35f, ColorParticleData.create(Pal.nature, Pal.strongRed).build(), ParticleRegistry.SPHERE));
        natureCore = registerItem("nature_core", () -> new CoreItem(ParticleRegistry.SPHERE, new Item.Properties().fireResistant().rarity(RarityRegistry.NATURE), 1, Pal.nature, Pal.vividCyan, "nature_core"));
        aquariusCore = registerItem("aquarius_core", () -> new CoreItem(ParticleRegistry.SPHERE, new Item.Properties().fireResistant().rarity(RarityRegistry.AQUARIUS), 1, Pal.oceanic, Pal.magmatic, "aquarius_core"));
        infernalCore = registerItem("infernal_core", () -> new CoreItem(ParticleRegistry.SPHERE, new Item.Properties().fireResistant().rarity(RarityRegistry.INFERNAL), 1, Pal.infernalBright, Pal.magmatic, "infernal_core"));
        voidCore = registerItem("void_core", () -> new CoreItem(ParticleRegistry.SPHERE, new Item.Properties().fireResistant().rarity(RarityRegistry.VOID), 1, Pal.softMagenta, Pal.softMagenta, "void_core"));
        unstableCore = registerItem("unstable_core", () -> new UnstableCore(ParticleRegistry.SPHERE, new Item.Properties().fireResistant().rarity(RarityRegistry.ELEMENTAL), "unstable_core"));
        cleansingOrb = registerItem("cleansing_orb");

        valoriaPortalFrameShard = registerItem("valoria_portal_frame_shard");
        blackGoldUpgrade = registerItem("black_gold_upgrade_smithing_template", () -> new ElementalSmithingTemplateItem(new Item.Properties()));
        natureUpgrade = registerItem("nature_upgrade_smithing_template", () -> new ElementalSmithingTemplateItem(new Item.Properties()));
        aquariusUpgrade = registerItem("aquarius_upgrade_smithing_template", () -> new ElementalSmithingTemplateItem(new Item.Properties()));
        infernalUpgrade = registerItem("infernal_upgrade_smithing_template", () -> new ElementalSmithingTemplateItem(new Item.Properties().fireResistant()));
        voidUpgrade = registerItem("void_upgrade_smithing_template", () -> new ElementalSmithingTemplateItem(new Item.Properties()));
        deathOfCrabsFragment = registerItem("death_of_crabs_fragment", () -> new SkinFragmentItem(SkinsRegistry.DEATH_OF_CRABS, new Item.Properties(), () -> cobaltSword.get()));
        icyScytheFragment = registerItem("icy_scythe_fragment", () -> new SkinFragmentItem(SkinsRegistry.ICY, new Item.Properties(), () -> voidScythe.get()));
        lotusScytheFragment = registerItem("lotus_scythe_fragment", () -> new SkinFragmentItem(SkinsRegistry.LOTUS, new Item.Properties(), () -> voidScythe.get()));
        cyberpunkQunatumFragment = registerItem("cyberpunk_quantum_reaper_fragment", () -> new SkinFragmentItem(SkinsRegistry.CYBERPUNK, new Item.Properties(), () -> quantumReaper.get()));
        midnightQunatumFragment = registerItem("midnight_quantum_reaper_fragment", () -> new SkinFragmentItem(SkinsRegistry.MIDNIGHT, new Item.Properties(), () -> quantumReaper.get()));
        starDivider = registerItem("star_divider_fragment", () -> new SkinFragmentItem(SkinsRegistry.STAR_DIVIDER, new Item.Properties(), () -> quantumReaper.get()));
        muramasaFragment = registerItem("muramasa_fragment", () -> new SkinFragmentItem(SkinsRegistry.MURAMASA, new Item.Properties(), () -> murasama.get()));
        murasameFragment = registerItem("murasame_fragment", () -> new SkinFragmentItem(SkinsRegistry.MURASAME, new Item.Properties(), () -> murasama.get()));
        fishFragment = registerItem("fish_fragment", () -> new SkinFragmentItem(SkinsRegistry.FISH, new Item.Properties(), () -> murasama.get()));
        neroFragment = registerItem("nero_fragment", () -> new SkinFragmentItem(SkinsRegistry.NERO, new Item.Properties(), () -> phantom.get()));

        theFallenTrim = registerItem("the_fallen_trim", () -> new SkinTrimItem(SkinsRegistry.THE_FALLEN_COLLECTOR, new Item.Properties()));
        arcaneTrim = registerItem("arcane_trim", () -> new SkinTrimItem(SkinsRegistry.ARCANE_GOLD, new Item.Properties()));

        // loot bags
        dirtGeode = registerItem("dirt_geode", () -> new CrushableItem(new Item.Properties().rarity(Rarity.RARE)));
        stoneGeode = registerItem("stone_geode", () -> new CrushableItem(new Item.Properties().rarity(Rarity.RARE)));
        starterBundle = registerItem("starter_bundle", () -> new TreasureBag(Valoria.loc("items/start"), new Item.Properties().rarity(Rarity.UNCOMMON)));
        redEnvelopeCommon = registerItem("red_envelope_common", () -> new CardLootItem(Valoria.loc("items/red_envelope_common"), new Item.Properties().rarity(Rarity.COMMON)));
        redEnvelopeUncommon = registerItem("red_envelope_uncommon", () -> new CardLootItem(Valoria.loc("items/red_envelope_uncommon"), new Item.Properties().rarity(Rarity.UNCOMMON)));
        redEnvelopeRare = registerItem("red_envelope_rare", () -> new CardLootItem(Valoria.loc("items/red_envelope_rare"), new Item.Properties().rarity(Rarity.RARE)));
        redEnvelopeEpic = registerItem("red_envelope_epic", () -> new CardLootItem(Valoria.loc("items/red_envelope_epic"), new Item.Properties().rarity(Rarity.EPIC)));
        minersBag = registerItem("miners_bag", () -> new TreasureBag(Valoria.loc("items/miners_bag"), new Item.Properties().rarity(Rarity.EPIC)));
        gemBag = registerItem("gem_bag", () -> new TreasureBag(Valoria.loc("items/gem_bag"), new Item.Properties().rarity(Rarity.EPIC)));
        necromancerTreasureBag = registerItem("necromancer_treasure_bag", () -> new TreasureBag(Valoria.loc("items/necromancer_treasure_bag"), new Item.Properties().rarity(Rarity.EPIC)));
        crystalTreasureBag = registerItem("wicked_crystal_treasure_bag", () -> new TreasureBag(Valoria.loc("items/wicked_crystal_treasure_bag"), new Item.Properties().rarity(Rarity.EPIC)));
        dryadorTreasureBag = registerItem("dryador_treasure_bag", () -> new TreasureBag(Valoria.loc("items/dryador_treasure_bag"), new Item.Properties().rarity(Rarity.EPIC)));
        firronTreasureBag = registerItem("firron_treasure_bag", () -> new TreasureBag(Valoria.loc("items/firron_treasure_bag"), new Item.Properties().rarity(Rarity.EPIC)));

        // locators
        cryptLocator = registerItem("crypt_locator", () -> new StructureLocatorItem(Pal.seaGreen, TagsRegistry.NECROMANCER_CRYPT_LOCATOR, new Item.Properties()));
        fortressLocator = registerItem("fortress_locator", () -> new StructureLocatorItem(Pal.majestyPurple, TagsRegistry.FORTRESS_LOCATOR, new Item.Properties()));

        // boss summonables
        necromancerGrimoire = registerItem("necromancer_grimoire", () -> new BossDescriptionItem(EntityTypeRegistry.NECROMANCER::get, BlockRegistry.crypticAltar.get(), new Item.Properties()));
        suspiciousGem = registerItem("suspicious_gem", () -> new BossDescriptionItem(EntityTypeRegistry.WICKED_CRYSTAL::get, BlockRegistry.wickedAltar.get(), new Item.Properties().rarity(RarityRegistry.VOID)));
        harmonyCrown = registerItem("harmony_crown", () -> new BossSummonableItem(6, Level.OVERWORLD, EntityTypeRegistry.DRYADOR, new Item.Properties().rarity(RarityRegistry.NATURE)));
        obsidianHeart = registerItem("obsidian_heart", () -> new BossSummonableItem(8, Level.NETHER, EntityTypeRegistry.FIRRON, new Item.Properties().fireResistant().rarity(RarityRegistry.INFERNAL)));

        // misc
        debugItem = registerItem("debug_item", () -> new DebugItem(new Item.Properties()));
        summonBook = registerItem("summon_book", () -> new SummonBook(new Item.Properties().rarity(Rarity.EPIC)));
        soulCollectorEmpty = registerItem("soul_collector_empty", () -> new SoulCollectorItem(new Item.Properties().stacksTo(1).rarity(RarityRegistry.PHANTASM)));
        soulCollector = registerItem("soul_collector", () -> new SoulCollectorItem(50, 50, new Item.Properties().rarity(RarityRegistry.PHANTASM)));
        codex = registerItem("codex", () -> new CodexItem(new Item.Properties().stacksTo(1)));
        page = registerItem("page", () -> new CodexPageItem(new Item.Properties()));
        rot = registerItem("rot", () -> new RotItem(new Item.Properties()));

        voidKey = registerItem("void_key", () -> new Item(new Item.Properties().stacksTo(16).rarity(RarityRegistry.VOID)));
        pick = registerItem("prospectors_pick", () -> new PickItem(new Item.Properties().fireResistant().stacksTo(1).durability(64), 1, -2.8f, 5));

        // weapons
        flameSword = registerItem("flame_sword", () -> new FlameSwordItem(Tiers.NETHERITE, 5, -1.8f, new Properties().fireResistant()));
        club = registerItem("club", () -> new HitEffectItem(Tiers.WOOD, 5, -3.2f, new Item.Properties(), EffectApplier.of(EffectsRegistry.STUN, 60).withChance(0.1f)));
        bronzeHammer = registerItem("bronze_hammer", () -> new HammerItem(ItemTierRegistry.BRONZE, (int)ToolStats.hammer.damage, ToolStats.hammer.speed,new Item.Properties()));
        blackGoldHammer = registerItem("black_gold_hammer", () -> new HammerItem(ItemTierRegistry.BLACK_GOLD, (int)ToolStats.hammer.damage, ToolStats.hammer.speed, new Item.Properties()));
        infernalHammer = registerItem("infernal_hammer", () -> new HammerItem(ItemTierRegistry.INFERNAL, (int)ToolStats.hammer.damage, ToolStats.hammer.speed, new Item.Properties().fireResistant().rarity(RarityRegistry.INFERNAL)));
        voidHammer = registerItem("void_hammer", () -> new HammerItem(ItemTierRegistry.NIHILITY, (int)ToolStats.hammer.damage, ToolStats.hammer.speed, new Item.Properties().rarity(RarityRegistry.VOID)));
        clawhook = registerItem("clawhook", () -> new ClawhookItem(new Item.Properties().durability(125)));
        bronzeSword = registerItem("bronze_sword", () -> new SwordItem(ItemTierRegistry.BRONZE, new Item.Properties().attributes(SwordItem.createAttributes(ItemTierRegistry.BRONZE, 6, -2.4f))));
        quantumReaper = registerItem("quantum_reaper", () -> new SwordItem(ItemTierRegistry.NONE, new Item.Properties().rarity(RarityRegistry.VOID).attributes(SwordItem.createAttributes(ItemTierRegistry.NONE, 8, -3f))));

        bloodHound = registerItem("bloodhound", () -> new HoundItem(ItemTierRegistry.BLOOD, 2, -2.2f, new Item.Properties()));
        blazeReap = registerItem("blaze_reap", () -> new BlazeReapItem(ItemTierRegistry.BLAZE_REAP, 3, -3.4f, new Item.Properties()));
        gunpowderCharge = registerItem("gunpowder_charge", () -> new GunpowderCharge(4f, 25f, new Item.Properties()));
        pyratiteCharge = registerItem("pyratite_charge", () -> new GunpowderCharge(6f, 40f, new Item.Properties()));
        spectralBlade = registerItem("spectral_blade", () -> new SpectralBladeItem(16, ToolStats.sword.speed, new Item.Properties().durability(2500).rarity(RarityRegistry.PHANTASM)));
        throwableBomb = registerItem("throwable_bomb", () -> new ThrowableBombItem(Level.ExplosionInteraction.NONE, 2.45f, 60, new Item.Properties().stacksTo(16)));
        dynamite = registerItem("dynamite", () -> new ThrowableBombItem(3f, 60, new Item.Properties().stacksTo(16)));
        acorn = registerItem("acorn", () -> new AcornItem(new Item.Properties().stacksTo(16), false));
        poisonedAcorn = registerItem("poisoned_acorn", () -> new AcornItem(new Item.Properties().stacksTo(16), true));
        crystalShard = registerItem("crystal_shard", () -> new CrystalShardItem(6d, new Item.Properties().stacksTo(16), EffectApplier.of(MobEffects.WITHER, 120), EffectApplier.of(MobEffects.MOVEMENT_SLOWDOWN, 60)));

        // winter
        holidayCandy = registerItem("holiday_candy", () -> new Item(new Item.Properties().stacksTo(64).food(new FoodProperties.Builder().nutrition(1).saturationModifier(0.2f).build())));
        holidayKatana = registerItem("holiday_katana", () -> new KatanaItem(ItemTierRegistry.HOLIDAY, 2, -2.2f, new Item.Properties()));
        holidayPickaxe = registerItem("holiday_pickaxe", () -> new ValoriaPickaxe(ItemTierRegistry.HOLIDAY, -1, -3f, new Item.Properties()));
        holidayAxe = registerItem("holiday_axe", () -> new AxeItem(ItemTierRegistry.HOLIDAY, new Item.Properties().attributes(AxeItem.createAttributes(ItemTierRegistry.HOLIDAY, 1, -3f))));

        // lunar
        lunarSword = registerItem("lunar_sword", () -> new SwordItem(ItemTierRegistry.LUNAR, new Item.Properties().rarity(RarityRegistry.LUNAR).attributes(SwordItem.createAttributes(ItemTierRegistry.LUNAR, (int)ToolStats.sword.damage, ToolStats.sword.speed))));
        lunarKatana = registerItem("lunar_katana", () -> new KatanaItem.Builder(ToolStats.katana.damage, ToolStats.katana.speed, new Item.Properties().rarity(RarityRegistry.LUNAR)).removeLargeModelCheck().setTier(ItemTierRegistry.LUNAR).build());
        lunarScythe = registerItem("lunar_scythe",() -> new ScytheItem.Builder(ToolStats.scythe.damage, ToolStats.scythe.speed, new Properties().rarity(RarityRegistry.LUNAR)).setTier(ItemTierRegistry.LUNAR).build());
        lunarSpear = registerItem("lunar_spear", () -> new SpearItem(ItemTierRegistry.LUNAR, ToolStats.spear.damage, ToolStats.spear.speed, new Item.Properties().rarity(RarityRegistry.LUNAR)));
        lunarPickaxe = registerItem("lunar_pickaxe", () -> new ValoriaPickaxe(ItemTierRegistry.LUNAR, ToolStats.pickaxe.damage, ToolStats.pickaxe.speed, new Item.Properties().rarity(RarityRegistry.LUNAR)));
        lunarAxe = registerItem("lunar_axe", () -> new AxeItem(ItemTierRegistry.LUNAR, new Item.Properties().rarity(RarityRegistry.LUNAR).attributes(AxeItem.createAttributes(ItemTierRegistry.LUNAR, ToolStats.axe.damage, ToolStats.axe.speed))));
        lunarBow = registerItem("lunar_bow", () -> new ConfigurableBowItem(3, new Item.Properties().stacksTo(1).rarity(RarityRegistry.LUNAR)));

        // halloween
        candyCorn = registerItem("candy_corn", () -> new Item(new Item.Properties().rarity(RarityRegistry.HALLOWEEN).stacksTo(64).food(new FoodProperties.Builder().nutrition(1).saturationModifier(0.2f).build())));
        pumpkinBomb = registerItem("pumpkin_bomb", () -> new ThrowableBombItem(new Item.Properties().rarity(RarityRegistry.HALLOWEEN).stacksTo(16)));
        wraithKatana = registerItem("wraith_katana", () -> new KatanaItem.Builder(ToolStats.katana.damage, ToolStats.katana.speed, new Item.Properties().rarity(RarityRegistry.HALLOWEEN)).setTier(ItemTierRegistry.HALLOWEEN).setDashDistance(1.6f).setDashSound(SoundsRegistry.HALLOWEEN_SLICE.get()).removeLargeModelCheck().setOverlay(Valoria.loc("textures/gui/overlay/roots.png")).build());
        reaperScythe = registerItem("reaper_scythe", () -> new ScytheItem.Builder(ToolStats.scythe.damage, ToolStats.scythe.speed, new Properties().rarity(RarityRegistry.HALLOWEEN)).setEffects(EffectApplier.of(MobEffects.DARKNESS, 90).withChance(0.5f)).setAttackSound(SoundsRegistry.HALLOWEEN_SLICE.get()).setTier(ItemTierRegistry.HALLOWEEN).build());
        dreadAxe = registerItem("dread_axe", () -> new AxeItem(ItemTierRegistry.HALLOWEEN, new Item.Properties().rarity(RarityRegistry.HALLOWEEN).attributes(AxeItem.createAttributes(ItemTierRegistry.HALLOWEEN, ToolStats.axe.damage, ToolStats.axe.speed))));
        soulReaver = registerItem("soul_reaver", () -> new HitEffectItem(ItemTierRegistry.HALLOWEEN, (int)ToolStats.sword.damage, ToolStats.sword.speed, new Item.Properties().rarity(RarityRegistry.HALLOWEEN), EffectApplier.of(MobEffects.DARKNESS, 40).withChance(0.25f), EffectApplier.of(MobEffects.WEAKNESS, 60).withAmplifier(1).withChance(0.25f)));
        spectralBladeThrown = registerItem("spectral_blade_thrown"); // for rendering
        woodenSpear = registerItem("wooden_spear", () -> new SpearItem(Tiers.WOOD, ToolStats.spear.damage, ToolStats.spear.speed, new Item.Properties()));
        stoneSpear = registerItem("stone_spear", () -> new SpearItem(Tiers.STONE, ToolStats.spear.damage, ToolStats.spear.speed, new Item.Properties()));
        ironSpear = registerItem("iron_spear", () -> new SpearItem(Tiers.IRON, ToolStats.spear.damage, ToolStats.spear.speed, new Item.Properties()));
        goldenSpear = registerItem("golden_spear", () -> new SpearItem(Tiers.GOLD, ToolStats.spear.damage, ToolStats.spear.speed, new Item.Properties()));
        diamondSpear = registerItem("diamond_spear", () -> new SpearItem(Tiers.DIAMOND, ToolStats.spear.damage, ToolStats.spear.speed, new Item.Properties()));
        netheriteSpear = registerItem("netherite_spear", () -> new SpearItem(Tiers.NETHERITE, ToolStats.spear.damage, ToolStats.spear.speed, new Item.Properties().fireResistant()));
        pyratiteSpear = registerItem("pyratite_spear", () -> new SpearItem(ItemTierRegistry.PYRATITE, ToolStats.spear.damage, ToolStats.spear.speed, new Item.Properties().rarity(RarityRegistry.INFERNAL)));
        glaive = registerItem("glaive", () -> new GlaiveItem.Builder(9, -3.2f, new Item.Properties()).setCooldownTime(5, 50).setAttackRadius(2).build());
        woodenRapier = registerItem("wooden_rapier", () -> new SwordItem(Tiers.WOOD, new Item.Properties().attributes(SwordItem.createAttributes(Tiers.WOOD, 0, -1.8f))));
        stoneRapier = registerItem("stone_rapier", () -> new SwordItem(Tiers.STONE, new Item.Properties().attributes(SwordItem.createAttributes(Tiers.STONE, 0, -1.8f))));
        ironRapier = registerItem("iron_rapier", () -> new SwordItem(Tiers.IRON, new Item.Properties().attributes(SwordItem.createAttributes(Tiers.IRON, 1, -1.7f))));
        goldenRapier = registerItem("golden_rapier", () -> new SwordItem(Tiers.GOLD, new Item.Properties().attributes(SwordItem.createAttributes(Tiers.GOLD, 0, -1.5f))));
        diamondRapier = registerItem("diamond_rapier", () -> new SwordItem(Tiers.DIAMOND, new Item.Properties().attributes(SwordItem.createAttributes(Tiers.DIAMOND, 2, -1.5f))));
        netheriteRapier = registerItem("netherite_rapier", () -> new SwordItem(Tiers.NETHERITE, new Item.Properties().fireResistant().attributes(SwordItem.createAttributes(Tiers.NETHERITE, 2, -1.5f))));
        ironScythe = registerItem("iron_scythe", () -> new ScytheItem(Tiers.IRON, ToolStats.scythe.damage, ToolStats.scythe.speed, new Item.Properties()));
        goldenScythe = registerItem("golden_scythe", () -> new ScytheItem.Builder(ToolStats.scythe.damage, ToolStats.scythe.speed, new Item.Properties()).setTier(Tiers.GOLD).setAttackCount(2, 4).build());
        diamondScythe = registerItem("diamond_scythe", () -> new ScytheItem(Tiers.DIAMOND, ToolStats.scythe.damage, ToolStats.scythe.speed, new Item.Properties()));
        netheriteScythe = registerItem("netherite_scythe", () -> new ScytheItem(Tiers.NETHERITE, ToolStats.scythe.damage, ToolStats.scythe.speed, new Item.Properties().fireResistant()));
        beast = registerItem("beast", () -> new BeastScytheItem.Builder(ToolStats.scythe.damage, ToolStats.scythe.speed, new Item.Properties()).setTier(ItemTierRegistry.NONE).setCooldownTime(40, 150).build());
        ironKatana = registerItem("iron_katana", () -> new KatanaItem(Tiers.IRON, ToolStats.katana.damage, ToolStats.katana.speed, new Item.Properties()));
        goldenKatana = registerItem("golden_katana", () -> new KatanaItem(Tiers.GOLD, ToolStats.katana.damage, ToolStats.katana.speed, new Item.Properties()));
        diamondKatana = registerItem("diamond_katana", () -> new KatanaItem(Tiers.DIAMOND, ToolStats.katana.damage, ToolStats.katana.speed, 0.8f, new Item.Properties()));
        netheriteKatana = registerItem("netherite_katana", () -> new KatanaItem(Tiers.NETHERITE, ToolStats.katana.damage, ToolStats.katana.speed, 0.8f, new Item.Properties().fireResistant()));
        murasama = registerItem("murasama", ItemsRegistry::murasamaProps);
        samuraiKunai = registerItem("samurai_kunai", () -> new KunaiItem(6, new Item.Properties()));
        samuraiPoisonedKunai = registerItem("samurai_poisoned_kunai", () -> new KunaiItem(6, new Item.Properties(), EffectApplier.of(MobEffects.POISON, 170)));
        samuraiKatana = registerItem("samurai_katana", () -> new KatanaItem(ItemTierRegistry.SAMURAI, ToolStats.katana.damage, ToolStats.katana.speed, new Item.Properties()));
        samuraiLongBow = registerItem("samurai_long_bow", () -> new ConfigurableBowItem(6, new Item.Properties().stacksTo(1).durability(684)));
        samuraiPickaxe = registerItem("samurai_pickaxe", () -> new ValoriaPickaxe(ItemTierRegistry.SAMURAI, ToolStats.pickaxe.damage, ToolStats.pickaxe.speed, new Item.Properties()));
        samuraiAxe = registerItem("samurai_axe", () -> new AxeItem(ItemTierRegistry.SAMURAI, new Item.Properties().attributes(AxeItem.createAttributes(ItemTierRegistry.SAMURAI, ToolStats.axe.damage, ToolStats.axe.speed))));
        samuraiShovel = registerItem("samurai_shovel", () -> new ShovelItem(ItemTierRegistry.SAMURAI, new Item.Properties().attributes(ShovelItem.createAttributes(ItemTierRegistry.SAMURAI, ToolStats.shovel.damage, ToolStats.shovel.speed))));
        samuraiHoe = registerItem("samurai_hoe", () -> new HoeItem(ItemTierRegistry.SAMURAI, new Item.Properties().attributes(HoeItem.createAttributes(ItemTierRegistry.SAMURAI, (int)(ToolStats.hoe.damage), ToolStats.hoe.speed))));
        samuraiMultiTool = registerItem("samurai_multi_tool", () -> new ValoriaMultiTool(ItemTierRegistry.SAMURAI, ToolStats.multiTool.damage, ToolStats.multiTool.speed, new Item.Properties()));
        silkenBlade = registerItem("silken_blade", () -> new HitEffectItem(ItemTierRegistry.SPIDER, ToolStats.sword.damage, ToolStats.sword.speed, new Item.Properties().rarity(RarityRegistry.SPIDER), EffectApplier.of(MobEffects.DARKNESS, 120).withChance(0.25f), EffectApplier.of(MobEffects.POISON, 45).withChance(0.25f)));
        silkenWakizashi = registerItem("silken_wakizashi", () -> new KatanaItem.Builder(ToolStats.katana.damage, ToolStats.katana.speed, new Item.Properties().rarity(RarityRegistry.SPIDER)).setTier(ItemTierRegistry.SPIDER).setDashDistance(1.5f).setEffects(EffectApplier.of(MobEffects.DARKNESS, 120).withChance(0.25f), EffectApplier.of(MobEffects.POISON, 45).withChance(0.25f)).removeLargeModelCheck().build());
        silkenKunai = registerItem("silken_kunai", () -> new KunaiItem(9, new Item.Properties().rarity(RarityRegistry.SPIDER), EffectApplier.of(MobEffects.DARKNESS, 120).withChance(0.25f), EffectApplier.of(MobEffects.POISON, 60).withChance(0.25f).withAmplifier(1)));

        pearliumSword = registerItem("pearlium_sword", () -> new ValoriaSword(ItemTierRegistry.PEARLIUM, ToolStats.sword.damage, ToolStats.sword.speed, new Item.Properties()));
        pearliumPickaxe = registerItem("pearlium_pickaxe", () -> new ValoriaPickaxe(ItemTierRegistry.PEARLIUM, ToolStats.pickaxe.damage, ToolStats.pickaxe.speed, new Item.Properties()));
        pearliumAxe = registerItem("pearlium_axe", () -> new AxeItem(ItemTierRegistry.PEARLIUM, new Item.Properties().attributes(AxeItem.createAttributes(ItemTierRegistry.PEARLIUM, ToolStats.axe.damage, ToolStats.axe.speed))));
        pearliumShovel = registerItem("pearlium_shovel", () -> new ShovelItem(ItemTierRegistry.PEARLIUM, new Item.Properties().attributes(ShovelItem.createAttributes(ItemTierRegistry.PEARLIUM, ToolStats.shovel.damage, ToolStats.shovel.speed))));
        pearliumHoe = registerItem("pearlium_hoe", () -> new HoeItem(ItemTierRegistry.PEARLIUM, new Item.Properties().attributes(HoeItem.createAttributes(ItemTierRegistry.PEARLIUM, (int)(ToolStats.hoe.damage), ToolStats.hoe.speed))));
        pearliumMultiTool = registerItem("pearlium_multi_tool", () -> new ValoriaMultiTool(ItemTierRegistry.PEARLIUM, ToolStats.multiTool.damage, ToolStats.multiTool.speed, new Item.Properties()));

        cobaltSword = registerItem("cobalt_sword", () -> new ValoriaSword(ItemTierRegistry.COBALT, ToolStats.large_sword.damage, ToolStats.large_sword.speed, new Item.Properties()));
        cobaltPickaxe = registerItem("cobalt_pickaxe", () -> new ValoriaPickaxe(ItemTierRegistry.COBALT, ToolStats.pickaxe.damage, ToolStats.pickaxe.speed, new Item.Properties()));
        cobaltAxe = registerItem("cobalt_axe", () -> new AxeItem(ItemTierRegistry.COBALT, new Item.Properties().attributes(AxeItem.createAttributes(ItemTierRegistry.COBALT, ToolStats.axe.damage, ToolStats.axe.speed))));
        cobaltShovel = registerItem("cobalt_shovel", () -> new ShovelItem(ItemTierRegistry.COBALT, new Item.Properties().attributes(ShovelItem.createAttributes(ItemTierRegistry.COBALT, ToolStats.shovel.damage, ToolStats.shovel.speed))));
        cobaltHoe = registerItem("cobalt_hoe", () -> new HoeItem(ItemTierRegistry.COBALT, new Item.Properties().attributes(HoeItem.createAttributes(ItemTierRegistry.COBALT, (int)(ToolStats.hoe.damage), ToolStats.hoe.speed))));
        cobaltMultiTool = registerItem("cobalt_multi_tool", () -> new ValoriaMultiTool(ItemTierRegistry.COBALT, ToolStats.multiTool.damage, ToolStats.multiTool.speed, new Item.Properties()));

        etherealSword = registerItem("ethereal_sword", () -> new EtherealSwordItem(ItemTierRegistry.ETHEREAL, ToolStats.sword.damage, ToolStats.sword.speed, new Item.Properties().rarity(RarityRegistry.ETHEREAL)));
        etherealSpear = registerItem("ethereal_spear", () -> new SpearItem(ItemTierRegistry.ETHEREAL, ToolStats.spear.damage, ToolStats.spear.speed, new Item.Properties().rarity(RarityRegistry.ETHEREAL)));
        etherealPickaxe = registerItem("ethereal_pickaxe", () -> new ValoriaPickaxe(ItemTierRegistry.ETHEREAL, ToolStats.pickaxe.damage, ToolStats.pickaxe.speed, new Item.Properties().rarity(RarityRegistry.ETHEREAL)));
        etherealAxe = registerItem("ethereal_axe", () -> new AxeItem(ItemTierRegistry.ETHEREAL, new Item.Properties().rarity(RarityRegistry.ETHEREAL).attributes(AxeItem.createAttributes(ItemTierRegistry.ETHEREAL, ToolStats.axe.damage, ToolStats.axe.speed))));
        etherealMultiTool = registerItem("ethereal_multi_tool", () -> new ValoriaMultiTool(ItemTierRegistry.ETHEREAL, ToolStats.multiTool.damage, ToolStats.multiTool.speed, new Item.Properties().rarity(RarityRegistry.ETHEREAL)));

        crimtaneSword = registerItem("crimtane_sword", () -> new ValoriaSword(ItemTierRegistry.BLOOD, ToolStats.sword.damage, ToolStats.sword.speed, new Item.Properties().rarity(RarityRegistry.BLOODY)));
        crimtaneScythe = registerItem("crimtane_scythe", () -> new ScytheItem(ItemTierRegistry.BLOOD, ToolStats.scythe.damage, ToolStats.scythe.speed, new Item.Properties().rarity(RarityRegistry.BLOODY)));
        crimtanePickaxe = registerItem("crimtane_pickaxe", () -> new ValoriaPickaxe(ItemTierRegistry.BLOOD, ToolStats.pickaxe.damage, ToolStats.pickaxe.speed, new Item.Properties().rarity(RarityRegistry.BLOODY)));
        crimtaneAxe = registerItem("crimtane_axe", () -> new AxeItem(ItemTierRegistry.BLOOD, new Item.Properties().rarity(RarityRegistry.BLOODY).attributes(AxeItem.createAttributes(ItemTierRegistry.BLOOD, ToolStats.axe.damage, ToolStats.axe.speed))));
        crimtaneShovel = registerItem("crimtane_shovel", () -> new ShovelItem(ItemTierRegistry.BLOOD, new Item.Properties().rarity(RarityRegistry.BLOODY).attributes(ShovelItem.createAttributes(ItemTierRegistry.BLOOD, ToolStats.shovel.damage, ToolStats.shovel.speed))));
        crimtaneHoe = registerItem("crimtane_hoe", () -> new HoeItem(ItemTierRegistry.BLOOD, new Item.Properties().rarity(RarityRegistry.BLOODY).attributes(HoeItem.createAttributes(ItemTierRegistry.BLOOD, (int)(ToolStats.hoe.damage), ToolStats.hoe.speed))));
        crimtaneMultiTool = registerItem("crimtane_multi_tool", () -> new ValoriaMultiTool(ItemTierRegistry.BLOOD, ToolStats.multiTool.damage, ToolStats.multiTool.speed, new Item.Properties().rarity(RarityRegistry.BLOODY)));
        meatCutter = registerItem("meatcutter", () -> new Builder(ToolStats.katana.damage, ToolStats.katana.speed, new Properties().rarity(RarityRegistry.BLOODY)).setDashDistance(1f).setEffects(EffectApplier.of(EffectsRegistry.BLEEDING, 120).withChance(0.25f)).build());
        corpseCleaver = registerItem("corpsecleaver", () -> new CorpseCleaverItem(ItemTierRegistry.BLOOD, 2, -2.4F, new Item.Properties().durability(1600).rarity(RarityRegistry.BLOODY)));
        boneShuriken = registerItem("bone_shuriken", () -> new ShurikenItem(12, new Item.Properties().rarity(RarityRegistry.BLOODY), EffectApplier.of(EffectsRegistry.BLEEDING, 120).withAmplifier(2)));

        jadeSword = registerItem("jade_sword", () -> new ValoriaSword(ItemTierRegistry.JADE, ToolStats.large_sword.damage, ToolStats.large_sword.speed, new Item.Properties()));
        jadeKatana = registerItem("jade_katana", () -> new KatanaItem.Builder(ToolStats.katana.damage, ToolStats.katana.speed, new Item.Properties()).setTier(ItemTierRegistry.JADE).setDashDistance(1.25f).build());
        jadeScythe = registerItem("jade_scythe", () -> new ScytheItem(ItemTierRegistry.JADE, ToolStats.scythe.damage, ToolStats.scythe.speed, new Item.Properties()));
        jadeSpear = registerItem("jade_spear", () -> new SpearItem(ItemTierRegistry.JADE, ToolStats.spear.damage, ToolStats.spear.speed, new Item.Properties()));
        jadePickaxe = registerItem("jade_pickaxe", () -> new ValoriaPickaxe(ItemTierRegistry.JADE, ToolStats.pickaxe.damage, ToolStats.pickaxe.speed, new Item.Properties()));
        jadeAxe = registerItem("jade_axe", () -> new AxeItem(ItemTierRegistry.JADE, new Item.Properties().attributes(AxeItem.createAttributes(ItemTierRegistry.JADE, ToolStats.axe.damage, ToolStats.axe.speed))));
        jadeShovel = registerItem("jade_shovel", () -> new ShovelItem(ItemTierRegistry.JADE, new Item.Properties().attributes(ShovelItem.createAttributes(ItemTierRegistry.JADE, ToolStats.shovel.damage, ToolStats.shovel.speed))));
        jadeHoe = registerItem("jade_hoe", () -> new HoeItem(ItemTierRegistry.JADE, new Item.Properties().attributes(HoeItem.createAttributes(ItemTierRegistry.JADE, (int)(ToolStats.hoe.damage), ToolStats.hoe.speed))));
        jadeMultiTool = registerItem("jade_multi_tool", () -> new ValoriaMultiTool(ItemTierRegistry.JADE, ToolStats.multiTool.damage, ToolStats.multiTool.speed, new Item.Properties()));
        jadeBow = registerItem("jade_bow", () -> new ConfigurableBowItem(5, 18, new Item.Properties().stacksTo(1).durability(1824)));
        jadeCrossbow = registerItem("jade_crossbow", () -> new ConfigurableCrossbow(5, new Item.Properties().stacksTo(1).durability(2124)));

        ent = registerItem("ent", () -> new NatureSwordItem(ItemTierRegistry.NATURE, ToolStats.large_sword.damage, ToolStats.large_sword.speed, new Item.Properties().rarity(RarityRegistry.NATURE)));
        natureScythe = registerItem("nature_scythe", () -> new NatureScytheItem(ItemTierRegistry.NATURE, ToolStats.scythe.damage, ToolStats.scythe.speed, new Item.Properties().rarity(RarityRegistry.NATURE)));
        natureSpear = registerItem("nature_spear", () -> new NatureSpearItem(ItemTierRegistry.NATURE, ToolStats.spear.damage, ToolStats.spear.speed, new Item.Properties().stacksTo(1).durability(1684).rarity(RarityRegistry.NATURE)));
        naturePickaxe = registerItem("nature_pickaxe", () -> new ValoriaPickaxe(ItemTierRegistry.NATURE, ToolStats.pickaxe.damage, ToolStats.pickaxe.speed, new Item.Properties().rarity(RarityRegistry.NATURE)));
        natureAxe = registerItem("nature_axe", () -> new AxeItem(ItemTierRegistry.NATURE, new Item.Properties().rarity(RarityRegistry.NATURE).attributes(AxeItem.createAttributes(ItemTierRegistry.NATURE, ToolStats.axe.damage, ToolStats.axe.speed))));
        natureShovel = registerItem("nature_shovel", () -> new ShovelItem(ItemTierRegistry.NATURE, new Item.Properties().rarity(RarityRegistry.NATURE).attributes(ShovelItem.createAttributes(ItemTierRegistry.NATURE, ToolStats.shovel.damage, ToolStats.shovel.speed))));
        natureHoe = registerItem("nature_hoe", () -> new HoeItem(ItemTierRegistry.NATURE, new Item.Properties().rarity(RarityRegistry.NATURE).attributes(HoeItem.createAttributes(ItemTierRegistry.NATURE, (int)(ToolStats.hoe.damage), ToolStats.hoe.speed))));
        natureMultiTool = registerItem("nature_multi_tool", () -> new ValoriaMultiTool(ItemTierRegistry.NATURE, ToolStats.multiTool.damage, ToolStats.multiTool.speed, new Item.Properties().rarity(RarityRegistry.NATURE)));
        natureBow = registerItem("nature_bow", () -> new ConfigurableBowItem(EntityTypeRegistry.NATURE_ARROW, 2, 1, new Item.Properties().stacksTo(1).durability(1024).rarity(RarityRegistry.NATURE)));
        natureCrossbow = registerItem("nature_crossbow", () -> new ConfigurableCrossbow(EntityTypeRegistry.NATURE_ARROW, 2, 1, new Item.Properties().stacksTo(1).durability(1224).rarity(RarityRegistry.NATURE)));

        coralReef = registerItem("coral_reef", () -> new CoralReefItem(ItemTierRegistry.AQUARIUS, ToolStats.large_sword.damage, ToolStats.large_sword.speed, new Item.Properties().rarity(RarityRegistry.AQUARIUS)));
        aquariusScythe = registerItem("aquarius_scythe", () -> new AquariusScytheItem(ItemTierRegistry.AQUARIUS, ToolStats.scythe.damage, ToolStats.scythe.speed, new Item.Properties().rarity(RarityRegistry.AQUARIUS)));
        aquariusSpear = registerItem("aquarius_spear", () -> new DepthSpearItem.Builder(ToolStats.spear.damage, ToolStats.spear.speed, new Item.Properties().stacksTo(1).durability(1684).rarity(RarityRegistry.AQUARIUS)).setTier(ItemTierRegistry.AQUARIUS).build());
        aquariusPickaxe = registerItem("aquarius_pickaxe", () -> new ValoriaPickaxe(ItemTierRegistry.AQUARIUS, ToolStats.pickaxe.damage, ToolStats.pickaxe.speed, new Item.Properties().rarity(RarityRegistry.AQUARIUS)));
        aquariusAxe = registerItem("aquarius_axe", () -> new AxeItem(ItemTierRegistry.AQUARIUS, new Item.Properties().rarity(RarityRegistry.AQUARIUS).attributes(AxeItem.createAttributes(ItemTierRegistry.AQUARIUS, ToolStats.axe.damage, ToolStats.axe.speed))));
        aquariusShovel = registerItem("aquarius_shovel", () -> new ShovelItem(ItemTierRegistry.AQUARIUS, new Item.Properties().rarity(RarityRegistry.AQUARIUS).attributes(ShovelItem.createAttributes(ItemTierRegistry.AQUARIUS, ToolStats.shovel.damage, ToolStats.shovel.speed))));
        aquariusHoe = registerItem("aquarius_hoe", () -> new HoeItem(ItemTierRegistry.AQUARIUS, new Item.Properties().rarity(RarityRegistry.AQUARIUS).attributes(HoeItem.createAttributes(ItemTierRegistry.AQUARIUS, (int)(ToolStats.hoe.damage), ToolStats.hoe.speed))));
        aquariusMultiTool = registerItem("aquarius_multi_tool", () -> new ValoriaMultiTool(ItemTierRegistry.AQUARIUS, ToolStats.multiTool.damage, ToolStats.multiTool.speed, new Item.Properties().rarity(RarityRegistry.AQUARIUS)));
        aquariusBow = registerItem("aquarius_bow", () -> new ConfigurableBowItem(EntityTypeRegistry.AQUARIUS_ARROW, 3, 2, new Item.Properties().stacksTo(1).durability(1324).fireResistant().rarity(RarityRegistry.AQUARIUS)));
        aquariusCrossbow = registerItem("aquarius_crossbow", () -> new ConfigurableCrossbow(EntityTypeRegistry.AQUARIUS_ARROW, 4, 3, new Item.Properties().fireResistant().stacksTo(1).durability(1462).rarity(RarityRegistry.AQUARIUS)));

        infernalSword = registerItem("infernal_sword", () -> new MagmaSwordItem(ItemTierRegistry.INFERNAL, ToolStats.large_sword.damage, ToolStats.large_sword.speed, new Item.Properties().fireResistant().rarity(RarityRegistry.INFERNAL)));
        infernalScythe = registerItem("infernal_scythe", () -> new InfernalScytheItem(ItemTierRegistry.INFERNAL, ToolStats.scythe.damage, ToolStats.scythe.speed, new Item.Properties().fireResistant().rarity(RarityRegistry.INFERNAL)));
        infernalSpear = registerItem("infernal_spear", () -> new InfernalSpearItem(ItemTierRegistry.INFERNAL, ToolStats.spear.damage, ToolStats.spear.speed, new Item.Properties().fireResistant().stacksTo(1).durability(1684).rarity(RarityRegistry.INFERNAL)));
        infernalPickaxe = registerItem("infernal_pickaxe", () -> new ValoriaPickaxe(ItemTierRegistry.INFERNAL, ToolStats.pickaxe.damage, ToolStats.pickaxe.speed, new Item.Properties().fireResistant().rarity(RarityRegistry.INFERNAL)));
        infernalAxe = registerItem("infernal_axe", () -> new AxeItem(ItemTierRegistry.INFERNAL, new Item.Properties().fireResistant().rarity(RarityRegistry.INFERNAL).attributes(AxeItem.createAttributes(ItemTierRegistry.INFERNAL, ToolStats.axe.damage, ToolStats.axe.speed))));
        infernalShovel = registerItem("infernal_shovel", () -> new ShovelItem(ItemTierRegistry.INFERNAL, new Item.Properties().fireResistant().rarity(RarityRegistry.INFERNAL).attributes(ShovelItem.createAttributes(ItemTierRegistry.INFERNAL, ToolStats.shovel.damage, ToolStats.shovel.speed))));
        infernalHoe = registerItem("infernal_hoe", () -> new HoeItem(ItemTierRegistry.INFERNAL, new Item.Properties().fireResistant().rarity(RarityRegistry.INFERNAL).attributes(HoeItem.createAttributes(ItemTierRegistry.INFERNAL, (int)(ToolStats.hoe.damage), ToolStats.hoe.speed))));
        infernalMultiTool = registerItem("infernal_multi_tool", () -> new ValoriaMultiTool(ItemTierRegistry.INFERNAL, ToolStats.multiTool.damage, ToolStats.multiTool.speed, new Item.Properties().fireResistant().rarity(RarityRegistry.INFERNAL)));
        infernalBow = registerItem("infernal_bow", () -> new ConfigurableBowItem(EntityTypeRegistry.INFERNAL_ARROW, 4, 3, new Item.Properties().fireResistant().stacksTo(1).durability(1684).rarity(RarityRegistry.INFERNAL)));
        infernalCrossbow = registerItem("infernal_crossbow", () -> new ConfigurableCrossbow(EntityTypeRegistry.INFERNAL_ARROW, 4, 3, new Item.Properties().fireResistant().stacksTo(1).durability(1824).rarity(RarityRegistry.INFERNAL)));

        voidEdge = registerItem("void_edge", () -> new VoidSwordItem(ItemTierRegistry.NIHILITY, ToolStats.large_sword.damage, ToolStats.large_sword.speed, new Item.Properties().rarity(RarityRegistry.VOID)));
        voidScythe = registerItem("void_scythe", () -> new VoidScytheItem.Builder(ToolStats.scythe.damage, ToolStats.scythe.speed, new Item.Properties().fireResistant().rarity(RarityRegistry.VOID)).setTier(ItemTierRegistry.NIHILITY).setEffects(EffectApplier.of(MobEffects.DARKNESS, 180).withChance(0.5f), EffectApplier.of(MobEffects.WEAKNESS, 60).withChance(0.5f)).build());
        voidSpear = registerItem("void_spear", () -> new VoidSpearItem(ItemTierRegistry.NIHILITY, ToolStats.spear.damage, ToolStats.spear.speed, new Item.Properties().stacksTo(1).durability(1684).rarity(RarityRegistry.VOID), EffectApplier.of(MobEffects.DARKNESS, 90)));
        voidPickaxe = registerItem("void_pickaxe", () -> new ValoriaPickaxe(ItemTierRegistry.NIHILITY, ToolStats.pickaxe.damage, ToolStats.pickaxe.speed, new Item.Properties().fireResistant().rarity(RarityRegistry.VOID)));
        voidAxe = registerItem("void_axe", () -> new AxeItem(ItemTierRegistry.NIHILITY, new Item.Properties().fireResistant().rarity(RarityRegistry.VOID).attributes(AxeItem.createAttributes(ItemTierRegistry.NIHILITY, ToolStats.axe.damage, ToolStats.axe.speed))));
        voidShovel = registerItem("void_shovel", () -> new ShovelItem(ItemTierRegistry.NIHILITY, new Item.Properties().fireResistant().rarity(RarityRegistry.VOID).attributes(ShovelItem.createAttributes(ItemTierRegistry.NIHILITY, ToolStats.shovel.damage, ToolStats.shovel.speed))));
        voidHoe = registerItem("void_hoe", () -> new HoeItem(ItemTierRegistry.NIHILITY, new Item.Properties().fireResistant().rarity(RarityRegistry.VOID).attributes(HoeItem.createAttributes(ItemTierRegistry.NIHILITY, (int)(ToolStats.hoe.damage), ToolStats.hoe.speed))));
        voidMultiTool = registerItem("void_multi_tool", () -> new ValoriaMultiTool(ItemTierRegistry.NIHILITY, ToolStats.multiTool.damage, ToolStats.multiTool.speed, new Item.Properties().rarity(RarityRegistry.VOID)));
        voidBow = registerItem("bow_of_darkness", () -> new ConfigurableBowItem(EntityTypeRegistry.WICKED_ARROW,4.25f, 4, new Item.Properties().stacksTo(1).durability(2048).fireResistant().rarity(RarityRegistry.VOID)));
        voidCrossbow = registerItem("void_crossbow", () -> new ConfigurableCrossbow(EntityTypeRegistry.WICKED_ARROW, 4.25f, 4, new Item.Properties().fireResistant().stacksTo(1).durability(2124).rarity(RarityRegistry.VOID)));

        phantom = registerItem("phantom", () -> new PhantomItem(ItemTierRegistry.PHANTOM, ToolStats.large_sword.damage, ToolStats.large_sword.speed, new Item.Properties().rarity(RarityRegistry.PHANTASM)));
        phantasmBow = registerItem("phantasm_bow", () -> new PhantasmBow(6, 4, new Item.Properties().fireResistant().stacksTo(1).durability(4028).rarity(RarityRegistry.PHANTASM)));
        phantasmCrossbow = registerItem("phantasm_crossbow", () -> new ConfigurableCrossbow(EntityTypeRegistry.PHANTOM_ARROW, 6, 4, new Item.Properties().fireResistant().stacksTo(1).durability(4124).rarity(RarityRegistry.PHANTASM)));

        natureArrow = registerItem("nature_arrow", () -> new NatureArrowItem(new Item.Properties().rarity(RarityRegistry.NATURE)));
        aquariusArrow = registerItem("aquarius_arrow", () -> new AquariusArrowItem(new Item.Properties().rarity(RarityRegistry.AQUARIUS)));
        infernalArrow = registerItem("infernal_arrow", () -> new InfernalArrowItem(new Item.Properties().fireResistant().rarity(RarityRegistry.INFERNAL)));
        wickedArrow = registerItem("wicked_arrow", () -> new WickedArrowItem(new Item.Properties().rarity(RarityRegistry.VOID)));
        pyratiteArrow = registerItem("pyratite_arrow", () -> new PyratiteArrowItem(new Item.Properties().rarity(RarityRegistry.PYRATITE)));
        soulArrow = registerItem("soul_arrow", () -> new SoulArrowItem(new Item.Properties().rarity(RarityRegistry.AQUARIUS)));
        eternity = registerItem("eternity");

        // accessories
        ironChain = registerItem("iron_chain", () -> new CurioAccessoryItem.Builder(Tiers.IRON, new Properties().stacksTo(1).rarity(Rarity.COMMON))
        .setTexPath(Valoria.loc("textures/curio/necklace/"))
        .addAttr(Attributes.ARMOR, new AttributeData(0.05f, Operation.ADD_VALUE))
        .build());

        ironNecklaceAmber = registerItem("iron_necklace_amber", () -> new CurioAccessoryItem.Builder(Tiers.IRON, new Properties().stacksTo(1).durability(320).rarity(Rarity.COMMON))
        .setTexPath(Valoria.loc("textures/curio/necklace/"))
        .addAttr(Attributes.KNOCKBACK_RESISTANCE, new AttributeData(0.005f, Operation.ADD_VALUE))
        .addEffect(EffectApplier.of(MobEffects.DIG_SPEED, 600))
        .build());

        ironNecklaceDiamond = registerItem("iron_necklace_diamond", () -> new CurioAccessoryItem.Builder(Tiers.IRON, new Properties().stacksTo(1).durability(320).rarity(Rarity.COMMON))
        .setTexPath(Valoria.loc("textures/curio/necklace/"))
        .addAttr(Attributes.ARMOR, new AttributeData(2.5f, Operation.ADD_VALUE))
        .addAttr(Attributes.ARMOR_TOUGHNESS, new AttributeData(0.5f, Operation.ADD_VALUE))
        .build());

        ironNecklaceEmerald = registerItem("iron_necklace_emerald", () -> new CurioAccessoryItem.Builder(Tiers.IRON, new Properties().stacksTo(1).durability(320).rarity(Rarity.COMMON))
        .setTexPath(Valoria.loc("textures/curio/necklace/"))
        .addAttr(Attributes.LUCK, new AttributeData(1.45f, Operation.ADD_VALUE))
        .build());

        ironNecklaceRuby = registerItem("iron_necklace_ruby", () -> new CurioAccessoryItem.Builder(Tiers.IRON, new Properties().stacksTo(1).durability(320).rarity(Rarity.COMMON))
        .setTexPath(Valoria.loc("textures/curio/necklace/"))
        .addAttr(Attributes.MAX_HEALTH, new AttributeData(1f, Operation.ADD_VALUE))
        .build());

        ironNecklaceSapphire = registerItem("iron_necklace_sapphire", () -> new CurioAccessoryItem.Builder(Tiers.IRON, new Properties().stacksTo(1).durability(320).rarity(Rarity.COMMON))
        .setTexPath(Valoria.loc("textures/curio/necklace/"))
        .addAttr(Attributes.MOVEMENT_SPEED, new AttributeData(0.05f, Operation.ADD_MULTIPLIED_TOTAL))
        .build());

        ironNecklaceHealth = registerItem("iron_necklace_health", () -> new CurioAccessoryItem.Builder(Tiers.IRON, new Properties().stacksTo(1).durability(320).rarity(Rarity.COMMON))
        .setTexPath(Valoria.loc("textures/curio/necklace/"))
        .addAttr(Attributes.MAX_HEALTH, new AttributeData(0.05f, Operation.ADD_MULTIPLIED_TOTAL))
        .build());

        ironNecklaceArmor = registerItem("iron_necklace_armor", () -> new CurioAccessoryItem.Builder(Tiers.IRON, new Properties().stacksTo(1).durability(320).rarity(Rarity.COMMON))
        .setTexPath(Valoria.loc("textures/curio/necklace/"))
        .addAttr(Attributes.ARMOR, new AttributeData(0.05f, Operation.ADD_MULTIPLIED_TOTAL))
        .build());

        ironNecklaceWealth = registerItem("iron_necklace_wealth", () -> new CurioAccessoryItem.Builder(Tiers.IRON, new Properties().stacksTo(1).durability(320).rarity(Rarity.COMMON))
        .setTexPath(Valoria.loc("textures/curio/necklace/"))
        .addAttr(Attributes.LUCK, new AttributeData(2.5f, Operation.ADD_VALUE))
        .build());

        ironRogueNecklace = registerItem("iron_rogue_necklace", () -> new CurioAccessoryItem.Builder(Tiers.IRON, new Properties().stacksTo(1).durability(320).rarity(Rarity.COMMON))
        .setTexPath(Valoria.loc("textures/curio/necklace/"))
        .addAttr(Attributes.ATTACK_SPEED, new AttributeData(0.075f, Operation.ADD_MULTIPLIED_TOTAL))
        .addAttr(AttributeReg.MISS_CHANCE, new AttributeData(5f, Operation.ADD_VALUE))
        .build());

        ironEyeNecklace = registerItem("iron_eye_necklace", () -> new EyeNecklaceItem.NecklaceBuilder(Tiers.IRON, new Properties().stacksTo(1).rarity(Rarity.RARE))
        .addNegativeAttr(Attributes.MAX_HEALTH, new AttributeData(-0.05f, Operation.ADD_MULTIPLIED_TOTAL))
        .addNegativeAttr(Attributes.ATTACK_DAMAGE, new  AttributeData(-0.05f, Operation.ADD_MULTIPLIED_TOTAL))
        .addAttr(Attributes.MAX_HEALTH, new AttributeData(0.05f, Operation.ADD_MULTIPLIED_TOTAL))
        .addAttr(Attributes.ATTACK_DAMAGE, new  AttributeData(0.03f, Operation.ADD_MULTIPLIED_TOTAL))
        .setTexPath(Valoria.loc("textures/curio/necklace/"))
        .build());

        goldenEyeNecklace = registerItem("golden_eye_necklace", () -> new EyeNecklaceItem.NecklaceBuilder(Tiers.GOLD, new Properties().stacksTo(1).rarity(Rarity.EPIC))
        .addNegativeAttr(Attributes.MAX_HEALTH, new AttributeData(-0.05f, Operation.ADD_MULTIPLIED_TOTAL))
        .addNegativeAttr(Attributes.ATTACK_DAMAGE, new  AttributeData(-0.05f, Operation.ADD_MULTIPLIED_TOTAL))
        .addAttr(Attributes.MAX_HEALTH, new AttributeData(0.10f, Operation.ADD_MULTIPLIED_TOTAL))
        .addAttr(Attributes.ATTACK_DAMAGE, new  AttributeData(0.05f, Operation.ADD_MULTIPLIED_TOTAL))
        .setTexPath(Valoria.loc("textures/curio/necklace/"))
        .build());

        netheriteEyeNecklace = registerItem("netherite_eye_necklace", () -> new EyeNecklaceItem.NecklaceBuilder(Tiers.NETHERITE, new Properties().fireResistant().stacksTo(1).rarity(Rarity.EPIC))
        .addNegativeAttr(Attributes.MAX_HEALTH, new AttributeData(-0.05f, Operation.ADD_MULTIPLIED_TOTAL))
        .addNegativeAttr(Attributes.ATTACK_DAMAGE, new  AttributeData(-0.05f, Operation.ADD_MULTIPLIED_TOTAL))
        .addAttr(Attributes.MAX_HEALTH, new AttributeData(0.15f, Operation.ADD_MULTIPLIED_TOTAL))
        .addAttr(Attributes.ATTACK_DAMAGE, new  AttributeData(0.07f, Operation.ADD_MULTIPLIED_TOTAL))
        .setTexPath(Valoria.loc("textures/curio/necklace/"))
        .build());

        ironSunNecklace = registerItem("iron_sun_necklace", () -> new CelestialNecklaceItem.CelestialBuilder(Tiers.IRON, new Properties().stacksTo(1).rarity(Rarity.RARE))
        .addAttr(Attributes.MAX_HEALTH, new AttributeData(0.05f, Operation.ADD_MULTIPLIED_TOTAL))
        .addAttr(Attributes.ATTACK_DAMAGE, new AttributeData(0.03f, Operation.ADD_MULTIPLIED_TOTAL))
        .setTexPath(Valoria.loc("textures/curio/necklace/"))
        .build());

        goldenSunNecklace = registerItem("golden_sun_necklace", () -> new CelestialNecklaceItem.CelestialBuilder(Tiers.GOLD, new Properties().stacksTo(1).rarity(Rarity.EPIC))
        .addAttr(Attributes.MAX_HEALTH, new AttributeData(0.10f, Operation.ADD_MULTIPLIED_TOTAL))
        .addAttr(Attributes.ATTACK_DAMAGE, new AttributeData(0.05f, Operation.ADD_MULTIPLIED_TOTAL))
        .setTexPath(Valoria.loc("textures/curio/necklace/"))
        .build());

        netheriteSunNecklace = registerItem("netherite_sun_necklace", () -> new CelestialNecklaceItem.CelestialBuilder(Tiers.NETHERITE, new Properties().fireResistant().stacksTo(1).rarity(Rarity.EPIC))
        .addAttr(Attributes.MAX_HEALTH, new AttributeData(0.15f, Operation.ADD_MULTIPLIED_TOTAL))
        .addAttr(Attributes.ATTACK_DAMAGE, new AttributeData(0.07f, Operation.ADD_MULTIPLIED_TOTAL))
        .setTexPath(Valoria.loc("textures/curio/necklace/"))
        .build());

        ironMoonNecklace = registerItem("iron_moon_necklace", () -> new CelestialNecklaceItem.CelestialBuilder(Tiers.IRON, new Properties().stacksTo(1).rarity(Rarity.RARE))
        .addNightAttr(Attributes.MOVEMENT_SPEED, new AttributeData(0.05f, Operation.ADD_MULTIPLIED_TOTAL))
        .addNightAttr(Attributes.ATTACK_SPEED, new AttributeData(0.05f, Operation.ADD_MULTIPLIED_TOTAL))
        .setTexPath(Valoria.loc("textures/curio/necklace/"))
        .build());

        goldenMoonNecklace = registerItem("golden_moon_necklace", () -> new CelestialNecklaceItem.CelestialBuilder(Tiers.GOLD, new Properties().stacksTo(1).rarity(Rarity.EPIC))
        .addNightAttr(Attributes.MOVEMENT_SPEED, new AttributeData(0.10f, Operation.ADD_MULTIPLIED_TOTAL))
        .addNightAttr(Attributes.ATTACK_SPEED, new AttributeData(0.10f, Operation.ADD_MULTIPLIED_TOTAL))
        .setTexPath(Valoria.loc("textures/curio/necklace/"))
        .build());

        netheriteMoonNecklace = registerItem("netherite_moon_necklace", () -> new CelestialNecklaceItem.CelestialBuilder(Tiers.NETHERITE, new Properties().fireResistant().stacksTo(1).rarity(Rarity.EPIC))
        .addNightAttr(Attributes.MOVEMENT_SPEED, new AttributeData(0.15f, Operation.ADD_MULTIPLIED_TOTAL))
        .addNightAttr(Attributes.ATTACK_SPEED, new AttributeData(0.15f, Operation.ADD_MULTIPLIED_TOTAL))
        .setTexPath(Valoria.loc("textures/curio/necklace/"))
        .build());

        ironCelestialNecklace = registerItem("iron_celestial_necklace", () -> new CelestialNecklaceItem.CelestialBuilder(Tiers.IRON, new Properties().stacksTo(1).rarity(Rarity.EPIC))
        .addNightAttr(Attributes.MOVEMENT_SPEED, new AttributeData(0.05f, Operation.ADD_MULTIPLIED_TOTAL))
        .addNightAttr(Attributes.ATTACK_SPEED, new AttributeData(0.05f, Operation.ADD_MULTIPLIED_TOTAL))
        .addAttr(Attributes.MAX_HEALTH, new AttributeData(0.05f, Operation.ADD_MULTIPLIED_TOTAL))
        .addAttr(Attributes.ATTACK_DAMAGE, new AttributeData(0.03f, Operation.ADD_MULTIPLIED_TOTAL))
        .setTexPath(Valoria.loc("textures/curio/necklace/"))
        .build());

        goldenCelestialNecklace = registerItem("golden_celestial_necklace", () -> new CelestialNecklaceItem.CelestialBuilder(Tiers.GOLD, new Properties().stacksTo(1).rarity(Rarity.EPIC))
        .addNightAttr(Attributes.MOVEMENT_SPEED, new AttributeData(0.10f, Operation.ADD_MULTIPLIED_TOTAL))
        .addNightAttr(Attributes.ATTACK_SPEED, new AttributeData(0.10f, Operation.ADD_MULTIPLIED_TOTAL))
        .addAttr(Attributes.MAX_HEALTH, new AttributeData(0.10f, Operation.ADD_MULTIPLIED_TOTAL))
        .addAttr(Attributes.ATTACK_DAMAGE, new AttributeData(0.05f, Operation.ADD_MULTIPLIED_TOTAL))
        .setTexPath(Valoria.loc("textures/curio/necklace/"))
        .build());

        netheriteCelestialNecklace = registerItem("netherite_celestial_necklace", () -> new CelestialNecklaceItem.CelestialBuilder(Tiers.NETHERITE, new Properties().fireResistant().stacksTo(1).rarity(Rarity.EPIC))
        .addNightAttr(Attributes.MOVEMENT_SPEED, new AttributeData(0.15f, Operation.ADD_MULTIPLIED_TOTAL))
        .addNightAttr(Attributes.ATTACK_SPEED, new AttributeData(0.15f, Operation.ADD_MULTIPLIED_TOTAL))
        .addAttr(Attributes.MAX_HEALTH, new AttributeData(0.15f, Operation.ADD_MULTIPLIED_TOTAL))
        .addAttr(Attributes.ATTACK_DAMAGE, new AttributeData(0.07f, Operation.ADD_MULTIPLIED_TOTAL))
        .setTexPath(Valoria.loc("textures/curio/necklace/"))
        .build());

        goldenChain = registerItem("golden_chain", () -> new CurioAccessoryItem.Builder(Tiers.GOLD, new Properties().stacksTo(1).rarity(Rarity.COMMON))
        .setTexPath(Valoria.loc("textures/curio/necklace/"))
        .addAttr(Attributes.ARMOR, new AttributeData(0.1f, Operation.ADD_VALUE))
        .build());

        goldenNecklaceAmber = registerItem("golden_necklace_amber", () -> new CurioAccessoryItem.Builder(Tiers.GOLD, new Properties().stacksTo(1).durability(200).rarity(Rarity.UNCOMMON))
        .setTexPath(Valoria.loc("textures/curio/necklace/"))
        .addAttr(Attributes.KNOCKBACK_RESISTANCE, new AttributeData(0.01f, Operation.ADD_VALUE))
        .addEffect(EffectApplier.of(MobEffects.DIG_SPEED, 600))
        .build());

        goldenNecklaceDiamond = registerItem("golden_necklace_diamond", () -> new CurioAccessoryItem.Builder(Tiers.GOLD, new Properties().stacksTo(1).durability(200).rarity(Rarity.UNCOMMON))
        .setTexPath(Valoria.loc("textures/curio/necklace/"))
        .addAttr(Attributes.ARMOR, new AttributeData(3f, Operation.ADD_VALUE))
        .addAttr(Attributes.ARMOR_TOUGHNESS, new AttributeData(0.75f, Operation.ADD_VALUE))
        .build());

        goldenNecklaceEmerald = registerItem("golden_necklace_emerald", () -> new CurioAccessoryItem.Builder(Tiers.GOLD, new Properties().stacksTo(1).durability(200).rarity(Rarity.UNCOMMON))
        .setTexPath(Valoria.loc("textures/curio/necklace/"))
        .addAttr(Attributes.LUCK, new AttributeData(2f, Operation.ADD_VALUE))
        .build());

        goldenNecklaceRuby = registerItem("golden_necklace_ruby", () -> new CurioAccessoryItem.Builder(Tiers.GOLD, new Properties().stacksTo(1).durability(200).rarity(Rarity.UNCOMMON))
        .setTexPath(Valoria.loc("textures/curio/necklace/"))
        .addAttr(Attributes.MAX_HEALTH, new AttributeData(1.5f, Operation.ADD_VALUE))
        .build());

        goldenNecklaceSapphire = registerItem("golden_necklace_sapphire", () -> new CurioAccessoryItem.Builder(Tiers.GOLD, new Properties().stacksTo(1).durability(200).rarity(Rarity.UNCOMMON))
        .setTexPath(Valoria.loc("textures/curio/necklace/"))
        .addAttr(Attributes.MOVEMENT_SPEED, new AttributeData(0.075f, Operation.ADD_MULTIPLIED_TOTAL))
        .build());

        goldenNecklaceHealth = registerItem("golden_necklace_health", () -> new CurioAccessoryItem.Builder(Tiers.GOLD, new Properties().stacksTo(1).durability(200).rarity(Rarity.UNCOMMON))
        .setTexPath(Valoria.loc("textures/curio/necklace/"))
        .addAttr(Attributes.MAX_HEALTH, new AttributeData(0.08f, Operation.ADD_MULTIPLIED_TOTAL))
        .build());

        goldenNecklaceArmor = registerItem("golden_necklace_armor", () -> new CurioAccessoryItem.Builder(Tiers.GOLD, new Properties().stacksTo(1).durability(200).rarity(Rarity.UNCOMMON))
        .setTexPath(Valoria.loc("textures/curio/necklace/"))
        .addAttr(Attributes.ARMOR, new AttributeData(0.08f, Operation.ADD_MULTIPLIED_TOTAL))
        .build());

        goldenNecklaceWealth = registerItem("golden_necklace_wealth", () -> new CurioAccessoryItem.Builder(Tiers.GOLD, new Properties().stacksTo(1).durability(200).rarity(Rarity.UNCOMMON))
        .setTexPath(Valoria.loc("textures/curio/necklace/"))
        .addAttr(Attributes.LUCK, new AttributeData(3.25f, Operation.ADD_VALUE))
        .build());

        goldenRogueNecklace = registerItem("golden_rogue_necklace", () -> new CurioAccessoryItem.Builder(Tiers.GOLD, new Properties().stacksTo(1).durability(200).rarity(Rarity.UNCOMMON))
        .setTexPath(Valoria.loc("textures/curio/necklace/"))
        .addAttr(Attributes.ATTACK_SPEED, new AttributeData(0.10f, Operation.ADD_MULTIPLIED_TOTAL))
        .addAttr(AttributeReg.MISS_CHANCE, new AttributeData(10f, Operation.ADD_VALUE))
        .build());

        netheriteChain = registerItem("netherite_chain", () -> new CurioAccessoryItem.Builder(Tiers.NETHERITE, new Properties().fireResistant().stacksTo(1).rarity(Rarity.COMMON))
        .setTexPath(Valoria.loc("textures/curio/necklace/"))
        .addAttr(Attributes.ARMOR, new AttributeData(0.1f, Operation.ADD_VALUE))
        .build());

        netheriteNecklaceAmber = registerItem("netherite_necklace_amber", () -> new CurioAccessoryItem.Builder(Tiers.NETHERITE, new Properties().fireResistant().stacksTo(1).durability(500).rarity(Rarity.RARE))
        .setTexPath(Valoria.loc("textures/curio/necklace/"))
        .addAttr(Attributes.KNOCKBACK_RESISTANCE, new AttributeData(0.015f, Operation.ADD_VALUE))
        .addEffect(EffectApplier.of(MobEffects.DIG_SPEED, 600))
        .build());

        netheriteNecklaceDiamond = registerItem("netherite_necklace_diamond", () -> new CurioAccessoryItem.Builder(Tiers.NETHERITE, new Properties().fireResistant().stacksTo(1).durability(500).rarity(Rarity.RARE))
        .setTexPath(Valoria.loc("textures/curio/necklace/"))
        .addAttr(Attributes.ARMOR, new AttributeData(5f, Operation.ADD_VALUE))
        .addAttr(Attributes.ARMOR_TOUGHNESS, new AttributeData(0.5f, Operation.ADD_VALUE))
        .build());

        netheriteNecklaceEmerald = registerItem("netherite_necklace_emerald", () -> new CurioAccessoryItem.Builder(Tiers.NETHERITE, new Properties().fireResistant().stacksTo(1).durability(500).rarity(Rarity.RARE))
        .setTexPath(Valoria.loc("textures/curio/necklace/"))
        .addAttr(Attributes.LUCK, new AttributeData(2.75f, Operation.ADD_VALUE))
        .build());

        netheriteNecklaceRuby = registerItem("netherite_necklace_ruby", () -> new CurioAccessoryItem.Builder(Tiers.NETHERITE, new Properties().fireResistant().stacksTo(1).durability(500).rarity(Rarity.RARE))
        .setTexPath(Valoria.loc("textures/curio/necklace/"))
        .addAttr(Attributes.MAX_HEALTH, new AttributeData(2f, Operation.ADD_VALUE))
        .build());

        netheriteNecklaceSapphire = registerItem("netherite_necklace_sapphire", () -> new CurioAccessoryItem.Builder(Tiers.NETHERITE, new Properties().fireResistant().stacksTo(1).durability(500).rarity(Rarity.RARE))
        .setTexPath(Valoria.loc("textures/curio/necklace/"))
        .addAttr(Attributes.MOVEMENT_SPEED, new AttributeData(0.10f, Operation.ADD_MULTIPLIED_TOTAL))
        .build());

        netheriteNecklaceHealth = registerItem("netherite_necklace_health", () -> new CurioAccessoryItem.Builder(Tiers.NETHERITE, new Properties().fireResistant().stacksTo(1).durability(500).rarity(Rarity.RARE))
        .setTexPath(Valoria.loc("textures/curio/necklace/"))
        .addAttr(Attributes.MAX_HEALTH, new AttributeData(0.12f, Operation.ADD_MULTIPLIED_TOTAL))
        .build());

        netheriteNecklaceArmor = registerItem("netherite_necklace_armor", () -> new CurioAccessoryItem.Builder(Tiers.NETHERITE, new Properties().fireResistant().stacksTo(1).durability(500).rarity(Rarity.RARE))
        .setTexPath(Valoria.loc("textures/curio/necklace/"))
        .addAttr(Attributes.ARMOR, new AttributeData(0.12f, Operation.ADD_MULTIPLIED_TOTAL))
        .build());

        netheriteNecklaceWealth = registerItem("netherite_necklace_wealth", () -> new CurioAccessoryItem.Builder(Tiers.NETHERITE, new Properties().fireResistant().stacksTo(1).durability(500).rarity(Rarity.RARE))
        .setTexPath(Valoria.loc("textures/curio/necklace/"))
        .addAttr(Attributes.LUCK, new AttributeData(5f, Operation.ADD_VALUE))
        .build());

        netheriteRogueNecklace = registerItem("netherite_rogue_necklace", () -> new CurioAccessoryItem.Builder(Tiers.NETHERITE, new Properties().fireResistant().stacksTo(1).durability(500).rarity(Rarity.RARE))
        .setTexPath(Valoria.loc("textures/curio/necklace/"))
        .addAttr(Attributes.ATTACK_SPEED, new AttributeData(0.125f, Operation.ADD_MULTIPLIED_TOTAL))
        .addAttr(AttributeReg.MISS_CHANCE, new AttributeData(10f, Operation.ADD_VALUE))
        .build());

        pickNecklace = registerItem("pick_necklace", () -> new CurioAccessoryItem.Builder(Tiers.IRON, new Properties().stacksTo(1).rarity(Rarity.RARE))
        .setTexPath(Valoria.loc("textures/curio/necklace/"))
        .addAttr(AttributeReg.EXCAVATION_SPEED, new AttributeData(3, Operation.ADD_VALUE))
        .build());

        leatherBelt = registerItem("leather_belt", () -> new CurioAccessoryItem.Builder(ItemTierRegistry.NONE, new Properties().stacksTo(1).durability(250).rarity(Rarity.COMMON))
        .setTexPath(Valoria.loc("textures/curio/body/"))
        .addSlot("charm", new AttributeData(1f, Operation.ADD_VALUE))
        .build());

        samuraiBelt = registerItem("samurai_belt", () -> new CurioAccessoryItem.Builder(ItemTierRegistry.NONE, new Properties().stacksTo(1).durability(700).rarity(Rarity.EPIC))
        .setTexPath(Valoria.loc("textures/curio/body/"))
        .addAttr(Attributes.MOVEMENT_SPEED, new AttributeData(0.10f, Operation.ADD_MULTIPLIED_TOTAL))
        .addAttr(Attributes.ATTACK_SPEED, new AttributeData(0.05f, Operation.ADD_MULTIPLIED_TOTAL))
        .build());

        ironRing = registerItem("iron_ring", () -> new CurioAccessoryItem.Builder(Tiers.IRON, new Properties().stacksTo(1).durability(400).rarity(Rarity.COMMON))
        .addAttr(Attributes.ARMOR, new AttributeData(0.05f, Operation.ADD_VALUE))
        .build());

        ironRingAmber = registerItem("iron_ring_amber", () -> new CurioAccessoryItem.Builder(Tiers.IRON, new Properties().stacksTo(1).durability(400).rarity(Rarity.COMMON))
        .addAttr(Attributes.ARMOR, new AttributeData(0.05f, Operation.ADD_VALUE))
        .addEffect(EffectApplier.of(MobEffects.DIG_SPEED, 600))
        .build());

        ironRingDiamond = registerItem("iron_ring_diamond", () -> new CurioAccessoryItem.Builder(Tiers.IRON, new Properties().stacksTo(1).durability(400).rarity(Rarity.COMMON))
        .addAttr(Attributes.ARMOR, new AttributeData(2.5f, Operation.ADD_VALUE))
        .addAttr(Attributes.ARMOR_TOUGHNESS, new AttributeData(0.5f, Operation.ADD_VALUE))
        .build());

        ironRingEmerald = registerItem("iron_ring_emerald", () -> new CurioAccessoryItem.Builder(Tiers.IRON, new Properties().stacksTo(1).durability(400).rarity(Rarity.COMMON))
        .addAttr(Attributes.LUCK, new AttributeData(1.45f, Operation.ADD_VALUE))
        .build());

        ironRingRuby = registerItem("iron_ring_ruby", () -> new CurioAccessoryItem.Builder(Tiers.IRON, new Properties().stacksTo(1).durability(400).rarity(Rarity.COMMON))
        .addAttr(Attributes.MAX_HEALTH, new AttributeData(1f, Operation.ADD_VALUE))
        .build());

        ironRingSapphire = registerItem("iron_ring_sapphire", () -> new CurioAccessoryItem.Builder(Tiers.IRON, new Properties().stacksTo(1).durability(400).rarity(Rarity.COMMON))
        .addAttr(Attributes.MOVEMENT_SPEED, new AttributeData(0.05f, Operation.ADD_MULTIPLIED_TOTAL))
        .build());

        goldenRing = registerItem("golden_ring", () -> new CurioAccessoryItem.Builder(Tiers.IRON, new Properties().stacksTo(1).durability(200).rarity(Rarity.COMMON))
        .addAttr(Attributes.ARMOR, new AttributeData(0.15f, Operation.ADD_VALUE))
        .build());

        goldenRingAmber = registerItem("golden_ring_amber", () -> new CurioAccessoryItem.Builder(Tiers.GOLD, new Properties().stacksTo(1).durability(200).rarity(Rarity.UNCOMMON))
        .addAttr(Attributes.KNOCKBACK_RESISTANCE, new AttributeData(0.15f, Operation.ADD_VALUE))
        .addEffect(EffectApplier.of(MobEffects.DIG_SPEED, 600))
        .build());

        goldenRingDiamond = registerItem("golden_ring_diamond", () -> new CurioAccessoryItem.Builder(Tiers.GOLD, new Properties().stacksTo(1).durability(200).rarity(Rarity.UNCOMMON))
        .addAttr(Attributes.ARMOR, new AttributeData(3f, Operation.ADD_VALUE))
        .addAttr(Attributes.ARMOR_TOUGHNESS, new AttributeData(0.75f, Operation.ADD_VALUE))
        .build());

        goldenRingEmerald = registerItem("golden_ring_emerald", () -> new CurioAccessoryItem.Builder(Tiers.GOLD, new Properties().stacksTo(1).durability(200).rarity(Rarity.UNCOMMON))
        .addAttr(Attributes.LUCK, new AttributeData(2f, Operation.ADD_VALUE))
        .build());

        goldenRingRuby = registerItem("golden_ring_ruby", () -> new CurioAccessoryItem.Builder(Tiers.GOLD, new Properties().stacksTo(1).durability(200).rarity(Rarity.UNCOMMON))
        .addAttr(Attributes.MAX_HEALTH, new AttributeData(1.5f, Operation.ADD_VALUE))
        .build());

        goldenRingSapphire = registerItem("golden_ring_sapphire", () -> new CurioAccessoryItem.Builder(Tiers.GOLD, new Properties().stacksTo(1).durability(200).rarity(Rarity.UNCOMMON))
        .addAttr(Attributes.MOVEMENT_SPEED, new AttributeData(0.075f, Operation.ADD_MULTIPLIED_TOTAL))
        .build());

        netheriteRing = registerItem("netherite_ring", () -> new CurioAccessoryItem.Builder(Tiers.IRON, new Properties().fireResistant().stacksTo(1).durability(750).rarity(Rarity.COMMON))
        .addAttr(Attributes.ARMOR, new AttributeData(0.15f, Operation.ADD_VALUE))
        .build());

        netheriteRingAmber = registerItem("netherite_ring_amber", () -> new CurioAccessoryItem.Builder(Tiers.NETHERITE, new Properties().fireResistant().stacksTo(1).durability(750).rarity(Rarity.RARE))
        .addAttr(Attributes.KNOCKBACK_RESISTANCE, new AttributeData(0.25f, Operation.ADD_VALUE))
        .addEffect(EffectApplier.of(MobEffects.DIG_SPEED, 600))
        .build());

        netheriteRingDiamond = registerItem("netherite_ring_diamond", () -> new CurioAccessoryItem.Builder(Tiers.NETHERITE, new Properties().fireResistant().stacksTo(1).durability(750).rarity(Rarity.RARE))
        .addAttr(Attributes.ARMOR, new AttributeData(5f, Operation.ADD_VALUE))
        .addAttr(Attributes.ARMOR_TOUGHNESS, new AttributeData(0.5f, Operation.ADD_VALUE))
        .build());

        netheriteRingEmerald = registerItem("netherite_ring_emerald", () -> new CurioAccessoryItem.Builder(Tiers.NETHERITE, new Properties().fireResistant().stacksTo(1).durability(750).rarity(Rarity.RARE))
        .addAttr(Attributes.LUCK, new AttributeData(2.75f, Operation.ADD_VALUE))
        .build());

        netheriteRingRuby = registerItem("netherite_ring_ruby", () -> new CurioAccessoryItem.Builder(Tiers.NETHERITE, new Properties().fireResistant().stacksTo(1).durability(750).rarity(Rarity.RARE))
        .addAttr(Attributes.MAX_HEALTH, new AttributeData(2f, Operation.ADD_VALUE))
        .build());

        netheriteRingSapphire = registerItem("netherite_ring_sapphire", () -> new CurioAccessoryItem.Builder(Tiers.NETHERITE, new Properties().fireResistant().stacksTo(1).durability(750).rarity(Rarity.RARE))
        .addAttr(Attributes.MOVEMENT_SPEED, new AttributeData(0.10f, Operation.ADD_MULTIPLIED_TOTAL))
        .build());

        riftRing = registerItem("rift_ring", () -> new RiftRingItem(new Properties().fireResistant().stacksTo(1).durability(2000).rarity(RarityRegistry.INFERNAL)));

        leatherGloves = registerItem("leather_gloves", () -> new DyeableGlovesItem.DyeableBuilder(ItemTierRegistry.NONE, new Item.Properties().stacksTo(1).durability(100).rarity(Rarity.COMMON))
        .setTexPath(Valoria.loc("textures/curio/gloves/"))
        .addAttr(Attributes.ARMOR, new AttributeData(0.25f, Operation.ADD_VALUE))
        .build());

        ironGloves = registerItem("iron_gloves", () -> new GlovesItem.GlovesBuilder(Tiers.IRON, new Item.Properties().stacksTo(1).durability(200).rarity(Rarity.COMMON))
        .setTexPath(Valoria.loc("textures/curio/gloves/"))
        .addAttr(Attributes.ARMOR, new AttributeData(1.5f, Operation.ADD_VALUE))
        .build());

        goldenGloves = registerItem("golden_gloves", () -> new GlovesItem.GlovesBuilder(Tiers.GOLD, new Item.Properties().stacksTo(1).durability(150).rarity(Rarity.UNCOMMON))
        .setTexPath(Valoria.loc("textures/curio/gloves/"))
        .addAttr(Attributes.ARMOR, new AttributeData(1.0f, Operation.ADD_VALUE))
        .build());

        diamondGloves = registerItem("diamond_gloves", () -> new GlovesItem.GlovesBuilder(Tiers.DIAMOND, new Item.Properties().stacksTo(1).durability(350).rarity(Rarity.RARE))
        .setTexPath(Valoria.loc("textures/curio/gloves/"))
        .addAttr(Attributes.ATTACK_DAMAGE, new AttributeData(1.0f, Operation.ADD_VALUE))
        .addAttr(Attributes.ARMOR, new AttributeData(1.5f, Operation.ADD_VALUE))
        .addAttr(Attributes.ARMOR_TOUGHNESS, new AttributeData(0.5f, Operation.ADD_VALUE))
        .build());

        netheriteGloves = registerItem("netherite_gloves", () -> new GlovesItem.GlovesBuilder(Tiers.NETHERITE, new Item.Properties().fireResistant().stacksTo(1).durability(800).rarity(Rarity.RARE))
        .setTexPath(Valoria.loc("textures/curio/gloves/"))
        .addAttr(Attributes.ATTACK_DAMAGE, new AttributeData(1.5f, Operation.ADD_VALUE))
        .addAttr(Attributes.ARMOR, new AttributeData(2.0f, Operation.ADD_VALUE))
        .addAttr(Attributes.ARMOR_TOUGHNESS, new AttributeData(1.0f, Operation.ADD_VALUE))
        .build());

        magmaticGauntlet = registerItem("magmatic_gauntlet", () -> new GlovesItem.GlovesBuilder(Tiers.NETHERITE, new Item.Properties().fireResistant().stacksTo(1).rarity(Rarity.EPIC))
        .setTexPath(Valoria.loc("textures/curio/gloves/"))
        .addAttr(Attributes.ATTACK_DAMAGE, new AttributeData(2.5f, Operation.ADD_VALUE))
        .addAttr(Attributes.ARMOR, new AttributeData(4.0f, Operation.ADD_VALUE))
        .addAttr(AttributeReg.INFERNAL_RESISTANCE, new AttributeData(5.0f, Operation.ADD_VALUE))
        .build());

        skeletalVambrace = registerItem("skeletal_vambrace", () -> new GlovesItem.GlovesBuilder(ItemTierRegistry.NONE, new Item.Properties().stacksTo(1).rarity(Rarity.RARE))
        .setTexPath(Valoria.loc("textures/curio/gloves/"))
        .addAttr(Attributes.ATTACK_SPEED, new AttributeData(0.05f, Operation.ADD_MULTIPLIED_TOTAL))
        .addAttr(Attributes.ARMOR, new AttributeData(1.5f, Operation.ADD_VALUE))
        .build());

        magmaticVambrace = registerItem("magmatic_vambrace", () -> new GlovesItem.GlovesBuilder(ItemTierRegistry.NONE, new Item.Properties().stacksTo(1).rarity(Rarity.RARE))
        .setTexPath(Valoria.loc("textures/curio/gloves/"))
        .addAttr(Attributes.ARMOR, new AttributeData(2.0f, Operation.ADD_VALUE))
        .addAttr(AttributeReg.INFERNAL_RESISTANCE, new AttributeData(5f, Operation.ADD_VALUE))
        .build());

        emptyGazer = registerItem("empty_gazer", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
        emptyTotem = registerItem("empty_totem", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
        emptyWinglet = registerItem("empty_winglet", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));

        voidCrystal = registerItem("void_crystal", () -> new VoidCrystalItem(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)));
        nihilityMonitor = registerItem("nihility_monitor", () -> new NihilityMonitorItem(new Item.Properties().stacksTo(1).rarity(RarityRegistry.VOID)));
        respirator = registerItem("respirator", () -> new RespiratorItem(new Item.Properties().stacksTo(1).durability(300).rarity(RarityRegistry.VOID)));
        gasMask = registerItem("gas_mask", () -> new GasMaskItem(new Item.Properties().stacksTo(1).durability(1200).rarity(RarityRegistry.VOID)));

        amberTotem = registerItem("amber_golden_totem", () -> new TalismanItem.Builder(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)).put(Attributes.ARMOR, Operation.ADD_MULTIPLIED_TOTAL, 0.15).put(Attributes.MOVEMENT_SPEED, Operation.ADD_MULTIPLIED_TOTAL, -0.20).build());
        amberWinglet = registerItem("amber_golden_winglet", () -> new TalismanItem.Builder(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)).put(Attributes.MOVEMENT_SPEED, Operation.ADD_MULTIPLIED_TOTAL, 0.10).put(Attributes.KNOCKBACK_RESISTANCE, Operation.ADD_VALUE, 0.25).build());
        amberGazer = registerItem("amber_golden_gazer", () -> new TalismanItem.Builder(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)).put(Attributes.ATTACK_DAMAGE, Operation.ADD_VALUE, 3.0).put(Attributes.ATTACK_SPEED, Operation.ADD_MULTIPLIED_TOTAL, -0.12).build());

        emeraldTotem = registerItem("emerald_golden_totem", () -> new TalismanItem.Builder(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)).put(Attributes.LUCK, 1).put(Attributes.ARMOR, 3).build());
        emeraldWinglet = registerItem("emerald_golden_winglet", () -> new TalismanItem.Builder(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)).put(Attributes.LUCK, 2).put(Attributes.MOVEMENT_SPEED, Operation.ADD_MULTIPLIED_TOTAL, 0.15).build());
        emeraldGazer = registerItem("emerald_golden_gazer", () -> new TalismanItem.Builder(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)).put(Attributes.LUCK, -2).put(Attributes.MOVEMENT_SPEED, Operation.ADD_MULTIPLIED_TOTAL, 0.10).build());

        amethystTotem = registerItem("amethyst_golden_totem", () -> new TalismanItem.Builder(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)).put(Attributes.ATTACK_DAMAGE, 2).put(Attributes.MOVEMENT_SPEED, Operation.ADD_MULTIPLIED_TOTAL, -0.10).build());
        amethystWinglet = registerItem("amethyst_golden_winglet", () -> new TalismanItem.Builder(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)).put(Attributes.ATTACK_DAMAGE, Operation.ADD_MULTIPLIED_TOTAL, -0.15).put(Attributes.MOVEMENT_SPEED, Operation.ADD_MULTIPLIED_TOTAL, 0.25).build());
        amethystGazer = registerItem("amethyst_golden_gazer", () -> new TalismanItem.Builder(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)).put(Attributes.ATTACK_DAMAGE, 5).put(Attributes.ATTACK_SPEED, Operation.ADD_MULTIPLIED_TOTAL, -0.25).put(Attributes.MOVEMENT_SPEED, Operation.ADD_MULTIPLIED_TOTAL, -0.15).build());

        rubyTotem = registerItem("ruby_golden_totem", () -> new TalismanItem.Builder(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)).put(Attributes.MAX_HEALTH, 4).put(Attributes.ATTACK_DAMAGE, -2).build());
        rubyWinglet = registerItem("ruby_golden_winglet", () -> new TalismanItem.Builder(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)).put(Attributes.MAX_HEALTH, -1).put(Attributes.KNOCKBACK_RESISTANCE, Operation.ADD_MULTIPLIED_TOTAL, 0.10).build());
        rubyGazer = registerItem("ruby_golden_gazer", () -> new TalismanItem.Builder(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)).put(Attributes.MAX_HEALTH, -2).put(Attributes.ATTACK_SPEED, Operation.ADD_MULTIPLIED_TOTAL, 0.10).build());

        theFallenCollectorCrown = registerItem("the_fallen_collector_crown", () -> new CrownItem(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)));
        brokenMonocle = registerItem("broken_bloodsight_monocle", () -> new BloodSight(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)));
        monocle = registerItem("bloodsight_monocle", () -> new BloodSight(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)));

        bronzeShield = registerItem("bronze_shield", () -> new ConfiguredShield.Builder(0.25f, new Properties().stacksTo(1).durability(1200).rarity(Rarity.UNCOMMON)).setParrySound(SoundsRegistry.SHIELD_PARRY.get()).setTier(ItemTierRegistry.BRONZE).build());
        draugrShield = registerItem("draugr_shield", () -> new DraugrShieldItem.Builder(0.35f, new Properties().stacksTo(1).durability(800).rarity(Rarity.UNCOMMON)).addDefenderBlockEffects(EffectApplier.of(MobEffects.MOVEMENT_SPEED, 60)).setParrySound(SoundsRegistry.SHIELD_PARRY.get()).setTier(Tiers.IRON).build());
        crabBuckler = registerItem("crab_buckler", () -> new ConfiguredShield.Builder(0.35f, new Properties().stacksTo(1).durability(1800).rarity(Rarity.RARE)).setReturnedPercent(0.15f).setParrySound(SoundsRegistry.SHIELD_PARRY.get()).setTier(ItemTierRegistry.NONE).build());
        natureShield = registerItem("nature_shield", () -> new ConfiguredShield.Builder(0.40f, new Properties().stacksTo(1).durability(2200).rarity(RarityRegistry.NATURE)).setTier(ItemTierRegistry.NATURE).setParrySound(SoundsRegistry.SHIELD_PARRY.get()).build());
        aquariusShield = registerItem("aquarius_shield", () -> new ConfiguredShield.Builder(0.45f, new Properties().stacksTo(1).durability(2600).rarity(RarityRegistry.AQUARIUS)).setTier(ItemTierRegistry.AQUARIUS).setParrySound(SoundsRegistry.SHIELD_PARRY.get()).build());
        infernalShield = registerItem("infernal_shield", () -> new ConfiguredShield.Builder(0.50f, new Properties().fireResistant().stacksTo(1).durability(3000).rarity(RarityRegistry.INFERNAL)).setTier(ItemTierRegistry.INFERNAL).setParrySound(SoundsRegistry.SHIELD_PARRY.get()).build());
        voidShield = registerItem("void_shield", () -> new ConfiguredShield.Builder(0.65f, new Properties().stacksTo(1).durability(4000).rarity(RarityRegistry.VOID)).setTier(ItemTierRegistry.NIHILITY).setParrySound(SoundsRegistry.SHIELD_PARRY.get()).build());
        crimtaneShield = registerItem("crimtane_shield", () -> new ConfiguredShield.Builder(0.65f, new Properties().stacksTo(1).durability(4800).rarity(RarityRegistry.BLOODY)).setTier(ItemTierRegistry.BLOOD).setParrySound(SoundsRegistry.SHIELD_PARRY.get()).build());
        pyratiteShield = registerItem("pyratite_shield", () -> new ConfiguredShield.Builder(0.50f, new Properties().stacksTo(1).durability(5280).rarity(RarityRegistry.PYRATITE)).setTier(ItemTierRegistry.BLOOD).setParrySound(SoundsRegistry.SHIELD_PARRY.get()).build());
        spiderShield = registerItem("spider_shield", () -> new ConfiguredShield.Builder(0.60f, new Properties().stacksTo(1).durability(5200).rarity(RarityRegistry.SPIDER)).setTier(ItemTierRegistry.SPIDER).setParrySound(SoundsRegistry.SHIELD_PARRY.get()).build());
        phantasmShield = registerItem("phantasm_shield", () -> new ConfiguredShield.Builder(0.80f, new Properties().stacksTo(1).rarity(RarityRegistry.PHANTASM)).setTier(ItemTierRegistry.PYRATITE).setParrySound(SoundsRegistry.SHIELD_PARRY.get()).build());
        wickedShield = registerItem("wicked_shield", () -> new ConfiguredShield.Builder(new Properties().stacksTo(1).rarity(Rarity.EPIC)).setTier(ItemTierRegistry.NONE).setParrySound(SoundsRegistry.SHIELD_PARRY.get()).build());

        jewelryBag = registerItem("jewelry_bag", () -> new JewelryBagItem(new Item.Properties().stacksTo(1)));

        bandage = registerItem("bandage", () -> new ValoriaCurioItem(new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)));
        harmonyHeart = registerItem("harmony_heart", () -> new ValoriaCurioItem(new Item.Properties().stacksTo(1).rarity(RarityRegistry.NATURE)));
        depthHeart = registerItem("depth_heart", () -> new ValoriaCurioItem(new Item.Properties().stacksTo(1).rarity(RarityRegistry.AQUARIUS)));
        devilHeart = registerItem("devil_heart", () -> new TimedMagmaImmunityItem(10, new Item.Properties().stacksTo(1).rarity(RarityRegistry.INFERNAL)));
        nihiltiyHeart = registerItem("nihility_heart", () -> new NihilityHeartItem(new Item.Properties().stacksTo(1).rarity(RarityRegistry.VOID)));
        medicatedHarmonyHeart = registerItem("medicated_harmony_heart", () -> new ValoriaCurioItem(new Item.Properties().stacksTo(1).rarity(RarityRegistry.NATURE)));
        medicatedDepthHeart = registerItem("medicated_depth_heart", () -> new ValoriaCurioItem(new Item.Properties().stacksTo(1).rarity(RarityRegistry.AQUARIUS)));
        medicatedDevilHeart = registerItem("medicated_devil_heart", () -> new TimedMagmaImmunityItem(10, new Item.Properties().stacksTo(1).rarity(RarityRegistry.INFERNAL)));
        medicatedNihilityHeart = registerItem("medicated_nihility_heart", () -> new NihilityHeartItem(new Item.Properties().stacksTo(1).rarity(RarityRegistry.VOID)));
        elementalCharm = registerItem("elemental_charm", () -> new TimedMagmaImmunityItem(10, new Item.Properties().stacksTo(1).rarity(RarityRegistry.ELEMENTAL)));
        elementalHeart = registerItem("elemental_heart", () -> new ElementalHeartItem(25, new Item.Properties().stacksTo(1).rarity(RarityRegistry.ELEMENTAL)));

        natureGolemCore = registerItem("nature_golem_core", () -> new GolemCoreItem(GolemCoreItem.Type.NATURE, new Item.Properties().stacksTo(1).rarity(RarityRegistry.NATURE)));
        riverGolemCore = registerItem("river_golem_core", () -> new GolemCoreItem(GolemCoreItem.Type.RIVER, new Item.Properties().stacksTo(1).rarity(RarityRegistry.AQUARIUS)));
        magmaticGolemCore = registerItem("magmatic_golem_core", () -> new GolemCoreItem(GolemCoreItem.Type.MAGMATIC, new Item.Properties().stacksTo(1).fireResistant().rarity(RarityRegistry.INFERNAL)));
        elementalGolemCore = registerItem("elemental_golem_core", () -> new GolemCoreItem(GolemCoreItem.Type.ELEMENTAL, new Item.Properties().stacksTo(1).fireResistant().rarity(RarityRegistry.ELEMENTAL)));

        //pixiePet = registerItem("pixie_pet", () -> new PixiePetItem(new Item.Properties().stacksTo(1).rarity(Rarity.COMMON)));

        leatherScavengerArmor = registerItem("leather_scavenger_armor", () -> new DyeableScavengerArmorItem(3, "leather_scavenger_armor", new Item.Properties().stacksTo(1).rarity(Rarity.COMMON)));
        ironScavengerArmor = registerItem("iron_scavenger_armor", () -> new ScavengerArmorItem(5, "iron_scavenger_armor", new Item.Properties().stacksTo(1).rarity(Rarity.COMMON)));
        goldScavengerArmor = registerItem("gold_scavenger_armor", () -> new ScavengerArmorItem(7, "golden_scavenger_armor", new Item.Properties().stacksTo(1).rarity(Rarity.COMMON)));
        diamondScavengerArmor = registerItem("diamond_scavenger_armor", () -> new ScavengerArmorItem(11, "diamond_scavenger_armor", new Item.Properties().stacksTo(1).rarity(Rarity.COMMON)));
        netheriteScavengerArmor = registerItem("netherite_scavenger_armor", () -> new ScavengerArmorItem(19, 3.0D, 1.0D, "netherite_scavenger_armor", new Item.Properties().stacksTo(1).rarity(Rarity.COMMON)));

        lithicRune = registerItem("lithic_rune", () -> new EmptyRuneItem(new Item.Properties().stacksTo(16).rarity(Rarity.COMMON)));
        lithicRuneVision = registerItem("lithic_rune_of_vision", () -> new CurioVision(new Item.Properties().stacksTo(1).rarity(Rarity.COMMON),  1200));
        lithicRuneWealth = registerItem("lithic_rune_of_wealth", () -> new CurioWealth(0.5f, new Item.Properties().stacksTo(1).rarity(Rarity.COMMON)));
        lithicRuneCurses = registerItem("lithic_rune_of_curses", () -> new CurioCurses(new Item.Properties().stacksTo(1).rarity(Rarity.COMMON), 0.05f, 75));
        lithicRuneStrength = registerItem("lithic_rune_of_strength", () -> new CurioStrength(0.025f, new Item.Properties().stacksTo(1).rarity(Rarity.COMMON)));
        lithicRuneAccuracy = registerItem("lithic_rune_of_accuracy", () -> new RuneAccuracy(0.05f, 1.15f, new Item.Properties().stacksTo(1).rarity(Rarity.COMMON)));
        lithicRuneDeep = registerItem("lithic_rune_of_deep", () -> new RuneDeep(new Item.Properties().stacksTo(1).rarity(Rarity.COMMON)));
        rune = registerItem("rune", () -> new EmptyRuneItem(new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON)));

        runeVision = registerItem("rune_of_vision", () -> new CurioVision(new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON), 3600));
        runeWealth = registerItem("rune_of_wealth", () -> new CurioWealth(1.5f, new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)));
        runeCurses = registerItem("rune_of_curses", () -> new CurioCurses(new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON), 0.15f, 159));
        runeStrength = registerItem("rune_of_strength", () -> new CurioStrength(0.05f, new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)));
        runeAccuracy = registerItem("rune_of_accuracy", () -> new RuneAccuracy(0.15f, 1.15f, new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)));
        runeDeep = registerItem("rune_of_deep", () -> new RuneDeep(new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)));
        runePyro = registerItem("rune_of_pyro", () -> new CurioPyro(30, new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)));
        runeCold = registerItem("rune_of_cold", () -> new RuneCold(new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)));

        voidSlateRune = registerItem("void_slate_rune", () -> new EmptyRuneItem(new Item.Properties().stacksTo(16).rarity(RarityRegistry.VOID)));
        voidSlateRuneVision = registerItem("void_slate_rune_of_vision", () -> new CurioVision(new Item.Properties().stacksTo(1).rarity(RarityRegistry.VOID), 5200));
        voidSlateRuneWealth = registerItem("void_slate_rune_of_wealth", () -> new CurioWealth(2.5f, new Item.Properties().stacksTo(1).rarity(RarityRegistry.VOID)));
        voidSlateRuneCurses = registerItem("void_slate_rune_of_curses", () -> new CurioCurses(new Item.Properties().stacksTo(1).rarity(RarityRegistry.VOID), 0.35f, 200));
        voidSlateRuneStrength = registerItem("void_slate_rune_of_strength", () -> new CurioStrength(0.15f, new Item.Properties().stacksTo(1).rarity(RarityRegistry.VOID)));
        voidSlateRuneAccuracy = registerItem("void_slate_rune_of_accuracy", () -> new RuneAccuracy(0.40f, 1.25f, new Item.Properties().stacksTo(1).rarity(RarityRegistry.VOID)));
        voidSlateRuneDeep = registerItem("void_slate_rune_of_deep", () -> new RuneDeep(new Item.Properties().stacksTo(1).rarity(RarityRegistry.VOID)));
        voidSlateRunePyro = registerItem("void_slate_rune_of_pyro", () -> new CurioPyro(120, new Item.Properties().stacksTo(1).rarity(RarityRegistry.VOID)));
        voidSlateRuneVampiric = registerItem("void_slate_vampiric_rune", () -> new CurioVampiricRune(0.5f, 0.25f, new Item.Properties().stacksTo(1).rarity(RarityRegistry.VOID)));

        // medicine
        aloeBandage = registerItem("aloe_bandage", () -> new BandageItem(false, 1600, 0));
        aloeBandageUpgraded = registerItem("aloe_bandage_upgraded", () -> new BandageItem(false, 1000, 1));
        shadeBlossomBandage = registerItem("shade_blossom_bandage", () -> new BandageItem(true, 1800, 1)); //todo custom effect

        //consumables
        healingVial = registerItem("healing_vial", () -> new HealingConsumableItem(15, 5, new Item.Properties()));
        healingFlask = registerItem("healing_flask", () -> new HealingConsumableItem(25, 10, new Item.Properties()));
        healingElixir = registerItem("healing_elixir", () -> new HealingConsumableItem(40, 15, new Item.Properties()));
        cleansingVial = registerItem("cleansing_vial", () -> new CleansingConsumableItem(20, new MobEffectInstance(MobEffects.WEAKNESS, 400, 0), new Item.Properties()));
        cleansingFlask = registerItem("cleansing_flask", () -> new CleansingConsumableItem(80, 35, 35, new MobEffectInstance(MobEffects.WEAKNESS, 400, 1), new Item.Properties()));
        cleansingElixir = registerItem("cleansing_elixir", () -> new CleansingConsumableItem(120, 35, 60, new MobEffectInstance(MobEffects.WEAKNESS, 400, 2), new Item.Properties()));
        clarityVial = registerItem("clarity_vial", () -> new CleansingConsumableItem(5, new MobEffectInstance(MobEffects.WEAKNESS, 60, 0), new Item.Properties()));
        halloweenElixir = registerItem("halloween_elixir", () -> new EffectConsumableItem(new Item.Properties().rarity(RarityRegistry.HALLOWEEN), EffectApplier.of(EffectsRegistry.SINISTER_PREDICTION, 16500)));

        applePie = registerItem("apple_pie", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(12).saturationModifier(0.75f).build())));
        goblinMeat = registerItem("goblin_meat", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.2f).effect(new MobEffectInstance(MobEffects.HUNGER, 60), 0.25f).build())));
        cookedGoblinMeat = registerItem("cooked_goblin_meat", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(6).saturationModifier(0.4f).build())));
        crabLeg = registerItem("crab_leg", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(4).saturationModifier(0.2f).effect(new MobEffectInstance(MobEffects.HUNGER, 60), 0.25f).build())));
        cookedCrablLeg = registerItem("cooked_crab_leg", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(8).saturationModifier(0.4f).build())));
        devilMeat = registerItem("devil_meat", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(6).saturationModifier(0.3f).effect(new MobEffectInstance(MobEffects.HUNGER, 40), 0.35f).build())));
        cookedDevilMeat = registerItem("cooked_devil_meat", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(8).saturationModifier(0.6f).build())));
        corruptedGar = registerItem("corrupted_gar", () -> new ValoriaFood(1, new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.1f).effect(new MobEffectInstance(MobEffects.HUNGER, 40), 0.35f).build())));
        cookedCorruptedGar = registerItem("cooked_corrupted_gar", () -> new ValoriaFood(1, new Item.Properties().food(new FoodProperties.Builder().nutrition(8).saturationModifier(0.6f).build())));
        eyeChunk = registerItem("eye_chunk", () -> new ValoriaFood(3, new Item.Properties().food(new FoodProperties.Builder().effect(new MobEffectInstance(MobEffects.POISON, 100), 0.4f).effect(new MobEffectInstance(MobEffects.NIGHT_VISION, 300), 1f).nutrition(1).saturationModifier(0.1f).fast().build())));
        taintedBerries = registerItem("tainted_berries", () -> new ValoriaFood(1, new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.1f).fast().build())));
        scavengerMeat = registerItem("scavenger_meat", () -> new ValoriaFood(3, new Item.Properties().food(new FoodProperties.Builder().nutrition(6).saturationModifier(0.3f).fast().build())));
        scavengerCookedMeat = registerItem("cooked_scavenger_meat", () -> new ValoriaFood(3, new Item.Properties().food(new FoodProperties.Builder().nutrition(12).saturationModifier(0.6f).fast().build())));
        cookedGlowVioletSprout = registerItem("cooked_glow_violet_sprout", () -> new ValoriaFood(3, new Item.Properties().food(new FoodProperties.Builder().nutrition(4).saturationModifier(0.3f).effect(new MobEffectInstance(MobEffects.NIGHT_VISION, 500), 1f).build())));
        cookedAbyssalGlowfern = registerItem("cooked_abyssal_glowfern", () -> new ValoriaFood(3, new Item.Properties().food(new FoodProperties.Builder().nutrition(4).saturationModifier(0.3f).effect(new MobEffectInstance(MobEffects.NIGHT_VISION, 500), 1f).build())));
        cup = registerItem("cup", () -> new BlockItem(BlockRegistry.cup.get(), new Item.Properties().stacksTo(64)));
        cacaoCup = registerItem("cacao_cup", () -> new PlaceableDrinkItem(BlockRegistry.cacaoCup.get(),  64, ItemsRegistry.cup.get(), new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 250)));
        coffeeCup = registerItem("coffee_cup", () -> new PlaceableDrinkItem(BlockRegistry.coffeeCup.get(), 64, ItemsRegistry.cup.get(), new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 250)));
        teaCup = registerItem("tea_cup", () -> new PlaceableDrinkItem(BlockRegistry.teaCup.get(),  16, ItemsRegistry.cup.get(), new MobEffectInstance(MobEffects.DIG_SPEED, 100)));
        greenTeaCup = registerItem("green_tea_cup", () -> new PlaceableDrinkItem(BlockRegistry.greenTeaCup.get(),  64, ItemsRegistry.cup.get(), new MobEffectInstance(EffectsRegistry.ALOEREGEN, 1800)));
        woodenCup = registerItem("wooden_cup", () -> new BlockItem(BlockRegistry.woodenCup.get(), new Item.Properties()));
        beerCup = registerItem("beer_cup", () -> new PlaceableDrinkItem(BlockRegistry.beerCup.get(),  64, ItemsRegistry.woodenCup.get(), new MobEffectInstance(EffectsRegistry.TIPSY, 400, 0)));
        rumCup = registerItem("rum_cup", () -> new PlaceableDrinkItem(BlockRegistry.rumCup.get(),  64, ItemsRegistry.woodenCup.get(), new MobEffectInstance(EffectsRegistry.TIPSY, 400, 0), new MobEffectInstance(MobEffects.CONFUSION, 120, 0)));
        bottle = registerItem("bottle", () -> new BlockItem(BlockRegistry.glassBottle.get(), new Item.Properties().stacksTo(64)));
        kvassBottle = registerItem("kvass_bottle", () -> new PlaceableDrinkItem(BlockRegistry.kvassBottle.get(), 64, ItemsRegistry.bottle.get(), new MobEffectInstance(EffectsRegistry.ALOEREGEN, 200)));
        wineBottle = registerItem("wine_bottle", () -> new PlaceableDrinkItem(BlockRegistry.wineBottle.get(), 64, ItemsRegistry.bottle.get(), new MobEffectInstance(EffectsRegistry.TIPSY, 450, 1), new MobEffectInstance(MobEffects.CONFUSION, 125)));
        akvavitBottle = registerItem("akvavit_bottle", () -> new PlaceableDrinkItem(BlockRegistry.akvavitBottle.get(), 64, ItemsRegistry.bottle.get(), new MobEffectInstance(EffectsRegistry.TIPSY, 500, 1), new MobEffectInstance(MobEffects.CONFUSION, 125)));
        sakeBottle = registerItem("sake_bottle", () -> new PlaceableDrinkItem(BlockRegistry.sakeBottle.get(), 64, ItemsRegistry.bottle.get(), new MobEffectInstance(EffectsRegistry.TIPSY, 700, 1), new MobEffectInstance(MobEffects.CONFUSION, 175)));
        liquorBottle = registerItem("liquor_bottle", () -> new PlaceableDrinkItem(BlockRegistry.liquorBottle.get(),  64, ItemsRegistry.bottle.get(), new MobEffectInstance(EffectsRegistry.TIPSY, 350, 1), new MobEffectInstance(MobEffects.CONFUSION, 60)));
        rumBottle = registerItem("rum_bottle", () -> new PlaceableDrinkItem(BlockRegistry.rumBottle.get(),  64, ItemsRegistry.bottle.get(), new MobEffectInstance(EffectsRegistry.TIPSY, 650, 1), new MobEffectInstance(MobEffects.CONFUSION, 100)));
        meadBottle = registerItem("mead_bottle", () -> new PlaceableDrinkItem(BlockRegistry.meadBottle.get(),  64, ItemsRegistry.bottle.get(), new MobEffectInstance(EffectsRegistry.TIPSY, 700, 0), new MobEffectInstance(MobEffects.CONFUSION, 100)));
        cognacBottle = registerItem("cognac_bottle", () -> new PlaceableDrinkItem(BlockRegistry.cognacBottle.get(), 64, ItemsRegistry.bottle.get(), new MobEffectInstance(EffectsRegistry.TIPSY, 800, 2), new MobEffectInstance(MobEffects.CONFUSION, 175)));
        whiskeyBottle = registerItem("whiskey_bottle", () -> new PlaceableDrinkItem(BlockRegistry.whiskeyBottle.get(),  64, ItemsRegistry.bottle.get(), new MobEffectInstance(EffectsRegistry.TIPSY, 450, 1), new MobEffectInstance(MobEffects.CONFUSION, 125)));
        cokeBottle = registerItem("coke_bottle", () -> new PlaceableDrinkItem(BlockRegistry.cokeBottle.get(),  64, ItemsRegistry.bottle.get(), new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 250)));
        toxinsBottle = registerItem("toxins_bottle", () -> new PoisonItem(10, new Item.Properties().rarity(Rarity.RARE)));
        necromancerMusicDisc = registerItem("music_disc_necromancer", () -> new Item((new Properties()).stacksTo(1).rarity(Rarity.RARE).jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, Valoria.loc("necromancer")))));

        // spawn eggs
        corruptedGarBucket = registerItem("corrupted_gar_bucket", () -> new MobBucketItem(EntityTypeRegistry.CORRUPTED_GAR.get(), Fluids.WATER, SoundEvents.BUCKET_EMPTY_FISH, (new Item.Properties()).stacksTo(1).component(DataComponents.BUCKET_ENTITY_DATA, CustomData.EMPTY)));

        pumpkinContract = registerItem("pumpkin_contract", () -> new TexturedSpawnEggItem(EntityTypeRegistry.HAUNTED_MERCHANT, new Item.Properties()));
        mannequin = registerItem("mannequin_spawn_egg", () -> new MannequinSpawnItem(new Item.Properties()));
        goblin = registerItem("goblin_spawn_egg", () -> new DeferredSpawnEggItem(EntityTypeRegistry.GOBLIN, Col.hexToDecimal("185b36"), Col.hexToDecimal("6BB447"), new Item.Properties()));
        swampWanderer = registerItem("swamp_wanderer_spawn_egg", () -> new DeferredSpawnEggItem(EntityTypeRegistry.SWAMP_WANDERER, Col.hexToDecimal("3c4524"), Col.hexToDecimal("d8cf4c"), new Item.Properties()));
        scourge = registerItem("scourge_spawn_egg", () -> new DeferredSpawnEggItem(EntityTypeRegistry.SCOURGE, Col.hexToDecimal("5D5F36"), Col.hexToDecimal("bdae86"), new Item.Properties()));
        maggot = registerItem("maggot_spawn_egg", () -> new DeferredSpawnEggItem(EntityTypeRegistry.MAGGOT, Col.hexToDecimal("e3d0cc"), Col.hexToDecimal("8c736b"), new Item.Properties()));
        troll = registerItem("troll_spawn_egg", () -> new DeferredSpawnEggItem(EntityTypeRegistry.TROLL, Col.hexToDecimal("232b3a"), Col.hexToDecimal("6e6155"), new Item.Properties()));
        draugr = registerItem("draugr_spawn_egg", () -> new DeferredSpawnEggItem(EntityTypeRegistry.DRAUGR, Col.hexToDecimal("4f463a"), Col.hexToDecimal("d6b256"), new Item.Properties()));
        sorcerer = registerItem("sorcerer_spawn_egg", () -> new DeferredSpawnEggItem(EntityTypeRegistry.SORCERER, Col.hexToDecimal("6e4e3f"), Col.hexToDecimal("e09f59"), new Item.Properties()));
        undead = registerItem("undead_spawn_egg", () -> new DeferredSpawnEggItem(EntityTypeRegistry.UNDEAD, Col.hexToDecimal("7d7266"), Col.hexToDecimal("d6d0c9"), new Item.Properties()));
        necromancer = registerItem("necromancer_spawn_egg", () -> new DeferredSpawnEggItem(EntityTypeRegistry.NECROMANCER, Col.hexToDecimal("4b4857"), Col.hexToDecimal("958fb7"), new Item.Properties()));
        entMob = registerItem("ent_spawn_egg", () -> new DeferredSpawnEggItem(EntityTypeRegistry.ENT, Col.hexToDecimal("52392e"), Col.colorToDecimal(Pal.nature.toJava()), new Item.Properties()));
        natureGolem = registerItem("nature_golem_spawn_egg", () -> new DeferredSpawnEggItem(EntityTypeRegistry.NATURE_GOLEM, Col.hexToDecimal("4a4e56"), Col.colorToDecimal(Pal.nature.toJava()), new Item.Properties()));
        riverGolem = registerItem("river_golem_spawn_egg", () -> new DeferredSpawnEggItem(EntityTypeRegistry.RIVER_GOLEM, Col.hexToDecimal("4a4e56"), Col.colorToDecimal(Pal.oceanic.toJava()), new Item.Properties()));
        pixie = registerItem("pixie_spawn_egg", () -> new TexturedSpawnEggItem(EntityTypeRegistry.PIXIE, new Item.Properties()));
        dryador = registerItem("dryador_spawn_egg", () -> new DeferredSpawnEggItem(EntityTypeRegistry.DRYADOR, Col.hexToDecimal("5f4a2b"), Col.hexToDecimal("7ede3d"), new Item.Properties()));
        kingCrab = registerItem("king_crab_spawn_egg", () -> new DeferredSpawnEggItem(EntityTypeRegistry.KING_CRAB, Col.hexToDecimal("c82613"), Col.hexToDecimal("7a464b"), new Item.Properties()));
        magmaticGolem = registerItem("magmatic_golem_spawn_egg", () -> new DeferredSpawnEggItem(EntityTypeRegistry.MAGMATIC_GOLEM, Col.hexToDecimal("643431"), Col.hexToDecimal("ff9424"), new Item.Properties()));
        devil = registerItem("devil_spawn_egg", () -> new DeferredSpawnEggItem(EntityTypeRegistry.DEVIL, Col.hexToDecimal("b64841"), Col.hexToDecimal("3a3b62"), new Item.Properties()));
        imp = registerItem("imp_spawn_egg", () -> new DeferredSpawnEggItem(EntityTypeRegistry.IMP, Col.hexToDecimal("9e2620"), Col.hexToDecimal("ff912d"), new Item.Properties()));
        warmonger = registerItem("warmonger_spawn_egg", () -> new DeferredSpawnEggItem(EntityTypeRegistry.WARMONGER, Col.hexToDecimal("861f24"), Col.hexToDecimal("b89c68"), new Item.Properties()));
        warper = registerItem("warper_spawn_egg", () -> new DeferredSpawnEggItem(EntityTypeRegistry.WARPER, Col.hexToDecimal("1c1626"), Col.hexToDecimal("b34dff"), new Item.Properties()));
        firron = registerItem("firron_spawn_egg", () -> new DeferredSpawnEggItem(EntityTypeRegistry.FIRRON, Col.hexToDecimal("993131"), Col.hexToDecimal("fbf236"), new Item.Properties()));
        wickedCrystal = registerItem("wicked_crystal_spawn_egg", () -> new DeferredSpawnEggItem(EntityTypeRegistry.WICKED_CRYSTAL, Col.hexToDecimal("562a8a"), Col.hexToDecimal("ff62f8"), new Item.Properties()));
        crystal = registerItem("crystal_spawn_egg", () -> new TexturedSpawnEggItem(EntityTypeRegistry.CRYSTAL, new Item.Properties()));
        shadeSpider = registerItem("shadewood_spider_spawn_egg", () -> new DeferredSpawnEggItem(EntityTypeRegistry.SHADEWOOD_SPIDER, Col.hexToDecimal("373C53"), Col.hexToDecimal("6EABB7"), new Item.Properties()));
        scavenger = registerItem("scavenger_spawn_egg", () -> new DeferredSpawnEggItem(EntityTypeRegistry.SCAVENGER, Col.hexToDecimal("726d5c"), Col.hexToDecimal("3a3240"), new Item.Properties()));
        scorchling = registerItem("scorchling_spawn_egg", () -> new DeferredSpawnEggItem(EntityTypeRegistry.SCORCHLING, Col.hexToDecimal("1d181a"), Col.hexToDecimal("ff8c1a"), new Item.Properties()));
        scorcher = registerItem("scorcher_spawn_egg", () -> new DeferredSpawnEggItem(EntityTypeRegistry.SCORCHER, Col.hexToDecimal("2f3344"), Col.hexToDecimal("f79721"), new Item.Properties()));
        scorpion = registerItem("wicked_scorpion_spawn_egg", () -> new DeferredSpawnEggItem(EntityTypeRegistry.WICKED_SCORPION, Col.hexToDecimal("29282b"), Col.hexToDecimal("9438a7"), new Item.Properties()));
        corruptedTroll = registerItem("corrupted_troll_spawn_egg", () -> new DeferredSpawnEggItem(EntityTypeRegistry.CORRUPTED_TROLL, Col.hexToDecimal("41273E"), Col.hexToDecimal("884f72"), new Item.Properties()));
        corrupted = registerItem("corrupted_spawn_egg", () -> new DeferredSpawnEggItem(EntityTypeRegistry.CORRUPTED, Col.hexToDecimal("b32b17"), Col.hexToDecimal("560000"), new Item.Properties()));
        fleshSentinel = registerItem("flesh_sentinel_spawn_egg", () -> new DeferredSpawnEggItem(EntityTypeRegistry.FLESH_SENTINEL, Col.hexToDecimal("720706"), Col.hexToDecimal("ffc650"), new Item.Properties()));

        ITEMS.register(eventBus);
        BLOCK_ITEMS.register(eventBus);
    }

    private static DeferredHolder<Item, Item> registerEffectArmor(String name, Type type, Holder<ArmorMaterial> material, Item.Properties props){
        return ITEMS.register(name, () -> new EffectArmorItem(material, type, props));
    }

    private static DeferredHolder<Item, Item> registerItem(String name){
        return ITEMS.register(name, () -> new Item(new Item.Properties()));
    }

    private static DeferredHolder<Item, Item> registerItem(String name, Rarity rarity){
        return ITEMS.register(name, () -> new Item(new Item.Properties().rarity(rarity)));
    }

    private static DeferredHolder<Item, Item> registerItem(String name, Supplier<Item> item){
        return ITEMS.register(name, item);
    }

    public static void setupBook() {
        ResourceLocation texture = Valoria.loc("textures/models/book/codex.png");
        BookHandler.register(new Book(ItemsRegistry.codex.get().getDefaultInstance()) {
            public ResourceLocation getTexture(Level level, Vec3 pos, ItemStack itemStack, BookComponent component) {
                return texture;
            }

            @Override
            public void openGui(Level level, ItemStack stack){
                if (stack.getItem() instanceof CodexItem item) {
                    item.openGui(level, stack);
                }
            }

            @OnlyIn(Dist.CLIENT)
            public void openGui(Level level, Vec3 pos, ItemStack stack) {
                if (stack.getItem() instanceof CodexItem item) {
                    item.openGui(level, pos, stack);
                }
            }
        });
    }

    private static KatanaItem murasamaProps(){
        return new KatanaItem(ItemTierRegistry.SAMURAI, 12, ToolStats.katana.speed, new Item.Properties()){
            {
                builder.chargeTime = 20;
                builder.chargedSound = SoundsRegistry.RECHARGE.get();
            }

            private static void spawnParticles(@NotNull Player player, Vector3d pos, ServerLevel srv, double X, double Y, double Z, Color color){
                for(int count = 0; count < 1 + Mth.nextInt(RandomSource.create(), 0, 2); count += 1){
                    PacketHandler.sendToTracking(srv, player.getOnPos(), new MurasamaParticlePacket(3F, (pos.x + X), (pos.y + Y), (pos.z + Z), color.getRed(), color.getGreen(), color.getBlue()));
                }
            }

            public void onUseTick(@NotNull Level worldIn, @NotNull LivingEntity livingEntityIn, @NotNull ItemStack stack, int count){
                Player player = (Player)livingEntityIn;
                if(worldIn instanceof ServerLevel srv){
                    ItemSkin skin = ItemSkin.itemSkin(stack);
                    Color color = skin != null ? skin.color().toJava() : new Color(235, 0, 25);
                    for(int ii = 0; ii < 1 + Mth.nextInt(RandomSource.create(), 0, 2); ii += 1){
                        PacketHandler.sendToTracking(srv, player.getOnPos(), new MurasamaParticlePacket(3F, player.getX(), (player.getY() + (player.getEyeHeight() / 2)), player.getZ(), color.getRed(), color.getGreen(), color.getBlue()));
                    }
                }

                if(player.getTicksUsingItem() == 20){
                    player.playNotifySound(SoundsRegistry.RECHARGE.get(), SoundSource.PLAYERS, 0.6f, 1);
                }
            }

            public Seq<TooltipComponent> getTooltips(ItemStack pStack) {
                Seq<TooltipComponent> seq = Seq.with(
                new SeparatorComponent(Component.translatable("tooltip.tridot.abilities")),
                new AbilityComponent(Component.translatable("tooltip.valoria.katana").withStyle(ChatFormatting.GRAY), Valoria.loc("textures/gui/tooltips/murasama_dash.png"))
                );

                seq.add(new TextComponent(Component.translatable("tooltip.tridot.crossbow.speed", builder.chargeTime > 0 ? Utils.Items.formatTickDuration(builder.chargeTime) : I18n.get("tooltip.valoria.timed.instant")).withStyle(style -> style.withColor(ChatFormatting.GRAY).withFont(Valoria.FONT))));
                seq.add(new TextComponent(Component.translatable("tooltip.valoria.rmb").withStyle(style -> style.withFont(Valoria.FONT))));
                return seq;
            }

            public void performDash(@NotNull ItemStack stack, @NotNull Level level, @NotNull Player player, Vector3d pos, RandomSource rand){
                double pitch = ((player.getRotationVector().x + 90) * Math.PI) / 180;
                double yaw = ((player.getRotationVector().y + 90) * Math.PI) / 180;
                double dashDistance = getDashDistance(player);
                Vec3 dir = (player.getViewVector(0.0f).scale(dashDistance));
                player.push(dir.x, dir.y * 0.25, dir.z);
                if(level instanceof ServerLevel srv){
                    for(int i = 0; i < 10; i += 1){
                        double locDistance = i * 0.5D;
                        double X = Math.sin(pitch) * Math.cos(yaw) * locDistance;
                        double Y = Math.cos(pitch) * locDistance;
                        double Z = Math.sin(pitch) * Math.sin(yaw) * locDistance;
                        level.addParticle(ParticleTypes.WAX_OFF, pos.x + X + (rand.nextDouble() - 0.5D), pos.y + Y, pos.z + Z + (rand.nextDouble() - 0.5D), 0d, 0.05d, 0d);
                        ItemSkin skin = ItemSkin.itemSkin(stack);
                        if(skin != null){
                            spawnParticles(player, pos, srv, X, Y, Z, skin.color().toJava());
                        }else{
                            spawnParticles(player, pos, srv, X, Y, Z, Color.RED);
                        }

                        List<LivingEntity> detectedEntities = level.getEntitiesOfClass(LivingEntity.class, new AABB(pos.x + X - 0.5D, pos.y + Y - 0.5D, pos.z + Z - 0.5D, pos.x + X + 0.5D, pos.y + Y + 0.5D, pos.z + Z + 0.5D));
                        for(LivingEntity entity : detectedEntities){
                            if(!entity.equals(player)){
                                entity.hurt(level.damageSources().playerAttack(player), (float)(((player.getAttributeValue(Attributes.ATTACK_DAMAGE) / 2) + getHurtAmount(detectedEntities)) + CombatCompat.sweepingRatio(player) + CombatCompat.damageBonus(player, stack, entity)) * 1.35f);
                                performEffects(entity, player);
                                Utils.Entities.apply(entity, builder.effects);
                                if(!player.isCreative()){
                                    stack.hurtAndBreak(5 + getHurtAmount(detectedEntities), player, EquipmentSlot.MAINHAND);
                                }
                            }
                        }

                        if(locDistance >= distance(dashDistance, level, player)){
                            break;
                        }
                    }
                }
            }
        };
    }
}
