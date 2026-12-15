package com.idark.valoria.registries.item.types.curio.charm;

import com.google.common.collect.*;
import com.idark.valoria.registries.*;
import net.minecraft.world.entity.ai.attributes.*;
import net.minecraft.world.item.*;
import top.theillusivec4.curios.api.*;

import java.util.*;

public class ElementalHeartItem extends TimedMagmaImmunityItem {
    public ElementalHeartItem(int magmaImmunitySec, Properties properties) {
        super(magmaImmunitySec, properties);
    }

    @Override
    public Multimap<Attribute, AttributeModifier> getAttributeModifiers(SlotContext slotContext, UUID uuid, ItemStack stack) {
        Multimap<Attribute, AttributeModifier> atts = LinkedHashMultimap.create();
        atts.put(AttributeReg.NIHILITY_RESILIENCE.get(), new AttributeModifier(uuid, "Elemental heart nihility resilience", 3.0D, AttributeModifier.Operation.ADDITION));
        atts.put(AttributeReg.NIHILITY_RESISTANCE.get(), new AttributeModifier(new UUID(uuid.getMostSignificantBits() + 1L, uuid.getLeastSignificantBits()), "Elemental heart nihility resistance", 10.0D, AttributeModifier.Operation.ADDITION));
        return atts;
    }
}
