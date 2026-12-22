package com.idark.valoria;

import com.idark.valoria.client.*;
import com.idark.valoria.client.color.*;
import com.idark.valoria.client.model.*;
import com.idark.valoria.client.model.armor.*;
import com.idark.valoria.client.model.curio.*;
import com.idark.valoria.client.model.entity.fish.*;
import com.idark.valoria.client.particle.*;
import com.idark.valoria.client.render.*;
import com.idark.valoria.client.render.curio.*;
import com.idark.valoria.client.render.entity.*;
import com.idark.valoria.client.render.entity.fish.*;
import com.idark.valoria.client.render.item.*;
import com.idark.valoria.client.render.tile.*;
import com.idark.valoria.client.shaders.*;
import com.idark.valoria.client.sounds.LoopedSoundInstance;
import com.idark.valoria.client.ui.overlay.*;
import com.idark.valoria.client.ui.screen.*;
import com.idark.valoria.client.ui.screen.book.codex.*;
import com.idark.valoria.registries.*;
import com.idark.valoria.registries.block.types.*;
import com.idark.valoria.registries.item.ability.itemComponents.*;
import com.idark.valoria.registries.item.component.*;
import com.idark.valoria.registries.item.component.client.*;
import com.idark.valoria.registries.item.types.*;
import com.idark.valoria.registries.item.types.consumables.*;
import com.idark.valoria.registries.level.*;
import com.idark.valoria.util.*;
import com.mojang.blaze3d.platform.*;
import net.minecraft.client.*;
import net.minecraft.client.gui.screens.*;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.*;
import net.minecraft.client.renderer.blockentity.*;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.client.renderer.entity.player.*;
import net.minecraft.client.resources.sounds.*;
import net.minecraft.world.item.*;
import net.minecraftforge.api.distmarker.*;
import net.minecraftforge.client.event.*;
import net.minecraftforge.client.settings.*;
import net.minecraftforge.common.*;
import net.minecraftforge.eventbus.api.*;
import net.minecraftforge.fml.common.*;
import net.minecraftforge.fml.event.lifecycle.*;
import net.minecraftforge.registries.*;
import org.lwjgl.glfw.*;
import pro.komaru.tridot.api.render.bossbars.*;
import pro.komaru.tridot.client.model.render.entity.*;
import pro.komaru.tridot.client.render.gui.*;
import pro.komaru.tridot.client.sound.*;
import pro.komaru.tridot.client.tooltip.*;
import pro.komaru.tridot.common.registry.entity.*;
import pro.komaru.tridot.util.*;
import top.theillusivec4.curios.api.client.*;

import java.io.*;

import static com.idark.valoria.Valoria.*;

public class ValoriaClient{
    private static final String CATEGORY_KEY = "key.category.valoria.general";
    public static final KeyMapping BAG_MENU_KEY = new KeyMapping("key.valoria.bag_menu", KeyConflictContext.IN_GAME, InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_B, CATEGORY_KEY);
    public static final KeyMapping JEWELRY_BONUSES_KEY = new KeyMapping("key.valoria.jewelry", KeyConflictContext.IN_GAME, InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_Z, CATEGORY_KEY);

    public static LoopedSoundInstance BOSS_MUSIC;
    public static SoundInstance BREATH_SOUND;

    public static HandsModel hands;
    public static HandsModelSlim handsSlim;

    public static void handleBreathSound(float amount, float max) {
        if (amount >= 40) {
            if (BREATH_SOUND == null || !Minecraft.getInstance().getSoundManager().isActive(BREATH_SOUND)) {
                float excess = amount - 40f;
                float maxExcess = Math.max(1f, max - 40f);
                float intensity = net.minecraft.util.Mth.clamp(excess / maxExcess, 0f, 1f);
                
                float chance = 0.01f + (intensity * 0.03f);
                if (Tmp.rnd.chance(chance)) {
                    float pitch = 1.0f - (intensity * 0.3f) + (Tmp.rnd.nextFloat() - 0.5f) * 0.1f;
                    BREATH_SOUND = SimpleSoundInstance.forLocalAmbience(SoundsRegistry.BREATH.get(), 0.05f, pitch);
                    Minecraft.getInstance().getSoundManager().play(BREATH_SOUND);
                }
            }
        }
    }

