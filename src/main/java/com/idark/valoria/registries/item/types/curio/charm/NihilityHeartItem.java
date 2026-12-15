package com.idark.valoria.registries.item.types.curio.charm;

import com.google.common.collect.*;
import com.idark.valoria.registries.*;
import com.idark.valoria.registries.item.types.curio.*;
import net.minecraft.world.entity.ai.attributes.*;
import net.minecraft.world.item.*;
import top.theillusivec4.curios.api.*;

import java.util.*;

public class NihilityHeartItem extends ValoriaCurioItem {
    public NihilityHeartItem(Properties properties) {
        super(properties);
    }

    @Override
    public Multimap<Attribute, AttributeModifier> getAttributeModifiers(SlotContext slotContext, UUID uuid, ItemStack stack) {
        Multimap<Attribute, AttributeModifier> atts = LinkedHashMultimap.create();
        atts.put(AttributeReg.NIHILITY_RESILIENCE.get(), new AttributeModifier(uuid, "Nihility heart resilience", 3.0D, AttributeModifier.Operation.ADDITION));
        atts.put(AttributeReg.NIHILITY_RESISTANCE.get(), new AttributeModifier(
                new UUID(uuid.getMostSignificantBits() + 1L, uuid.getLeastSignificantBits()),
                "Nihility heart resistance", 10.0D, AttributeModifier.Operation.ADDITION));
        return atts;
    }
}
