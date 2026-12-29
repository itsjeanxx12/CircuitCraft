package io.github.jeanxx12.circuitcraft.datagen;

import io.github.jeanxx12.circuitcraft.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.level.storage.loot.LootTable;

import java.util.concurrent.CompletableFuture;

public class CCLootTableProvider extends FabricBlockLootSubProvider {
    protected CCLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    @Override
    public void generate() {
        dropSelf(ModBlocks.AND_GATE);
        dropSelf(ModBlocks.OR_GATE);
        dropSelf(ModBlocks.NOT_GATE);
        dropSelf(ModBlocks.NAND_GATE);
        dropSelf(ModBlocks.NOR_GATE);
        dropSelf(ModBlocks.XOR_GATE);
        dropSelf(ModBlocks.XNOR_GATE);
    }
}
