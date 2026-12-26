package com.idark.valoria.core.recipe;

import com.mojang.datafixers.util.*;
import com.mojang.serialization.*;
import net.minecraft.network.*;
import net.minecraft.network.codec.*;
import net.minecraft.world.item.crafting.*;
import net.neoforged.neoforge.common.crafting.*;

public class RecipeData{
    public static final Codec<Pair<Ingredient, RecipeData>> PAIR_CODEC = SizedIngredient.NESTED_CODEC.xmap(
        sized -> Pair.of(sized.ingredient(), new RecipeData(sized.count())),
        pair -> new SizedIngredient(pair.getFirst(), pair.getSecond().count)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, Pair<Ingredient, RecipeData>> PAIR_STREAM_CODEC = SizedIngredient.STREAM_CODEC.map(
        sized -> Pair.of(sized.ingredient(), new RecipeData(sized.count())),
        pair -> new SizedIngredient(pair.getFirst(), pair.getSecond().count)
    );

    public final int count;
    public int current;
    public boolean isEnough;

    public RecipeData(int count, int current, boolean isEnough){
        this.count = count;
        this.current = current;
        this.isEnough = isEnough;
    }

    public RecipeData(int count){
        this.count = count;
        this.current = 0;
        this.isEnough = false;
    }

    public void setCurrent(int value){
        current = value;
    }

    public void setEnough(boolean value){
        isEnough = value;
    }
}