    public static void setupClient(final FMLClientSetupEvent event){
        event.enqueueWork(() -> {
            SplashHandler.add("Also try Starbound!");
            SplashHandler.add("Also try Mindustry!");
            SplashHandler.add("Also try Metro franchise!");
            SplashHandler.add("Valoria was known as DarkRPG");
            SplashHandler.add("Valoria music by DuUaader!");
            SplashHandler.add("Valoria story by RavioLi!");
            SplashHandler.add("Valoria, modelled by SunDay!");
            SplashHandler.add("Valoria, animated by Kerdo!");
            SplashHandler.add("Support Valoria on Patreon!");
            SplashHandler.add("Check out our amazing patrons!");
            SplashHandler.add("Valoria is growing thanks to you!");

            TooltipModifierHandler.add(BASE_ENTITY_REACH_UUID);
            TooltipModifierHandler.add(BASE_DASH_DISTANCE_UUID);
            TooltipModifierHandler.add(BASE_ATTACK_RADIUS_UUID);
            TooltipModifierHandler.add(BASE_NECROMANCY_COUNT_UUID);

            TooltipModifierHandler.add(BASE_NATURE_DAMAGE_UUID);
            TooltipModifierHandler.add(BASE_NATURE_RESISTANCE_UUID);
            TooltipModifierHandler.add(BASE_DEPTH_DAMAGE_UUID);
            TooltipModifierHandler.add(BASE_DEPTH_RESISTANCE_UUID);
            TooltipModifierHandler.add(BASE_INFERNAL_DAMAGE_UUID);
            TooltipModifierHandler.add(BASE_INFERNAL_RESISTANCE_UUID);
            TooltipModifierHandler.add(BASE_NIHILITY_DAMAGE_UUID);
            TooltipModifierHandler.add(BASE_NIHILITY_RESISTANCE_UUID);
            TooltipModifierHandler.add(BASE_ELEMENTAL_RESISTANCE_UUID);

            MusicHandler.register(new MusicModifier.DungeonMusic(SoundsRegistry.MUSIC_NECROMANCER_DUNGEON.get(), LevelGen.NECROMANCER_CRYPT));

            CodexEntries.initChapters();

            CuriosRendererRegistry.register(ItemsRegistry.theFallenCollectorCrown.get(), CrownRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.ironNecklaceAmber.get(), NecklaceRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.ironNecklaceDiamond.get(), NecklaceRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.ironNecklaceEmerald.get(), NecklaceRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.ironNecklaceRuby.get(), NecklaceRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.ironNecklaceSapphire.get(), NecklaceRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.ironNecklaceAmber.get(), NecklaceRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.ironNecklaceHealth.get(), NecklaceRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.ironNecklaceWealth.get(), NecklaceRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.respirator.get(), RespiratorRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.gasMask.get(), GasMaskRenderer::new);

            CuriosRendererRegistry.register(ItemsRegistry.goldenNecklaceAmber.get(), NecklaceRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.goldenNecklaceDiamond.get(), NecklaceRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.goldenNecklaceEmerald.get(), NecklaceRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.goldenNecklaceRuby.get(), NecklaceRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.goldenNecklaceSapphire.get(), NecklaceRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.goldenNecklaceAmber.get(), NecklaceRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.goldenNecklaceHealth.get(), NecklaceRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.goldenNecklaceWealth.get(), NecklaceRenderer::new);

            CuriosRendererRegistry.register(ItemsRegistry.netheriteNecklaceAmber.get(), NecklaceRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.netheriteNecklaceDiamond.get(), NecklaceRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.netheriteNecklaceEmerald.get(), NecklaceRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.netheriteNecklaceRuby.get(), NecklaceRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.netheriteNecklaceSapphire.get(), NecklaceRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.netheriteNecklaceAmber.get(), NecklaceRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.netheriteNecklaceHealth.get(), NecklaceRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.netheriteNecklaceWealth.get(), NecklaceRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.pickNecklace.get(), NecklaceRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.ironEyeNecklace.get(), NecklaceRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.goldenEyeNecklace.get(), NecklaceRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.netheriteEyeNecklace.get(), NecklaceRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.ironSunNecklace.get(), NecklaceRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.goldenSunNecklace.get(), NecklaceRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.netheriteSunNecklace.get(), NecklaceRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.ironMoonNecklace.get(), NecklaceRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.goldenMoonNecklace.get(), NecklaceRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.netheriteMoonNecklace.get(), NecklaceRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.ironCelestialNecklace.get(), NecklaceRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.goldenCelestialNecklace.get(), NecklaceRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.netheriteCelestialNecklace.get(), NecklaceRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.ironRogueNecklace.get(), NecklaceRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.goldenRogueNecklace.get(), NecklaceRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.netheriteRogueNecklace.get(), NecklaceRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.ironChain.get(), NecklaceRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.goldenChain.get(), NecklaceRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.netheriteChain.get(), NecklaceRenderer::new);

            CuriosRendererRegistry.register(ItemsRegistry.leatherGloves.get(), HandsRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.ironGloves.get(), HandsRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.goldenGloves.get(), HandsRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.diamondGloves.get(), HandsRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.netheriteGloves.get(), HandsRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.magmaticGauntlet.get(), HandsRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.skeletalVambrace.get(), HandsRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.magmaticVambrace.get(), HandsRenderer::new);

            CuriosRendererRegistry.register(ItemsRegistry.monocle.get(), MonocleRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.brokenMonocle.get(), MonocleRenderer::new);

            CuriosRendererRegistry.register(ItemsRegistry.samuraiBelt.get(), BeltRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.leatherBelt.get(), BeltRenderer::new);
            CuriosRendererRegistry.register(ItemsRegistry.jewelryBag.get(), JewelryBagRenderer::new);

            //CuriosRendererRegistry.register(ItemsRegistry.pixiePet.get(), () -> new PetRenderer((PetItem)ItemsRegistry.pixiePet.get().asItem()));
            MenuScreens.register(MenuRegistry.KEG_MENU.get(), KegScreen::new);
            MenuScreens.register(MenuRegistry.JEWELRY_MENU.get(), JewelryScreen::new);
            MenuScreens.register(MenuRegistry.MANIPULATOR_MENU.get(), ManipulatorScreen::new);
            MenuScreens.register(MenuRegistry.KILN_MENU.get(), KilnScreen::new);
            MenuScreens.register(MenuRegistry.SOUL_INFUSER_MENU.get(), SoulInfuserScreen::new);
            MenuScreens.register(MenuRegistry.HEAVY_WORKBENCH.get(), HeavyWorkbenchScreen::new);
            MenuScreens.register(MenuRegistry.ALCHEMY.get(), AlchemyStationScreen::new);
        });
    }

