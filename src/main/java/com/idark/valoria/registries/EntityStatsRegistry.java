package com.idark.valoria.registries;

import com.idark.valoria.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.*;
import net.minecraft.world.entity.animal.*;
import net.minecraft.world.entity.monster.*;
import pro.komaru.tridot.api.entity.*;
import pro.komaru.tridot.util.*;

public class EntityStatsRegistry{
    public static final AttackRegistry MAGIC = new AttackRegistry(Valoria.ID, "magic");
    public static final AttackRegistry THROW = new AttackRegistry(Valoria.ID, "throw");
    public static final AttackRegistry HEAL = new AttackRegistry(Valoria.ID, "heal");
    public static final AttackRegistry SUMMON = new AttackRegistry(Valoria.ID, "summon");
    public static final AttackRegistry BLOCK = new AttackRegistry(Valoria.ID, "block");
    public static final AttackRegistry RADIAL = new AttackRegistry(Valoria.ID, "radial");
    public static final AttackRegistry JUMP = new AttackRegistry(Valoria.ID, "jump");
    public static final AttackRegistry MELEE = new AttackRegistry(Valoria.ID, "melee");

    public static AttributeSupplier HAUNTED_MERCHANT = register(40, 6).add(Attributes.FOLLOW_RANGE, 12).build();
    public static AttributeSupplier MANNEQUIN = register().add(Attributes.MAX_HEALTH, 1).add(Attributes.KNOCKBACK_RESISTANCE, 1).build();

    //bosses
    public static AttributeSupplier NECROMANCER = register(500, 5).build();
    public static AttributeSupplier DRYADOR = register(750, 4, 0.16).add(Attributes.FOLLOW_RANGE, 20).build();
    public static AttributeSupplier FIRRON = register(1500, 15, 0.25).add(Attributes.FOLLOW_RANGE, 20).add(Attributes.ARMOR, 10).add(Attributes.ARMOR_TOUGHNESS, 2).build();
    public static AttributeSupplier WICKED_CRYSTAL = register(2000, 0).build();

    //monsters - overworld
    public static AttributeSupplier GOBLIN = register(10, 2, 0.17).build();
    public static AttributeSupplier TROLL = register(25, 5).build();
    public static AttributeSupplier DRAUGR = register(30, 5).add(Attributes.ARMOR, 5).add(Attributes.ARMOR_TOUGHNESS, 2).add(Attributes.FOLLOW_RANGE, 20).build();
    public static AttributeSupplier SWAMP_WANDERER = register(20, 8).add(Attributes.KNOCKBACK_RESISTANCE, Tmp.rnd.nextDouble() * 0.05F).add(Attributes.SPAWN_REINFORCEMENTS_CHANCE, Tmp.rnd.nextDouble() * 0.25D + 0.5D).build();
    public static AttributeSupplier SCOURGE = register(35, 5, 0.15).add(Attributes.KNOCKBACK_RESISTANCE, Tmp.rnd.nextDouble() * 0.05F).add(Attributes.SPAWN_REINFORCEMENTS_CHANCE, Tmp.rnd.nextDouble() * 0.25D + 0.5D).build();
    public static AttributeSupplier ENT = register(50, 5, 0.15).add(Attributes.ARMOR, 5).add(Attributes.ARMOR_TOUGHNESS, 2).add(Attributes.KNOCKBACK_RESISTANCE, 0.5).build();
    public static AttributeSupplier NATURE_GOLEM = register(75, 5, 0.15).add(Attributes.ARMOR, 5).add(Attributes.ARMOR_TOUGHNESS, 2).add(Attributes.KNOCKBACK_RESISTANCE, 0.75).build();
    public static AttributeSupplier RIVER_GOLEM = register(75, 5, 0.15).add(Attributes.ARMOR, 5).add(Attributes.ARMOR_TOUGHNESS, 2).add(Attributes.KNOCKBACK_RESISTANCE, 0.75).build();
    public static AttributeSupplier MAGMATIC_GOLEM = register(125, 6, 0.15).add(Attributes.ARMOR, 5).add(Attributes.ARMOR_TOUGHNESS, 2).add(Attributes.KNOCKBACK_RESISTANCE, 0.75).build();
    public static AttributeSupplier SORCERER = register(15, 1.5).build();
    public static AttributeSupplier MAGGOT = register(5, 2).build();
    public static AttributeSupplier KING_CRAB = register(50, 5).add(Attributes.FOLLOW_RANGE, 20).build();

