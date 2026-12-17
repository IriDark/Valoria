package com.idark.valoria.registries.entity.living.boss.firron;

import com.idark.valoria.*;
import com.idark.valoria.core.interfaces.*;
import com.idark.valoria.core.network.*;
import com.idark.valoria.core.network.packets.particle.*;
import com.idark.valoria.registries.*;
import com.idark.valoria.registries.entity.ai.goals.*;
import com.idark.valoria.registries.entity.living.boss.*;
import com.idark.valoria.registries.entity.living.boss.dryador.phases.*;
import com.idark.valoria.util.*;
import net.minecraft.commands.arguments.EntityAnchorArgument.*;
import net.minecraft.core.*;
import net.minecraft.nbt.*;
import net.minecraft.network.chat.*;
import net.minecraft.network.syncher.*;
import net.minecraft.server.level.*;
import net.minecraft.sounds.*;
import net.minecraft.util.*;
import net.minecraft.world.*;
import net.minecraft.world.damagesource.*;
import net.minecraft.world.effect.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.*;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.*;
import net.minecraft.world.entity.ai.control.*;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.*;
import net.minecraft.world.entity.ai.memory.*;
import net.minecraft.world.entity.item.*;
import net.minecraft.world.entity.monster.*;
import net.minecraft.world.entity.monster.piglin.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.item.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.material.*;
import net.minecraft.world.level.pathfinder.*;
import net.minecraft.world.phys.*;
import net.minecraftforge.api.distmarker.*;
import net.minecraftforge.fml.*;
import org.jetbrains.annotations.*;
import pro.komaru.tridot.api.interfaces.*;
import pro.komaru.tridot.api.render.bossbars.*;
import pro.komaru.tridot.client.cinema.*;
import pro.komaru.tridot.client.gfx.*;
import pro.komaru.tridot.client.gfx.particle.*;
import pro.komaru.tridot.client.gfx.particle.data.*;
import pro.komaru.tridot.client.gfx.particle.options.*;
import pro.komaru.tridot.client.render.*;
import pro.komaru.tridot.client.render.screenshake.*;
import pro.komaru.tridot.common.registry.entity.system.*;
import pro.komaru.tridot.util.*;
import pro.komaru.tridot.util.comps.phys.*;
import pro.komaru.tridot.util.math.*;
import pro.komaru.tridot.util.struct.data.*;
import software.bernie.geckolib.animatable.*;
import software.bernie.geckolib.core.animatable.instance.*;
import software.bernie.geckolib.core.animation.*;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.object.*;
import software.bernie.geckolib.util.*;

import javax.annotation.Nullable;
import java.util.*;
import java.util.function.*;

