package com.idark.valoria;

import com.google.common.collect.*;
import com.idark.valoria.api.events.*;
import com.idark.valoria.client.ui.screen.book.codex.*;
import com.idark.valoria.core.*;
import com.idark.valoria.core.capability.*;
import com.idark.valoria.core.config.*;
import com.idark.valoria.core.interfaces.*;
import com.idark.valoria.core.network.*;
import com.idark.valoria.core.network.packets.*;
import com.idark.valoria.core.network.packets.particle.*;
import com.idark.valoria.registries.*;
import com.idark.valoria.registries.AttributeReg.*;
import com.idark.valoria.registries.effect.*;
import com.idark.valoria.registries.entity.*;
import com.idark.valoria.registries.item.armor.*;
import com.idark.valoria.registries.item.armor.item.*;
import com.idark.valoria.registries.item.recipe.*;
import com.idark.valoria.registries.item.types.*;
import com.idark.valoria.registries.item.types.elemental.*;
import com.idark.valoria.registries.level.*;
import com.idark.valoria.util.*;
import net.minecraft.*;
import net.minecraft.core.*;
import net.minecraft.core.particles.*;
import net.minecraft.nbt.*;
import net.minecraft.network.chat.*;
import net.minecraft.resources.*;
import net.minecraft.server.*;
import net.minecraft.server.level.*;
import net.minecraft.sounds.*;
import net.minecraft.tags.*;
import net.minecraft.world.damagesource.*;
import net.minecraft.world.effect.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.*;
import net.minecraft.world.entity.monster.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.item.enchantment.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.storage.loot.*;
import net.minecraft.world.phys.*;
import net.minecraftforge.common.*;
import net.minecraftforge.common.Tags.*;
import net.minecraftforge.event.*;
import net.minecraftforge.event.TickEvent.*;
import net.minecraftforge.event.entity.living.*;
import net.minecraftforge.event.entity.player.*;
import net.minecraftforge.event.level.*;
import net.minecraftforge.eventbus.api.Event.*;
import net.minecraftforge.eventbus.api.*;
import net.minecraftforge.registries.*;
import pro.komaru.tridot.api.*;
import pro.komaru.tridot.client.render.screenshake.*;
import pro.komaru.tridot.common.registry.item.armor.*;
import pro.komaru.tridot.util.*;
import pro.komaru.tridot.util.comps.phys.*;
import pro.komaru.tridot.util.math.*;
import top.theillusivec4.curios.api.*;

import javax.annotation.*;
import java.util.*;

import static com.idark.valoria.util.ValoriaUtils.*;

public class Events{
    public ArcRandom arcRandom = Tmp.rnd;

    @SubscribeEvent
    public void onDatapackSync(OnDatapackSyncEvent event) {
        MinecraftServer server = event.getPlayerList().getServer();
        syncCrusherRecipes(server, event.getPlayer());
    }

