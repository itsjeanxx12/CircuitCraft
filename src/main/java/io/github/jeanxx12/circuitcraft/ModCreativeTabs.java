package io.github.jeanxx12.circuitcraft;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class ModCreativeTabs {
    public static final CreativeModeTab CIRCUITCRAFT_TAB = FabricCreativeModeTab.builder().
            title(Component.literal("CircuitCraft"))
            .icon(() -> new ItemStack(ModItems.TAB_ICON))
            .displayItems((parameters,output) -> {
                output.accept(ModBlocks.AND_GATE);
                output.accept(ModBlocks.OR_GATE);
                output.accept(ModBlocks.NOT_GATE);
                output.accept(ModBlocks.NAND_GATE);
                output.accept(ModBlocks.NOR_GATE);
                output.accept(ModBlocks.XOR_GATE);
                output.accept(ModBlocks.XNOR_GATE);
            })
            .build();
    public static void initialize(){
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, Identifier.fromNamespaceAndPath(CircuitCraft.MOD_ID, "circuitcraft_tab"), CIRCUITCRAFT_TAB);
    }

}
