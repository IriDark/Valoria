package com.idark.valoria.core.network.packets.particle;

import com.idark.valoria.*;
import com.idark.valoria.client.particle.*;
import com.idark.valoria.util.*;
import net.minecraft.network.*;
import net.minecraft.network.codec.*;
import net.minecraft.network.protocol.common.custom.*;
import net.minecraft.sounds.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.level.*;
import net.minecraft.world.phys.*;
import net.neoforged.neoforge.network.handling.*;
import pro.komaru.tridot.client.gfx.*;
import pro.komaru.tridot.client.gfx.particle.*;
import pro.komaru.tridot.client.gfx.particle.behavior.*;
import pro.komaru.tridot.client.gfx.particle.data.*;
import pro.komaru.tridot.client.render.*;
import pro.komaru.tridot.util.*;
import pro.komaru.tridot.util.math.*;

import java.util.*;
import java.util.concurrent.atomic.*;
import java.util.function.*;

public class SoulCollectParticlePacket implements CustomPacketPayload{
    public static final CustomPacketPayload.Type<SoulCollectParticlePacket> TYPE = new CustomPacketPayload.Type<>(Valoria.loc("soul_collect_particle_packet"));
    public static final StreamCodec<RegistryFriendlyByteBuf, SoulCollectParticlePacket> STREAM_CODEC = StreamCodec.of((buf, msg) -> msg.encode(buf), SoulCollectParticlePacket::decode);

    @Override
    public CustomPacketPayload.Type<? extends CustomPacketPayload> type(){
        return TYPE;
    }
    private final double posX, posY, posZ;
    private final UUID uuid;

    public SoulCollectParticlePacket(UUID uuid, double posX, double posY, double posZ){
        this.uuid = uuid;
        this.posX = posX;
        this.posY = posY;
        this.posZ = posZ;
    }

    public static SoulCollectParticlePacket decode(FriendlyByteBuf buf){
        return new SoulCollectParticlePacket(buf.readUUID(), buf.readDouble(), buf.readDouble(), buf.readDouble());
    }

