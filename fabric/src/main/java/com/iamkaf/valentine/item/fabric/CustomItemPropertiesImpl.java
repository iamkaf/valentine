// Item model properties are data driven from 1.21.4.
//? if >=1.21.4 {
package com.iamkaf.valentine.item.fabric;

import com.mojang.serialization.MapCodec;
//? if >=26.4 {
/*import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.Registry;
*///?} else {
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperties;
//?}
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperty;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;

public class CustomItemPropertiesImpl {
    public static void register(Item item, Identifier name,
            MapCodec<? extends RangeSelectItemModelProperty> property) {
        //? if >=26.4 {
        /*Registry.register(BuiltInClientRegistries.RANGE_SELECT_ITEM_MODEL_PROPERTY_TYPE, name, property);
        *///?} else {
        RangeSelectItemModelProperties.ID_MAPPER.put(name, property);
        //?}
    }
}
//?}
