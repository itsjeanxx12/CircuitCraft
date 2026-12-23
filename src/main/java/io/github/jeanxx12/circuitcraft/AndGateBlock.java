package io.github.jeanxx12.circuitcraft;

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

public class AndGateBlock extends Block {
    public AndGateBlock(BlockBehaviour.Properties properties){
        super(properties);
    }
}