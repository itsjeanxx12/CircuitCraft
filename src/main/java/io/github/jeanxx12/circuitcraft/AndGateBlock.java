package io.github.jeanxx12.circuitcraft;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;

import static io.github.jeanxx12.circuitcraft.CircuitCraft.MOD_ID;

public class AndGateBlock extends Block {
    public AndGateBlock(BlockBehaviour.Properties properties){
        super(properties);
    }

    public static final Block AND_GATE = registerBlock("and_gate",
            properties -> new AndGateBlock(properties.sound(SoundType.STONE)
                    .strength(1.5f)
                    .requiresCorrectToolForDrops()));

    private static Block registerBlock(String name, Function<Properties, Block> factory) {
        ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MOD_ID, name));
        BlockBehaviour.Properties properties = BlockBehaviour.Properties.of().setId(key);
        Block block = factory.apply(properties);
        Registry.register(BuiltInRegistries.BLOCK,key,block);
        return block;
    }
}
