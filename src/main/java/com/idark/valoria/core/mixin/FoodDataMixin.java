package com.idark.valoria.core.mixin;

import com.idark.valoria.api.events.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.food.*;
import net.minecraftforge.common.*;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;

@Mixin(FoodData.class)
public class FoodDataMixin {
    @Redirect(
            method = "tick",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;heal(F)V")
    )
    private void valoria$postNaturalRegen(Player player, float amount) {
        NaturalRegenEvent event = new NaturalRegenEvent(player, (FoodData) (Object) this, amount);
        if (!MinecraftForge.EVENT_BUS.post(event) && event.getAmount() > 0.0F) {
            player.heal(event.getAmount());
        }
    }
}