    @SubscribeEvent
    public void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            MinecraftServer server = player.getServer();
            if (server != null) {
                syncCrusherRecipes(server, player);
            }
        }
    }

    /**
     * Syncs loot data to client, sends CrusherSyncPacket to all players when /reload command was executed
     * @see OnDatapackSyncEvent#getPlayer()
     */
    public void syncCrusherRecipes(MinecraftServer server, @Nullable ServerPlayer targetPlayer) {
        RecipeManager recipeManager = server.getRecipeManager();
        List<CrusherRecipe> recipes = recipeManager.getAllRecipesFor(CrusherRecipe.Type.INSTANCE);
        for (CrusherRecipe recipe : recipes) {
            ResourceLocation lootTableId = recipe.getOutput();
            LootTable lootTable = server.getLootData().getLootTable(lootTableId);
            List<ItemStack> possibleDrops = ValoriaUtils.getLootTableItems(lootTable);
            CrusherSyncPacket packet = new CrusherSyncPacket(recipe.getId(), possibleDrops);
            if (targetPlayer != null) {
                PacketHandler.sendTo(targetPlayer, packet);
            } else {
                PacketHandler.sendToAll(packet);
            }
        }
    }

    @SubscribeEvent
    public static void onMissingMappings(MissingMappingsEvent event){
        for(var mapping : event.getMappings(ForgeRegistries.Keys.BLOCKS, "valoria")){
            String oldId = mapping.getKey().getPath();
            switch(oldId){
                case "shadewood" -> {
                    mapping.remap(BlockRegistry.shadeWood.get());
                    continue;
                }
                case "stripped_shadewood" -> {
                    mapping.remap(BlockRegistry.strippedShadeWood.get());
                    continue;
                }
                case "stripped_shadelog" -> {
                    mapping.remap(BlockRegistry.strippedShadeLog.get());
                    continue;
                }
                case "shadelog" -> {
                    mapping.remap(BlockRegistry.shadeLog.get());
                    continue;
                }
                case "trapped_shadewood_chest" -> {
                    mapping.remap(BlockRegistry.shadeTrappedChest.get());
                    continue;
                }
                case "potted_shadewood_sappling" -> {
                    mapping.remap(BlockRegistry.pottedShadewoodSapling.get());
                    continue;
                }
            }

            if(oldId.startsWith("dreadwood_")){
                String newId = oldId.replace("dreadwood_", "dread_");
                var newItem = ForgeRegistries.BLOCKS.getValue(new ResourceLocation("valoria", newId));
                if(newItem != null){
                    mapping.remap(newItem);
                    Valoria.LOGGER.error("[REMAP] Remmaping: {} to {}", oldId, newId);
                }else{
                    mapping.ignore();
                }
            }

            if(oldId.startsWith("shadewood_")){
                String newId = oldId.replace("shadewood_", "shade_");
                var newBlock = ForgeRegistries.BLOCKS.getValue(new ResourceLocation("valoria", newId));
                if(newBlock != null){
                    mapping.remap(newBlock);
                    Valoria.LOGGER.error("[REMAP] Remmaping: {} to {}", oldId, newId);
                }else{
                    mapping.ignore();
                }
            }
        }

        for(var mapping : event.getMappings(ForgeRegistries.Keys.ITEMS, "valoria")){
            String oldId = mapping.getKey().getPath();
            switch(oldId){
                case "shadewood" -> {
                    mapping.remap(BlockRegistry.shadeWood.get().asItem());
                    continue;
                }
                case "stripped_shadewood" -> {
                    mapping.remap(BlockRegistry.strippedShadeWood.get().asItem());
                    continue;
                }
                case "stripped_shadelog" -> {
                    mapping.remap(BlockRegistry.strippedShadeLog.get().asItem());
                    continue;
                }
                case "shadelog" -> {
                    mapping.remap(BlockRegistry.shadeLog.get().asItem());
                    continue;
                }
                case "trapped_shadewood_chest" -> {
                    mapping.remap(BlockRegistry.shadeTrappedChest.get().asItem());
                    continue;
                }
            }

            if(oldId.startsWith("dreadwood_")){
                String newId = oldId.replace("dreadwood_", "dread_");
                var newItem = ForgeRegistries.ITEMS.getValue(new ResourceLocation("valoria", newId));
                if(newItem != null){
                    mapping.remap(newItem);
                    Valoria.LOGGER.error("[REMAP] Remmaping: {} to {}", oldId, newId);
                }else{
                    mapping.ignore();
                }
            }

            if(oldId.startsWith("shadewood_")){
                String newId = oldId.replace("shadewood_", "shade_");
                var newItem = ForgeRegistries.ITEMS.getValue(new ResourceLocation("valoria", newId));
                if(newItem != null){
                    mapping.remap(newItem);
                    Valoria.LOGGER.error("[REMAP] Remmaping: {} to {}", oldId, newId);
                }else{
                    mapping.ignore();
                }
            }
        }
    }

    @SubscribeEvent
    public void onReload(AddReloadListenerEvent event){
        Valoria.LOGGER.info("Reloading Codex Chapters...");
        CodexEntries.initChapters();
    }

    public static final ImmutableList<EffectApplier> poison = ImmutableList.of(EffectApplier.of(MobEffects.POISON, 120));
    @SubscribeEvent
    public static void onTooltip(ItemTooltipEvent event){
        ItemStack stack = event.getItemStack();
        List<Component> tooltip = event.getToolTip();
        if(stack.hasTag() && stack.getTag().contains("poison_hits")){
            int hits = stack.getTag().getInt("poison_hits");
            tooltip.add(Component.translatable("tooltip.valoria.poisoned", hits).withStyle(ChatFormatting.GRAY));
            Utils.Items.effectTargetTooltip(poison, tooltip, 1.0F);
        }

        if(stack.getItem() instanceof TieredItem tiered && tiered.getTier() == ItemTierRegistry.HALLOWEEN){
            tooltip.add(1, Component.translatable("tooltip.valoria.soul_on_kill", 2).withStyle(ChatFormatting.AQUA).withStyle(style -> style.withFont(Valoria.FONT)));
        }

        if(stack.is(TagsRegistry.IS_AQUA_AFFINITY)){
            if(stack.getItem() instanceof ArmorItem){
                tooltip.add(Component.translatable("tooltip.valoria.depth_aqua_affinity").withStyle(ChatFormatting.AQUA));
            }else if(stack.getItem() instanceof DiggerItem){
                tooltip.add(1, Component.translatable("tooltip.valoria.depth_aqua_affinity").withStyle(ChatFormatting.AQUA));
            }
        }

        if(stack.hasTag() && stack.getTag().contains("ValoriaRot")){
            int foodRot = ValoriaUtils.getCurrentNBTValue("ValoriaRot", stack);
            if(foodRot > 0){
                String stageKey;
                ChatFormatting color;

                if(foodRot >= 60){
                    stageKey = "tooltip.valoria.stage.rotting";
                    color = ChatFormatting.RED;
                }else if(foodRot >= 30){
                    stageKey = "tooltip.valoria.stage.stale";
                    color = ChatFormatting.YELLOW;
                }else{
                    stageKey = "tooltip.valoria.stage.fresh";
                    color = ChatFormatting.GREEN;
                }

                var status = Component.translatable(stageKey).withStyle(color);
                var line = Component.translatable("tooltip.valoria.rot_status", status, foodRot).withStyle(ChatFormatting.GRAY);
                tooltip.add(1, line);
            }
        }
    }

    @SubscribeEvent
    public void playerTick(TickEvent.PlayerTickEvent event){
        if (event.phase != TickEvent.Phase.END) return;
        Player player = event.player;
        if(ServerConfig.ENABLE_FOOD_ROT.get()){
            if(player.level().dimension().equals(LevelGen.VALORIA_KEY)){
                if(player.tickCount % (ServerConfig.FOOD_ROT_INTERVAL.get() * 20) == 0){
                    Inventory inv = player.getInventory();
                    for(int i = 0; i < inv.getContainerSize(); i++){
                        ItemStack stack = inv.getItem(i);
                        if(stack.isEdible() && stack.getUseAnimation() == UseAnim.EAT && !(stack.is(TagsRegistry.ROT_IMMUNE))){
                            CompoundTag tag = stack.getOrCreateTag();
                            ValoriaUtils.addNBT("ValoriaRot", 1, 100, stack);
                            int rot = tag.getInt("ValoriaRot");
                            if(rot == 100){
                                convertToRot(event, stack, inv, i);
                            }else{
                                tag.putInt("ValoriaRot", rot);
                                stack.setTag(tag);
                            }
                        }
                    }
                }
            }
        }
    }

    private static void convertToRot(PlayerTickEvent event, ItemStack stack, Inventory inv, int i){
        CompoundTag tag;
        ItemStack rotStack = new ItemStack(ItemsRegistry.rot.get());
        tag = rotStack.getOrCreateTag();

        rotStack.setTag(tag.copy());
        var key = ForgeRegistries.ITEMS.getKey(stack.getItem());
        if(key == null) return;

        tag.putString("OriginalItem", key.toString());
        rotStack.setTag(tag);
        rotStack.setCount(stack.getCount());
        inv.setItem(i, rotStack);
        event.player.playSound(SoundEvents.FROGSPAWN_PLACE);
    }

    @SubscribeEvent
    public void onAttackEntity(AttackEntityEvent event){
        Player player = event.getEntity();
        ItemStack stack = player.getMainHandItem();
        if(event.isCancelable() && player.hasEffect(EffectsRegistry.STUN.get())){
            event.setCanceled(true);
        }

        if(stack.hasTag() && stack.getTag().contains("poison_hits")){
            int hits = stack.getTag().getInt("poison_hits");
            if(hits > 0 && event.getTarget() instanceof LivingEntity target){
                target.addEffect(new MobEffectInstance(MobEffects.POISON, 60, 0));
                stack.getTag().putInt("poison_hits", hits - 1);
                if(hits - 1 == 0){
                    stack.getTag().remove("poison_hits");
                }
            }
        }

        for(ItemStack armorPiece : player.getArmorSlots()){
            if(armorPiece.getItem() instanceof HitEffectArmorItem hitEffect){
                if(!player.level().isClientSide){
                    hitEffect.onAttack(event);
                }
            }
        }
    }

    @SubscribeEvent
    public void onFluid(BlockEvent.FluidPlaceBlockEvent e) {
        if(e.getNewState().is(Blocks.STONE) || e.getNewState().is(Blocks.COBBLESTONE)){
            if(e.getLevel() instanceof ServerLevel level && level.dimension() == LevelGen.VALORIA_KEY){
                e.setNewState(BlockRegistry.picrite.get().defaultBlockState());
            }
        }
    }

    @SubscribeEvent
    public void convertEvent(LivingConversionEvent.Pre ev){
        if(ev.getEntity() instanceof Zombie zombie){
            if(zombie.level().getBiome(zombie.blockPosition()).is(Biomes.IS_SWAMP)) {
                zombie.convertTo(EntityTypeRegistry.SWAMP_WANDERER.get(), false);
            }
        }
    }

    @SubscribeEvent
    public void onEntityInteract(PlayerInteractEvent.EntityInteract event){
        if(event.getEntity().hasEffect(EffectsRegistry.STUN.get())){
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public void onLivingBlockDestroy(LivingDestroyBlockEvent event){
        if(event.getEntity().hasEffect(EffectsRegistry.STUN.get())){
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public void onPlayerBlockDestroy(PlayerEvent.BreakSpeed event){
        Player player = event.getEntity();
        if(player.hasEffect(EffectsRegistry.STUN.get())){
            event.setNewSpeed(-1);
            return;
        }

        boolean hasAquaAffinity = player.getMainHandItem().is(TagsRegistry.IS_AQUA_AFFINITY) || player.getItemBySlot(EquipmentSlot.HEAD).is(TagsRegistry.IS_AQUA_AFFINITY) || player.getItemBySlot(EquipmentSlot.CHEST).is(TagsRegistry.IS_AQUA_AFFINITY) || player.getItemBySlot(EquipmentSlot.LEGS).is(TagsRegistry.IS_AQUA_AFFINITY) || player.getItemBySlot(EquipmentSlot.FEET).is(TagsRegistry.IS_AQUA_AFFINITY);
        if(hasAquaAffinity){
            float speed = event.getNewSpeed();
            if(speed > 0){
                if(player.isEyeInFluid(FluidTags.WATER)){
                    if(!EnchantmentHelper.hasAquaAffinity(player)){
                        speed *= 5.0f;
                    }

                    if(!player.onGround()){
                        speed *= 5.0f;
                    }

                    event.setNewSpeed(speed);
                }else if(player.isInWater() && !player.onGround()){
                    speed *= 5.0f;
                    event.setNewSpeed(speed);
                }
            }
        }
    }

    @SubscribeEvent
    public void onItemPickup(EntityItemPickupEvent event){
        if(event.getEntity().hasEffect(EffectsRegistry.STUN.get())){
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public void onPlayerJoin(PlayerEvent.PlayerLoggedInEvent event) {
        Player player = event.getEntity();

        // todo probably will be removed?...
        // Or reworked to contain patron/dev cosmetics?...
        // There was idea to add cosmetic gifts that were been granted to special players such as devs and contributors that will contain item skins
        if(ServerConfig.PATREON_REWARDS.get()){ // in case if server owners/admins don't really like it.
            if(player instanceof ServerPlayer servPlr){
                PatreonManager.rewardPlayer(servPlr);
            }
        }
    }

    @SubscribeEvent
    public void onMobKilled(LivingDeathEvent event) {
        if (event.getSource().getEntity() instanceof ServerPlayer player) {
            LivingEntity victim = event.getEntity();
            var curioStack = getEquippedCurio((item) -> item.getItem() instanceof CurioOnKillItem, player);
            if(curioStack != null){
                ((CurioOnKillItem)curioStack.getItem()).onKill(curioStack, player, victim);
            }
        }
    }

    @SubscribeEvent
    public void onEffectApply(MobEffectEvent.Applicable event){
        var entity = event.getEntity();
        var effect = event.getEffectInstance();
        if(effect.getEffect() instanceof AbstractImmunityEffect immunityEffect){
            if(immunityEffect.effectRemoveReason(entity)){
                event.setResult(Result.DENY);
            }
        }

        if(effect.getEffect() == MobEffects.POISON){
            if(isEquippedCurio(TagsRegistry.POISON_IMMUNE, entity)){
                event.setResult(Result.DENY);
            }
        }
    }

    @SubscribeEvent
    public void onLivingHurt(LivingHurtEvent event){
        if(event.getSource().is(DamageTypeTags.BYPASSES_ARMOR)) return;
        var source = event.getSource();
        Entity attackerEntity = source.getEntity();
        LivingEntity target = event.getEntity();
        if (source.getDirectEntity() instanceof Player player) {
            if (target instanceof IEffectiveWeaponEntity eff) {
                if(eff.getEffective() == null) {
                    Valoria.LOGGER.debug("Effective weapon tag is null for {}", target);
                    return;
                }

                if (player.getMainHandItem().is(eff.getEffective())) {
                    float currentDamage = event.getAmount();
                    float newDamage = currentDamage * eff.scaleFactor();
                    event.setAmount(newDamage);
                }
            }
        }

        if (!(attackerEntity instanceof LivingEntity attacker)) return;
        float totalBonus = 0f;
        if(!(attacker instanceof Player && target instanceof Player)){
            for(ElementalType type : ElementalTypes.ELEMENTALS){
                AttributeInstance attackAttr = attacker.getAttribute(type.damageAttr().get());
                AttributeInstance resistAttr = target.getAttribute(type.resistAttr().get());
                if(attackAttr != null){
                    totalBonus = applyAttackBonus(attackAttr, resistAttr, target, totalBonus);
                }
            }
        }

        if(target instanceof Player plr){
            if(!event.getSource().is(DamageTypeTags.BYPASSES_ARMOR)){
                float incomingDamage = event.getAmount();
                if(target.hasEffect(EffectsRegistry.NIHILITY_PROTECTION.get())){
                    int amplifier = target.getEffect(EffectsRegistry.NIHILITY_PROTECTION.get()).getAmplifier() + 1;
                    float protectionPercent = Math.min((amplifier + 1) * 0.10f, 0.90f);
                    float totalMultiplier = Math.max(0.0f, 1.0f - protectionPercent);
                    float reducedDamage = incomingDamage * totalMultiplier;

                    castHurtEvent(event, reducedDamage, source);
                    plr.getCapability(INihilityLevel.INSTANCE).ifPresent(nihilityLevel -> {
                        if (!plr.getAbilities().instabuild && !plr.isSpectator()) {
                            nihilityLevel.modifyAmount(plr, incomingDamage - reducedDamage * 1.5f);
                        }
                    });

                    ScreenshakeHandler.add(new PositionedScreenshakeInstance(15, Pos3.init((float)plr.getX(), (float)plr.getY(), (float)plr.getZ()), 0, 5).intensity(0.45f).interp(Interp.fade));
                    return;
                }
            }
        }

        castHurtEvent(event, event.getAmount() + totalBonus, source);
    }

    private void castHurtEvent(LivingHurtEvent event, float reducedDamage, DamageSource source){
        event.setAmount(reducedDamage);
        var curioStack = getEquippedCurio((item) -> item.getItem() instanceof CurioOnHurtItem, event.getEntity());
        if(curioStack != null){
            ((CurioOnHurtItem)curioStack.getItem()).onHurt(curioStack, event.getEntity(), source, reducedDamage);
        }

        Entity attackerEntity = event.getSource().getEntity();
        if (attackerEntity instanceof LivingEntity attacker) {
            for (var result : CuriosApi.getCuriosHelper().findCurios(attacker, item -> item.getItem() instanceof CurioOnAttackItem)) {
                ItemStack attackCurio = result.stack();
                ((CurioOnAttackItem) attackCurio.getItem()).onAttack(attackCurio, event.getEntity(), event.getSource(), event.getAmount());
            }
        }
    }

    private static float applyAttackBonus(AttributeInstance attackAttr, AttributeInstance resistAttr, LivingEntity target, float totalBonus){
        float damage = (float)attackAttr.getValue();
        float resistance = (float)(resistAttr != null ? resistAttr.getValue() : 0);

        boolean flag = attackAttr.getAttribute() != AttributeReg.NIHILITY_DAMAGE.get() && target.getAttribute(AttributeReg.ELEMENTAL_RESISTANCE.get()) != null;
        resistance += (float)(flag ? target.getAttributeValue(AttributeReg.ELEMENTAL_RESISTANCE.get()) : 0);
        if(attackAttr.getAttribute() == AttributeReg.NIHILITY_DAMAGE.get()){
            target.getCapability(INihilityLevel.INSTANCE).ifPresent(nihility -> nihility.modifyAmount(target, damage));
        }

        float multiplier = Math.max(1f - (resistance / 100f), 0f);
        totalBonus += damage * multiplier;
        return totalBonus;
    }

    @SubscribeEvent
    public void onLivingAttack(LivingAttackEvent event){
        var pSource = event.getSource();
        var entity = event.getEntity();
        var level = entity.level();
        if (pSource.getDirectEntity() instanceof Player player && level.isClientSide()) {
            if (entity instanceof IEffectiveWeaponEntity eff){
                if(player.getMainHandItem().is(eff.getEffective())){
                    eff.spawnHitParticles(entity.level(), entity.blockPosition());
                }
            }
        }

        if (entity instanceof ISpawnAnimated spawnAnim && !spawnAnim.hasSpawned()) {
            event.setCanceled(true);
            return;
        }

        if(pSource.getEntity() instanceof LivingEntity attacker){
            if(level instanceof ServerLevel s){
                var pushDirection = new Vec3(entity.getX() + attacker.getX(), 0.0D, entity.getZ() + attacker.getX()).normalize();
                if(attacker.getAttribute(AttributeReg.MISS_CHANCE.get()) != null && Tmp.rnd.chance(attacker.getAttributeValue(AttributeReg.MISS_CHANCE.get()) / 100)){
                    level.playSound(null, attacker.blockPosition(), SoundsRegistry.MISS.get(), SoundSource.HOSTILE);
                    s.sendParticles(ParticleTypes.SMOKE, attacker.getX(), attacker.getY(), attacker.getZ(), 16, 1, 1, 1, 0.025f);

                    entity.getPersistentData().putBoolean("indicate:miss", true);
                    event.setCanceled(true);
                }

                if(entity.getAttribute(AttributeReg.DODGE_CHANCE.get()) != null && Tmp.rnd.chance(entity.getAttributeValue(AttributeReg.DODGE_CHANCE.get()) / 100)){
                    level.playSound(null, entity.blockPosition(), SoundsRegistry.DODGE.get(), SoundSource.HOSTILE);
                    knockbackEntity(entity, pushDirection.reverse());
                    s.sendParticles(ParticleTypes.ENCHANTED_HIT, entity.getX(), entity.getY(), entity.getZ(), 16, 1, 1, 1, 0.025f);

                    entity.getPersistentData().putBoolean("indicate:dodge", true);
                    event.setCanceled(true);
                }
            }
        }

        if(entity instanceof Player plr){
            if(pSource.is(DamageTypes.EXPLOSION) || pSource.is(DamageTypes.PLAYER_EXPLOSION)){
                if(SuitArmorItem.hasCorrectArmorOn(ArmorRegistry.PYRATITE, plr)) event.setCanceled(true);
            }
        }

        if((pSource.is(DamageTypes.LAVA) || pSource.is(DamageTypes.IN_FIRE) || pSource.is(DamageTypes.ON_FIRE) || pSource.is(DamageTypes.HOT_FLOOR) || pSource.is(DamageTypes.UNATTRIBUTED_FIREBALL) || pSource.is(DamageTypes.FIREBALL))) {
            if(isEquippedCurio(TagsRegistry.FIRE_IMMUNE, entity)) event.setCanceled(true);
            if(entity instanceof Player player){
                player.getCapability(IMagmaLevel.INSTANCE).ifPresent(magmaLevel -> {
                    float max = magmaLevel.getMaxAmount(player);
                    float amount = magmaLevel.getAmount();
                    if(max <= 0 || amount <= 0) return;

                    event.setCanceled(true);
                });
            }
        }

        if(pSource.getEntity() instanceof LivingEntity e){
            if(e.hasEffect(EffectsRegistry.STUN.get())) event.setCanceled(true);
        }

        if(pSource.getDirectEntity() instanceof Player player){
            float f2 = player.getAttackStrengthScale(0.5F);
            boolean flag = f2 > 0.9F;
            if(isEquippedCurio(TagsRegistry.INFLICTS_FIRE, player) && flag) {
                entity.setSecondsOnFire(15);
            }
        }
    }

    private static void knockbackEntity(LivingEntity entity, Vec3 pushDirection){
        entity.hurtMarked = true;
        entity.knockback(0.5f, pushDirection.x, pushDirection.z);
    }

    @SubscribeEvent
    public void onLivingJump(LivingEvent.LivingJumpEvent event) {
        LivingEntity entity = event.getEntity();
        if (entity.getEffect(EffectsRegistry.STUN.get()) != null){
            entity.setDeltaMovement(entity.getDeltaMovement().x(), 0.0D, entity.getDeltaMovement().z());
        }
    }

    @SubscribeEvent
    public void onPlayerLeftClick(PlayerInteractEvent.LeftClickBlock event) {
        Player player = event.getEntity();
        if (event.isCancelable() && player.hasEffect(EffectsRegistry.STUN.get())) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public void onUseItem(LivingEntityUseItemEvent event) {
        LivingEntity living = event.getEntity();
        if (event.isCancelable() && living.hasEffect(EffectsRegistry.STUN.get())) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public void onPlaceBlock(BlockEvent.EntityPlaceEvent event) {
        Entity entity = event.getEntity();
        if (entity instanceof LivingEntity living) {
            if (event.isCancelable() && living.hasEffect(EffectsRegistry.STUN.get())) {
                event.setCanceled(true);
            }
        }
    }

    @SubscribeEvent
    public void onFillBucket(FillBucketEvent event) {
        LivingEntity living = event.getEntity();
        if (living != null) {
            if (event.isCancelable() && living.hasEffect(EffectsRegistry.STUN.get())) {
                event.setCanceled(true);
            }
        }
    }

    @SubscribeEvent
    public void onBreakBlock(BlockEvent.BreakEvent event) {
        if (event.isCancelable() && event.getPlayer().hasEffect(EffectsRegistry.STUN.get())) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public void onPlayerInteract(PlayerInteractEvent.RightClickEmpty event) {
        if (event.isCancelable() && event.getEntity().hasEffect(EffectsRegistry.STUN.get())) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public void onPlayerInteract(PlayerInteractEvent.LeftClickEmpty event){
        if(event.isCancelable() && event.getEntity().hasEffect(EffectsRegistry.STUN.get())){
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public void onNaturalRegen(NaturalRegenEvent event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;

        float amount = event.getAmount();
        if (amount > 0.0f && !isEquippedCurio(ItemsRegistry.elementalHeart.get(), player) && isEquippedCurio(ItemsRegistry.elementalCharm.get(), player)) {
            event.setAmount(amount * 1.25f);
        }
    }

    @SubscribeEvent
    public void onLivingHeal(LivingHealEvent event) {
        LivingEntity entity = event.getEntity();
        float amount = event.getAmount();
        if (entity.hasEffect(EffectsRegistry.EXHAUSTION.get())) {
            int amplifier = entity.getEffect(EffectsRegistry.EXHAUSTION.get()).getAmplifier();
            float healMultiplier = 1.0f - 0.1f * (amplifier + 1);

            healMultiplier = Math.max(0.5f, healMultiplier);
            amount = amount * healMultiplier;
        }

        if (entity.hasEffect(EffectsRegistry.RENEWAL.get())) {
            int amplifier = entity.getEffect(EffectsRegistry.RENEWAL.get()).getAmplifier();
            float healMultiplier = 1.0f + 0.1f * (amplifier + 1);

            healMultiplier = Math.min(1.5f, healMultiplier);
            amount = amount * healMultiplier;
        }

        if (!entity.level().isClientSide() && amount > 0.0f && isEquippedCurio(ItemsRegistry.elementalHeart.get(), entity)) {
            amount *= 1.25f;
        }

        event.setAmount(amount);
    }

    @SubscribeEvent
    public void onPlayerInteract(PlayerInteractEvent.EntityInteract event) {
        if (event.isCancelable() && event.getEntity().hasEffect(EffectsRegistry.STUN.get())) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public void onPlayerInteract(PlayerInteractEvent.RightClickBlock event) {
        if (event.isCancelable() && event.getEntity().hasEffect(EffectsRegistry.STUN.get())) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public void onPlayerInteract(PlayerInteractEvent.LeftClickBlock event) {
        if (event.isCancelable() && event.getEntity().hasEffect(EffectsRegistry.STUN.get())) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public void onPlayerInteract(PlayerInteractEvent.RightClickItem event) {
        if (event.isCancelable() && event.getEntity().hasEffect(EffectsRegistry.STUN.get())) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public void onPlayerKill(LivingDeathEvent deathEvent){
        Level level = deathEvent.getEntity().level();
        if(level instanceof ServerLevel serverLevel){
            Entity attacker = deathEvent.getSource().getEntity();
            if(attacker instanceof Player plr){
                boolean collectedToCollector = false;
                for(ItemStack itemStack : plr.getHandSlots()){
                    if(itemStack.getItem() instanceof SoulCollectorItem soul && soul.getCurrentSouls(itemStack) < soul.getMaxSouls()){
                        Vec3 pos = deathEvent.getEntity().position().add(0, deathEvent.getEntity().getBbHeight() / 2f, 0);
                        PacketHandler.sendToTracking(serverLevel, BlockPos.containing(pos), new SoulCollectParticlePacket(plr.getUUID(), pos.x(), pos.y(), pos.z()));

                        var event = new SoulEvent.Added(plr.getMainHandItem(), 1);
                        if(!MinecraftForge.EVENT_BUS.post(event)){
                            soul.addCount(event.count, itemStack, plr);
                            collectedToCollector = true;
                        }
                    }

                    if(itemStack.getItem() instanceof EtherealSwordItem soul && soul.getCurrentSouls(itemStack) < soul.getMaxSouls()){
                        Vec3 pos = deathEvent.getEntity().position().add(0, deathEvent.getEntity().getBbHeight() / 2f, 0);
                        PacketHandler.sendToTracking(serverLevel, BlockPos.containing(pos), new SoulCollectParticlePacket(plr.getUUID(), pos.x(), pos.y(), pos.z()));

                        var event = new SoulEvent.Added(plr.getMainHandItem(), 1);
                        if(!MinecraftForge.EVENT_BUS.post(event)){
                            soul.addCount(event.count, itemStack, plr);
                        }
                    }
                }

                int soulCatcherLevel = plr.getMainHandItem().getEnchantmentLevel(EnchantmentsRegistry.SOUL_CATCHER.get());
                if(!collectedToCollector && soulCatcherLevel > 0){
                    for(ItemStack invStack : plr.getInventory().items){
                        if(invStack.getItem() instanceof SoulCollectorItem soul && soul.getCurrentSouls(invStack) < soul.getMaxSouls()){
                            Vec3 pos = deathEvent.getEntity().position().add(0, deathEvent.getEntity().getBbHeight() / 2f, 0);
                            PacketHandler.sendToTracking(serverLevel, BlockPos.containing(pos), new SoulCollectParticlePacket(plr.getUUID(), pos.x(), pos.y(), pos.z()));

                            var event = new SoulEvent.Added(plr.getMainHandItem(), 1);
                            if(!MinecraftForge.EVENT_BUS.post(event)){
                                soul.addCount(event.count, invStack, plr);
                            }
                            break;
                        }
                    }
                }
            }
        }
    }

    @SubscribeEvent
    public void onSoulCollect(SoulEvent.Added event) {
        if(event.stack.getItem() instanceof TieredItem tiered) {
            if(tiered.getTier() == ItemTierRegistry.HALLOWEEN) {
                event.addCount(2);
            }
        }

        int soulCatcherLevel = event.stack.getEnchantmentLevel(EnchantmentsRegistry.SOUL_CATCHER.get());
        for(int i = 0; i < soulCatcherLevel; i++){
            if(Tmp.rnd.chance(0.25f)){
                event.addCount(1);
            }
        }
    }

    @SubscribeEvent
    public void critDamage(CriticalHitEvent event){
        Player plr = event.getEntity();
        float f2 = plr.getAttackStrengthScale(0.5F);
        boolean flag = f2 > 0.9F;
        if(flag && plr.onGround()){
            var curioStack = getEquippedCurio((item) -> item.getItem() instanceof CurioCritDamageItem, event.getEntity());
            if(curioStack != null){
                ((CurioCritDamageItem)curioStack.getItem()).critDamage(event);
            }
        }
    }

    @SubscribeEvent
    public void onPlayerFall(LivingFallEvent event) {
        if (event.getEntity() instanceof Player player) {
            MobEffectInstance effect = player.getEffect(EffectsRegistry.HAMMER_SMASH.get());
            if (effect != null) {
                int level = effect.getAmplifier();
                float baseReduction = 0.40f;
                float reductionPerLevel = 0.20f;
                float totalReduction = Math.min(1.0f, baseReduction + (level * reductionPerLevel));

                if (totalReduction >= 1.0f) {
                    event.setCanceled(true);
                } else {
                    event.setDamageMultiplier(event.getDamageMultiplier() * (1.0f - totalReduction));
                }
            }
        }
    }
}