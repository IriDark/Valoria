package com.idark.valoria.api.events;

import net.minecraft.world.entity.player.*;
import net.minecraft.world.food.*;
import net.neoforged.bus.api.*;
import net.neoforged.neoforge.event.entity.player.*;

/**
 * Fired when a player is about to receive natural health regeneration from {@link FoodData#tick(Player)}.
 * This event is {@link ICancellableEvent}.
 * If canceled, natural regeneration healing is skipped for that tick.
 */
public class NaturalRegenEvent extends PlayerEvent implements ICancellableEvent {
    private final FoodData foodData;
    private float amount;

    public NaturalRegenEvent(Player player, FoodData foodData, float amount) {
        super(player);
        this.foodData = foodData;
        this.amount = amount;
    }

    public FoodData getFoodData() {
        return this.foodData;
    }

    public float getAmount() {
        return this.amount;
    }

    public void setAmount(float amount) {
        this.amount = amount;
    }
}
