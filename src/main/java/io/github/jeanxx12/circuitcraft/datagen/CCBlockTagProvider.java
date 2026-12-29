package io.github.jeanxx12.circuitcraft.datagen;

import io.github.jeanxx12.circuitcraft.CircuitCraft;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;

import java.util.concurrent.CompletableFuture;

public class CCBlockTagProvider extends FabricTagsProvider.BlockTagsProvider {
    public CCBlockTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        this.builder(BlockTags.MINEABLE_WITH_PICKAXE).add(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(CircuitCraft.MOD_ID, "and_gate")))
                .add(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(CircuitCraft.MOD_ID,"not_gate")))
                .add(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(CircuitCraft.MOD_ID, "or_gate")))
        .add(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(CircuitCraft.MOD_ID,"nand_gate")))
        .add(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(CircuitCraft.MOD_ID, "nor_gate")))
        .add(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(CircuitCraft.MOD_ID, "xor_gate")))
                .add(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(CircuitCraft.MOD_ID, "xnor_gate")));
    }
}