public class Firron extends Monster implements Enemy, BossEntity, Allied, AttackSystemMob, GeoEntity, ISpawnAnimated{
    public final ServerBossBar bossEvent = new ServerBossBar(this.getDisplayName(), Valoria.loc("basic")).setTexture(Valoria.loc("textures/gui/bossbars/firron.png")).setDarkenScreen(true);
    public final List<UUID> nearbyPlayers = new ArrayList<>();
    public final Map<UUID, Float> damageMap = new HashMap<>();
    private static final EntityDataAccessor<Boolean> HAS_SPAWNED = SynchedEntityData.defineId(Firron.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> SPAWN_TICKS = SynchedEntityData.defineId(Firron.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> IS_STUNNED = SynchedEntityData.defineId(Firron.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> IS_RUSHING = SynchedEntityData.defineId(Firron.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> IS_SUMMONING = SynchedEntityData.defineId(Firron.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> PHASE_TRANSITIONED = SynchedEntityData.defineId(Firron.class, EntityDataSerializers.BOOLEAN);

    private static final UUID PHASE_ARMOR_MODIFIER_ID = UUID.fromString("7c4e9b2a-1d3f-4a6e-9b2c-8f1a2e3d4c5b");
    private static final UUID PHASE_DAMAGE_MODIFIER_ID = UUID.fromString("8d5f0c3b-2e4a-4b7f-a03d-9e2b3f4e5d6c");
    private static final UUID PHASE_SPEED_MODIFIER_ID = UUID.fromString("9e6a1d4c-3f5b-4c8a-b14e-af3c4a5f6e7d");

    private final AttackSelector selector = new AttackSelector();
    private AttackInstance currentAttack;
    public IBossPhase currentPhase = new BossPhase(this, () -> Firron.this.getHealth() <= Firron.this.getMaxHealth() / 2).setSound(SoundEvents.ANVIL_PLACE);

    private final int prepareDuration = 80;
    private final int rushDuration = 80;
    private final int summoningDuration = 100;
    private int animationTicks = 0;

    public int stunTicks;
    public int summonTicks;
    private int rushPrepareTicks;
    private int rushTicks;
    private boolean rushing;
    private boolean summoning;
    public boolean isStunned;
    private boolean bossInitialized;
    private Vec3 rushDirection;

    public static final float sweepAttackRange = 1.5f;
    public static final float tripleSweepAttackRange = 3;
    public static final float pierceAttackRange = 4;

    private static final int firstWaveTick = 30;
    private static final int waveInterval = 40;
    public static final int maxSummons = 12;
    private static final String MINION_TAG = "FirronMinion";
    private record MinionPoolEntry(Supplier<EntityType<? extends Mob>> type, int maxCount, int weight) {}
    private static final List<MinionPoolEntry> MINION_POOL = List.of(
        new MinionPoolEntry(() -> EntityType.PIGLIN, 8, 50),
        new MinionPoolEntry(EntityTypeRegistry.WARMONGER::get, 4, 30),
        new MinionPoolEntry(EntityTypeRegistry.DEVIL::get, 3, 12),
        new MinionPoolEntry(EntityTypeRegistry.WARPER::get, 2, 8)
    );

    private final AnimatableInstanceCache geoCache = GeckoLibUtil.createInstanceCache(this);
    public static final RawAnimation WALK_ANIM = RawAnimation.begin().thenLoop("WALK");
    public static final RawAnimation IDLE_ANIM = RawAnimation.begin().thenLoop("IDLE");
    public static final RawAnimation ATTACK_1 = RawAnimation.begin().thenPlay("ATTACK1");
    public static final RawAnimation ATTACK_2 = RawAnimation.begin().thenPlay("ATTACK2");
    public static final RawAnimation ATTACK_3 = RawAnimation.begin().thenPlay("ATTACK3");
    public static final RawAnimation RUSH_PREPARE = RawAnimation.begin().thenPlay("RUSH_PREPARE").thenLoop("RUSH_RAM");
    public static final RawAnimation RUSH_RAM = RawAnimation.begin().thenLoop("RUSH_RAM");
    public static final RawAnimation RUSH_BASH = RawAnimation.begin().thenPlay("RUSH_BASH");
    public static final RawAnimation RUSH_STUN_BEGIN = RawAnimation.begin().thenPlay("RUSH_STUN_BEGIN").thenLoop("STUN_LOOP");
    public static final RawAnimation STUN_LOOP = RawAnimation.begin().thenPlay("STUN_LOOP");
    public static final RawAnimation STUN_END = RawAnimation.begin().thenPlay("STUN_END");
    public static final RawAnimation SPAWN = RawAnimation.begin().thenPlay("SPAWN");
    public static final RawAnimation SUMMON_START = RawAnimation.begin().thenPlay("SUMMON_START").thenLoop("SUMMON_HOLD");
    public static final RawAnimation SUMMON_HOLD = RawAnimation.begin().thenPlay("SUMMON_HOLD");
    public static final RawAnimation SUMMON_END = RawAnimation.begin().thenPlay("SUMMON_END");

    private static final Predicate<LivingEntity> FIRRON_TARGET = (e) -> e.getType() != EntityTypeRegistry.FIRRON.get() && !e.getPersistentData().getBoolean(MINION_TAG);

    public Firron(EntityType<? extends Monster> pEntityType, Level pLevel){
        super(pEntityType, pLevel);
        this.setPathfindingMalus(BlockPathTypes.UNPASSABLE_RAIL, 0.0F);
        this.setPathfindingMalus(BlockPathTypes.DAMAGE_OTHER, 8.0F);
        this.setPathfindingMalus(BlockPathTypes.POWDER_SNOW, 8.0F);
        this.setPathfindingMalus(BlockPathTypes.LAVA, 8.0F);

        this.initAttacks();
        this.lookControl = new Firron.FirronLookControl(this);
    }

    public void checkPhaseTransition() {
        if (!this.level().isClientSide() && currentPhase.shouldTransition() && !currentPhase.playedSound()) {
            animationTicks = 90;
            this.navigation.stop();
            currentPhase.onEnter();
            this.entityData.set(PHASE_TRANSITIONED, true);
            amplifyStats();
        }

        if(animationTicks > 0) animationTicks--;
    }

    private void amplifyStats(){
        addPhaseModifier(Attributes.ARMOR, PHASE_ARMOR_MODIFIER_ID, this.level().getDifficulty().getId() * 0.5f, Operation.MULTIPLY_TOTAL);
        addPhaseModifier(Attributes.ATTACK_DAMAGE, PHASE_DAMAGE_MODIFIER_ID, this.level().getDifficulty().getId() * 2f, Operation.ADDITION);
        addPhaseModifier(Attributes.MOVEMENT_SPEED, PHASE_SPEED_MODIFIER_ID, 0.025f, Operation.MULTIPLY_TOTAL);
    }

    private void addPhaseModifier(Attribute attribute, UUID modifierId, double amount, Operation operation) {
        AttributeInstance instance = this.getAttribute(attribute);
        if (instance != null && instance.getModifier(modifierId) == null) {
            instance.addPermanentModifier(new AttributeModifier(modifierId, "firron_phase_modifier", amount, operation));
        }
    }

    public boolean isRushing(){
        return rushing;
    }

    public boolean isSummoning(){
        return summoning;
    }

    @Override
    public void tick(){
        super.tick();
        checkPhaseTransition();
        if (rushing && rushDirection != null && !this.level().isClientSide) {
            float desiredYaw = (float)(Mth.atan2(rushDirection.z, rushDirection.x) * (180F / Math.PI)) - 90F;
            this.setYRot(desiredYaw);
            this.yBodyRot = desiredYaw;
            this.setYHeadRot(desiredYaw);
        }

        if(rushing && rushPrepareTicks <= prepareDuration){
            rushPrepareTicks++;
        }else if(rushDirection != null && !this.level().isClientSide){
            performRush();
        }

        if(rushing) spawnRushParticles();

        if(summoning && this.level() instanceof ServerLevel serverLevel){
            summonTick(serverLevel);
        }
    }

    private void performRush() {
        rushTicks++;

        //better to end the rush rather than crash the game
        if ((rushTicks > 10 && hitWall()) || rushTicks > rushDuration || rushDirection == null) {
            endRush(!hitWall());
            return;
        }

        Vec3 dir = rushDirection;
        this.setDeltaMovement(new Vec3(dir.x * 0.7f, this.getDeltaMovement().y, dir.z * 0.7f));
        this.hurtMarked = true;
        this.hasImpulse = true;

        AABB hitBox = this.getBoundingBox().inflate(2d);
        List<LivingEntity> hitEntities = this.level().getEntitiesOfClass(LivingEntity.class, hitBox, Firron.FIRRON_TARGET);
        for (LivingEntity e : hitEntities) {
            if (e.isAlive() && !this.isAlliedTo(e)) {
                this.swing(InteractionHand.MAIN_HAND);
                this.doHurtTarget(e);
                double d2 = e.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE);
                double d1 = Math.max(0.0D, 1.0D - d2);
                ItemStack useStack = e.getUseItem();
                if(!(useStack.getItem() instanceof ShieldItem shieldItem)){
                    e.addEffect(new MobEffectInstance(EffectsRegistry.STUN.get(), 160, 0));
                    endRush(true);
                } else {
                    useStack.hurtAndBreak(15, e, (entity) -> entity.broadcastBreakEvent(EquipmentSlot.MAINHAND));
                    if(e instanceof Player plr) plr.getCooldowns().addCooldown(shieldItem, 300);
                    endRush(false);
                }

                e.setDeltaMovement(e.getDeltaMovement().add(dir.x, (double)0.5F * d1, dir.z));
                break;
            }
        }
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(HAS_SPAWNED, false);
        this.entityData.define(SPAWN_TICKS, 0);
        this.entityData.define(IS_STUNNED, false);
        this.entityData.define(IS_RUSHING, false);
        this.entityData.define(IS_SUMMONING, false);
        this.entityData.define(PHASE_TRANSITIONED, false);
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> pKey) {
        super.onSyncedDataUpdated(pKey);
        if (IS_STUNNED.equals(pKey)) {
            this.isStunned = this.entityData.get(IS_STUNNED);
        } else if (IS_RUSHING.equals(pKey)) {
            this.rushing = this.entityData.get(IS_RUSHING);
        } else if (IS_SUMMONING.equals(pKey)) {
            this.summoning = this.entityData.get(IS_SUMMONING);
        } else if (PHASE_TRANSITIONED.equals(pKey) && this.currentPhase instanceof BossPhase bossPhase) {
            bossPhase.playedSound = this.entityData.get(PHASE_TRANSITIONED);
        }
    }

    private void spawnRushParticles(){
        if(this.level().isClientSide()){
            Player player = ClientUtils.getClientPlayer();

            ParticleBuilder.create(getBlockParticleOptions())
            .setRenderType(TridotRenderTypes.TRANSLUCENT_BLOCK_PARTICLE)
            .setSpinData(SpinParticleData.create().randomOffset().randomSpin(0.5f).build())
            .setScaleData(GenericParticleData.create(0.15f, 0.02f, 0).build())
            .setSpriteData(SpriteParticleData.CRUMBS_RANDOM)
            .setLifetime(30)
            .randomVelocity(0.35, 0.35, 0.35)
            .randomOffset(0.125, 0.125)
            .setGravity(0.75f)
            .repeat(player.level(), this.blockPosition().getCenter(), 12);
        }
    }

    private void spawnCrushParticles(){
        if(level() instanceof ServerLevel level){
            PacketHandler.sendToTracking(level, this.blockPosition(), new CrushParticlePacket(this.blockPosition().below(), this.getBlockX(), this.getBlockY(), this.getBlockZ()));
        }
    }

    private boolean hitWall() {
        if(rushDirection == null) return false;
        return this.horizontalCollision;
    }

    public void startRush(LivingEntity target) {
        Vec3 dir = target.position().subtract(this.position());
        this.rushDirection = new Vec3(dir.x, 0, dir.z).normalize();
        this.rushing = true;
        this.entityData.set(IS_RUSHING, true);
        this.rushTicks = 0;
        this.rushPrepareTicks = 0;
        this.level().broadcastEntityEvent(this, (byte)92);
        this.getNavigation().stop();
        this.getNavigation().moveTo(target, 1);
        this.hurtMarked = true;
        this.hasImpulse = true;
    }

    public void stopRush(){
        this.level().broadcastEntityEvent(this, (byte)93);
        this.rushing = false;
        this.entityData.set(IS_RUSHING, false);
        this.rushDirection = null;
        this.rushTicks = 0;
        this.rushPrepareTicks = 0;
        this.setAggressive(false);
    }

    private void endRush(boolean hitEntity) {
        this.rushing = false;
        this.entityData.set(IS_RUSHING, false);
        this.rushPrepareTicks = 0;
        if (hitEntity){
            this.triggerAnim("AttackController", "rush_bash");
        }else{
            this.setStunned(160);
            this.spawnCrushParticles();
            ScreenshakeHandler.add(new PositionedScreenshakeInstance(25, Pos3.init(this.getBlockX(), this.getBlockY(), this.getBlockZ()), 0, 30).intensity(1.25f).interp(Interp.bounce));
            this.playSound(SoundEvents.ZOMBIE_BREAK_WOODEN_DOOR, 0.5f, 0.75f);
            this.triggerAnim("AttackController", "rush_stun_begin");
        }

        this.stopRush();
    }

    private List<LivingEntity> getNearbyMinions() {
        return this.level().getEntitiesOfClass(LivingEntity.class, this.getBoundingBox().inflate(24.0D), e -> e.isAlive() && e.getPersistentData().getBoolean(MINION_TAG));
    }

    public int getNearbyMinionCount() {
        return getNearbyMinions().size();
    }

    private Map<EntityType<?>, Integer> countMinionsByType(List<LivingEntity> minions) {
        Map<EntityType<?>, Integer> counts = new HashMap<>();
        for (LivingEntity minion : minions) {
            counts.merge(minion.getType(), 1, Integer::sum);
        }

        return counts;
    }

    @Nullable
    private EntityType<? extends Mob> pickMinionType(RandomSource rand, Map<EntityType<?>, Integer> counts) {
        int totalWeight = 0;
        for (MinionPoolEntry entry : MINION_POOL) {
            if (counts.getOrDefault(entry.type().get(), 0) < entry.maxCount()) {
                totalWeight += entry.weight();
            }
        }

        if (totalWeight <= 0) return null;

        int roll = rand.nextInt(totalWeight);
        for (MinionPoolEntry entry : MINION_POOL) {
            EntityType<? extends Mob> type = entry.type().get();
            if (counts.getOrDefault(type, 0) < entry.maxCount()) {
                if (roll < entry.weight()) {
                    return type;
                }

                roll -= entry.weight();
            }
        }

        return null;
    }

    public boolean canSummonMoreMinions() {
        List<LivingEntity> nearby = getNearbyMinions();
        if (nearby.size() >= maxSummons) return false;
        return pickMinionType(this.getRandom(), countMinionsByType(nearby)) != null;
    }

    public void startSummoning() {
        this.summonTicks = 0;
        this.entityData.set(IS_SUMMONING, true);
        this.summoning = true;
        this.triggerAnim("AttackController", "summon_start");
        this.getNavigation().stop();
        this.setAggressive(false);
    }

    public void summonTick(ServerLevel serverLevel) {
        summonTicks++;
        if (summonTicks >= firstWaveTick && summonTicks <= summoningDuration - 20 && (summonTicks - firstWaveTick) % waveInterval == 0) {
            List<LivingEntity> nearby = getNearbyMinions();
            int remainingSlots = maxSummons - nearby.size();
            int waveCount = Math.min(3 + serverLevel.getRandom().nextInt(2), remainingSlots);

            Map<EntityType<?>, Integer> counts = countMinionsByType(nearby);
            for (int i = 0; i < waveCount; i++) {
                EntityType<? extends Mob> type = pickMinionType(serverLevel.getRandom(), counts);
                if (type == null) break;
                if (spawnMinion(type, serverLevel, this.blockPosition(), this.getTarget())) {
                    counts.merge(type, 1, Integer::sum);
                }
            }
        }

        if (summonTicks >= summoningDuration) {
            stopSummoning();
        }
    }

    private boolean spawnMinion(EntityType<? extends Mob> pEntityType, ServerLevel pLevel, BlockPos pPos, @Nullable LivingEntity target) {
        RandomSource rand = pLevel.getRandom();
        for (int tries = 0; tries < 10; tries++) {
            double x = (double)pPos.getX() + (rand.nextDouble() - rand.nextDouble()) * 6;
            double y = pPos.getY() + rand.nextInt(0, 3);
            double z = (double)pPos.getZ() + (rand.nextDouble() - rand.nextDouble()) * 6;
            if (pLevel.noCollision(null, pEntityType.getAABB(x, y, z))) {
                Mob minion = pEntityType.create(pLevel);
                if (minion == null) continue;

                minion.moveTo(x, y, z, rand.nextFloat() * 360.0F, 0.0F);
                minion.finalizeSpawn(pLevel, pLevel.getCurrentDifficultyAt(minion.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
                minion.getPersistentData().putBoolean(MINION_TAG, true);
                if (minion instanceof Piglin piglin) {
                    configurePiglinMinion(piglin, target);
                } else if (target != null && target.isAlive()) {
                    minion.setTarget(target);
                }

                pLevel.addFreshEntity(minion);
                return true;
            }
        }

        return false;
    }

    private void configurePiglinMinion(Piglin piglin, @Nullable LivingEntity target) {
        piglin.setBaby(false);
        piglin.setImmuneToZombification(true);
        piglin.setCanPickUpLoot(false);
        piglin.getBrain().setMemoryWithExpiry(MemoryModuleType.ADMIRING_DISABLED, true, 24000L);
        if (target != null && target.isAlive()) {
            piglin.setTarget(target);
            piglin.getBrain().setMemoryWithExpiry(MemoryModuleType.ANGRY_AT, target.getUUID(), 24000L);
            piglin.getBrain().setMemory(MemoryModuleType.ATTACK_TARGET, target);
        }
    }

    public void stopSummoning(){
        this.triggerAnim("AttackController", "summon_end");
        this.summoning = false;
        this.entityData.set(IS_SUMMONING, false);
        this.summonTicks = 0;
    }

    @Override
    public boolean isNoAi(){
        return super.isNoAi() || this.isStunned || !this.hasSpawned() || animationTicks > 0;
    }

    @Override
    public void die(DamageSource pDamageSource){
        bossEvent.setAboutToDie(true);
        super.die(pDamageSource);
    }

    @Override
    public int getMaxFallDistance() {
        return 12;
    }

    @Override
    public double getVisibilityPercent(Entity entityIn) {
        return 1.0D;
    }

    @Override
    public void registerControllers(final AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "SpawnController", 0, state -> {
            if (!this.hasSpawned()){
                return state.setAndContinue(SPAWN);
            }

            return PlayState.STOP;
        })
        .setCustomInstructionKeyframeHandler((e) -> {
            String data = e.getKeyframeData().getInstructions();
            if(data.equals("spawned;")){
                Player player = ClientUtils.getClientPlayer();

                ParticleBuilder.create(TridotParticles.WISP)
                .setHasPhysics(false)
                .randomVelocity(1, 0, 1)
                .setLifetime(30)
                .setScaleData(GenericParticleData.create(1.55f, 0).build())
                .setColorData(ColorParticleData.create(Pal.lightishGray, Col.white).build())
                .repeat(player.level(), this.getBlockX(), this.getBlockY(), this.getBlockZ(), 64);

                BlockParticleOptions options = getBlockParticleOptions();
                ParticleBuilder.create(options)
                .setRenderType(TridotRenderTypes.TRANSLUCENT_BLOCK_PARTICLE)
                .setSpinData(SpinParticleData.create().randomOffset().randomSpin(0.15f).build())
                .setScaleData(GenericParticleData.create(0.65f, 0).build())
                .setSpriteData(SpriteParticleData.CRUMBS_RANDOM)
                .setLifetime(50)
                .randomVelocity(0.345, 0.85f, 0.345)
                .randomOffset(0.045, 0.045)
                .setGravity(0.75f)
                .repeat(player.level(), this.getBlockX(), this.getBlockY(), this.getBlockZ(), 128);

                player.playSound(SoundEvents.ZOMBIE_BREAK_WOODEN_DOOR, 0.5f, 0.75f);
                ScreenshakeHandler.add(new PositionedScreenshakeInstance(10, Pos3.init(this.getBlockX(), this.getBlockY(), this.getBlockZ()), 0, 15).intensity(1.25f).interp(Interp.bounce));
            }
        }));

        controllers.add(new AnimationController<>(this, "AnimationController", 15, this::animationController));
        controllers.add(new AnimationController<>(this, "AttackController", 5, state -> PlayState.STOP)
        .triggerableAnim("triple_sweep", ATTACK_1)
        .triggerableAnim("sweep", ATTACK_2)
        .triggerableAnim("pierce", ATTACK_3)
        .triggerableAnim("rush_prepare", RUSH_PREPARE)
        .triggerableAnim("rush_bash", RUSH_BASH)
        .triggerableAnim("rush_ram", RUSH_RAM)
        .triggerableAnim("rush_stun_begin", RUSH_STUN_BEGIN)
        .triggerableAnim("summon_start", SUMMON_START)
        .triggerableAnim("summon_hold", SUMMON_HOLD)
        .triggerableAnim("summon_end", SUMMON_END)
        .triggerableAnim("stun_end", STUN_END)
        );

        controllers.add(new AnimationController<>(this, "StatusController", state -> {
            if(isStunned) {
                return state.setAndContinue(STUN_LOOP);
            }

            if (state.getController().getCurrentRawAnimation() == STUN_END) {
                return state.setAndContinue(STUN_END);
            }

            return PlayState.STOP;
        })
        .triggerableAnim("stun_end", STUN_END).receiveTriggeredAnimations()
        );
    }

    @OnlyIn(Dist.CLIENT)
    private BlockParticleOptions getBlockParticleOptions(){
        return new BlockParticleOptions(TridotParticles.BLOCK.get(), this.level().getBlockState(this.blockPosition().below()));
    }

    public void setStunned(int duration) {
        this.stunTicks = duration;
        this.isStunned = true;
        this.entityData.set(IS_STUNNED, true);
        this.level().broadcastEntityEvent(this, (byte)90);
        this.addEffect(new MobEffectInstance(EffectsRegistry.STUN.get(), duration, 0));
    }

    @Override
    public boolean isEffectiveAi(){
        return super.isEffectiveAi() || !this.hasSpawned() || animationTicks > 0;
    }

    @Override
    protected boolean isImmobile(){
        return super.isImmobile() || isStunned || summoning || !this.hasSpawned() || animationTicks > 0;
    }

    public boolean isPhaseAnimating() {
        return animationTicks > 0;
    }

    public void performSweepStrike(float range, SoundEvent sound) {
        this.level().playSound(null, this.blockPosition(), sound, SoundSource.HOSTILE, 1.0F, 1.0F);
        LivingEntity target = this.getTarget();
        if (target != null && target.isAlive() && isWithinMeleeAttackRange(target, range)) {
            this.swing(InteractionHand.MAIN_HAND);
            this.doHurtTarget(target);
        }
    }

    public void performPierceStrike(float range, SoundEvent sound) {
        Vec3 mobPosition = this.position();
        float distance = 2.5f;
        Vec3 leapVector;
        if (this.getTarget() != null) {
            Vec3 delta = this.getTarget().position().subtract(mobPosition);
            leapVector = delta.lengthSqr() > 1.0E-6D ? delta.normalize().scale(distance) : this.getViewVector(0.0F).scale(distance);
        } else {
            leapVector = this.getViewVector(0.0F).scale(distance);
        }

        this.setDeltaMovement(this.getDeltaMovement().add(leapVector));
        this.hurtMarked = true;
        this.hasImpulse = true;
        performSweepStrike(range, sound);
    }

    public double getMeleeAttackRangeSqr(LivingEntity pEntity, float range) {
        return this.getBbWidth() * range * this.getBbWidth() * range + pEntity.getBbWidth();
    }

    public boolean isWithinMeleeAttackRange(LivingEntity pEntity, float range) {
        double d0 = this.getPerceivedTargetDistanceSquareForMeleeAttack(pEntity);
        return d0 <= this.getMeleeAttackRangeSqr(pEntity, range);
    }

    protected <E extends Firron> PlayState animationController(final AnimationState<E> event){
        if(this.isStunned) return PlayState.STOP;
        if(this.summoning) return PlayState.STOP;
        if (!this.hasSpawned()) return PlayState.STOP;

        if(event.isMoving() && !event.isCurrentAnimation(RUSH_RAM)) {
            event.getController().setCustomInstructionKeyframeHandler((e) -> {
                String data = e.getKeyframeData().getInstructions();
                if(data.equals("step;")) {
                    ScreenshakeHandler.add(new PositionedScreenshakeInstance(5, Pos3.init(this.getBlockX(), this.getBlockY(), this.getBlockZ()), 0, 10).intensity(0.5f).interp(Interp.bounce));
                }
            });

            return event.setAndContinue(WALK_ANIM);
        } else if (!event.isMoving()){
            return event.setAndContinue(IDLE_ANIM);
        }

        return PlayState.STOP;
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.geoCache;
    }

    public void initAttacks() {
        this.selector.addAttack(new RushAttack(this, 0, rushDuration, 400));
        this.selector.addAttack(new SummonAttack(this, 0, summoningDuration, 400));
        this.selector.addAttack(new SweepAttack(this,  6,1, 0, 60, 20));
        this.selector.addAttack(new PiercingDashAttack(this,  8,1, 0, 40, 60));
        this.selector.addAttack(new TripleSweepAttack(this, 6, 1, 0, 60, 40));
    }

    @Override
    public void handleEntityEvent(byte pId){
        switch(pId) {
            case 90: {
                this.isStunned = true;
                break;
            }

            case 91: {
                this.isStunned = false;
                this.triggerAnim("StatusController", "stun_end");
                this.triggerAnim("AttackController", "stun_end");
                break;
            }

            case 92: {
                this.rushing = true;
                this.triggerAnim("AttackController", "rush_prepare");
                break;
            }

            case 93: {
                this.rushing = false;
                break;
            }

            default: super.handleEntityEvent(pId);
        }
    }

    public void aiStep(){
        this.tickSystem();
        super.aiStep();
        if(this.level().getServer() != null && !this.hasSpawned()) {
            this.serverAiStep();
        }

        var effect = EffectsRegistry.STUN.get();
        if(this.hasEffect(effect) && stunTicks == 0 && !this.level().isClientSide()) {
            this.level().broadcastEntityEvent(this, (byte)90);
            this.stunTicks = this.getEffect(effect).getDuration();
            this.isStunned = true;
            this.entityData.set(IS_STUNNED, true);
        }

        if (!this.level().isClientSide() && stunTicks > 0) {
            if(--stunTicks <= 0) {
                this.isStunned = false;
                this.entityData.set(IS_STUNNED, false);
                this.level().broadcastEntityEvent(this, (byte)91);
            }
        }
    }

    @Override
    protected float nextStep(){
        return this.moveDist + 0.55F;
    }

    public boolean canSpawnSprintParticle() {
        return this.getDeltaMovement().horizontalDistanceSqr() > (double)2.5000003E-7F && this.random.nextInt(5) == 0;
    }

    public void addAdditionalSaveData(CompoundTag pCompound){
        super.addAdditionalSaveData(pCompound);
        this.writeAttackInfo(pCompound);
        this.saveBossData(pCompound);
        pCompound.putBoolean("HasSpawned", this.hasSpawned());
        pCompound.putInt("SpawnTicks", this.getSpawnAnimationTicks());
        pCompound.putInt("AnimationTicks", this.animationTicks);
        pCompound.putInt("StunTicks", this.stunTicks);
        pCompound.putBoolean("IsStunned", this.isStunned);
        pCompound.putBoolean("Rushing", this.rushing);
        pCompound.putBoolean("IsSummoning", this.summoning);
        pCompound.putInt("RushPrepareTicks", this.rushPrepareTicks);
        pCompound.putInt("RushTicks", this.rushTicks);
        pCompound.putInt("SummoningTicks", this.summonTicks);
        pCompound.putBoolean("BossInitialized", this.bossInitialized);
        if (this.currentPhase instanceof BossPhase bossPhase) {
            pCompound.putBoolean("PhaseTransitioned", bossPhase.playedSound);
        }

        if (this.rushDirection != null) {
            pCompound.putDouble("RushDirX", this.rushDirection.x);
            pCompound.putDouble("RushDirY", this.rushDirection.y);
            pCompound.putDouble("RushDirZ", this.rushDirection.z);
        }
    }

    public void readAdditionalSaveData(CompoundTag pCompound){
        super.readAdditionalSaveData(pCompound);
        this.readAttackInfo(pCompound);
        this.readBossData(pCompound);
        if(pCompound.contains("HasSpawned")){
            this.setSpawned(pCompound.getBoolean("HasSpawned"));
        } else {
            this.setSpawned(true);
        }

        if(pCompound.contains("SpawnTicks")){
            this.setSpawnAnimationTicks(pCompound.getInt("SpawnTicks"));
        }

        this.animationTicks = pCompound.getInt("AnimationTicks");
        this.stunTicks = pCompound.getInt("StunTicks");
        this.isStunned = pCompound.getBoolean("IsStunned");
        this.summoning = pCompound.getBoolean("IsSummoning");
        this.entityData.set(IS_STUNNED, this.isStunned);
        this.entityData.set(IS_SUMMONING, this.summoning);
        this.rushPrepareTicks = pCompound.getInt("RushPrepareTicks");
        this.rushTicks = pCompound.getInt("RushTicks");
        this.summonTicks = pCompound.getInt("SummoningTicks");
        if (pCompound.contains("RushDirX") && pCompound.contains("RushDirY") && pCompound.contains("RushDirZ")) {
            this.rushDirection = new Vec3(pCompound.getDouble("RushDirX"), pCompound.getDouble("RushDirY"), pCompound.getDouble("RushDirZ"));
        } else {
            this.rushDirection = null;
        }

        this.rushing = pCompound.getBoolean("Rushing") && this.rushDirection != null;
        this.entityData.set(IS_RUSHING, this.rushing);
        boolean phaseTransitioned = pCompound.getBoolean("PhaseTransitioned");
        if (this.currentPhase instanceof BossPhase bossPhase) {
            bossPhase.playedSound = phaseTransitioned;
        }

        this.entityData.set(PHASE_TRANSITIONED, phaseTransitioned);
        if (phaseTransitioned && !this.level().isClientSide()) {
            amplifyStats();
        }

        if (pCompound.contains("BossInitialized")) {
            this.bossInitialized = pCompound.getBoolean("BossInitialized");
        } else {
            this.bossInitialized = pCompound.contains("NearbyPlayers") || this.getPersistentData().getBoolean("NearbyPlayerHealthBonus");
        }

        if(this.hasCustomName()){
            this.bossEvent.setName(this.getDisplayName());
        }
    }

    public void setCustomName(@Nullable Component pName){
        super.setCustomName(pName);
        this.bossEvent.setName(this.getDisplayName());
    }

    public void startSeenByPlayer(ServerPlayer pPlayer){
        super.startSeenByPlayer(pPlayer);
        this.bossEvent.addPlayer(pPlayer);
    }

    public void stopSeenByPlayer(ServerPlayer pPlayer){
        super.stopSeenByPlayer(pPlayer);
        this.bossEvent.removePlayer(pPlayer);
    }

    protected void customServerAiStep(){
        super.customServerAiStep();
        this.bossEvent.setHealth(this.getHealth(), this.getMaxHealth());
    }

    @Override
    protected boolean canRide(Entity pVehicle){
        return false;
    }

    public boolean isIgnoringBlockTriggers(){
        return true;
    }

    public @NotNull PushReaction getPistonPushReaction(){
        return PushReaction.IGNORE;
    }

    @Override
    public boolean isPushedByFluid(){
        return false;
    }

    @Override
    public boolean canBreatheUnderwater(){
        return true;
    }

    public float getWalkTargetValue(BlockPos pPos, LevelReader pLevel) {
        return 0.0F;
    }

    protected void doPush(@NotNull Entity pEntity){
    }

    @Override
    public void knockback(double strength, double x, double z){
    }

    @Override
    public boolean isAlliedTo(Entity pEntity){
        return super.isAlliedTo(pEntity) || pEntity instanceof Allied || pEntity.getPersistentData().getBoolean(MINION_TAG);
    }

    public boolean canAttack(LivingEntity pTarget){
        return super.canAttack(pTarget) && !isAlliedTo(pTarget);
    }

    @Override
    public boolean isInvulnerableTo(DamageSource pSource){
        return super.isInvulnerableTo(pSource) && (animationTicks > 0 || pSource.getEntity() instanceof Allied || !this.hasSpawned());
    }

    @Override
    public boolean hurt(DamageSource source, float amount){
        if (source.getEntity() != null && source.getEntity().getPersistentData().getBoolean(MINION_TAG)) {
            return false;
        }
        if(source.getDirectEntity() instanceof Player player){
            UUID playerUUID = player.getUUID();
            getDamageMap().put(playerUUID, getDamageMap().getOrDefault(playerUUID, 0.0f) + amount);
        }

        return super.hurt(source, amount);
    }

    @Override
    protected void registerGoals(){
        super.registerGoals();
        this.goalSelector.addGoal(0, new SpawnAnimationGoal(this));
        this.goalSelector.addGoal(1, new ExecuteAttackGoal(this));
        this.goalSelector.addGoal(2, new MoveTowardsTargetGoal(this, 1.0D, 20));
        this.goalSelector.addGoal(5, new RandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, LivingEntity.class, 12));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true));
        this.targetSelector.addGoal(2, new HurtByTargetGoal(this).setAlertOthers());
    }

    @Override
    public AttackSelector getAttackSelector(){
        return selector;
    }

    @Override
    public AttackInstance getActiveAttack(){
        return currentAttack;
    }

    @Override
    public void setActiveAttack(AttackInstance attackInstance){
        currentAttack = attackInstance;
    }

    public void onAddedToWorld() {
        super.onAddedToWorld();
        if (!this.level().isClientSide && !this.bossInitialized) {
            getNearbyPlayers().clear();
            initializeNearbyPlayers(this.level(), this);
            applyBonusHealth(this);
            this.bossInitialized = true;
        }
    }

    @Override
    public List<UUID> getNearbyPlayers(){
        return nearbyPlayers;
    }

    public boolean isPushable(){
        return false;
    }

    @Override
    public Map<UUID, Float> getDamageMap(){
        return damageMap;
    }

    @Nullable
    public ItemEntity spawnAtLocation(ItemStack stack, float offsetY){
        if(stack.isEmpty() || this.level().isClientSide) return null;
        initializeLoot(this.level(), stack, this.getOnPos().above(), offsetY);
        return null;
    }

    public class FirronLookControl extends LookControl{
        public FirronLookControl(Firron pMob){
            super(pMob);
        }

        /**
         * Updates look
         */
        public void tick() {
            if (!Firron.this.isStunned && !Firron.this.summoning && Firron.this.hasSpawned()) {
                super.tick();
            }
        }
    }

    @Override
    public boolean hasSpawned() {
        return this.entityData.get(HAS_SPAWNED);
    }

    @Override
    public void setSpawned(boolean spawned) {
        this.entityData.set(HAS_SPAWNED, spawned);
    }

    @Override
    public int getSpawnAnimationTicks() {
        return this.entityData.get(SPAWN_TICKS);
    }

    @Override
    public void setSpawnAnimationTicks(int ticks) {
        this.entityData.set(SPAWN_TICKS, ticks);
    }

    @Override
    public int getMaxSpawnAnimationTicks() {
        return 120;
    }

    @Override
    public boolean shouldPlayCutscene() {
        return true;
    }

    @Override
    public void playSpawnCutscene() {
        if(this.level().isClientSide()){
            DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> this::playCutscene);
        }
    }

