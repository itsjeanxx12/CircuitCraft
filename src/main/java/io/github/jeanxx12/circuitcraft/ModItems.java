package io.github.jeanxx12.circuitcraft;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class ModItems {
    public static void initialize(){

    }
    public static final Item TAB_ICON = Registry.register(
            BuiltInRegistries.ITEM,
            Identifier.fromNamespaceAndPath(CircuitCraft.MOD_ID,"tab_icon" ),
            new Item(new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(CircuitCraft.MOD_ID, "tab_icon"))))
    );

}