    @Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class RegistryEvents{

        @SubscribeEvent
        public static void registerGuiOverlays(RegisterGuiOverlaysEvent event) {
            event.registerAboveAll("nihility", NihilityHudOverlay.instance);
            event.registerAboveAll("nihility_shield", NihilityShieldOverlay.instance);
            event.registerAboveAll("heavy_anvil", HeavyAnvilOverlay.instance);
        }

        @SubscribeEvent
        public static void registerComponents(RegisterClientTooltipComponentFactoriesEvent e) {
            e.register(MaterialListComponent.class, c -> MaterialListClientComponent.create(c.list()));
            e.register(AbilityPaginationComponent.class, AbilityPaginationClientComponent::new);
        }

        @SubscribeEvent
        public static void RegisterDimensionEffects(RegisterDimensionSpecialEffectsEvent e){
            e.register(Valoria.loc("valoria_sky"), new ValoriaEffects());
        }

        @SubscribeEvent
        public static void ColorMappingBlocks(RegisterColorHandlersEvent.Block event){
            event.register((state, world, pos, tintIndex) -> ModBlockColors.getInstance().getGrassColor(state, world, pos, tintIndex), ModBlockColors.MODDED_GRASS);
            event.register((state, world, pos, tintIndex) -> ModBlockColors.getInstance().getFoliageColor(state, world, pos, tintIndex), ModBlockColors.MODDED_FOLIAGE);
            event.register((state, world, pos, tintIndex) -> ModBlockColors.getInstance().getAloeColor(state, world, pos, tintIndex), BlockRegistry.aloe.get(), BlockRegistry.aloeSmall.get());
        }

        @SubscribeEvent
        public static void ColorMappingItems(RegisterColorHandlersEvent.Item event){
            event.register((stack, tintIndex) -> tintIndex > 0 ? -1 : SummonBook.getColor(stack), ItemsRegistry.summonBook.get());
            event.register((stack, tintIndex) -> tintIndex > 0 ? -1 : 12487423, BlockRegistry.eldritchSapling.get(), BlockRegistry.eldritchLeaves.get());
            event.register((stack, tintIndex) -> tintIndex > 0 ? -1 : 6740479, BlockRegistry.shadeSapling.get(), BlockRegistry.shadeLeaves.get(), BlockRegistry.shadeBranchVine.get(), BlockRegistry.shadeBranch.get());
            event.register((stack, tintIndex) -> 11301619, BlockRegistry.voidGrass.get(), BlockRegistry.voidTaint.get(), BlockRegistry.voidRoots.get());
            event.register((p_92708_, p_92709_) -> p_92709_ > 0 ? -1 : ((DyeableLeatherItem)p_92708_.getItem()).getColor(p_92708_), ItemsRegistry.leatherGloves.get());
            event.register((p_92708_, p_92709_) -> p_92709_ > 0 ? -1 : ((DyeableLeatherItem)p_92708_.getItem()).getColor(p_92708_), ItemsRegistry.jewelryBag.get());
            event.register((stack, tintIndex) -> tintIndex > 0 ? -1 : ((DyeableLeatherItem)stack.getItem()).getColor(stack), ItemsRegistry.leatherScavengerArmor.get());
            event.register((p_92708_, p_92709_) -> p_92709_ > 0 ? -1 : Col.fromHex("dfff30").pack(), BlockRegistry.aloe.get(), BlockRegistry.aloeSmall.get());
        }

        @SubscribeEvent
        public static void OnAddItemDecorators(RegisterItemDecorationsEvent e) {
            for(var item : ForgeRegistries.ITEMS){
                if(item.isEdible() && item.getDefaultInstance().getUseAnimation() == UseAnim.EAT && !(item instanceof ValoriaFood)){
                    e.register(item, new NihilityDecorator());
                }
            }
        }

        @SubscribeEvent
        public static void onEntityRenderRegistry(EntityRenderersEvent.RegisterRenderers event) {

            // MISC
            event.registerEntityRenderer(EntityTypeRegistry.RIFT.get(), RiftRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.SHADEWOOD_BOAT.get(), m -> new CustomBoatRenderer(m, Valoria.ID, "shade", false, false));
            event.registerEntityRenderer(EntityTypeRegistry.SHADEWOOD_CHEST_BOAT.get(), m -> new CustomBoatRenderer(m, Valoria.ID, "shade", true, false));
            event.registerEntityRenderer(EntityTypeRegistry.ELDRITCH_BOAT.get(), m -> new CustomBoatRenderer(m, Valoria.ID, "eldritch", false, false));
            event.registerEntityRenderer(EntityTypeRegistry.ELDRITCH_CHEST_BOAT.get(), m -> new CustomBoatRenderer(m, Valoria.ID, "eldritch", true, false));
            event.registerEntityRenderer(EntityTypeRegistry.DREADWOOD_BOAT.get(), m -> new CustomBoatRenderer(m, Valoria.ID, "dread", false, false));
            event.registerEntityRenderer(EntityTypeRegistry.DREADWOOD_CHEST_BOAT.get(), m -> new CustomBoatRenderer(m, Valoria.ID, "dread", true, false));

            // ENTITIES
            event.registerEntityRenderer(EntityTypeRegistry.LOCATOR.get(), ThrownItemRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.CLAW.get(), ClawRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.SCAVENGER.get(), ScavengerRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.SCORCHLING.get(), ScorchlingRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.SCORCHER.get(), ScorcherRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.WICKED_SCORPION.get(), WickedScorpionRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.ACID_SPIT.get(), AcidSpitRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.CORRUPTED.get(), CorruptedRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.SHURIKEN.get(), ShurikenRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.HAUNTED_MERCHANT.get(), HauntedMerchantRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.NECROMANCER.get(), NecromancerRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.WICKED_CRYSTAL.get(), WickedCrystalRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.DRYADOR.get(), DryadorRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.DRAUGR.get(), DraugrRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.GOBLIN.get(), GoblinRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.FLESH_SENTINEL.get(), FleshSentinelRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.SWAMP_WANDERER.get(), SwampWandererRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.SCOURGE.get(), ScourgeRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.MANNEQUIN.get(), MannequinRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.KUNAI.get(), KunaiRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.THROWABLE_BOMB.get(), ThrownItemRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.SPECTRAL_BLADE.get(), SpectralBladeRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.MEAT.get(), MeatBlockRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.DEVOURER.get(), DevourerRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.UNDEAD.get(), UndeadRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.NATURE_ARROW.get(), AbstractValoriaArrowRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.AQUARIUS_ARROW.get(), AbstractValoriaArrowRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.INFERNAL_ARROW.get(), AbstractValoriaArrowRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.WICKED_ARROW.get(), AbstractValoriaArrowRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.PYRATITE_ARROW.get(), AbstractValoriaArrowRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.PHANTOM_ARROW.get(), AbstractValoriaArrowRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.SOUL_ARROW.get(), AbstractValoriaArrowRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.SPEAR.get(), ThrownSpearRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.SHADEWOOD_SPIDER.get(), ShadewoodSpiderRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.DEVIL.get(), DevilRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.IMP.get(), ImpRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.IMP_FIREBALL.get(), ImpFireballRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.WARMONGER.get(), WarmongerRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.WARPER.get(), WarperRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.TROLL.get(), m -> new TrollRenderer(m, false));
            event.registerEntityRenderer(EntityTypeRegistry.CORRUPTED_TROLL.get(), m -> new TrollRenderer(m, true));
            event.registerEntityRenderer(EntityTypeRegistry.SORCERER.get(), SorcererRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.SPELL.get(), SpellProjectileRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.WICKED_CRYSTAL.get(), WickedCrystalRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.WICKED_SHIELD.get(), WickedShieldRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.CRYSTAL.get(), CrystalRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.CRYSTAL_SPIKES.get(), CrystalSpikesRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.CRYSTAL_SHARD.get(), CrystalShardRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.PYRATITE_SHARD.get(), PyratiteShardRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.ENT.get(), EntRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.LASER.get(), LaserRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.SPARK.get(), SparkProjectileRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.MAGGOT.get(), MaggotRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.DRYADOR.get(), DryadorRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.ACORN.get(), AcornRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.PIXIE.get(), PixieRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.KING_CRAB.get(), KingCrabRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.WATER_BUBBLE.get(), WaterBubbleRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.FIRRON.get(), FirronRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.NATURE_GOLEM.get(), NatureGolemRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.RIVER_GOLEM.get(), RiverGolemRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.MAGMATIC_GOLEM.get(), MagmaticGolemRenderer::new);
            event.registerEntityRenderer(EntityTypeRegistry.CORRUPTED_GAR.get(), CorruptedGarRenderer::new);

            // BLOCK ENTITIES
            event.registerBlockEntityRenderer(BlockEntitiesRegistry.WICKED_ALTAR.get(), (trd) -> new AltarBlockEntityRenderer());
            event.registerBlockEntityRenderer(BlockEntitiesRegistry.CRYPTIC_ALTAR.get(), (trd) -> new AltarBlockEntityRenderer());
            event.registerBlockEntityRenderer(BlockEntitiesRegistry.FLESH_CYST.get(), (trd) -> new FleshCystBlockEntityRenderer());
            event.registerBlockEntityRenderer(BlockEntitiesRegistry.MANIPULATOR_BLOCK_ENTITY.get(), (trd) -> new ManipulatorBlockEntityRenderer());
            event.registerBlockEntityRenderer(BlockEntitiesRegistry.JEWELRY_BLOCK_ENTITY.get(), (trd) -> new JewelryBlockEntityRender());
            event.registerBlockEntityRenderer(BlockEntitiesRegistry.KEG_BLOCK_ENTITY.get(), (trd) -> new KegBlockEntityRenderer());
            event.registerBlockEntityRenderer(BlockEntitiesRegistry.CRUSHABLE_BLOCK_ENTITY.get(), (trd) -> new CrushableBlockRenderer());
            event.registerBlockEntityRenderer(BlockEntitiesRegistry.CRUSHER_BLOCK_ENTITY.get(), (trd) -> new CrusherBlockEntityRenderer());
            event.registerBlockEntityRenderer(BlockEntitiesRegistry.PEDESTAL_BLOCK_ENTITY.get(), (trd) -> new PedestalBlockEntityRenderer());
            event.registerBlockEntityRenderer(BlockEntitiesRegistry.SIGN_BLOCK_ENTITIES.get(), SignRenderer::new);
            event.registerBlockEntityRenderer(BlockEntitiesRegistry.HANGING_SIGN_BLOCK_ENTITIES.get(), HangingSignRenderer::new);
            event.registerBlockEntityRenderer(BlockEntitiesRegistry.VALORIA_PORTAL_BLOCK_ENTITY.get(), ValoriaPortalRenderer::new);
            event.registerBlockEntityRenderer(BlockEntitiesRegistry.BOSS_TROPHY_ENTITIES.get(), BossTrophyBlockEntityRenderer::new);
            event.registerBlockEntityRenderer(BlockEntitiesRegistry.SOUL_INFUSER_BLOCK_ENTITY.get(), (trd) -> new SoulInfuserBlockEntityRenderer());
            event.registerBlockEntityRenderer(BlockEntitiesRegistry.ANVIL_BLOCK_ENTITY.get(), (trd) -> new HeavyAnvilBlockEntityRenderer());
        }
        
        @SubscribeEvent
        public static void doClientStuff(FMLClientSetupEvent event){
            ClientBossbarRegistry.register(Valoria.loc("basic"), BasicBossbar.class);
            MinecraftForge.EVENT_BUS.register(new NihilityMeterRender());
            event.enqueueWork(() -> {
                AbstractMinionEntity.minionColors.put(EntityTypeRegistry.UNDEAD.get(), Pal.darkishGray.toJava());
                AbstractMinionEntity.minionColors.put(EntityTypeRegistry.FLESH_SENTINEL.get(), Pal.flesh.toJava());
                AbstractMinionEntity.minionColors.put(EntityTypeRegistry.PIXIE.get(), Pal.vividGreen.toJava());

                Sheets.addWoodType(ModWoodTypes.ELDRITCH);
                Sheets.addWoodType(ModWoodTypes.SHADEWOOD);
                Sheets.addWoodType(ModWoodTypes.DREADWOOD);

                ModItemModelProperties.makeShield(ItemsRegistry.crabBuckler.get());
                ModItemModelProperties.makeShield(ItemsRegistry.wickedShield.get());
                ModItemModelProperties.makeShield(ItemsRegistry.draugrShield.get());
                ModItemModelProperties.makeShield(ItemsRegistry.natureShield.get());
                ModItemModelProperties.makeShield(ItemsRegistry.aquariusShield.get());
                ModItemModelProperties.makeShield(ItemsRegistry.infernalShield.get());
                ModItemModelProperties.makeShield(ItemsRegistry.voidShield.get());
                ModItemModelProperties.makeShield(ItemsRegistry.phantasmShield.get());
                ModItemModelProperties.makeShield(ItemsRegistry.crimtaneShield.get());
                ModItemModelProperties.makeShield(ItemsRegistry.spiderShield.get());
                ModItemModelProperties.makeShield(ItemsRegistry.pyratiteShield.get());
                ModItemModelProperties.makeShield(ItemsRegistry.bronzeShield.get());
                ModItemModelProperties.makeCooldown(ItemsRegistry.spectralBlade.get());
                ModItemModelProperties.makeEyeState(ItemsRegistry.ironEyeNecklace.get());
                ModItemModelProperties.makeEyeState(ItemsRegistry.goldenEyeNecklace.get());
                ModItemModelProperties.makeEyeState(ItemsRegistry.netheriteEyeNecklace.get());
                ModItemModelProperties.makeNight(ItemsRegistry.ironCelestialNecklace.get());
                ModItemModelProperties.makeNight(ItemsRegistry.goldenCelestialNecklace.get());
                ModItemModelProperties.makeNight(ItemsRegistry.netheriteCelestialNecklace.get());
            });
        }

        @SubscribeEvent
        public static void onModelRegistryEvent(ModelEvent.RegisterAdditional event){
            event.register(ValoriaLayers.KEG_MODEL);
            event.register(ValoriaLayers.SPHERE);
            event.register(ValoriaLayers.CYST);
        }

        @SubscribeEvent
        public static void registerLayers(EntityRenderersEvent.AddLayers event) {
            hands = new HandsModel(event.getEntityModels().bakeLayer(ValoriaLayers.HANDS_LAYER));
            handsSlim = new HandsModelSlim(event.getEntityModels().bakeLayer(ValoriaLayers.HANDS_LAYER_SLIM));
            PlayerRenderer defaultRenderer = event.getSkin("default");
            if (defaultRenderer != null) {
                // defaultRenderer.addLayer(new StunEffectLayer(defaultRenderer));
                // defaultRenderer.addLayer(new NihilityProtectionLayer(defaultRenderer));
            }

            PlayerRenderer slimRenderer = event.getSkin("slim");
            if (slimRenderer != null) {
                // slimRenderer.addLayer(new StunEffectLayer(slimRenderer));
                // slimRenderer.addLayer(new NihilityProtectionLayer(slimRenderer));
            }
        }

        @SubscribeEvent
        public static void onRegisterLayers(EntityRenderersEvent.RegisterLayerDefinitions event){
            event.registerLayerDefinition(ValoriaLayers.NECKLACE_LAYER, NecklaceModel::createBodyLayer);
            event.registerLayerDefinition(ValoriaLayers.BELT_LAYER, BeltModel::createBodyLayer);
            event.registerLayerDefinition(ValoriaLayers.BAG_LAYER, JewelryBagModel::createBodyLayer);

            event.registerLayerDefinition(ValoriaLayers.HANDS_LAYER, HandsModel::createBodyLayer);
            event.registerLayerDefinition(ValoriaLayers.HANDS_LAYER_SLIM, HandsModelSlim::createBodyLayer);

            event.registerLayerDefinition(ValoriaLayers.MONOCLE_LAYER, MonocleModel::createBodyLayer);
            event.registerLayerDefinition(ValoriaLayers.RESPIRATOR_LAYER, RespiratorModel::createBodyLayer);
            event.registerLayerDefinition(ValoriaLayers.CROWN_LAYER, CrownModel::createBodyLayer);
            event.registerLayerDefinition(ValoriaLayers.GAS_MASK_LAYER, GasMaskModel::createBodyLayer);

            event.registerLayerDefinition(ValoriaLayers.INFERNAL_ARMOR_INNER, () -> LayerDefinition.create(InfernalArmorModel.addPieces(LayerDefinitions.INNER_ARMOR_DEFORMATION), 64, 32));
            event.registerLayerDefinition(ValoriaLayers.INFERNAL_ARMOR_OUTER, () -> LayerDefinition.create(InfernalArmorModel.addPieces(LayerDefinitions.OUTER_ARMOR_DEFORMATION), 64, 32));
            event.registerLayerDefinition(ValoriaLayers.VOID_ARMOR_INNER, () -> LayerDefinition.create(VoidArmorModel.addPieces(LayerDefinitions.INNER_ARMOR_DEFORMATION), 64, 32));
            event.registerLayerDefinition(ValoriaLayers.VOID_ARMOR_OUTER, () -> LayerDefinition.create(VoidArmorModel.addPieces(LayerDefinitions.OUTER_ARMOR_DEFORMATION), 64, 32));
            event.registerLayerDefinition(ValoriaLayers.CORRUPTED_GAR_LAYER, CorruptedGarModel::createBodyLayer);
            event.registerLayerDefinition(ValoriaLayers.CORRUPTED_GAR_PATTERN_LAYER, () -> CorruptedGarModel.createBodyLayer(0.008F));
        }

        @SubscribeEvent
        public static void registerKeyBindings(RegisterKeyMappingsEvent event){
            event.register(ValoriaClient.BAG_MENU_KEY);
            event.register(ValoriaClient.JEWELRY_BONUSES_KEY);
        }

        @OnlyIn(Dist.CLIENT)
        @SubscribeEvent
        public static void registerFactories(RegisterParticleProvidersEvent event){
            ParticleRegistry.registerParticleFactory(event);
        }

        @OnlyIn(Dist.CLIENT)
        @SubscribeEvent
        public static void registerRenderTypes(FMLClientSetupEvent event){
            ShaderRegistry.registerRenderTypes(event);
        }

        @OnlyIn(Dist.CLIENT)
        @SubscribeEvent
        public static void shaderRegistry(RegisterShadersEvent event) throws IOException{
            ShaderRegistry.shaderRegistry(event);
        }
    }
}

