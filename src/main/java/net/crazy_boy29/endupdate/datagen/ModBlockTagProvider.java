package net.crazy_boy29.endupdate.datagen;

import net.crazy_boy29.endupdate.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.block.Block;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BlockTags;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends FabricTagProvider.BlockTagProvider {
    public ModBlockTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {
        getOrCreateTagBuilder(BlockTags.PICKAXE_MINEABLE)
                .add(ModBlocks.CRACKED_ENDSTONE)
                .add(ModBlocks.END_GRASS_BLOCK)
                .add(ModBlocks.ENDSLATE)
                .add(ModBlocks.ENDSTONE_PILLAR)
                .add(ModBlocks.END_SOIL_BRICKS)
                .add(ModBlocks.SMOOTH_ENDSTONE)
                .add(ModBlocks.END_SOIL_BRICKS_WALL)
                .add(ModBlocks.END_SOIL_BRICKS_SLAB)
                .add(ModBlocks.END_SOIL_BRICKS_STAIRS)

        ;

        getOrCreateTagBuilder(BlockTags.SMALL_FLOWERS).add(ModBlocks.END_GRASS);
        getOrCreateTagBuilder(BlockTags.TALL_FLOWERS).add(ModBlocks.TALL_END_GRASS);

        getOrCreateTagBuilder(BlockTags.WALLS).add(ModBlocks.END_SOIL_BRICKS_WALL);

        getOrCreateTagBuilder(BlockTags.LOGS_THAT_BURN)
                .add(ModBlocks.CHORUS_LOG)
                .add(ModBlocks.STRIPPED_CHORUS_LOG)
                .add(ModBlocks.CHORUS_WOOD)
                .add(ModBlocks.STRIPPED_CHORUS_WOOD)

                ;

    }
}
