package com.idark.valoria.registries;

import com.idark.valoria.*;
import com.idark.valoria.registries.block.types.*;
import com.idark.valoria.registries.block.types.altars.*;
import com.idark.valoria.registries.block.types.plants.*;
import com.idark.valoria.registries.item.types.*;
import com.idark.valoria.registries.level.tree.*;
import net.minecraft.*;
import net.minecraft.core.*;
import net.minecraft.core.registries.*;
import net.minecraft.network.chat.*;
import net.minecraft.sounds.*;
import net.minecraft.tags.*;
import net.minecraft.util.valueproviders.*;
import net.minecraft.world.effect.*;
import net.minecraft.world.item.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.level.block.state.BlockBehaviour.*;
import net.minecraft.world.level.block.state.properties.*;
import net.minecraft.world.level.material.*;
import net.minecraft.world.phys.*;
import net.minecraft.world.phys.shapes.*;
import net.neoforged.bus.api.*;
import net.neoforged.neoforge.registries.*;
import pro.komaru.tridot.api.*;
import pro.komaru.tridot.client.gfx.particle.data.*;
import pro.komaru.tridot.common.registry.block.chest.*;
import pro.komaru.tridot.common.registry.item.types.*;

import java.util.function.*;

import static com.idark.valoria.registries.ItemsRegistry.BLOCK_ITEMS;

public class BlockRegistry{
    public static final DeferredRegister<Block> BLOCK = DeferredRegister.create(Registries.BLOCK, Valoria.ID);
    public static DeferredHolder<Block, Block> potSmall, potSmallHandles, potLong, potLongHandles, potLongMossy, potLongMossyHandles, potDesert, potDesertHandles,
    potCaveSmall, potCaveSmallHandles, potCaveLong, potCaveLongHandles, potDeepslateSmall, potDeepslateSmallHandles, potDeepslateLong, potDeepslateLongHandles,
    cryptPot, decoratedCryptPot,
    shadeChest, shadeTrappedChest, eldritchChest, eldritchTrappedChest,
    eldritchDoor, eldritchTrapdoor, shadeDoor, shadeTrapdoor, dreadwoodDoor, dreadwoodTrapdoor, bronzeDoor, bronzeTrapdoor, bronzeTrapdoorGlass,
    pyratiteBlock, pyratiteOre, pyratiteCrystal, amberBlock, amberOre, deepslateAmberOre, amberCrystal, sapphireBlock, sapphireOre, deepslateSapphireOre, sapphireCrystal, amethystBlock, amethystCrystal, rubyBlock, rubyOre, deepslateRubyOre, rubyCrystal, cobaltBlock, rawCobaltOreBlock, cobaltOre, deepslateCobaltOre, jadeOre, picriteJadeOre, wickedAmethystOre, dormantCrystals, pearliumOre,
    blackGoldBlock, natureBlock, aquariusBlock, infernalBlock, awakenedVoidBlock, crimtaneBlock, unchargedShardBlock, soulShardBlock, wickedAmethystBlock,
    bronzeBlock, bronzeBlockStairs, bronzeBlockSlab, bronzeVent, cutBronze, cutBronzeStairs, cutBronzeSlab, bronzeGlass, bronzeGlassPane,
    limestone, limestoneStairs, limestoneSlab, limestoneWall, cutLimestone, cutLimestoneStairs, cutLimestoneSlab, limestoneBricks, limestoneBricksStairs, limestoneBricksSlab, limestoneBricksWall, crackedLimestoneBricks, crackedLimestoneBricksStairs, crackedLimestoneBricksSlab, crackedLimestoneBricksWall, polishedLimestone, polishedLimestoneStairs, polishedLimestoneSlab, polishedLimestoneWall,
    crystalStone, crystalStoneStairs, crystalStoneSlab, crystalStoneWall, crystalStonePillar, cutCrystalStone, cutPolishedCrystalStone, crystalStoneBricks, crystalStoneBricksStairs, crystalStoneBricksSlab, crystalStoneBricksWall, polishedCrystalStone, //other varities
    ancientStone, ancientStoneSlab, ancientStoneStairs, ancientStoneWall, polishedAncientStone, polishedAncientStoneSlab, polishedAncientStoneStairs, polishedAncientStoneWall, cutAncientStone,
    ephemariteLow, ephemariteLowStairs, ephemariteLowSlab, ephemariteLowWall, polishedEphemariteLow, polishedEphemariteLowStairs, polishedEphemariteLowSlab, polishedEphemariteLowWall,
    ephemarite, ephemariteStairs, ephemariteSlab, ephemariteWall, polishedEphemarite, polishedEphemariteStairs, polishedEphemariteSlab, polishedEphemariteWall,
    ambaneStone, ambaneStoneStairs, ambaneStoneSlab, ambaneStoneWall, ambaneStoneBricks, ambaneStoneBricksStairs, ambaneStoneBricksSlab, ambaneStoneBricksWall, polishedAmbaneStone, polishedAmbaneStoneStairs, polishedAmbaneStoneSlab, polishedAmbaneStoneWall, cutAmbaneStone, chiseledAmbaneStoneBricks,
    cleansingAnchor, picrite, picriteStairs, picriteSlab, picriteWall, polishedPicrite, polishedPicriteStairs, polishedPicriteSlab, polishedPicriteWall, picriteBricks, picriteBricksStairs, picriteBricksSlab, picriteBricksWall,
    eyeFlesh, eyeMeat, eyeStone, meatBlock, fleshRemains, meatPillar, fleshBlock, fleshCyst, bloodVein,
    cobbledShale, cobbledShaleStairs, cobbledShaleSlab, cobbledShaleWall, cobbledShaleBricks, cobbledShaleBricksStairs, cobbledShaleBricksSlab, cobbledShaleBricksWall, crackedCobbledShaleBricks, crackedCobbledShaleBricksStairs, crackedCobbledShaleBricksSlab, crackedCobbledShaleBricksWall, polishedCobbledShale, polishedCobbledShaleStairs, polishedCobbledShaleSlab, polishedCobbledShaleWall, cobbledShaleFirechargeTrap, cobbledShaleSpikesTrap,
    deepMarble, deepMarbleStairs, deepMarbleSlab, deepMarbleWall, polishedDeepMarble, polishedDeepMarbleStairs, polishedDeepMarbleSlab, polishedDeepMarbleWall,
    dunestone, dunestoneStairs, dunestoneSlab, dunestoneWall, dunestoneBricks, dunestoneBricksStairs, dunestoneBricksSlab, dunestoneBricksWall, cutDunestone, polishedDunestone, //other varities?
    ash, ashStairs, ashSlab, ashWall, ashBricks, ashBricksStairs, ashBricksSlab, ashBricksWall, ashTiles,
    polishedAsh, polishedAshStairs, polishedAshSlab, polishedAshWall, polishedAshBricks, polishedAshBricksStairs, polishedAshBricksSlab, polishedAshBricksWall, polishedAshTiles,
    smoothAsh, smoothAshStairs, smoothAshSlab, smoothAshWall, ashLantern,

    // crafting stations
    heavyWorkbench, alchemyStationTier1, alchemyStationTier2, alchemyStationTier3, alchemyStationTier4, stoneCrusher, jewelerTable, keg, soulInfuser, elementalManipulator, kiln,
    bronzeHeavyAnvil, blackGoldHeavyAnvil, infernalHeavyAnvil, voidHeavyAnvil,

    // boss summon altars
    crypticAltar, wickedAltar,

    pearlium,
    voidStone, voidStoneStairs, voidStoneSlab, voidStoneWall, voidPillar, voidPillarAmethyst, chargedVoidPillar, voidBrick, voidBrickStairs, voidBrickSlab, voidBrickWall, voidCrackedBrick, voidCrackedBrickStairs, voidCrackedBrickSlab, voidCrackedBrickWall, polishedVoidStone, voidFirechargeTrap, voidSpikesTrap, voidChiseledBrick, voidChiseledBricks, voidChiseledBricksStairs, voidChiseledBricksSlab, voidSand, voidSandstone, voidSandstoneStairs, voidSandstoneSlab, voidSandstoneWall, smoothVoidSandstone, smoothVoidSandstoneStairs, smoothVoidSandstoneSlab, voidChiseledSandstone, voidCutSandstone, voidCutSandstoneSlab, voidGrass, voidTaint, voidTaintLantern, abyssalLantern, abyssalCoreLantern,
    tombstone, tombstoneStairs, tombstoneSlab, tombstoneWall, mossyTombstone, mossyTombstoneStairs, mossyTombstoneSlab, mossyTombstoneWall, tombstoneBricks, tombstoneBricksStairs, tombstoneBricksSlab, tombstoneBricksWall, mossyTombstoneBricks, mossyTombstoneBricksStairs, mossyTombstoneBricksSlab, mossyTombstoneBricksWall, crackedTombstoneBricks, crackedTombstoneBricksSlab, crackedTombstoneBricksStairs, crackedTombstoneBricksWall,
    cutTombstone, cutTombstoneStairs, cutTombstoneSlab, cutTombstoneWall, polishedTombstone, tombstoneFirechargeTrap, tombstoneSpikesTrap, tombstonePillar, cutTombstonePillar, wickedTombstonePillar, cryptLantern,

    //wood
    shadePressurePlate, shadeButton, shadeLog, strippedShadeLog, shadeWood, strippedShadeWood, shadePlanks, shadePlanksStairs, shadePlanksSlab, shadeLeaves, shadeBranch, shadeBranchVine, shadeSapling, pottedShadewoodSapling, shadeFence, shadeFenceGate, shadeSign, shadeWallSign, shadeHangingSign, shadeWallHangingSign,
    eldritchPressurePlate, eldritchButton, eldritchLog, strippedEldritchLog, eldritchWood, strippedEldritchWood, eldritchPlanks, eldritchPlanksStairs, eldritchPlanksSlab, eldritchLeaves, eldritchSapling, pottedEldritchSapling, eldritchFence, eldritchFenceGate, eldritchSign, eldritchWallSign, eldritchHangingSign, eldritchWallHangingSign,
    dreadwoodPressurePlate, dreadwoodButton, dreadwoodLog, strippedDreadwoodLog, dreadWood, strippedDreadWood, dreadwoodPlanks, dreadwoodPlanksStairs, dreadwoodPlanksSlab, dreadwoodSapling, pottedDreadwoodSapling, dreadwoodFence, dreadwoodFenceGate, dreadwoodSign, dreadwoodWallSign, dreadwoodHangingSign, dreadwoodWallHangingSign,

    //other
    valoriaPortal, valoriaPortalFrame, grave, tomb, mossyTomb, woodenTomb, mossyWoodenTomb, sarcophagus, umbralKeypad, umbralActivator, umbralBlock, cutUmbralBlock, umbralBricks, quicksand, bronzeLamp, decoratedBronzeLamp, bronzeLampBlock,

    // decorative
    elegantPedestal, woodenCup, beerCup, rumCup, cup, teaCup, greenTeaCup, coffeeCup, cacaoCup, glassBottle, rumBottle, cokeBottle, akvavitBottle, liquorBottle, wineBottle, meadBottle, sakeBottle, kvassBottle, whiskeyBottle, cognacBottle, fireworkTube,
    taintedRoots, bloodVine, bloodVinePlant, caveRootPlant, caveRoot, violetSprout, violetSproutPlant, glowVioletSprout, glowVioletSproutPlant, abyssalGlowfern, abyssalGlowfernPlant, aloeSmall, aloe, pottedAloeSmall, driedPlant, pottedDriedPlant, driedRoots, pottedDriedRoots, cattail, soulroot, pottedSoulroot, soulFlower, pottedSoulFlower, crimsonSoulroot, doubleSoulroot, pottedCrimsonSoulroot, magmaroot, doubleMagmaroot, pottedMagmaroot, goldy, doubleGoldy, pottedGoldy, rajush, pottedRajush, bloodroot, pottedBloodroot, falseFlower, falseFlowerSmall, pottedFalseflower, pottedFalseflowerSmall, voidRoots, pottedVoidRoots, voidSerpents, pottedVoidSerpents, voidvine, doubleVoidvine, voidthorn, blightedGrass, pottedBlightedGrass, pottedVoidvine, gaibRoots, karusakanRoots, shadeBlossom, suspiciousIce, suspiciousTombstone, spikes,

    // boss trophies
    bossTrophy, necromancerTrophy, dryadorTrophy, firronTrophy, wickedCrystalTrophy
    ;


