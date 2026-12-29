package io.github.jeanxx12.circuitcraft;

import io.github.jeanxx12.circuitcraft.blocks.*;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;

import static io.github.jeanxx12.circuitcraft.CircuitCraft.MOD_ID;

public class ModBlocks {
    public static void initialize(){
    }
    public static final Block AND_GATE = registerBlock("and_gate",
            properties -> new AndGateBlock(properties.sound(SoundType.STONE)
                    .strength(1.5f)
                    .requiresCorrectToolForDrops()));
    public static final Block OR_GATE = registerBlock("or_gate",
            properties -> new OrGateBlock(properties.sound(SoundType.STONE)
                    .strength(1.5f)
                    .requiresCorrectToolForDrops()));
    public static final Block NOT_GATE = registerBlock("not_gate",
            properties -> new NotGateBlock(properties.sound(SoundType.STONE)
                    .strength(1.5f)
                    .requiresCorrectToolForDrops()));
    public static final Block NAND_GATE = registerBlock("nand_gate",
            properties -> new NandGateBlock(properties.sound(SoundType.STONE)
                    .strength(1.5f)
                    .requiresCorrectToolForDrops()));
    public static final Block NOR_GATE = registerBlock("nor_gate",
            properties -> new NorGateBlock(properties.sound(SoundType.STONE)
                    .strength(1.5f)
                    .requiresCorrectToolForDrops()));
    public static final Block XOR_GATE = registerBlock("xor_gate",
            properties -> new XorGateBlock(properties.sound(SoundType.STONE)
                    .strength(1.5f)
                    .requiresCorrectToolForDrops()));
    public static final Block XNOR_GATE = registerBlock("xnor_gate",
            properties -> new XnorGateBlock(properties.sound(SoundType.STONE)
                    .strength(1.5f)
                    .requiresCorrectToolForDrops()));


    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> factory) {
        ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MOD_ID, name));
        BlockBehaviour.Properties properties = BlockBehaviour.Properties.of().setId(key);
        Block block = factory.apply(properties);
        Registry.register(BuiltInRegistries.BLOCK,key,block);
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MOD_ID, name));
        Item.Properties itemProperties = new Item.Properties().setId(itemKey);
        BlockItem blockItem = new BlockItem(block,itemProperties);
        Registry.register(BuiltInRegistries.ITEM, itemKey, blockItem);
        return block;
    }
}
