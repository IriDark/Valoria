package com.idark.valoria.registries.item.types.curio.charm;

import com.google.common.collect.*;
import com.idark.valoria.*;
import com.idark.valoria.registries.*;
import com.idark.valoria.registries.item.types.curio.*;
import net.minecraft.core.*;
import net.minecraft.resources.*;
import net.minecraft.world.entity.ai.attributes.*;
import net.minecraft.world.item.*;
import top.theillusivec4.curios.api.*;

public class NihilityHeartItem extends ValoriaCurioItem {
    public NihilityHeartItem(Properties properties) {
        super(properties);
    }

    @Override
    public Multimap<Holder<Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, ResourceLocation id, ItemStack stack) {
        Multimap<Holder<Attribute>, AttributeModifier> atts = LinkedHashMultimap.create();
        atts.put(AttributeReg.NIHILITY_RESILIENCE, new AttributeModifier(Valoria.loc("nihility_heart_resilience"), 3.0D, AttributeModifier.Operation.ADD_VALUE));
        atts.put(AttributeReg.NIHILITY_RESISTANCE, new AttributeModifier(Valoria.loc("nihility_heart_resistance"), 10.0D, AttributeModifier.Operation.ADD_VALUE));
        return atts;
    }
}