    public static void load(IEventBus eventBus){
        spikes = registerBlock("spikes", () -> new SpikeBlock(propsUnbreakable(Blocks.STONE, MapColor.COLOR_GRAY).noOcclusion().noLootTable()));
        umbralKeypad = registerBlock("umbral_keypad", () -> new UmbralKeyPadBlock(propsUnbreakable(Blocks.IRON_BLOCK, MapColor.COLOR_PURPLE).sound(SoundType.NETHER_BRICKS).noLootTable()));
        umbralActivator = registerBlock("umbral_activator", () -> new UmbralActivatorBlock(propsUnbreakable(Blocks.IRON_BLOCK, MapColor.COLOR_PURPLE).sound(SoundType.NETHER_BRICKS).noLootTable()));
        cutUmbralBlock = registerBlock("cut_umbral_block", () -> new Block(propsUnbreakable(Blocks.IRON_BLOCK, MapColor.COLOR_PURPLE).sound(SoundType.NETHER_BRICKS).noLootTable()));
        umbralBlock = registerBlock("umbral_block", () -> new UmbralBlock(propsUnbreakable(Blocks.IRON_BLOCK, MapColor.COLOR_PURPLE).sound(SoundType.NETHER_BRICKS).noLootTable()));
        umbralBricks = registerBlock("umbral_bricks", () -> new UmbralBlock(propsUnbreakable(Blocks.IRON_BLOCK, MapColor.COLOR_PURPLE).sound(SoundType.NETHER_BRICKS).noLootTable()));
        valoriaPortalFrame = registerBlock("valoria_portal_frame", () -> new ValoriaPortalFrame(props(Blocks.IRON_BLOCK, MapColor.COLOR_PURPLE).strength(42f, 3600000.8F).sound(SoundType.DEEPSLATE_TILES)));
        valoriaPortal = BLOCK.register("valoria_portal", () -> new ValoriaPortalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.NETHER_PORTAL).mapColor(MapColor.COLOR_PURPLE)));

        amberBlock = registerBlock("amber_block", () -> new Block(props(Blocks.IRON_BLOCK, MapColor.COLOR_ORANGE).requiresCorrectToolForDrops().strength(3f, 4f).sound(SoundType.AMETHYST)));
        amberOre = registerBlock("amber_ore", () -> new DropExperienceBlock(UniformInt.of(0, 2), BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).requiresCorrectToolForDrops()));
        deepslateAmberOre = registerBlock("deepslate_amber_ore", () -> new DropExperienceBlock(UniformInt.of(0, 2), BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE).requiresCorrectToolForDrops()));
        amberCrystal = registerBlock("amber_crystal", () -> new AmethystClusterBlock(7, 3, BlockBehaviour.Properties.ofFullCopy(Blocks.LARGE_AMETHYST_BUD).strength(1f, 0f).sound(SoundType.GLASS).noOcclusion()));

        amethystBlock = registerBlock("amethyst_block", () -> new Block(props(Blocks.IRON_BLOCK, MapColor.COLOR_PINK).requiresCorrectToolForDrops().strength(3f, 4f).sound(SoundType.AMETHYST)));
        amethystCrystal = registerBlock("amethyst_crystal", () -> new AmethystClusterBlock(7, 3, BlockBehaviour.Properties.ofFullCopy(Blocks.LARGE_AMETHYST_BUD).strength(1f, 0f).sound(SoundType.GLASS).noOcclusion()));

        sapphireBlock = registerBlock("sapphire_block", () -> new Block(props(Blocks.IRON_BLOCK, MapColor.COLOR_BLUE).requiresCorrectToolForDrops().strength(3f, 4f).sound(SoundType.AMETHYST)));
        sapphireOre = registerBlock("sapphire_ore", () -> new DropExperienceBlock(UniformInt.of(0, 2), BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).requiresCorrectToolForDrops()));
        deepslateSapphireOre = registerBlock("deepslate_sapphire_ore", () -> new DropExperienceBlock(UniformInt.of(0, 2), BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE).requiresCorrectToolForDrops()));
        sapphireCrystal = registerBlock("sapphire_crystal", () -> new AmethystClusterBlock(7, 3, BlockBehaviour.Properties.ofFullCopy(Blocks.LARGE_AMETHYST_BUD).strength(1f, 0f).sound(SoundType.GLASS).noOcclusion()));

        rubyBlock = registerBlock("ruby_block", () -> new Block(props(Blocks.IRON_BLOCK, MapColor.COLOR_RED).requiresCorrectToolForDrops().strength(3f, 4f).sound(SoundType.AMETHYST)));
        rubyOre = registerBlock("ruby_ore", () -> new DropExperienceBlock(UniformInt.of(0, 2), BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).requiresCorrectToolForDrops()));
        deepslateRubyOre = registerBlock("deepslate_ruby_ore", () -> new DropExperienceBlock(UniformInt.of(0, 2), BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE).requiresCorrectToolForDrops()));
        rubyCrystal = registerBlock("ruby_crystal", () -> new AmethystClusterBlock(7, 3, BlockBehaviour.Properties.ofFullCopy(Blocks.LARGE_AMETHYST_BUD).strength(1f, 0f).sound(SoundType.GLASS).noOcclusion()));

        rawCobaltOreBlock = registerBlock("raw_cobalt_ore", () -> new Block(props(Blocks.RAW_GOLD_BLOCK, MapColor.COLOR_BLUE).requiresCorrectToolForDrops().strength(3f, 4f)));
        cobaltBlock = registerBlock("cobalt_block", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).mapColor(MapColor.COLOR_BLUE).requiresCorrectToolForDrops().strength(3f, 4f).sound(SoundType.NETHERITE_BLOCK)));
        cobaltOre = registerBlock("cobalt_ore", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.DIAMOND_ORE).requiresCorrectToolForDrops()));
        deepslateCobaltOre = registerBlock("deepslate_cobalt_ore", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_DIAMOND_ORE).requiresCorrectToolForDrops()));

        jadeOre = registerBlock("jade_ore", () -> new WickedOreBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).requiresCorrectToolForDrops().strength(8f, 12f).sound(SoundType.NETHER_BRICKS), UniformInt.of(0, 1)));
        picriteJadeOre = registerBlock("picrite_jade_ore", () -> new WickedOreBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).requiresCorrectToolForDrops().strength(8f, 12f).sound(SoundType.NETHER_BRICKS), UniformInt.of(0, 1)));

        pearlium = registerBlock("pearlium", () -> new Block(props(Blocks.STONE, MapColor.TERRACOTTA_WHITE).requiresCorrectToolForDrops().sound(SoundType.NETHER_BRICKS)));
        pearliumOre = registerBlock("pearlium_ore", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).requiresCorrectToolForDrops()));

        unchargedShardBlock = registerBlock("uncharged_shard_block", () -> new Block(props(Blocks.IRON_BLOCK, MapColor.COLOR_GRAY).requiresCorrectToolForDrops().strength(3f, 4f).sound(SoundType.AMETHYST)));
        dormantCrystals = registerBlock("dormant_crystals", () -> new WickedOreBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).requiresCorrectToolForDrops().strength(8f, 12f).sound(SoundType.NETHER_BRICKS), UniformInt.of(0, 3)));
        pyratiteBlock = registerBlock("pyratite_block", () -> new Block(props(Blocks.AMETHYST_BLOCK, MapColor.COLOR_ORANGE).requiresCorrectToolForDrops().lightLevel(Utils.Blocks.light(9))));
        pyratiteOre = registerBlock("pyratite_ore", () -> new DropExperienceBlock(UniformInt.of(2, 4), BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE).requiresCorrectToolForDrops().strength(10f, 12f)));
        pyratiteCrystal = registerBlock("pyratite_crystal", () -> new AmethystClusterBlock(7, 3, BlockBehaviour.Properties.ofFullCopy(Blocks.LARGE_AMETHYST_BUD).strength(1f, 0f).sound(SoundType.GLASS).noOcclusion()));

        soulShardBlock = registerBlock("soul_shard_block", () -> new Block(props(Blocks.IRON_BLOCK, MapColor.COLOR_BLUE).requiresCorrectToolForDrops().strength(3f, 4f).sound(SoundType.AMETHYST)));
        wickedAmethystBlock = registerBlock("wicked_amethyst_block", () -> new Block(props(Blocks.IRON_BLOCK, MapColor.COLOR_PURPLE).requiresCorrectToolForDrops().strength(3f, 4f).sound(SoundType.AMETHYST)));
        wickedAmethystOre = registerBlock("wicked_amethyst_ore", () -> new WickedOreBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).requiresCorrectToolForDrops().strength(8f, 12f).sound(SoundType.NETHER_BRICKS), UniformInt.of(0, 1)));

        blackGoldBlock = registerBlock("black_gold_block", () -> new Block(props(Blocks.IRON_BLOCK, MapColor.COLOR_GRAY).requiresCorrectToolForDrops().strength(3f, 4f).sound(SoundType.NETHERITE_BLOCK)));
        natureBlock = registerBlock("nature_block", () -> new Block(props(Blocks.IRON_BLOCK, MapColor.COLOR_GREEN).requiresCorrectToolForDrops().strength(3f, 4f).sound(SoundType.NETHERITE_BLOCK)));
        aquariusBlock = registerBlock("aquarius_block", () -> new Block(props(Blocks.IRON_BLOCK, MapColor.COLOR_BLUE).requiresCorrectToolForDrops().strength(3f, 4f).sound(SoundType.NETHERITE_BLOCK)));
        infernalBlock = registerBlock("infernal_block", () -> new Block(props(Blocks.IRON_BLOCK, MapColor.COLOR_RED).requiresCorrectToolForDrops().strength(3f, 4f).sound(SoundType.NETHERITE_BLOCK)), () -> new BlockItem(BlockRegistry.infernalBlock.get(), new Item.Properties().fireResistant()));
        awakenedVoidBlock = registerBlock("awakened_void_block", () -> new Block(props(Blocks.IRON_BLOCK, MapColor.COLOR_PURPLE).requiresCorrectToolForDrops().strength(3f, 4f).sound(SoundType.NETHERITE_BLOCK)));
        crimtaneBlock = registerBlock("crimtane_block", () -> new Block(props(Blocks.IRON_BLOCK, MapColor.COLOR_PURPLE).requiresCorrectToolForDrops().strength(3f, 4f).sound(SoundType.NETHERITE_BLOCK)));

        keg = registerBlock("keg", () -> new KegBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).strength(1f, 1f).noOcclusion()));
        kiln = registerBlock("kiln", () -> new KilnBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).strength(1f, 1f).noOcclusion().lightLevel(Utils.Blocks.lightIfLit(13))));
        jewelerTable = registerBlock("jeweler_table", () -> new JewelerBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRAFTING_TABLE).strength(1f, 1f)));
        stoneCrusher = registerBlock("stone_crusher", () -> new CrusherBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).strength(1f, 2f)));
        alchemyStationTier1 = registerBlock("alchemy_station_tier_1", () -> new AlchemyStationBlock(1, props(Blocks.CRAFTING_TABLE, MapColor.COLOR_BLACK).noOcclusion()));
        alchemyStationTier2 = registerBlock("alchemy_station_tier_2", () -> new AlchemyStationBlock(SoundsRegistry.UI_ALCHEMY_NETHER_UPGRADE.get(), 2, props(Blocks.NETHER_BRICKS, MapColor.COLOR_BLACK).noOcclusion()));
        alchemyStationTier3 = registerBlock("alchemy_station_tier_3", () -> new AlchemyStationBlock(SoundsRegistry.UI_ALCHEMY_ELEMENTAL_UPGRADE.get(),3, props(Blocks.IRON_BLOCK, MapColor.COLOR_BLACK).noOcclusion()));
        alchemyStationTier4 = registerBlock("alchemy_station_tier_4", () -> new AlchemyStationBlock(SoundsRegistry.UI_ALCHEMY_NIHILITY_UPGRADE.get(),4, props(Blocks.BRICKS, MapColor.COLOR_BLACK).noOcclusion()));
        heavyWorkbench = registerBlock("heavy_workbench", () -> new HeavyWorkbenchBlock(props(Blocks.IRON_BLOCK, MapColor.COLOR_BLACK).noOcclusion()));
        soulInfuser = registerBlock("soul_infuser", () -> new SoulInfuserBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).mapColor(MapColor.COLOR_GREEN).strength(3f, 1f).lightLevel(s -> 4).noOcclusion()));
        elementalManipulator = registerBlock("elemental_manipulator", () -> new ManipulatorBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).mapColor(MapColor.COLOR_GREEN).strength(3f, 1f).lightLevel(s -> 4).noOcclusion()));
        bronzeHeavyAnvil = registerBlock("bronze_heavy_anvil", () -> new HeavyAnvil(HeavyAnvilTier.BRONZE, props(Blocks.ANVIL, MapColor.COLOR_ORANGE).strength(5.0F, 1200.0F).sound(SoundType.ANVIL)));
        blackGoldHeavyAnvil = registerBlock("black_gold_heavy_anvil", () -> new HeavyAnvil(HeavyAnvilTier.BLACK_GOLD, props(Blocks.ANVIL, MapColor.COLOR_BLACK).strength(5.0F, 1200.0F).sound(SoundType.ANVIL)));
        infernalHeavyAnvil = registerBlock("infernal_heavy_anvil", () -> new HeavyAnvil(HeavyAnvilTier.INFERNAL, props(Blocks.ANVIL, MapColor.COLOR_RED).strength(5.0F, 1200.0F).sound(SoundType.ANVIL)), () -> new BlockItem(BlockRegistry.infernalHeavyAnvil.get(), new Item.Properties().fireResistant()));
        voidHeavyAnvil = registerBlock("void_heavy_anvil", () -> new HeavyAnvil(HeavyAnvilTier.VOID, props(Blocks.ANVIL, MapColor.COLOR_PURPLE).strength(5.0F, 1200.0F).sound(SoundType.ANVIL)));

        quicksand = registerBlock("quicksand", () -> new QuickSandBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SAND).dynamicShape().requiresCorrectToolForDrops().strength(0.5f, 0.5f).sound(SoundType.SAND)));
        dunestone = registerBlock("dunestone", () -> new Block(props(Blocks.STONE, MapColor.SAND).requiresCorrectToolForDrops()));
        dunestoneStairs = registerBlock("dunestone_stairs", () -> new StairBlock(BlockRegistry.dunestone.get().defaultBlockState(), props(Blocks.STONE_STAIRS, MapColor.SAND).requiresCorrectToolForDrops()));
        dunestoneSlab = registerBlock("dunestone_slab", () -> new SlabBlock(props(Blocks.STONE_SLAB, MapColor.SAND).requiresCorrectToolForDrops()));
        dunestoneWall = registerBlock("dunestone_wall", () -> new WallBlock(props(Blocks.STONE_BRICK_WALL, MapColor.SAND).requiresCorrectToolForDrops()));
        dunestoneBricks = registerBlock("dunestone_bricks", () -> new Block(props(Blocks.STONE_BRICKS, MapColor.SAND).requiresCorrectToolForDrops()));
        dunestoneBricksStairs = registerBlock("dunestone_bricks_stairs", () -> new StairBlock(BlockRegistry.dunestoneBricks.get().defaultBlockState(), props(Blocks.STONE_BRICK_STAIRS, MapColor.SAND).requiresCorrectToolForDrops()));
        dunestoneBricksSlab = registerBlock("dunestone_bricks_slab", () -> new SlabBlock(props(Blocks.STONE_BRICK_SLAB, MapColor.SAND).requiresCorrectToolForDrops()));
        dunestoneBricksWall = registerBlock("dunestone_bricks_wall", () -> new WallBlock(props(Blocks.STONE_BRICK_WALL, MapColor.SAND).requiresCorrectToolForDrops()));
        cutDunestone = registerBlock("cut_dunestone", () -> new Block(props(Blocks.STONE_BRICKS, MapColor.SAND).requiresCorrectToolForDrops()));
        polishedDunestone = registerBlock("polished_dunestone", () -> new Block(props(Blocks.STONE_BRICKS, MapColor.SAND).requiresCorrectToolForDrops()));

        ephemariteLow = registerBlock("ephemarite_low", () -> new DescriptionBlock(Component.translatable("tooltip.valoria.geode").withStyle(ChatFormatting.GRAY), props(Blocks.STONE, MapColor.TERRACOTTA_BROWN).requiresCorrectToolForDrops()));
        ephemariteLowStairs = registerBlock("ephemarite_low_stairs", () -> new StairBlock(BlockRegistry.ephemariteLow.get().defaultBlockState(), props(Blocks.STONE_STAIRS, MapColor.TERRACOTTA_BROWN).requiresCorrectToolForDrops()));
        ephemariteLowSlab = registerBlock("ephemarite_low_slab", () -> new SlabBlock(props(Blocks.STONE_SLAB, MapColor.TERRACOTTA_BROWN).requiresCorrectToolForDrops().sound(SoundType.STONE)));
        ephemariteLowWall = registerBlock("ephemarite_low_wall", () -> new WallBlock(props(Blocks.STONE_BRICK_WALL, MapColor.TERRACOTTA_BROWN).requiresCorrectToolForDrops()));
        polishedEphemariteLow = registerBlock("polished_ephemarite_low", () -> new Block(props(Blocks.STONE, MapColor.TERRACOTTA_BROWN).requiresCorrectToolForDrops()));
        polishedEphemariteLowStairs = registerBlock("polished_ephemarite_low_stairs", () -> new StairBlock(BlockRegistry.polishedEphemariteLow.get().defaultBlockState(), props(Blocks.STONE_STAIRS, MapColor.TERRACOTTA_BROWN).requiresCorrectToolForDrops()));
        polishedEphemariteLowSlab = registerBlock("polished_ephemarite_low_slab", () -> new SlabBlock(props(Blocks.STONE, MapColor.TERRACOTTA_BROWN).requiresCorrectToolForDrops().sound(SoundType.STONE)));
        polishedEphemariteLowWall = registerBlock("polished_ephemarite_low_wall", () -> new WallBlock(props(Blocks.STONE_BRICK_WALL, MapColor.TERRACOTTA_BROWN).requiresCorrectToolForDrops()));

        ephemarite = registerBlock("ephemarite", () -> new DescriptionBlock(Component.translatable("tooltip.valoria.geode").withStyle(ChatFormatting.GRAY), props(Blocks.STONE, MapColor.TERRACOTTA_BROWN).requiresCorrectToolForDrops()));
        ephemariteStairs = registerBlock("ephemarite_stairs", () -> new StairBlock(BlockRegistry.ephemarite.get().defaultBlockState(), props(Blocks.STONE_STAIRS, MapColor.TERRACOTTA_BROWN).requiresCorrectToolForDrops()));
        ephemariteSlab = registerBlock("ephemarite_slab", () -> new SlabBlock(props(Blocks.STONE_SLAB, MapColor.TERRACOTTA_BROWN).requiresCorrectToolForDrops().sound(SoundType.STONE)));
        ephemariteWall = registerBlock("ephemarite_wall", () -> new WallBlock(props(Blocks.STONE_BRICK_WALL, MapColor.TERRACOTTA_BROWN).requiresCorrectToolForDrops()));
        polishedEphemarite = registerBlock("polished_ephemarite", () -> new Block(props(Blocks.STONE, MapColor.TERRACOTTA_BROWN).requiresCorrectToolForDrops()));
        polishedEphemariteStairs = registerBlock("polished_ephemarite_stairs", () -> new StairBlock(BlockRegistry.polishedEphemarite.get().defaultBlockState(), props(Blocks.STONE, MapColor.TERRACOTTA_BROWN).requiresCorrectToolForDrops()));
        polishedEphemariteSlab = registerBlock("polished_ephemarite_slab", () -> new SlabBlock(props(Blocks.STONE_SLAB, MapColor.TERRACOTTA_BROWN).requiresCorrectToolForDrops().sound(SoundType.STONE)));
        polishedEphemariteWall = registerBlock("polished_ephemarite_wall", () -> new WallBlock(props(Blocks.STONE_BRICK_WALL, MapColor.TERRACOTTA_BROWN).requiresCorrectToolForDrops()));

        ancientStone = registerBlock("ancient_stone", () -> new DescriptionBlock(Component.translatable("tooltip.valoria.geode").withStyle(ChatFormatting.GRAY), props(Blocks.STONE, MapColor.TERRACOTTA_BROWN).requiresCorrectToolForDrops()));
        ancientStoneSlab = registerBlock("ancient_stone_slab", () -> new SlabBlock(props(Blocks.STONE_SLAB, MapColor.TERRACOTTA_BROWN).requiresCorrectToolForDrops()));
        ancientStoneStairs = registerBlock("ancient_stone_stairs", () -> new StairBlock(BlockRegistry.ancientStone.get().defaultBlockState(), props(Blocks.STONE_STAIRS, MapColor.TERRACOTTA_BROWN).requiresCorrectToolForDrops()));
        ancientStoneWall = registerBlock("ancient_stone_wall", () -> new WallBlock(props(Blocks.STONE_BRICK_WALL, MapColor.TERRACOTTA_BROWN).requiresCorrectToolForDrops()));
        polishedAncientStone = registerBlock("polished_ancient_stone", () -> new Block(props(Blocks.STONE, MapColor.TERRACOTTA_BROWN).requiresCorrectToolForDrops()));
        polishedAncientStoneSlab = registerBlock("polished_ancient_stone_slab", () -> new SlabBlock(props(Blocks.STONE_SLAB, MapColor.TERRACOTTA_BROWN).requiresCorrectToolForDrops()));
        polishedAncientStoneStairs = registerBlock("polished_ancient_stone_stairs", () -> new StairBlock(BlockRegistry.ancientStone.get().defaultBlockState(), props(Blocks.STONE_STAIRS, MapColor.TERRACOTTA_BLUE).requiresCorrectToolForDrops()));
        polishedAncientStoneWall = registerBlock("polished_ancient_stone_wall", () -> new WallBlock(props(Blocks.STONE_BRICK_WALL, MapColor.TERRACOTTA_BROWN).requiresCorrectToolForDrops()));
        cutAncientStone = registerBlock("cut_ancient_stone", () -> new Block(props(Blocks.STONE, MapColor.TERRACOTTA_BROWN).requiresCorrectToolForDrops()));

        limestone = registerBlock("limestone", () -> new Block(props(Blocks.STONE, MapColor.TERRACOTTA_WHITE).requiresCorrectToolForDrops()));
        limestoneStairs = registerBlock("limestone_stairs", () -> new StairBlock(BlockRegistry.limestone.get().defaultBlockState(), props(Blocks.STONE_STAIRS, MapColor.TERRACOTTA_WHITE).requiresCorrectToolForDrops()));
        limestoneSlab = registerBlock("limestone_slab", () -> new SlabBlock(props(Blocks.STONE_SLAB, MapColor.TERRACOTTA_WHITE).requiresCorrectToolForDrops()));
        limestoneWall = registerBlock("limestone_wall", () -> new WallBlock(props(Blocks.STONE_BRICK_WALL, MapColor.TERRACOTTA_WHITE).requiresCorrectToolForDrops()));
        cutLimestone = registerBlock("cut_limestone", () -> new Block(props(Blocks.STONE_BRICKS, MapColor.TERRACOTTA_WHITE).requiresCorrectToolForDrops()));
        cutLimestoneStairs = registerBlock("cut_limestone_stairs", () -> new StairBlock(BlockRegistry.cutLimestone.get().defaultBlockState(), props(Blocks.STONE_BRICK_STAIRS, MapColor.TERRACOTTA_WHITE).requiresCorrectToolForDrops()));
        cutLimestoneSlab = registerBlock("cut_limestone_slab", () -> new SlabBlock(props(Blocks.STONE_BRICK_SLAB, MapColor.TERRACOTTA_WHITE).requiresCorrectToolForDrops()));
        limestoneBricks = registerBlock("limestone_bricks", () -> new Block(props(Blocks.STONE_BRICKS, MapColor.TERRACOTTA_WHITE).requiresCorrectToolForDrops()));
        limestoneBricksStairs = registerBlock("limestone_bricks_stairs", () -> new StairBlock(BlockRegistry.limestoneBricks.get().defaultBlockState(), props(Blocks.STONE_BRICK_STAIRS, MapColor.TERRACOTTA_WHITE).requiresCorrectToolForDrops()));
        limestoneBricksSlab = registerBlock("limestone_bricks_slab", () -> new SlabBlock(props(Blocks.STONE_BRICK_SLAB, MapColor.TERRACOTTA_WHITE).requiresCorrectToolForDrops()));
        limestoneBricksWall = registerBlock("limestone_bricks_wall", () -> new WallBlock(props(Blocks.STONE_BRICK_WALL, MapColor.TERRACOTTA_WHITE).requiresCorrectToolForDrops()));
        polishedLimestone = registerBlock("polished_limestone", () -> new Block(props(Blocks.STONE, MapColor.TERRACOTTA_WHITE).requiresCorrectToolForDrops()));
        polishedLimestoneStairs = registerBlock("polished_limestone_stairs", () -> new StairBlock(BlockRegistry.polishedLimestone.get().defaultBlockState(), props(Blocks.STONE_STAIRS, MapColor.TERRACOTTA_WHITE).requiresCorrectToolForDrops()));
        polishedLimestoneSlab = registerBlock("polished_limestone_slab", () -> new SlabBlock(props(Blocks.STONE_SLAB, MapColor.TERRACOTTA_WHITE).requiresCorrectToolForDrops()));
        polishedLimestoneWall = registerBlock("polished_limestone_wall", () -> new WallBlock(props(Blocks.STONE_BRICK_WALL, MapColor.TERRACOTTA_WHITE).requiresCorrectToolForDrops()));
        crackedLimestoneBricks = registerBlock("cracked_limestone_bricks", () -> new Block(props(Blocks.STONE_BRICKS, MapColor.TERRACOTTA_WHITE).requiresCorrectToolForDrops()));
        crackedLimestoneBricksStairs = registerBlock("cracked_limestone_bricks_stairs", () -> new StairBlock(BlockRegistry.crackedLimestoneBricks.get().defaultBlockState(), props(Blocks.STONE_BRICK_STAIRS, MapColor.TERRACOTTA_WHITE).requiresCorrectToolForDrops()));
        crackedLimestoneBricksSlab = registerBlock("cracked_limestone_bricks_slab", () -> new SlabBlock(props(Blocks.STONE_BRICK_SLAB, MapColor.TERRACOTTA_WHITE).requiresCorrectToolForDrops()));
        crackedLimestoneBricksWall = registerBlock("cracked_limestone_bricks_wall", () -> new WallBlock(props(Blocks.STONE_BRICK_WALL, MapColor.TERRACOTTA_WHITE).requiresCorrectToolForDrops()));

        crystalStone = registerBlock("crystal_stone", () -> new Block(props(Blocks.STONE, MapColor.TERRACOTTA_BLUE).requiresCorrectToolForDrops()));
        crystalStoneSlab = registerBlock("crystal_stone_slab", () -> new SlabBlock(props(Blocks.STONE_SLAB, MapColor.TERRACOTTA_BLUE).requiresCorrectToolForDrops().sound(SoundType.NETHER_BRICKS)));
        crystalStoneStairs = registerBlock("crystal_stone_stairs", () -> new StairBlock(BlockRegistry.crystalStone.get().defaultBlockState(), props(Blocks.STONE_STAIRS, MapColor.TERRACOTTA_BLUE).requiresCorrectToolForDrops()));
        crystalStoneWall = registerBlock("crystal_stone_wall", () -> new WallBlock(props(Blocks.STONE_BRICK_WALL, MapColor.TERRACOTTA_BLUE).requiresCorrectToolForDrops()));
        crystalStonePillar = registerBlock("crystal_stone_pillar", () -> new RotatedPillarBlock(props(Blocks.STONE, MapColor.TERRACOTTA_BLUE).requiresCorrectToolForDrops()));
        cutCrystalStone = registerBlock("cut_crystal_stone", () -> new Block(props(Blocks.STONE_BRICKS, MapColor.TERRACOTTA_BLUE).requiresCorrectToolForDrops()));
        cutPolishedCrystalStone = registerBlock("cut_polished_crystal_stone", () -> new Block(props(Blocks.STONE_BRICKS, MapColor.TERRACOTTA_BLUE).requiresCorrectToolForDrops()));
        crystalStoneBricks = registerBlock("crystal_stone_bricks", () -> new Block(props(Blocks.STONE_BRICKS, MapColor.TERRACOTTA_BLUE).requiresCorrectToolForDrops()));
        crystalStoneBricksSlab = registerBlock("crystal_stone_bricks_slab", () -> new SlabBlock(props(Blocks.STONE_BRICK_SLAB, MapColor.TERRACOTTA_BLUE).requiresCorrectToolForDrops().sound(SoundType.NETHER_BRICKS)));
        crystalStoneBricksStairs = registerBlock("crystal_stone_bricks_stairs", () -> new StairBlock(BlockRegistry.crystalStoneBricks.get().defaultBlockState(), props(Blocks.STONE_BRICK_STAIRS, MapColor.TERRACOTTA_BLUE).requiresCorrectToolForDrops()));
        crystalStoneBricksWall = registerBlock("crystal_stone_bricks_wall", () -> new WallBlock(props(Blocks.STONE_BRICK_WALL, MapColor.TERRACOTTA_BLUE).requiresCorrectToolForDrops()));
        polishedCrystalStone = registerBlock("polished_crystal_stone", () -> new Block(props(Blocks.STONE, MapColor.TERRACOTTA_BLUE).requiresCorrectToolForDrops()));

        tombstone = registerBlock("tombstone", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_BLACK).requiresCorrectToolForDrops().sound(SoundsRegistry.TOMBSTONE)));
        suspiciousTombstone = registerBlock("suspicious_tombstone", () -> new CrushableBlock(false, BlockRegistry.tombstone.get(), BlockBehaviour.Properties.of().mapColor(MapColor.STONE).mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.SNARE).strength(0.85F).sound(SoundsRegistry.SUSPICIOUS_TOMBSTONE).pushReaction(PushReaction.DESTROY), SoundEvents.BRUSH_GRAVEL));
        cutTombstone = registerBlock("cut_tombstone", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).requiresCorrectToolForDrops().strength(3f, 4f).sound(SoundsRegistry.TOMBSTONE_BRICKS)));
        cutTombstoneSlab = registerBlock("cut_tombstone_slab", () -> new SlabBlock(props(Blocks.STONE_BRICK_SLAB, MapColor.TERRACOTTA_BLUE).requiresCorrectToolForDrops().sound(SoundType.NETHER_BRICKS)));
        cutTombstoneStairs = registerBlock("cut_tombstone_stairs", () -> new StairBlock(BlockRegistry.crystalStoneBricks.get().defaultBlockState(), props(Blocks.STONE_BRICK_STAIRS, MapColor.TERRACOTTA_BLUE).requiresCorrectToolForDrops()));
        cutTombstoneWall = registerBlock("cut_tombstone_wall", () -> new WallBlock(props(Blocks.STONE_BRICK_WALL, MapColor.TERRACOTTA_BLUE).requiresCorrectToolForDrops()));
        polishedTombstone = registerBlock("polished_tombstone", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_BLACK).requiresCorrectToolForDrops().strength(3f, 6f).sound(SoundsRegistry.TOMBSTONE)));
        tombstoneFirechargeTrap = registerBlock("tombstone_firecharge_trap", () -> new FireTrapBlock(BlockRegistry.polishedTombstone.get().defaultBlockState(), 6.0F, 8, ColorParticleData.create(255, 145, 45, 45, 0, 0).build(), BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_BLACK).requiresCorrectToolForDrops().sound(SoundsRegistry.TOMBSTONE)));
        tombstoneSpikesTrap = registerBlock("tombstone_spikes_trap", () -> new SpikeTrapBlock(BlockRegistry.polishedTombstone.get().defaultBlockState(), spikes.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).sound(SoundsRegistry.TOMBSTONE_BRICKS).mapColor(MapColor.COLOR_BLACK).requiresCorrectToolForDrops().strength(3f, 4f)));
        cutTombstonePillar = registerBlock("cut_tombstone_pillar", () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_BLACK).requiresCorrectToolForDrops().sound(SoundsRegistry.TOMBSTONE_BRICKS)));
        wickedTombstonePillar = registerBlock("wicked_tombstone_pillar", () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_BLACK).requiresCorrectToolForDrops().sound(SoundsRegistry.TOMBSTONE_BRICKS)));
        tombstonePillar = registerBlock("tombstone_pillar", () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_BLACK).requiresCorrectToolForDrops().sound(SoundsRegistry.TOMBSTONE)));
        tombstoneSlab = registerBlock("tombstone_slab", () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_BLACK).requiresCorrectToolForDrops().sound(SoundsRegistry.TOMBSTONE)));
        tombstoneStairs = registerBlock("tombstone_stairs", () -> new StairBlock(BlockRegistry.tombstone.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_BLACK).requiresCorrectToolForDrops().sound(SoundsRegistry.TOMBSTONE)));
        tombstoneWall = registerBlock("tombstone_wall", () -> new WallBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_BLACK).requiresCorrectToolForDrops().sound(SoundsRegistry.TOMBSTONE)));
        mossyTombstone = registerBlock("mossy_tombstone", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_BLACK).requiresCorrectToolForDrops().sound(SoundsRegistry.TOMBSTONE)));
        mossyTombstoneSlab = registerBlock("mossy_tombstone_slab", () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_BLACK).requiresCorrectToolForDrops().sound(SoundsRegistry.TOMBSTONE)));
        mossyTombstoneStairs = registerBlock("mossy_tombstone_stairs", () -> new StairBlock(BlockRegistry.tombstone.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_BLACK).requiresCorrectToolForDrops().sound(SoundsRegistry.TOMBSTONE)));
        mossyTombstoneWall = registerBlock("mossy_tombstone_wall", () -> new WallBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_BLACK).requiresCorrectToolForDrops().sound(SoundsRegistry.TOMBSTONE)));
        tombstoneBricks = registerBlock("tombstone_bricks", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_BLACK).requiresCorrectToolForDrops().sound(SoundsRegistry.TOMBSTONE_BRICKS)));
        tombstoneBricksSlab = registerBlock("tombstone_bricks_slab", () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_BLACK).requiresCorrectToolForDrops().sound(SoundsRegistry.TOMBSTONE_BRICKS)));
        tombstoneBricksStairs = registerBlock("tombstone_bricks_stairs", () -> new StairBlock(BlockRegistry.tombstoneBricks.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_BLACK).requiresCorrectToolForDrops().sound(SoundsRegistry.TOMBSTONE_BRICKS)));
        tombstoneBricksWall = registerBlock("tombstone_bricks_wall", () -> new WallBlock(props(Blocks.STONE, MapColor.COLOR_BLACK).requiresCorrectToolForDrops().sound(SoundsRegistry.TOMBSTONE_BRICKS)));
        crackedTombstoneBricks = registerBlock("cracked_tombstone_bricks", () -> new Block(props(Blocks.STONE_BRICKS, MapColor.COLOR_BLACK).requiresCorrectToolForDrops().sound(SoundsRegistry.TOMBSTONE_BRICKS)));
        crackedTombstoneBricksSlab = registerBlock("cracked_tombstone_bricks_slab", () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_BLACK).requiresCorrectToolForDrops().sound(SoundsRegistry.TOMBSTONE_BRICKS)));
        crackedTombstoneBricksStairs = registerBlock("cracked_tombstone_bricks_stairs", () -> new StairBlock(BlockRegistry.crackedTombstoneBricks.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_BLACK).requiresCorrectToolForDrops().sound(SoundsRegistry.TOMBSTONE_BRICKS)));
        crackedTombstoneBricksWall = registerBlock("cracked_tombstone_bricks_wall", () -> new WallBlock(props(Blocks.STONE_BRICK_WALL, MapColor.COLOR_BLACK).requiresCorrectToolForDrops()));
        mossyTombstoneBricks = registerBlock("mossy_tombstone_bricks", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_BLACK).requiresCorrectToolForDrops().sound(SoundsRegistry.TOMBSTONE_BRICKS)));
        mossyTombstoneBricksSlab = registerBlock("mossy_tombstone_bricks_slab", () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_BLACK).requiresCorrectToolForDrops().sound(SoundsRegistry.TOMBSTONE_BRICKS)));
        mossyTombstoneBricksStairs = registerBlock("mossy_tombstone_bricks_stairs", () -> new StairBlock(BlockRegistry.tombstoneBricks.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_BLACK).requiresCorrectToolForDrops().sound(SoundsRegistry.TOMBSTONE_BRICKS)));
        mossyTombstoneBricksWall = registerBlock("mossy_tombstone_bricks_wall", () -> new WallBlock(props(Blocks.STONE, MapColor.COLOR_BLACK).requiresCorrectToolForDrops().sound(SoundsRegistry.TOMBSTONE_BRICKS)));
        cryptLantern = registerBlock("crypt_lantern", () -> new CryptLantern(BlockBehaviour.Properties.ofFullCopy(Blocks.LANTERN).lightLevel(Utils.Blocks.light(10))));
        crypticAltar = registerBlock("cryptic_altar", () -> new CrypticAltar(BlockBehaviour.Properties.ofFullCopy(BlockRegistry.tombstone.get()).noOcclusion().strength(-1f, 3600000.0F).lightLevel(Utils.Blocks.light(10))));

        ambaneStone = registerBlock("ambane_stone", () -> new Block(props(Blocks.STONE, MapColor.WARPED_WART_BLOCK).requiresCorrectToolForDrops()));
        ambaneStoneStairs = registerBlock("ambane_stone_stairs", () -> new StairBlock(BlockRegistry.ambaneStone.get().defaultBlockState(), props(Blocks.STONE_STAIRS, MapColor.WARPED_WART_BLOCK).requiresCorrectToolForDrops()));
        ambaneStoneSlab = registerBlock("ambane_stone_slab", () -> new SlabBlock(props(Blocks.STONE_SLAB, MapColor.WARPED_WART_BLOCK).requiresCorrectToolForDrops()));
        ambaneStoneWall = registerBlock("ambane_stone_wall", () -> new WallBlock(props(Blocks.STONE_BRICK_WALL, MapColor.WARPED_WART_BLOCK).requiresCorrectToolForDrops()));
        ambaneStoneBricks = registerBlock("ambane_stone_bricks", () -> new Block(props(Blocks.STONE_BRICKS, MapColor.WARPED_WART_BLOCK).requiresCorrectToolForDrops()));
        ambaneStoneBricksStairs = registerBlock("ambane_stone_bricks_stairs", () -> new StairBlock(BlockRegistry.ambaneStoneBricks.get().defaultBlockState(), props(Blocks.STONE_BRICK_STAIRS, MapColor.WARPED_WART_BLOCK).requiresCorrectToolForDrops()));
        ambaneStoneBricksSlab = registerBlock("ambane_stone_bricks_slab", () -> new SlabBlock(props(Blocks.STONE_BRICK_SLAB, MapColor.WARPED_WART_BLOCK).requiresCorrectToolForDrops()));
        ambaneStoneBricksWall = registerBlock("ambane_stone_bricks_wall", () -> new WallBlock(props(Blocks.STONE_BRICK_WALL, MapColor.WARPED_WART_BLOCK).requiresCorrectToolForDrops()));
        polishedAmbaneStone = registerBlock("polished_ambane_stone", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.WARPED_WART_BLOCK).requiresCorrectToolForDrops()));
        polishedAmbaneStoneStairs = registerBlock("polished_ambane_stone_stairs", () -> new StairBlock(BlockRegistry.polishedAmbaneStone.get().defaultBlockState(), props(Blocks.STONE_BRICK_STAIRS, MapColor.WARPED_WART_BLOCK).requiresCorrectToolForDrops()));
        polishedAmbaneStoneSlab = registerBlock("polished_ambane_stone_slab", () -> new SlabBlock(props(Blocks.STONE_BRICK_SLAB, MapColor.WARPED_WART_BLOCK).requiresCorrectToolForDrops()));
        polishedAmbaneStoneWall = registerBlock("polished_ambane_stone_wall", () -> new WallBlock(props(Blocks.STONE_BRICK_WALL, MapColor.WARPED_WART_BLOCK).requiresCorrectToolForDrops()));
        cutAmbaneStone = registerBlock("cut_ambane_stone", () -> new Block(props(Blocks.STONE_BRICKS, MapColor.WARPED_WART_BLOCK).requiresCorrectToolForDrops()));
        chiseledAmbaneStoneBricks = registerBlock("chiseled_ambane_stone_bricks", () -> new Block(props(Blocks.STONE_BRICKS, MapColor.WARPED_WART_BLOCK).requiresCorrectToolForDrops()));

        ash = registerBlock("ash", () -> new Block(props(Blocks.STONE, MapColor.COLOR_GRAY).requiresCorrectToolForDrops()));
        ashStairs = registerBlock("ash_stairs", () -> new StairBlock(BlockRegistry.ash.get().defaultBlockState(), props(Blocks.STONE_STAIRS, MapColor.COLOR_GRAY).requiresCorrectToolForDrops()));
        ashSlab = registerBlock("ash_slab", () -> new SlabBlock(props(Blocks.STONE_SLAB, MapColor.COLOR_GRAY).requiresCorrectToolForDrops()));
        ashWall = registerBlock("ash_wall", () -> new WallBlock(props(Blocks.STONE_BRICK_WALL, MapColor.COLOR_GRAY).requiresCorrectToolForDrops()));
        ashTiles = registerBlock("ash_tiles", () -> new Block(props(Blocks.STONE, MapColor.COLOR_GRAY).requiresCorrectToolForDrops()));

        ashBricks = registerBlock("ash_bricks", () -> new Block(props(Blocks.STONE_BRICKS, MapColor.COLOR_GRAY).requiresCorrectToolForDrops()));
        ashBricksStairs = registerBlock("ash_bricks_stairs", () -> new StairBlock(BlockRegistry.ashBricks.get().defaultBlockState(), props(Blocks.STONE_BRICK_STAIRS, MapColor.COLOR_GRAY).requiresCorrectToolForDrops()));
        ashBricksSlab = registerBlock("ash_bricks_slab", () -> new SlabBlock(props(Blocks.STONE_BRICK_SLAB, MapColor.COLOR_GRAY).requiresCorrectToolForDrops()));
        ashBricksWall = registerBlock("ash_bricks_wall", () -> new WallBlock(props(Blocks.STONE_BRICK_WALL, MapColor.COLOR_GRAY).requiresCorrectToolForDrops()));

        polishedAsh = registerBlock("polished_ash", () -> new Block(props(Blocks.STONE_BRICKS, MapColor.COLOR_GRAY).requiresCorrectToolForDrops()));
        polishedAshStairs = registerBlock("polished_ash_stairs", () -> new StairBlock(BlockRegistry.polishedAsh.get().defaultBlockState(), props(Blocks.STONE_BRICK_STAIRS, MapColor.COLOR_GRAY).requiresCorrectToolForDrops()));
        polishedAshSlab = registerBlock("polished_ash_slab", () -> new SlabBlock(props(Blocks.STONE_BRICK_SLAB, MapColor.COLOR_GRAY).requiresCorrectToolForDrops()));
        polishedAshWall = registerBlock("polished_ash_wall", () -> new WallBlock(props(Blocks.STONE_BRICK_WALL, MapColor.COLOR_GRAY).requiresCorrectToolForDrops()));
        polishedAshTiles = registerBlock("polished_ash_tiles", () -> new Block(props(Blocks.STONE, MapColor.COLOR_GRAY).requiresCorrectToolForDrops()));

        polishedAshBricks = registerBlock("polished_ash_bricks", () -> new Block(props(Blocks.STONE_BRICKS, MapColor.COLOR_GRAY).requiresCorrectToolForDrops()));
        polishedAshBricksStairs = registerBlock("polished_ash_bricks_stairs", () -> new StairBlock(BlockRegistry.polishedAshBricks.get().defaultBlockState(), props(Blocks.STONE_BRICK_STAIRS, MapColor.COLOR_GRAY).requiresCorrectToolForDrops()));
        polishedAshBricksSlab = registerBlock("polished_ash_bricks_slab", () -> new SlabBlock(props(Blocks.STONE_BRICK_SLAB, MapColor.COLOR_GRAY).requiresCorrectToolForDrops()));
        polishedAshBricksWall = registerBlock("polished_ash_bricks_wall", () -> new WallBlock(props(Blocks.STONE_BRICK_WALL, MapColor.COLOR_GRAY).requiresCorrectToolForDrops()));

        smoothAsh = registerBlock("smooth_ash", () -> new Block(props(Blocks.STONE_BRICKS, MapColor.COLOR_GRAY).requiresCorrectToolForDrops()));
        smoothAshStairs = registerBlock("smooth_ash_stairs", () -> new StairBlock(BlockRegistry.smoothAsh.get().defaultBlockState(), props(Blocks.STONE_BRICK_STAIRS, MapColor.COLOR_GRAY).requiresCorrectToolForDrops()));
        smoothAshSlab = registerBlock("smooth_ash_slab", () -> new SlabBlock(props(Blocks.STONE_BRICK_SLAB, MapColor.COLOR_GRAY).requiresCorrectToolForDrops()));
        smoothAshWall = registerBlock("smooth_ash_wall", () -> new WallBlock(props(Blocks.STONE_BRICK_WALL, MapColor.COLOR_GRAY).requiresCorrectToolForDrops()));
        ashLantern = registerBlock("ash_lantern", () -> new AshLantern(BlockBehaviour.Properties.ofFullCopy(Blocks.LANTERN).lightLevel(Utils.Blocks.light(12))));

        eyeStone = registerBlock("eye_stone", () -> new Block(props(Blocks.DEEPSLATE, MapColor.COLOR_PURPLE).requiresCorrectToolForDrops().strength(6f, 6f)));
        voidStone = registerBlock("void_stone", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_PURPLE).requiresCorrectToolForDrops().strength(3f, 6f).sound(SoundsRegistry.VOID_STONE)));
        voidStoneStairs = registerBlock("void_stone_stairs", () -> new StairBlock(BlockRegistry.voidStone.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_PURPLE).strength(3f, 6f).sound(SoundsRegistry.VOID_STONE).requiresCorrectToolForDrops()));
        voidStoneSlab = registerBlock("void_stone_slab", () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_PURPLE).requiresCorrectToolForDrops().strength(3f, 6f).sound(SoundsRegistry.VOID_STONE)));
        voidStoneWall = registerBlock("void_stone_wall", () -> new WallBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_PURPLE).requiresCorrectToolForDrops().strength(3f, 6f).sound(SoundsRegistry.VOID_STONE)));
        voidPillarAmethyst = registerBlock("void_pillar_amethyst", () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_PURPLE).requiresCorrectToolForDrops().strength(3f, 6f).sound(SoundsRegistry.VOID_STONE).lightLevel(Utils.Blocks.light(4))));
        chargedVoidPillar = registerBlock("charged_void_pillar", () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_PURPLE).requiresCorrectToolForDrops().sound(SoundType.NETHER_BRICKS).lightLevel(Utils.Blocks.light(4))));
        voidPillar = registerBlock("void_pillar", () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_PURPLE).requiresCorrectToolForDrops().strength(3f, 6f).sound(SoundsRegistry.VOID_STONE)));
        voidBrick = registerBlock("void_brick", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_PURPLE).requiresCorrectToolForDrops().strength(3f, 6f).sound(SoundsRegistry.VOID_STONE)));
        voidBrickStairs = registerBlock("void_brick_stairs", () -> new StairBlock(BlockRegistry.voidBrick.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_PURPLE).strength(3f, 6f).requiresCorrectToolForDrops().sound(SoundsRegistry.VOID_STONE)));
        voidBrickSlab = registerBlock("void_brick_slab", () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_PURPLE).requiresCorrectToolForDrops().strength(3f, 6f).sound(SoundsRegistry.VOID_STONE)));
        voidBrickWall = registerBlock("void_brick_wall", () -> new WallBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_PURPLE).requiresCorrectToolForDrops().strength(3f, 6f).sound(SoundsRegistry.VOID_STONE)));
        voidCrackedBrick = registerBlock("void_cracked_brick", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_PURPLE).requiresCorrectToolForDrops().strength(3f, 6f).sound(SoundsRegistry.VOID_STONE)));
        voidCrackedBrickStairs = registerBlock("void_cracked_brick_stairs", () -> new StairBlock(BlockRegistry.voidCrackedBrick.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_PURPLE).strength(3f, 6f).requiresCorrectToolForDrops().sound(SoundsRegistry.VOID_STONE)));
        voidCrackedBrickSlab = registerBlock("void_cracked_brick_slab", () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_PURPLE).requiresCorrectToolForDrops().strength(3f, 6f).sound(SoundsRegistry.VOID_STONE)));
        voidCrackedBrickWall = registerBlock("void_cracked_brick_wall", () -> new WallBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_PURPLE).requiresCorrectToolForDrops().strength(3f, 6f).sound(SoundsRegistry.VOID_STONE)));
        polishedVoidStone = registerBlock("polished_void_stone", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_PURPLE).requiresCorrectToolForDrops().strength(3f, 6f).sound(SoundsRegistry.VOID_STONE)));

        voidFirechargeTrap = registerBlock("void_firecharge_trap", () -> new FireTrapBlock(polishedVoidStone.get().defaultBlockState(), 12.0F, 14, ColorParticleData.create(185, 65, 145, 45, 25, 5).build(), BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_PURPLE).requiresCorrectToolForDrops(), new MobEffectInstance(MobEffects.WITHER, 160, 0, false, true)));
        voidSpikesTrap = registerBlock("void_spikes_trap", () -> new SpikeTrapBlock(polishedVoidStone.get().defaultBlockState(), spikes.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_PURPLE).requiresCorrectToolForDrops().strength(3f, 4f)));

        voidChiseledBrick = registerBlock("void_chiseled_brick", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_PURPLE).requiresCorrectToolForDrops().strength(3f, 6f).sound(SoundType.NETHER_BRICKS)));
        voidChiseledBricks = registerBlock("void_chiseled_bricks", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_PURPLE).requiresCorrectToolForDrops().strength(3f, 6f).sound(SoundType.NETHER_BRICKS)));
        voidChiseledBricksStairs = registerBlock("void_chiseled_bricks_stairs", () -> new StairBlock(BlockRegistry.voidChiseledBricks.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_PURPLE).strength(3f, 6f).requiresCorrectToolForDrops()));
        voidChiseledBricksSlab = registerBlock("void_chiseled_bricks_slab", () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_PURPLE).requiresCorrectToolForDrops().strength(3f, 6f).sound(SoundType.NETHER_BRICKS)));

        voidSand = registerBlock("void_sand", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_PURPLE).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND)));
        voidSandstone = registerBlock("void_sandstone", () -> new Block(BlockBehaviour.Properties.of().instrument(NoteBlockInstrument.BASEDRUM).mapColor(MapColor.COLOR_PURPLE).requiresCorrectToolForDrops().strength(2.0F)));
        voidSandstoneStairs = registerBlock("void_sandstone_stairs", () -> new StairBlock(BlockRegistry.voidSandstone.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_PURPLE).strength(2.0F, 6f).requiresCorrectToolForDrops()));
        voidSandstoneSlab = registerBlock("void_sandstone_slab", () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(BlockRegistry.voidSandstone.get()).mapColor(MapColor.COLOR_PURPLE).requiresCorrectToolForDrops().strength(2.0F, 6f)));
        voidSandstoneWall = registerBlock("void_sandstone_wall", () -> new WallBlock(BlockBehaviour.Properties.ofFullCopy(BlockRegistry.voidSandstone.get()).mapColor(MapColor.COLOR_PURPLE).requiresCorrectToolForDrops().strength(2.0F, 6f)));
        smoothVoidSandstone = registerBlock("void_smooth_sandstone", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2.0F, 6.0F)));
        smoothVoidSandstoneStairs = registerBlock("void_smooth_sandstone_stairs", () -> new StairBlock(BlockRegistry.smoothVoidSandstone.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_PURPLE).strength(2.0F, 6f).requiresCorrectToolForDrops()));
        smoothVoidSandstoneSlab = registerBlock("void_smooth_sandstone_slab", () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(BlockRegistry.smoothVoidSandstone.get()).mapColor(MapColor.COLOR_PURPLE).requiresCorrectToolForDrops().strength(2.0F, 6f)));
        voidChiseledSandstone = registerBlock("void_chiseled_sandstone", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.2F)));
        voidCutSandstone = registerBlock("void_cut_sandstone", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.2F)));
        voidCutSandstoneSlab = registerBlock("void_cut_sandstone_slab", () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(BlockRegistry.voidCutSandstone.get()).mapColor(MapColor.COLOR_PURPLE).requiresCorrectToolForDrops().strength(1.2F, 6f)));

        voidGrass = registerBlock("void_grass", () -> new VoidGrassBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_PURPLE).requiresCorrectToolForDrops().strength(2f, 4f).sound(SoundsRegistry.VOID_GRASS)));
        voidTaint = registerBlock("void_taint", () -> new VoidTaintBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_PURPLE).requiresCorrectToolForDrops().strength(2f, 4f).sound(SoundsRegistry.VOID_GRASS)));
        voidTaintLantern = registerBlock("void_taint_lantern", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.SEA_LANTERN).mapColor(MapColor.COLOR_PURPLE).requiresCorrectToolForDrops().strength(2f, 4f).sound(SoundType.FROGLIGHT).lightLevel((p_152688_) -> 9)));
        abyssalLantern = registerBlock("abyssal_lantern", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.SEA_LANTERN).mapColor(MapColor.COLOR_PURPLE).requiresCorrectToolForDrops().strength(2f, 4f).sound(SoundType.FROGLIGHT).lightLevel((p_152688_) -> 15)));
        abyssalCoreLantern = registerBlock("abyssal_core_lantern", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.SEA_LANTERN).mapColor(MapColor.COLOR_PURPLE).requiresCorrectToolForDrops().strength(2f, 4f).sound(SoundType.FROGLIGHT).lightLevel((p_152688_) -> 15)));

        cobbledShale = registerBlock("cobbled_shale", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE).requiresCorrectToolForDrops()));
        cobbledShaleStairs = registerBlock("cobbled_shale_stairs", () -> new StairBlock(BlockRegistry.cobbledShale.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICK_STAIRS).requiresCorrectToolForDrops()));
        cobbledShaleSlab = registerBlock("cobbled_shale_slab", () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICK_SLAB).requiresCorrectToolForDrops()));
        cobbledShaleWall = registerBlock("cobbled_shale_wall", () -> new WallBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICK_WALL).requiresCorrectToolForDrops()));
        cobbledShaleBricks = registerBlock("cobbled_shale_bricks", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE).requiresCorrectToolForDrops()));
        cobbledShaleBricksStairs = registerBlock("cobbled_shale_bricks_stairs", () -> new StairBlock(BlockRegistry.cobbledShale.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICK_STAIRS).requiresCorrectToolForDrops()));
        cobbledShaleBricksSlab = registerBlock("cobbled_shale_bricks_slab", () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICK_SLAB).requiresCorrectToolForDrops()));
        cobbledShaleBricksWall = registerBlock("cobbled_shale_bricks_wall", () -> new WallBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICK_WALL).requiresCorrectToolForDrops()));
        crackedCobbledShaleBricks = registerBlock("cracked_cobbled_shale_bricks", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE).requiresCorrectToolForDrops()));
        crackedCobbledShaleBricksStairs = registerBlock("cracked_cobbled_shale_bricks_stairs", () -> new StairBlock(BlockRegistry.cobbledShale.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICK_STAIRS).requiresCorrectToolForDrops()));
        crackedCobbledShaleBricksSlab = registerBlock("cracked_cobbled_shale_bricks_slab", () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICK_SLAB).requiresCorrectToolForDrops()));
        crackedCobbledShaleBricksWall = registerBlock("cracked_cobbled_shale_bricks_wall", () -> new WallBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICK_WALL).requiresCorrectToolForDrops()));
        polishedCobbledShale = registerBlock("polished_cobbled_shale", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE).requiresCorrectToolForDrops()));
        polishedCobbledShaleStairs = registerBlock("polished_cobbled_shale_stairs", () -> new StairBlock(BlockRegistry.polishedCobbledShale.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICK_STAIRS).requiresCorrectToolForDrops()));
        polishedCobbledShaleSlab = registerBlock("polished_cobbled_shale_slab", () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICK_SLAB).requiresCorrectToolForDrops()));
        polishedCobbledShaleWall = registerBlock("polished_cobbled_shale_wall", () -> new WallBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICK_WALL).requiresCorrectToolForDrops()));
        wickedAltar = registerBlock("wicked_altar", () -> new WickedAltar(BlockBehaviour.Properties.ofFullCopy(BlockRegistry.cobbledShale.get()).noOcclusion().strength(-1f, 3600000.0F).lightLevel(Utils.Blocks.light(10))));

        cobbledShaleFirechargeTrap = registerBlock("cobbled_shale_firecharge_trap", () -> new FireTrapBlock(polishedCobbledShale.get().defaultBlockState(), 12.0F, 14, ColorParticleData.create(185, 65, 145, 45, 25, 5).build(), BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_PURPLE).requiresCorrectToolForDrops(), new MobEffectInstance(MobEffects.WITHER, 160, 0, false, true)));
        cobbledShaleSpikesTrap = registerBlock("cobbled_shale_spikes_trap", () -> new SpikeTrapBlock(polishedCobbledShale.get().defaultBlockState(), spikes.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_PURPLE).requiresCorrectToolForDrops().strength(3f, 4f)));

        deepMarble = registerBlock("deep_marble", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE).requiresCorrectToolForDrops()));
        deepMarbleStairs = registerBlock("deep_marble_stairs", () -> new StairBlock(BlockRegistry.deepMarble.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICK_STAIRS).requiresCorrectToolForDrops()));
        deepMarbleSlab = registerBlock("deep_marble_slab", () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICK_SLAB).requiresCorrectToolForDrops()));
        deepMarbleWall = registerBlock("deep_marble_wall", () -> new WallBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICK_WALL).requiresCorrectToolForDrops()));
        polishedDeepMarble = registerBlock("polished_deep_marble", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE).requiresCorrectToolForDrops()));
        polishedDeepMarbleStairs = registerBlock("polished_deep_marble_stairs", () -> new StairBlock(BlockRegistry.polishedDeepMarble.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICK_STAIRS).requiresCorrectToolForDrops()));
        polishedDeepMarbleSlab = registerBlock("polished_deep_marble_slab", () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICK_SLAB).requiresCorrectToolForDrops()));
        polishedDeepMarbleWall = registerBlock("polished_deep_marble_wall", () -> new WallBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICK_WALL).requiresCorrectToolForDrops()));

        cleansingAnchor = registerBlock("cleansing_anchor", () -> new CleansingAnchorBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(50.0F, 1200.0F).lightLevel((p_152639_) -> CleansingAnchorBlock.getScaledChargeLevel(p_152639_, 15))));
        picrite = registerBlock("picrite", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE).requiresCorrectToolForDrops()));
        picriteStairs = registerBlock("picrite_stairs", () -> new StairBlock(BlockRegistry.picrite.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICK_STAIRS).requiresCorrectToolForDrops()));
        picriteSlab = registerBlock("picrite_slab", () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICK_SLAB).requiresCorrectToolForDrops()));
        picriteWall = registerBlock("picrite_wall", () -> new WallBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICK_WALL).requiresCorrectToolForDrops()));
        polishedPicrite = registerBlock("polished_picrite", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE).requiresCorrectToolForDrops()));
        polishedPicriteStairs = registerBlock("polished_picrite_stairs", () -> new StairBlock(BlockRegistry.polishedPicrite.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICK_STAIRS).requiresCorrectToolForDrops()));
        polishedPicriteSlab = registerBlock("polished_picrite_slab", () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICK_SLAB).requiresCorrectToolForDrops()));
        polishedPicriteWall = registerBlock("polished_picrite_wall", () -> new WallBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICK_WALL).requiresCorrectToolForDrops()));
        picriteBricks = registerBlock("picrite_bricks", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE).requiresCorrectToolForDrops()));
        picriteBricksStairs = registerBlock("picrite_bricks_stairs", () -> new StairBlock(BlockRegistry.polishedPicrite.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICK_STAIRS).requiresCorrectToolForDrops()));
        picriteBricksSlab = registerBlock("picrite_bricks_slab", () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICK_SLAB).requiresCorrectToolForDrops()));
        picriteBricksWall = registerBlock("picrite_bricks_wall", () -> new WallBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICK_WALL).requiresCorrectToolForDrops()));

        eyeMeat = registerBlock("eye_meat", () -> new Block(props(Blocks.STONE, MapColor.COLOR_RED).sound(SoundsRegistry.FLESH).requiresCorrectToolForDrops().strength(3f, 4f)));
        meatBlock = registerBlock("meat_block", () -> new FleshBlock(props(Blocks.STONE, MapColor.COLOR_RED).sound(SoundsRegistry.FLESH).requiresCorrectToolForDrops()));
        meatPillar = registerBlock("reinforced_meat_pillar", () -> new RotatedPillarBlock(props(Blocks.STONE, MapColor.COLOR_RED).sound(SoundType.BONE_BLOCK).strength(1.5f).requiresCorrectToolForDrops()));
        eyeFlesh = registerBlock("eye_flesh", () -> new Block(props(Blocks.STONE, MapColor.COLOR_RED).sound(SoundsRegistry.FLESH).requiresCorrectToolForDrops().strength(3f, 4f)));
        fleshBlock = registerBlock("flesh_block", () -> new FleshBlock(props(Blocks.STONE, MapColor.COLOR_RED).sound(SoundsRegistry.FLESH).requiresCorrectToolForDrops()));
        fleshRemains = registerBlock("flesh_remains", () -> new FleshBlock(props(Blocks.STONE, MapColor.COLOR_RED).sound(SoundsRegistry.FLESH).strength(1.2f).requiresCorrectToolForDrops()));
        fleshCyst = registerBlock("flesh_cyst", () -> new FleshCystBlock(props(Blocks.RED_WOOL, MapColor.COLOR_RED).sound(SoundsRegistry.CYST)));
        bloodVein = registerBlock("blood_vein", () -> new BloodVeinBlock(props(Blocks.SCULK_VEIN, MapColor.COLOR_RED).sound(SoundsRegistry.FLESH).requiresCorrectToolForDrops().noOcclusion()));
        bloodVinePlant = BLOCK.register("blood_vine_plant", () -> new BloodVinePlantBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.KELP_PLANT).mapColor(MapColor.COLOR_RED)));
        bloodVine = registerBlock("blood_vine", () -> new BloodVineBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.KELP).mapColor(MapColor.COLOR_RED)), () -> new BlockItem(BlockRegistry.bloodVine.get(), new Item.Properties()));

        //wood
        shadeLog = registerBlock("shade_log", () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).mapColor(MapColor.COLOR_PURPLE)));
        strippedShadeLog = registerBlock("stripped_shade_log", () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_LOG).mapColor(MapColor.COLOR_PURPLE)));
        shadeWood = registerBlock("shade_wood", () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).mapColor(MapColor.COLOR_PURPLE)));
        strippedShadeWood = registerBlock("stripped_shade_wood", () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).mapColor(MapColor.COLOR_PURPLE)));
        shadePlanks = registerBlock("shade_planks", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(MapColor.COLOR_PURPLE).sound(SoundsRegistry.SHADE_WOOD)));
        shadePlanksSlab = registerBlock("shade_planks_slab", () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SLAB).mapColor(MapColor.COLOR_PURPLE).sound(SoundsRegistry.SHADE_WOOD)));
        shadePlanksStairs = registerBlock("shade_planks_stairs", () -> new StairBlock(BlockRegistry.shadePlanks.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_STAIRS).sound(SoundsRegistry.SHADE_WOOD).mapColor(MapColor.COLOR_PURPLE)));
        shadeLeaves = registerBlock("shade_leaves", () -> new ShadeLeavesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES).mapColor(MapColor.COLOR_CYAN)));
        shadeBranch = registerBlock("shade_branch", () -> new ShadeBranchBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SHORT_GRASS).offsetType(BlockBehaviour.OffsetType.XZ).mapColor(MapColor.COLOR_CYAN)), () -> new BlockItem(BlockRegistry.shadeBranch.get(), new Item.Properties()));
        shadeBranchVine = BLOCK.register("shade_branch_vine", () -> new ShadeBranchVineBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SHORT_GRASS).lootFrom(BlockRegistry.shadeBranch).offsetType(BlockBehaviour.OffsetType.XZ).mapColor(MapColor.COLOR_CYAN)));

        shadeSapling = registerBlock("shade_sapling", () -> new ValoriaSaplingBlock(ShadeWoodTree.INSTANCE, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING).mapColor(MapColor.COLOR_CYAN)));
        pottedShadewoodSapling = BLOCK.register("potted_shade_sapling", () -> new FlowerPotBlock(BlockRegistry.shadeSapling.get(), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_POPPY).mapColor(MapColor.COLOR_CYAN).instabreak().noOcclusion()));
        shadeFence = registerBlock("shade_fence", () -> new FenceBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE).mapColor(MapColor.COLOR_PURPLE)));
        shadeFenceGate = registerBlock("shade_fence_gate", () -> new FenceGateBlock(ModWoodTypes.SHADEWOOD, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE_GATE).mapColor(MapColor.COLOR_PURPLE)));
        shadeDoor = registerBlock("shade_door", () -> new DoorBlock(BlockSetType.OAK, propsDeco(Blocks.OAK_DOOR, MapColor.COLOR_PURPLE)));
        shadeTrapdoor = registerBlock("shade_trapdoor", () -> new TrapDoorBlock(BlockSetType.OAK, propsDeco(Blocks.OAK_TRAPDOOR, MapColor.COLOR_PURPLE)));
        shadeChest = registerBlock("shade_chest", () -> new TridotChestBlock(Properties.ofFullCopy(Blocks.CHEST)));
        shadeTrappedChest = registerBlock("trapped_shade_chest", () -> new TridotTrappedChestBlock(Properties.ofFullCopy(Blocks.TRAPPED_CHEST)));
        shadePressurePlate = registerBlock("shade_pressure_plate", () -> new PressurePlateBlock(BlockSetType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(MapColor.COLOR_PURPLE).noOcclusion().noCollission()));
        shadeButton = registerBlock("shade_button", () -> new ButtonBlock(BlockSetType.OAK, 30, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_BUTTON).mapColor(MapColor.COLOR_PURPLE).sound(SoundType.WOOD).noCollission()));
        shadeSign = registerBlock("shade_sign",
            () -> new ModStandingSignBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(MapColor.COLOR_PURPLE).noOcclusion().noCollission(), ModWoodTypes.SHADEWOOD),
            () -> new SignItem(new Item.Properties().stacksTo(16), BlockRegistry.shadeSign.get(), BlockRegistry.shadeWallSign.get()));

        shadeWallSign = BLOCK.register("shade_wall_sign", () -> new ModWallSignBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(MapColor.COLOR_PURPLE).noOcclusion().noCollission(), ModWoodTypes.SHADEWOOD));
        shadeHangingSign = registerBlock("shade_hanging_sign",
            () -> new ModCeilingHangingSignBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(MapColor.COLOR_PURPLE).noOcclusion().noCollission(), ModWoodTypes.SHADEWOOD),
            () -> new HangingSignItem(BlockRegistry.shadeHangingSign.get(), BlockRegistry.shadeWallHangingSign.get(), new Item.Properties().stacksTo(16)));

        shadeWallHangingSign = BLOCK.register("shade_wall_hanging_sign", () -> new ModWallHangingSignBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(MapColor.COLOR_PURPLE).noOcclusion().noCollission(), ModWoodTypes.SHADEWOOD));
        ItemsRegistry.shadeBoat = BLOCK_ITEMS.register("shade_boat", () -> new CustomBoatItem(new Item.Properties().stacksTo(1), EntityTypeRegistry.SHADEWOOD_BOAT));
        ItemsRegistry.shadeChestBoat = BLOCK_ITEMS.register("shade_chest_boat", () -> new CustomChestBoatItem(new Item.Properties().stacksTo(1), EntityTypeRegistry.SHADEWOOD_CHEST_BOAT));

        eldritchLog = registerBlock("eldritch_log", () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).mapColor(MapColor.COLOR_MAGENTA)));
        strippedEldritchLog = registerBlock("stripped_eldritch_log", () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_LOG).mapColor(MapColor.COLOR_MAGENTA)));
        eldritchWood = registerBlock("eldritch_wood", () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).mapColor(MapColor.COLOR_MAGENTA)));
        strippedEldritchWood = registerBlock("stripped_eldritch_wood", () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).mapColor(MapColor.COLOR_MAGENTA)));
        eldritchPlanks = registerBlock("eldritch_planks", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(MapColor.COLOR_MAGENTA)));
        eldritchPlanksSlab = registerBlock("eldritch_planks_slab", () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SLAB).mapColor(MapColor.COLOR_MAGENTA)));
        eldritchPlanksStairs = registerBlock("eldritch_planks_stairs", () -> new StairBlock(BlockRegistry.eldritchPlanks.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_STAIRS).mapColor(MapColor.COLOR_PURPLE)));
        eldritchLeaves = registerBlock("eldritch_leaves", () -> new ShadeLeavesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES).mapColor(MapColor.COLOR_MAGENTA)));
        eldritchSapling = registerBlock("eldritch_sapling", () -> new ValoriaSaplingBlock(EldritchTree.INSTANCE, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING).mapColor(MapColor.COLOR_MAGENTA)));
        pottedEldritchSapling = BLOCK.register("potted_eldritch_sapling", () -> new FlowerPotBlock(eldritchSapling.get(), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_POPPY).mapColor(MapColor.COLOR_MAGENTA).instabreak().noOcclusion()));
        eldritchFence = registerBlock("eldritch_fence", () -> new FenceBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE).mapColor(MapColor.COLOR_MAGENTA)));
        eldritchFenceGate = registerBlock("eldritch_fence_gate", () -> new FenceGateBlock(ModWoodTypes.ELDRITCH, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE_GATE).mapColor(MapColor.COLOR_MAGENTA)));
        eldritchDoor = registerBlock("eldritch_door", () -> new DoorBlock(BlockSetType.OAK, propsDeco(Blocks.OAK_DOOR, MapColor.COLOR_MAGENTA)));
        eldritchTrapdoor = registerBlock("eldritch_trapdoor", () -> new TrapDoorBlock(BlockSetType.OAK, propsDeco(Blocks.OAK_TRAPDOOR, MapColor.COLOR_MAGENTA)));
        eldritchChest = registerBlock("eldritch_chest", () -> new TridotChestBlock(Properties.ofFullCopy(Blocks.CHEST)));
        eldritchTrappedChest = registerBlock("trapped_eldritch_chest", () -> new TridotTrappedChestBlock(Properties.ofFullCopy(Blocks.TRAPPED_CHEST)));
        eldritchPressurePlate = registerBlock("eldritch_pressure_plate", () -> new PressurePlateBlock(BlockSetType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(MapColor.COLOR_MAGENTA).noOcclusion().noCollission()));
        eldritchButton = registerBlock("eldritch_button", () -> new ButtonBlock(BlockSetType.OAK, 30, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_BUTTON).mapColor(MapColor.COLOR_MAGENTA).sound(SoundType.WOOD).noCollission()));
        eldritchSign = registerBlock("eldritch_sign",
            () -> new ModStandingSignBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(MapColor.COLOR_MAGENTA).noOcclusion().noCollission(), ModWoodTypes.ELDRITCH),
            () -> new SignItem(new Item.Properties().stacksTo(16), BlockRegistry.eldritchSign.get(), BlockRegistry.eldritchWallSign.get()));

        eldritchWallSign = BLOCK.register("eldritch_wall_sign", () -> new ModWallSignBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(MapColor.COLOR_MAGENTA).noOcclusion().noCollission(), ModWoodTypes.ELDRITCH));
        eldritchHangingSign = registerBlock("eldritch_hanging_sign",
            () -> new ModCeilingHangingSignBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(MapColor.COLOR_MAGENTA).noOcclusion().noCollission(), ModWoodTypes.ELDRITCH),
            () -> new HangingSignItem(BlockRegistry.eldritchHangingSign.get(), BlockRegistry.eldritchWallHangingSign.get(), new Item.Properties().stacksTo(16)));

        eldritchWallHangingSign = BLOCK.register("eldritch_wall_hanging_sign", () -> new ModWallHangingSignBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(MapColor.COLOR_MAGENTA).noOcclusion().noCollission(), ModWoodTypes.ELDRITCH));
        ItemsRegistry.eldritchBoat = BLOCK_ITEMS.register("eldritch_boat", () -> new CustomBoatItem(new Item.Properties().stacksTo(1), EntityTypeRegistry.ELDRITCH_BOAT));
        ItemsRegistry.eldritchChestBoat = BLOCK_ITEMS.register("eldritch_chest_boat", () -> new CustomChestBoatItem(new Item.Properties().stacksTo(1), EntityTypeRegistry.ELDRITCH_CHEST_BOAT));

        dreadwoodLog = registerBlock("dread_log", () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).mapColor(MapColor.COLOR_MAGENTA)));
        strippedDreadwoodLog = registerBlock("stripped_dread_log", () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_LOG).mapColor(MapColor.COLOR_MAGENTA)));
        dreadWood = registerBlock("dread_wood", () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).mapColor(MapColor.COLOR_MAGENTA)));
        strippedDreadWood = registerBlock("stripped_dread_wood", () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).mapColor(MapColor.COLOR_MAGENTA)));
        dreadwoodPlanks = registerBlock("dread_planks", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(MapColor.COLOR_MAGENTA)));
        dreadwoodPlanksSlab = registerBlock("dread_planks_slab", () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SLAB).mapColor(MapColor.COLOR_MAGENTA)));
        dreadwoodPlanksStairs = registerBlock("dread_planks_stairs", () -> new StairBlock(BlockRegistry.eldritchPlanks.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_STAIRS).mapColor(MapColor.COLOR_PURPLE)));
        dreadwoodSapling = registerBlock("dread_sapling", () -> new ValoriaSaplingBlock(DreadwoodTree.INSTANCE, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING).mapColor(MapColor.COLOR_MAGENTA)));
        pottedDreadwoodSapling = BLOCK.register("potted_dread_sapling", () -> new FlowerPotBlock(dreadwoodSapling.get(), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_POPPY).mapColor(MapColor.COLOR_MAGENTA).instabreak().noOcclusion()));
        dreadwoodFence = registerBlock("dread_fence", () -> new FenceBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE).mapColor(MapColor.COLOR_MAGENTA)));
        dreadwoodFenceGate = registerBlock("dread_fence_gate", () -> new FenceGateBlock(ModWoodTypes.ELDRITCH, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE_GATE).mapColor(MapColor.COLOR_MAGENTA)));
        dreadwoodDoor = registerBlock("dread_door", () -> new DoorBlock(BlockSetType.OAK, propsDeco(Blocks.OAK_DOOR, MapColor.COLOR_PURPLE)));
        dreadwoodTrapdoor = registerBlock("dread_trapdoor", () -> new TrapDoorBlock(BlockSetType.OAK, propsDeco(Blocks.OAK_TRAPDOOR, MapColor.COLOR_PURPLE)));
        dreadwoodPressurePlate = registerBlock("dread_pressure_plate", () -> new PressurePlateBlock(BlockSetType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(MapColor.COLOR_MAGENTA).noOcclusion().noCollission()));
        dreadwoodButton = registerBlock("dread_button", () -> new ButtonBlock(BlockSetType.OAK, 30, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_BUTTON).mapColor(MapColor.COLOR_MAGENTA).sound(SoundType.WOOD).noCollission()));
        dreadwoodSign = registerBlock("dread_sign",
            () -> new ModStandingSignBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(MapColor.COLOR_MAGENTA).noOcclusion().noCollission(), ModWoodTypes.DREADWOOD),
            () -> new SignItem(new Item.Properties().stacksTo(16), BlockRegistry.dreadwoodSign.get(), BlockRegistry.dreadwoodWallSign.get()));

        dreadwoodWallSign = BLOCK.register("dread_wall_sign", () -> new ModWallSignBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(MapColor.COLOR_MAGENTA).noOcclusion().noCollission(), ModWoodTypes.DREADWOOD));
        dreadwoodHangingSign = registerBlock("dread_hanging_sign",
            () -> new ModCeilingHangingSignBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(MapColor.COLOR_MAGENTA).noOcclusion().noCollission(), ModWoodTypes.DREADWOOD),
            () -> new HangingSignItem(BlockRegistry.dreadwoodHangingSign.get(), BlockRegistry.dreadwoodWallHangingSign.get(), new Item.Properties().stacksTo(16)));

        dreadwoodWallHangingSign = BLOCK.register("dread_wall_hanging_sign", () -> new ModWallHangingSignBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(MapColor.COLOR_MAGENTA).noOcclusion().noCollission(), ModWoodTypes.DREADWOOD));
        ItemsRegistry.dreadwoodBoat = BLOCK_ITEMS.register("dread_boat", () -> new CustomBoatItem(new Item.Properties().stacksTo(1), EntityTypeRegistry.DREADWOOD_BOAT));
        ItemsRegistry.dreadwoodChestBoat = BLOCK_ITEMS.register("dread_chest_boat", () -> new CustomChestBoatItem(new Item.Properties().stacksTo(1), EntityTypeRegistry.DREADWOOD_CHEST_BOAT));

        // Bronze
        bronzeBlock = registerBlock("bronze_block", () -> new Block(props(Blocks.IRON_BLOCK, MapColor.COLOR_BROWN).requiresCorrectToolForDrops().strength(3f, 4f).sound(SoundType.NETHERITE_BLOCK)));
        bronzeBlockStairs = registerBlock("bronze_block_stairs", () -> new StairBlock(BlockRegistry.bronzeBlock.get().defaultBlockState(), props(Blocks.IRON_BLOCK, MapColor.COLOR_BROWN).strength(2f, 4f).requiresCorrectToolForDrops().sound(SoundType.NETHERITE_BLOCK)));
        bronzeBlockSlab = registerBlock("bronze_block_slab", () -> new SlabBlock(props(Blocks.IRON_BLOCK, MapColor.COLOR_BROWN).requiresCorrectToolForDrops().sound(SoundType.NETHERITE_BLOCK).strength(6f, 4f)));
        cutBronze = registerBlock("cut_bronze", () -> new Block(props(Blocks.IRON_BLOCK, MapColor.COLOR_BROWN).requiresCorrectToolForDrops().strength(3f, 4f).sound(SoundType.NETHERITE_BLOCK)));
        cutBronzeStairs = registerBlock("cut_bronze_stairs", () -> new StairBlock(BlockRegistry.cutBronze.get().defaultBlockState(), props(Blocks.IRON_BLOCK, MapColor.COLOR_BROWN).strength(2f, 4f).requiresCorrectToolForDrops().sound(SoundType.NETHERITE_BLOCK)));
        cutBronzeSlab = registerBlock("cut_bronze_slab", () -> new SlabBlock(props(Blocks.IRON_BLOCK, MapColor.COLOR_BROWN).requiresCorrectToolForDrops().sound(SoundType.NETHERITE_BLOCK).strength(6f, 4f)));
        bronzeVent = registerBlock("bronze_vent", () -> new Block(props(Blocks.IRON_BLOCK, MapColor.COLOR_BROWN).requiresCorrectToolForDrops().strength(3f, 4f).sound(SoundType.NETHERITE_BLOCK)));
        bronzeLamp = registerBlock("bronze_lamp", () -> new RedstoneLampBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).mapColor(MapColor.COLOR_BROWN).strength(3f, 4f).noOcclusion().sound(SoundType.GLASS).lightLevel(Utils.Blocks.lightIfLit())));
        decoratedBronzeLamp = registerBlock("decorated_bronze_lamp", () -> new RedstoneLampBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).mapColor(MapColor.COLOR_BROWN).strength(3f, 4f).noOcclusion().sound(SoundType.GLASS).lightLevel(Utils.Blocks.lightIfLit())));
        bronzeLampBlock = registerBlock("bronze_lamp_block", () -> new RedstoneLampBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).mapColor(MapColor.COLOR_BROWN).strength(3f, 4f).noOcclusion().sound(SoundType.GLASS).lightLevel(Utils.Blocks.lightIfLit())));
        bronzeGlass = registerBlock("bronze_glass", () -> new TransparentBlock(props(Blocks.GLASS, MapColor.COLOR_BROWN).requiresCorrectToolForDrops().strength(1f, 4f).noOcclusion().sound(SoundType.GLASS)));
        bronzeGlassPane = registerBlock("bronze_glass_pane", () -> new IronBarsBlock(props(Blocks.GLASS_PANE, MapColor.COLOR_BROWN).requiresCorrectToolForDrops().strength(1f, 4f).noOcclusion().sound(SoundType.GLASS)));
        bronzeDoor = registerBlock("bronze_door", () -> new DoorBlock(BlockSetType.IRON, propsDeco(Blocks.IRON_DOOR, MapColor.COLOR_BROWN)));
        bronzeTrapdoor = registerBlock("bronze_trapdoor", () -> new TrapDoorBlock(BlockSetType.IRON, propsDeco(Blocks.IRON_TRAPDOOR, MapColor.COLOR_BROWN)));
        bronzeTrapdoorGlass = registerBlock("bronze_trapdoor_glass", () -> new TrapDoorBlock(BlockSetType.IRON, propsDeco(Blocks.IRON_TRAPDOOR, MapColor.COLOR_BROWN)));

        grave = registerBlock("grave", () -> new TombBlock(true, BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).strength(1f, 1f).noOcclusion()));
        tomb = registerBlock("tomb", () -> new TombBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).strength(1f, 1f).noOcclusion()));
        mossyTomb = registerBlock("mossy_tomb", () -> new TombBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).strength(1f, 1f).noOcclusion()));
        woodenTomb = registerBlock("wooden_tomb", () -> new TombBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).strength(1f, 1f).noOcclusion()));
        mossyWoodenTomb = registerBlock("mossy_wooden_tomb", () -> new TombBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).strength(1f, 1f).noOcclusion()));
        sarcophagus = registerBlock("sarcophagus", () -> new SarcophagusBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).requiresCorrectToolForDrops().strength(3f).noOcclusion()));

        fireworkTube = registerBlock("firework_tube", () -> new FireworkTubeBlock(Properties.of().strength(1f, 1f).noOcclusion()));

        // Cups
        woodenCup = BLOCK.register("wooden_cup", BlockRegistry::woodenCup);
        beerCup = BLOCK.register("beer_cup", BlockRegistry::woodenCup);
        rumCup = BLOCK.register("rum_cup", BlockRegistry::woodenCup);

        cup = BLOCK.register("cup", BlockRegistry::cup);
        teaCup = BLOCK.register("tea_cup", BlockRegistry::cup);
        greenTeaCup = BLOCK.register("green_tea_cup", BlockRegistry::cup);
        coffeeCup = BLOCK.register("coffee_cup", BlockRegistry::cup);
        cacaoCup = BLOCK.register("cacao_cup", BlockRegistry::cup);

        // Bottles
        glassBottle = BLOCK.register("glass_bottle", () -> bottle(MapColor.COLOR_CYAN));
        rumBottle = BLOCK.register("rum_bottle", () -> bottle(MapColor.COLOR_RED));
        cokeBottle = BLOCK.register("coke_bottle", () -> bottle(MapColor.COLOR_BROWN));
        akvavitBottle = BLOCK.register("akvavit_bottle", () -> bottle(MapColor.COLOR_YELLOW));
        sakeBottle = BLOCK.register("sake_bottle", () -> bottle(MapColor.COLOR_MAGENTA));
        liquorBottle = BLOCK.register("liquor_bottle", () -> bottle(MapColor.COLOR_GREEN));
        wineBottle = BLOCK.register("wine_bottle", () -> bottle(MapColor.COLOR_GREEN));
        meadBottle = BLOCK.register("mead_bottle", () -> bottle(MapColor.COLOR_ORANGE));

        // Large Bottles
        kvassBottle = BLOCK.register("kvass_bottle", () -> largeBottle(MapColor.COLOR_BROWN));
        whiskeyBottle = BLOCK.register("whiskey_bottle", () -> largeBottle(MapColor.COLOR_RED));

        // Special Bottles
        cognacBottle = BLOCK.register("cognac_bottle", () -> cognacBottle(MapColor.COLOR_RED));

        // Pots
        potSmall = registerBlock("pot_small", () -> new PotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).dynamicShape().offsetType(BlockBehaviour.OffsetType.XZ).instabreak().noOcclusion().sound(SoundsRegistry.POT)));
        potSmallHandles = registerBlock("pot_small_handles", () -> new PotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).lootFrom(potSmall).dynamicShape().offsetType(BlockBehaviour.OffsetType.XZ).instabreak().noOcclusion().sound(SoundsRegistry.POT)));
        potLong = registerBlock("pot_long", () -> new PotBlock(true, BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).dynamicShape().offsetType(BlockBehaviour.OffsetType.XZ).instabreak().noOcclusion().sound(SoundsRegistry.POT)));
        potLongHandles = registerBlock("pot_long_handles", () -> new PotBlock(true, BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).lootFrom(potLong).dynamicShape().offsetType(BlockBehaviour.OffsetType.XZ).instabreak().noOcclusion().sound(SoundsRegistry.POT)));
        potLongMossy = registerBlock("pot_long_mossy", () -> new PotBlock(true, BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).dynamicShape().offsetType(BlockBehaviour.OffsetType.XZ).instabreak().noOcclusion().sound(SoundsRegistry.POT)));
        potLongMossyHandles = registerBlock("pot_long_mossy_handles", () -> new PotBlock(true, BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).lootFrom(potLongMossy).dynamicShape().offsetType(BlockBehaviour.OffsetType.XZ).instabreak().noOcclusion().sound(SoundsRegistry.POT)));
        potDesert = registerBlock("pot_desert", () -> new PotBlock(true, BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).dynamicShape().offsetType(BlockBehaviour.OffsetType.XZ).instabreak().noOcclusion().sound(SoundsRegistry.POT)));
        potDesertHandles = registerBlock("pot_desert_handles", () -> new PotBlock(true, BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).lootFrom(potDesert).dynamicShape().offsetType(BlockBehaviour.OffsetType.XZ).instabreak().noOcclusion().sound(SoundsRegistry.POT)));
        
        potCaveSmall = registerBlock("pot_cave_small", () -> new PotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).dynamicShape().offsetType(BlockBehaviour.OffsetType.XZ).instabreak().noOcclusion().sound(SoundsRegistry.POT)));
        potCaveSmallHandles = registerBlock("pot_cave_small_handles", () -> new PotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).dynamicShape().offsetType(BlockBehaviour.OffsetType.XZ).instabreak().noOcclusion().sound(SoundsRegistry.POT)));
        potCaveLong = registerBlock("pot_cave_long", () -> new PotBlock(true, BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).dynamicShape().offsetType(BlockBehaviour.OffsetType.XZ).instabreak().noOcclusion().sound(SoundsRegistry.POT)));
        potCaveLongHandles = registerBlock("pot_cave_long_handles", () -> new PotBlock(true, BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).dynamicShape().offsetType(BlockBehaviour.OffsetType.XZ).instabreak().noOcclusion().sound(SoundsRegistry.POT)));
        potDeepslateSmall = registerBlock("pot_deepslate_small", () -> new PotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).dynamicShape().offsetType(BlockBehaviour.OffsetType.XZ).instabreak().noOcclusion().sound(SoundsRegistry.POT)));
        potDeepslateSmallHandles = registerBlock("pot_deepslate_small_handles", () -> new PotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).dynamicShape().offsetType(BlockBehaviour.OffsetType.XZ).instabreak().noOcclusion().sound(SoundsRegistry.POT)));
        potDeepslateLong = registerBlock("pot_deepslate_long", () -> new PotBlock(true, BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).dynamicShape().offsetType(BlockBehaviour.OffsetType.XZ).instabreak().noOcclusion().sound(SoundsRegistry.POT)));
        potDeepslateLongHandles = registerBlock("pot_deepslate_long_handles", () -> new PotBlock(true, BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).dynamicShape().offsetType(BlockBehaviour.OffsetType.XZ).instabreak().noOcclusion().sound(SoundsRegistry.POT)));
        
        cryptPot = registerBlock("crypt_pot", BlockRegistry::cryptPot);
        decoratedCryptPot = registerBlock("decorated_crypt_pot", BlockRegistry::cryptPot);

        suspiciousIce = registerBlock("suspicious_ice", () -> new CrushableBlock(true, Blocks.ICE, BlockBehaviour.Properties.ofFullCopy(Blocks.ICE).friction(0.98F).noOcclusion().strength(0.5F).mapColor(MapColor.ICE).instrument(NoteBlockInstrument.SNARE).sound(SoundsRegistry.SUSPICIOUS_TOMBSTONE).pushReaction(PushReaction.DESTROY), SoundEvents.BRUSH_GRAVEL));

        taintedRoots = BLOCK.register("tainted_roots", () -> new TaintedRootsBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).mapColor(MapColor.COLOR_MAGENTA).randomTicks().noCollission().instabreak().sound(SoundType.CAVE_VINES).pushReaction(PushReaction.DESTROY)));
        violetSproutPlant = BLOCK.register("violet_sprout_plant", () -> new VioletSproutPlantBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.KELP_PLANT).mapColor(MapColor.COLOR_MAGENTA), false));
        violetSprout = registerBlock("violet_sprout", () -> new VioletSproutBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.KELP).mapColor(MapColor.COLOR_MAGENTA), false), () -> new TaintTransformBlockItem(BlockRegistry.violetSproutPlant.get(), new Item.Properties()));

        caveRootPlant = BLOCK.register("cave_root_plant", () -> new CaveRootPlantBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.KELP_PLANT).mapColor(MapColor.COLOR_MAGENTA)));
        caveRoot = registerBlock("cave_root", () -> new CaveRootBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.KELP).mapColor(MapColor.COLOR_MAGENTA)), () -> new TaintTransformBlockItem(BlockRegistry.caveRoot.get(), new Item.Properties()));

        glowVioletSproutPlant = BLOCK.register("glow_violet_sprout_plant", () -> new VioletSproutPlantBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.KELP_PLANT).mapColor(MapColor.COLOR_MAGENTA).lightLevel(Utils.Blocks.plantLight()), true));
        glowVioletSprout = registerBlock("glow_violet_sprout", () -> new VioletSproutBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.KELP).lightLevel(Utils.Blocks.plantLight()), true), () -> new TaintTransformBlockItem(BlockRegistry.glowVioletSprout.get(), new Item.Properties()));

        abyssalGlowfernPlant = BLOCK.register("abyssal_glowfern_plant", () -> new AbyssalGlowFernPlantBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.KELP_PLANT).mapColor(MapColor.COLOR_MAGENTA)));
        abyssalGlowfern = registerBlock("abyssal_glowfern", () -> new AbyssalGlowFernBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.KELP).mapColor(MapColor.COLOR_MAGENTA).lightLevel(Utils.Blocks.plantLight())), () -> new TaintTransformBlockItem(BlockRegistry.abyssalGlowfern.get(), new Item.Properties()));

        aloe = registerBlock("aloe", () -> new TallAloeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SUNFLOWER)));
        aloeSmall = registerBlock("aloe_small", () -> new DeadBushBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SUNFLOWER)));
        pottedAloeSmall = BLOCK.register("potted_aloe_small", () -> new FlowerPotBlock(BlockRegistry.aloeSmall.get(), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_POPPY).instabreak().noOcclusion()));
        driedPlant = registerBlock("dried_plant", () -> new DriedBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SUNFLOWER)));
        pottedDriedPlant = BLOCK.register("potted_dried_plant", () -> new FlowerPotBlock(BlockRegistry.driedPlant.get(), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_POPPY).instabreak().noOcclusion()));
        driedRoots = registerBlock("dried_roots", () -> new DriedBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SUNFLOWER)));
        pottedDriedRoots = BLOCK.register("potted_dried_roots", () -> new FlowerPotBlock(BlockRegistry.driedRoots.get(), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_POPPY).instabreak().noOcclusion()));
        cattail = registerBlock("cattail", () -> new TallWaterFlowerBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SUNFLOWER)));
        soulroot = registerBlock("soulroot", () -> new RootsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_ROOTS)));
        pottedSoulroot = BLOCK.register("potted_soulroot", () -> new FlowerPotBlock(BlockRegistry.soulroot.get(), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_CRIMSON_ROOTS).instabreak().noOcclusion()));
        crimsonSoulroot = registerBlock("crimson_soulroot", () -> new RootsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_ROOTS)));
        pottedCrimsonSoulroot = BLOCK.register("potted_crimson_soulroot", () -> new FlowerPotBlock(BlockRegistry.crimsonSoulroot.get(), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_CRIMSON_ROOTS).instabreak().noOcclusion()));
        doubleSoulroot = registerBlock("double_crimson_soulroot", () -> new TallNetherFlowerBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_ROOTS)));
        magmaroot = registerBlock("crimson_magmaroot", () -> new RootsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_ROOTS)));
        pottedMagmaroot = BLOCK.register("potted_crimson_magmaroot", () -> new FlowerPotBlock(BlockRegistry.magmaroot.get(), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_CRIMSON_ROOTS).instabreak().noOcclusion()));
        doubleMagmaroot = registerBlock("double_crimson_magmaroot", () -> new TallNetherFlowerBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_ROOTS)));
        goldy = registerBlock("crimson_goldy", () -> new RootsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_ROOTS)));
        pottedGoldy = BLOCK.register("potted_crimson_goldy", () -> new FlowerPotBlock(BlockRegistry.goldy.get(), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_CRIMSON_ROOTS).instabreak().noOcclusion()));
        doubleGoldy = registerBlock("double_crimson_goldy", () -> new TallNetherFlowerBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_ROOTS)));
        bloodroot = registerBlock("bloodroot", () -> new RootsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_ROOTS)));
        pottedBloodroot = BLOCK.register("potted_bloodroot", () -> new FlowerPotBlock(BlockRegistry.bloodroot.get(), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_CRIMSON_ROOTS).instabreak().noOcclusion()));
        rajush = registerBlock("crimson_rajush", () -> new RootsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_ROOTS)){
            protected boolean mayPlaceOn(BlockState pState, BlockGetter pLevel, BlockPos pPos){
                return pState.is(TagsRegistry.MEAT) || pState.is(BlockTags.NYLIUM) || pState.is(Blocks.SOUL_SOIL) || super.mayPlaceOn(pState, pLevel, pPos);
            }
        });

        pottedRajush = BLOCK.register("potted_crimson_rajush", () -> new FlowerPotBlock(BlockRegistry.rajush.get(), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_CRIMSON_ROOTS).instabreak().noOcclusion()));
        falseFlower = registerBlock("falseflower", () -> new VoidFlowerBlock(MobEffects.POISON, 2, BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_ROOTS).mapColor(MapColor.COLOR_MAGENTA)));
        pottedFalseflower = BLOCK.register("potted_falseflower", () -> new FlowerPotBlock(BlockRegistry.falseFlower.get(), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_CRIMSON_ROOTS).instabreak().noOcclusion()));
        falseFlowerSmall = registerBlock("falseflower_small", () -> new VoidFlowerBlock(MobEffects.POISON, 2, BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_ROOTS).mapColor(MapColor.COLOR_MAGENTA)));
        pottedFalseflowerSmall = BLOCK.register("potted_falseflower_small", () -> new FlowerPotBlock(BlockRegistry.falseFlowerSmall.get(), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_CRIMSON_ROOTS).instabreak().noOcclusion()));
        soulFlower = registerBlock("soulflower", () -> new VoidFlowerBlock(MobEffects.NIGHT_VISION, 5, BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_ROOTS).mapColor(MapColor.COLOR_MAGENTA)));
        pottedSoulFlower = BLOCK.register("potted_soulflower", () -> new FlowerPotBlock(BlockRegistry.soulFlower.get(), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_CRIMSON_ROOTS).instabreak().noOcclusion()));
        voidRoots = registerBlock("void_roots", () -> new VoidRootsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_ROOTS).mapColor(MapColor.COLOR_MAGENTA)));
        pottedVoidRoots = BLOCK.register("potted_void_roots", () -> new FlowerPotBlock(BlockRegistry.voidRoots.get(), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_CRIMSON_ROOTS).instabreak().noOcclusion()));
        voidSerpents = registerBlock("void_serpents", () -> new VoidRootsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_ROOTS).mapColor(MapColor.COLOR_MAGENTA)));
        pottedVoidSerpents = BLOCK.register("potted_void_serpents", () -> new FlowerPotBlock(BlockRegistry.voidSerpents.get(), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_CRIMSON_ROOTS).instabreak().noOcclusion()));
        voidvine = registerBlock("voidvine", () -> new VoidvineBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_ROOTS).mapColor(MapColor.COLOR_MAGENTA)), () -> new TaintTransformBlockItem(BlockRegistry.voidvine.get(), new Item.Properties()));
        doubleVoidvine = registerBlock("double_voidvine", () -> new TallVoidvineBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_ROOTS).mapColor(MapColor.COLOR_MAGENTA)), () -> new TaintTransformBlockItem(BlockRegistry.doubleVoidvine.get(), new Item.Properties()));
        voidthorn = registerBlock("voidthorn", () -> new VoidthornBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_ROOTS)));
        blightedGrass = registerBlock("blighted_grass", () -> new VoidvineBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_ROOTS)));
        pottedBlightedGrass = BLOCK.register("potted_blighted_grass", () -> new FlowerPotBlock(BlockRegistry.blightedGrass.get(), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_POPPY).instabreak().noOcclusion()));

        pottedVoidvine = BLOCK.register("potted_voidvine", () -> new FlowerPotBlock(BlockRegistry.voidvine.get(), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_POPPY).instabreak().noOcclusion()));
        gaibRoots = registerBlock("gaib_roots", () -> new TallRootsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_ROOTS).mapColor(MapColor.COLOR_BROWN)));
        karusakanRoots = registerBlock("karusakan_roots", () -> new TallRootsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_ROOTS).mapColor(MapColor.COLOR_BROWN)));
        shadeBlossom = registerBlock("shade_blossom", () -> new ShadeBlossomBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPORE_BLOSSOM).mapColor(MapColor.COLOR_LIGHT_BLUE)));

        // Pedestals
        elegantPedestal = registerBlock("elegant_pedestal", () -> new PedestalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_RED).requiresCorrectToolForDrops().strength(3f, 1f).noOcclusion()));
        bossTrophy = registerBlock("boss_trophy", () -> new BossTrophyBlock(Properties.ofFullCopy(Blocks.STONE)));
        necromancerTrophy = registerBlock("necromancer_boss_trophy", () -> new BossTrophyBlock(EntityTypeRegistry.NECROMANCER::get, Properties.ofFullCopy(Blocks.STONE)), () -> new BossTrophyBlockItem(BlockRegistry.necromancerTrophy.get(), new Item.Properties()));
        dryadorTrophy = registerBlock("dryador_boss_trophy", () -> new BossTrophyBlock(EntityTypeRegistry.DRYADOR::get, Properties.ofFullCopy(Blocks.STONE)), () -> new BossTrophyBlockItem(BlockRegistry.dryadorTrophy.get(), new Item.Properties()));
        firronTrophy = registerBlock("firron_boss_trophy", () -> new BossTrophyBlock(EntityTypeRegistry.FIRRON::get, Properties.ofFullCopy(Blocks.STONE)), () -> new BossTrophyBlockItem(BlockRegistry.firronTrophy.get(), new Item.Properties()));
        wickedCrystalTrophy = registerBlock("wicked_crystal_boss_trophy", () -> new BossTrophyBlock(EntityTypeRegistry.WICKED_CRYSTAL::get, Properties.ofFullCopy(Blocks.STONE)), () -> new BossTrophyBlockItem(BlockRegistry.wickedCrystalTrophy.get(), new Item.Properties()));

        BLOCK.register(eventBus);
    }

    public static BlockBehaviour.Properties props(BlockBehaviour behaviour, MapColor color){
        return BlockBehaviour.Properties.ofFullCopy(behaviour).mapColor(color);
    }

    public static BlockBehaviour.Properties propsUnbreakable(BlockBehaviour behaviour, MapColor color){
        return BlockBehaviour.Properties.ofFullCopy(behaviour).mapColor(color).strength(-1f, 3600000.8F);
    }

    public static BlockBehaviour.Properties propsDeco(BlockBehaviour behaviour, MapColor color){
        return BlockBehaviour.Properties.ofFullCopy(behaviour).mapColor(color);
    }

    private static BottleBlock bottle(MapColor pMapColor){
        return new BottleBlock(BlockBehaviour.Properties.of().mapColor(pMapColor).noOcclusion().strength(0.1F).dynamicShape().offsetType(BlockBehaviour.OffsetType.XZ).sound(SoundType.GLASS).pushReaction(PushReaction.DESTROY));
    }

    private static CupBlock cup(){
        return new CupBlock(BlockBehaviour.Properties.of().noOcclusion().strength(0.1F).dynamicShape().offsetType(BlockBehaviour.OffsetType.XZ).sound(SoundType.GLASS).pushReaction(PushReaction.DESTROY));
    }

    private static CupBlock woodenCup(){
        return new CupBlock(BlockBehaviour.Properties.of().noOcclusion().strength(0.1F).dynamicShape().offsetType(BlockBehaviour.OffsetType.XZ).sound(SoundType.WOOD).pushReaction(PushReaction.DESTROY));
    }

    private static PotBlock cryptPot(){
        return new PotBlock(true, BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).dynamicShape().offsetType(BlockBehaviour.OffsetType.XZ).instabreak().noOcclusion().sound(SoundsRegistry.POT)){
            public VoxelShape makeShape(){
                VoxelShape shape = Shapes.empty();
                shape = Shapes.join(shape, Shapes.box(0.25, 0, 0.25, 0.75, 0.625, 0.75), BooleanOp.OR);
                shape = Shapes.join(shape, Shapes.box(0.375, 0.625, 0.375, 0.625, 0.6875, 0.625), BooleanOp.OR);
                shape = Shapes.join(shape, Shapes.box(0.25, 0.6875, 0.25, 0.75, 0.8125, 0.75), BooleanOp.OR);
                shape = Shapes.join(shape, Shapes.box(0.5, 0.1875, 0.75, 0.5, 0.5625, 0.9375), BooleanOp.OR);
                shape = Shapes.join(shape, Shapes.box(0.5, 0.1875, 0.0625, 0.5, 0.5625, 0.25), BooleanOp.OR);

                return shape;
            }

            @Override
            public VoxelShape getShape(BlockState state, BlockGetter worldIn, BlockPos pos, CollisionContext context){
                Vec3 vec3 = state.getOffset(worldIn, pos);
                return makeShape().move(vec3.x, vec3.y, vec3.z);
            }
        };
    }

    private static BottleBlock largeBottle(MapColor pMapColor){
        return new BottleBlock(BlockBehaviour.Properties.of().mapColor(pMapColor).noOcclusion().strength(0.1F).dynamicShape().offsetType(BlockBehaviour.OffsetType.XZ).sound(SoundType.GLASS).pushReaction(PushReaction.DESTROY)){
            private static final VoxelShape FIRST_AABB = Shapes.box(0.40625, 0, 0.375, 0.78125, 0.6875, 0.75);
            private static final VoxelShape SECOND_AABB = Shapes.box(0.09375, 0, 0.125, 0.96875, 0.6875, 0.9375);
            private static final VoxelShape THIRD_ABB = Shapes.box(0, 0, 0, 1, 0.6875, 1);

            public VoxelShape getShape(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext){
                Vec3 vec3 = pState.getOffset(pLevel, pPos);
                return switch(pState.getValue(BOTTLES)){
                    case 2 -> SECOND_AABB.move(vec3.x, vec3.y, vec3.z);
                    case 3, 4 -> THIRD_ABB.move(vec3.x, vec3.y, vec3.z);
                    default -> FIRST_AABB.move(vec3.x, vec3.y, vec3.z);
                };
            }
        };
    }

    private static BottleBlock cognacBottle(MapColor pMapColor){
        return new BottleBlock(BlockBehaviour.Properties.of().mapColor(pMapColor).noOcclusion().strength(0.1F).dynamicShape().offsetType(BlockBehaviour.OffsetType.XZ).sound(SoundType.GLASS).pushReaction(PushReaction.DESTROY)){
            private static final VoxelShape FIRST_AABB = Shapes.box(0.34375, 0, 0.3125, 0.71875, 0.625, 0.6875);
            private static final VoxelShape SECOND_AABB = Shapes.box(0.09375, 0, 0.0625, 0.90625, 0.625, 0.875);
            private static final VoxelShape THIRD_ABB = Shapes.box(-0.02101600917974844, 0, 0.014467690303026637, 0.9946089908202516, 0.625, 1.0144676903030265);

            public VoxelShape getShape(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext){
                Vec3 vec3 = pState.getOffset(pLevel, pPos);
                return switch(pState.getValue(BOTTLES)){
                    case 2 -> SECOND_AABB.move(vec3.x, vec3.y, vec3.z);
                    case 3, 4 -> THIRD_ABB.move(vec3.x, vec3.y, vec3.z);
                    default -> FIRST_AABB.move(vec3.x, vec3.y, vec3.z);
                };
            }
        };
    }

    private static <T extends Block> DeferredHolder<Block, T> registerBlock(String name, Supplier<T> block, Supplier<? extends Item> item){ // PORT NOTE: DeferredRegister<Block>.register yields DeferredHolder<Block, T>
        DeferredHolder<Block, T> toReturn = BLOCK.register(name, block);
        BLOCK_ITEMS.register(name, item);
        return toReturn;
    }

    private static <T extends Block> DeferredHolder<Block, T> registerBlock(String name, Supplier<T> block){
        DeferredHolder<Block, T> toReturn = BLOCK.register(name, block);
        BLOCK_ITEMS.register(name, () -> new BlockItem(toReturn.get(), new Item.Properties()));
        return toReturn;
    }
}