    @OnlyIn(Dist.CLIENT)
    private void playCutscene() {
        if(!this.hasSpawned() && !CutsceneManager.active){
            this.lookAt(Anchor.EYES, Valoria.proxy.getPlayer().position().add(0, 2, 0));
            Seq<CutsceneNode> nodes = Seq.with();
            Vec3 tablePos = this.position();
            Vec3 playerPos = Valoria.proxy.getPlayer().position().add(0, 2, 0);
            Vec3 targetFacePos = this.position().add(0, 2, 0);

            Vec3 forward = playerPos.subtract(targetFacePos).normalize();
            Vec3 flatForward = new Vec3(forward.x, 0, forward.z).normalize();

            Vec3 right = new Vec3(-flatForward.z, 0, flatForward.x).normalize();
            double distanceInFront = 3.5;
            Vec3 cameraFrontPos = targetFacePos.add(flatForward.scale(distanceInFront));

            Vec3 end = cameraFrontPos
            .add(right.scale(3))
            .add(0, -2, 0)
            .add(flatForward.scale(5));

            Vec3 approachPos = cameraFrontPos
            .add(right.scale(3))
            .add(0, -1.5, 0)
            .add(flatForward.scale(3));

            Vec3 mid = cameraFrontPos
            .add(right.scale(-3))
            .add(0, 4, 0)
            .add(flatForward.scale(-3));

            nodes.add(new CutsceneNode(approachPos, Interp.smooth, 15)
            .yawToTarget(tablePos)
            .pitch(-60)
            .setFov(60)
            .fade(0.0f, 10)
            .playSound(SoundEvents.PORTAL_TRIGGER, 0.25f, 1.3f)
            );

            nodes.add(new CutsceneNode(mid, Interp.pow5, 35)
            .yawToTarget(targetFacePos)
            .pitchToTarget(targetFacePos)
            .setFov(90)
            );

            nodes.add(new CutsceneNode(end, Interp.smooth, 15)
            .yawToTarget(tablePos)
            .pitchToTarget(tablePos)
            .setFov(75)
            .playSound(SoundEvents.WARDEN_HEARTBEAT, 1.5f, 0.8f)
            );

            nodes.add(new CutsceneNode(end, Interp.smooth, 50)
            .yawToTarget(tablePos)
            .pitchToTarget(tablePos)
            .setFov(60)

            .playSound(SoundEvents.WARDEN_ROAR, 2.0f, 0.8f)
            .addScreenShake(new ScreenshakeInstance(30).intensity(1.5f).interp(Interp.sine))
            .fadeOut(1.0f, 25)
            );

            CutsceneManager.start(nodes);
        }
    }
}