    //minions - overworld
    public static AttributeSupplier UNDEAD = registerFlying(8, 1, 0.85).add(Attributes.FOLLOW_RANGE, 8).build();
    public static AttributeSupplier PIXIE = registerFlying(10, 1, 0.85).add(Attributes.FOLLOW_RANGE, 8).build();

    //monsters - nether
    public static AttributeSupplier DEVIL = register(40, 1).add(Attributes.FOLLOW_RANGE, 18).build();
    public static AttributeSupplier IMP = register(30, 4, 0.25).add(Attributes.FOLLOW_RANGE, 24).build();
    public static AttributeSupplier WARMONGER = register(50, 6).add(Attributes.FOLLOW_RANGE, 16).build();
    public static AttributeSupplier WARPER = register(60, 3).add(Attributes.FOLLOW_RANGE, 20).build();

    //monsters - valoria
    public static AttributeSupplier SHADEWOOD_SPIDER = register(35, 4, 0.35).add(Attributes.FOLLOW_RANGE, 18).build();
    public static AttributeSupplier CORRUPTED_TROLL = register(35, 6).build();
    public static AttributeSupplier CORRUPTED = register(50, 8).add(Attributes.FOLLOW_RANGE, 18).build();
    public static AttributeSupplier WICKED_SCORPION = register(85, 4).add(Attributes.FOLLOW_RANGE, 15).build();
    public static AttributeSupplier SCORCHER = register(100, 6, 0.2).add(Attributes.ARMOR, 10).add(Attributes.ARMOR_TOUGHNESS, 5).add(Attributes.KNOCKBACK_RESISTANCE, 1).add(Attributes.FOLLOW_RANGE, 20).build();

    //animals - valoria
    public static AttributeSupplier SCAVENGER = register(25, 5).add(Attributes.FOLLOW_RANGE, 15).build();
    public static AttributeSupplier CORRUPTED_GAR = AbstractFish.createAttributes().add(Attributes.MAX_HEALTH, 8.0D).add(Attributes.ATTACK_DAMAGE, 3.0D).add(Attributes.FOLLOW_RANGE, 16.0D).build();

    //minions - valoria
    public static AttributeSupplier FLESH_SENTINEL = registerFlying(20, 4, 0.85).add(Attributes.FOLLOW_RANGE, 8).build();
    public static AttributeSupplier WICKED_SHIELD = registerFlying(25, 0, 0.85).build();
    public static AttributeSupplier CRYSTAL = registerFlying(35, 0, 0.85).build();
    public static AttributeSupplier SCORCHLING = register(5, 1, 0.18).add(Attributes.FOLLOW_RANGE, 16).build();

    public static AttributeSupplier.Builder register(){
        return Mob.createMobAttributes();
    }

    public static AttributeSupplier.Builder registerZombie(double health, double damage){
        return Zombie.createAttributes().add(Attributes.MAX_HEALTH, health).add(Attributes.ATTACK_DAMAGE, damage);
    }

    public static AttributeSupplier.Builder register(double health, double damage){
        return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, health).add(Attributes.ATTACK_DAMAGE, damage).add(Attributes.MOVEMENT_SPEED, 0.25);
    }

    public static AttributeSupplier.Builder register(double health, double damage, double speed){
        return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, health).add(Attributes.ATTACK_DAMAGE, damage).add(Attributes.MOVEMENT_SPEED, speed);
    }

    public static AttributeSupplier.Builder registerFlying(double health, double damage, double speed){
        return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, health).add(Attributes.ATTACK_DAMAGE, damage).add(Attributes.FLYING_SPEED, speed);
    }
}