    public static void handle(SoulCollectParticlePacket msg, IPayloadContext ctx){
        if(ctx.flow().isClientbound()){
            ctx.enqueueWork(() -> {
                Level level = Valoria.proxy.getLevel();
                if(level == null) return;

                Vec3 pos = new Vec3(msg.posX, msg.posY, msg.posZ);
                ParticleBuilder.create(TridotParticles.WISP)
                        .setRenderType(TridotRenderTypes.ADDITIVE_PARTICLE)
                        .setColorData(ColorParticleData.create(Pal.cyan, Pal.crystalBlue).build())
                        .setTransparencyData(GenericParticleData.create(0.5f, 0.0f).setEasing(Interp.sineOut).build())
                        .setScaleData(GenericParticleData.create(0.15f, 0.75f).setEasing(Interp.sineOut).build())
                        .setLifetime(14)
                        .disablePhysics()
                        .spawn(level, pos.x, pos.y, pos.z);

                int count = 8;
                int spinSign = Tmp.rnd.nextBoolean() ? 1 : -1;
                AtomicBoolean soundPlayed = new AtomicBoolean(false);
                for(int i = 0; i < count; i++){
                    boolean isMajor = i < 2;
                    double startAngle = (i / (double)count) * Math.PI * 2.0 + Tmp.rnd.nextDouble() * 0.45;
                    double vx = Math.cos(startAngle) * (isMajor ? 0.07 : 0.09 + Tmp.rnd.nextDouble() * 0.04);
                    double vy = (isMajor ? 0.16 : 0.12) + Tmp.rnd.nextDouble() * 0.07;
                    double vz = Math.sin(startAngle) * (isMajor ? 0.07 : 0.09 + Tmp.rnd.nextDouble() * 0.04);
                    int pullDelay = isMajor ? (10 + i * 2) : (6 + i + Tmp.rnd.nextInt(6));
                    int lifetime = 75 + (isMajor ? 10 : Tmp.rnd.nextInt(8));
                    float peakScale = isMajor ? (0.28f + Tmp.rnd.nextFloat() * 0.05f) : (0.14f + Tmp.rnd.nextFloat() * 0.07f);
                    int trailSize = isMajor ? 8 : (5 + Tmp.rnd.nextInt(3));
                    double swirlBase = isMajor ? (0.035 + Tmp.rnd.nextDouble() * 0.015) : (0.04 + Tmp.rnd.nextDouble() * 0.045);
                    double angularSpeed = isMajor ? 0.28 : (0.30 + Tmp.rnd.nextDouble() * 0.18);
                    double pullFactor = isMajor ? 0.72 : (0.65 + Tmp.rnd.nextDouble() * 0.25);

                    final Consumer<GenericParticle> soulMotion = p -> {
                        double age = p.getAge();
                        Vec3 pPos = p.getPosition();
                        if(age < pullDelay){
                            double rx = pPos.x - pos.x;
                            double rz = pPos.z - pos.z;
                            double r = Math.sqrt(rx * rx + rz * rz);
                            double vortexX = 0;
                            double vortexZ = 0;
                            if(r > 1e-4){
                                double tx = (-rz / r) * spinSign;
                                double tz = (rx / r) * spinSign;
                                double targetRadius = 0.35 + age * 0.03;
                                double radialPull = (targetRadius - r) * 0.14;
                                vortexX = tx * 0.08 + (rx / r) * radialPull;
                                vortexZ = tz * 0.08 + (rz / r) * radialPull;
                            }

                            p.setSpeed(p.getSpeed().scale(0.85).add(vortexX, 0.018, vortexZ));
                            return;
                        }

                        Player player = level.getPlayerByUUID(msg.uuid);
                        if(player == null) return;
                        Vec3 targetPos = player.position().add(0, player.getBbHeight() * 0.55, 0);
                        Vec3 toTarget = targetPos.subtract(pPos);
                        double dist = toTarget.length();
                        if(dist < 0.35){
                            ParticleBuilder.create(TridotParticles.SPARKLE)
                                    .setRenderType(TridotRenderTypes.ADDITIVE_PARTICLE)
                                    .setColorData(ColorParticleData.create(Col.white, Pal.cyan).build())
                                    .setTransparencyData(GenericParticleData.create(0.8f, 0.0f).build())
                                    .setScaleData(GenericParticleData.create(0.14f, 0.0f).setEasing(Interp.sineOut).build())
                                    .setLifetime(6)
                                    .disablePhysics()
                                    .spawn(level, pPos.x, pPos.y, pPos.z);

                            if(!soundPlayed.compareAndSet(false, true)){
                                level.playLocalSound(targetPos.x, targetPos.y, targetPos.z, SoundEvents.SOUL_ESCAPE.value(), SoundSource.PLAYERS, 0.45f, 1.3f + Tmp.rnd.nextFloat() * 0.2f, false);
                            }

                            p.remove();
                            return;
                        }

                        Vec3 dir = toTarget.scale(1.0 / dist);
                        Vec3 up = Math.abs(dir.y) > 0.9 ? new Vec3(1, 0, 0) : new Vec3(0, 1, 0);
                        Vec3 tangent = dir.cross(up).normalize();
                        Vec3 bitangent = dir.cross(tangent).normalize();

                        double tPull = age - pullDelay;
                        double angle = age * angularSpeed * spinSign + startAngle;
                        double swirlStrength = Math.min(1.0, dist / 2.2) * swirlBase;
                        Vec3 swirl = tangent.scale(Math.cos(angle) * swirlStrength).add(bitangent.scale(Math.sin(angle) * swirlStrength));

                        double ramp = Math.min(1.0, tPull / 4.0);
                        double pullStrength = (0.04 + Math.min(0.14, tPull * 0.005)) * pullFactor * ramp;
                        Vec3 newSpeed = p.getSpeed().scale(0.86).add(dir.scale(pullStrength)).add(swirl);
                        p.setSpeed(newSpeed);
                    };

                    ParticleBuilder.create(ParticleRegistry.SOUL_TRAIL)
                            .setRenderType(TridotRenderTypes.ADDITIVE_PARTICLE_TEXTURE)
                            .setSpriteData(SpriteParticleData.FIRST)
                            .setBehavior(
                                    TrailParticleBehavior.create()
                                            .setTrailSize(trailSize)
                                            .setWidthFunction(f -> 0.25f + 2.4f * (float)Math.pow(f, 0.85))
                                            .enableSecondColor()
                                            .setColorData(ColorParticleData.create(Col.white, Pal.cyan).build())
                                            .setTransparencyData(GenericParticleData.create(0.95f, 0.1f).setEasing(Interp.sineOut).build())
                                            .setHeadSegmentTexture(Valoria.loc("soul_trail"))
                                            .enableSided()
                                            .build()
                            )
                            .setColorData(ColorParticleData.create(Pal.crystalBlue, Pal.cyan).build())
                            .setTransparencyData(GenericParticleData.create(0.35f, 0.0f).setEasing(Interp.sineOut).build())
                            .setScaleData(GenericParticleData.create(0.08f, peakScale, 0.04f).setEasing(Interp.sineOut).build())
                            .addTickActor(soulMotion)
                            .setVelocity(vx, vy, vz)
                            .setLifetime(lifetime)
                            .disablePhysics()
                            .spawn(level, pos.x, pos.y, pos.z);
                }

            });
        }
    }

    public void encode(FriendlyByteBuf buf){
        buf.writeUUID(uuid);
        buf.writeDouble(posX);
        buf.writeDouble(posY);
        buf.writeDouble(posZ);
    }
}