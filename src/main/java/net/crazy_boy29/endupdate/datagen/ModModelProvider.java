package net.crazy_boy29.endupdate.datagen;

import net.crazy_boy29.endupdate.block.ModBlocks;
import net.crazy_boy29.endupdate.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.client.*;
import net.minecraft.item.ArmorItem;
import net.minecraft.util.Identifier;

import java.util.Optional;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.CRACKED_ENDSTONE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.END_SOIL);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PACKED_END_SOIL);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.ENDSLATE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.SMOOTH_ENDSTONE);
        blockStateModelGenerator.registerLantern(ModBlocks.END_LANTERN);
        blockStateModelGenerator.registerSingleton(ModBlocks.END_GRASS_BLOCK, TexturedModel.CUBE_BOTTOM_TOP);
        blockStateModelGenerator.registerAxisRotated(ModBlocks.ENDSTONE_PILLAR, TexturedModel.CUBE_COLUMN, TexturedModel.CUBE_COLUMN_HORIZONTAL);

        BlockStateModelGenerator.BlockTexturePool endSoilBricksPool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.END_SOIL_BRICKS);
        endSoilBricksPool.stairs(ModBlocks.END_SOIL_BRICKS_STAIRS);
        endSoilBricksPool.slab(ModBlocks.END_SOIL_BRICKS_SLAB);
        endSoilBricksPool.wall(ModBlocks.END_SOIL_BRICKS_WALL);

        blockStateModelGenerator.registerLog(ModBlocks.CHORUS_LOG).log(ModBlocks.CHORUS_LOG).wood(ModBlocks.CHORUS_WOOD);
        blockStateModelGenerator.registerLog(ModBlocks.STRIPPED_CHORUS_LOG).log(ModBlocks.STRIPPED_CHORUS_LOG).wood(ModBlocks.STRIPPED_CHORUS_WOOD);

        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.CHORUS_PLANKS);
        blockStateModelGenerator.registerSingleton(ModBlocks.CHORUS_LEAVES, TexturedModel.LEAVES);
        blockStateModelGenerator.registerTintableCross(ModBlocks.CHORUS_SAPLING, BlockStateModelGenerator.TintType.NOT_TINTED);

        blockStateModelGenerator.registerTintableCross(ModBlocks.END_GRASS, BlockStateModelGenerator.TintType.NOT_TINTED);
        blockStateModelGenerator.registerTintableCross(ModBlocks.TALL_END_GRASS, BlockStateModelGenerator.TintType.NOT_TINTED);


    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(ModItems.ENDERITE_AXE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.ENDERITE_INGOT, Models.HANDHELD);
        itemModelGenerator.register(ModItems.ENDERITE_SHOVEL, Models.HANDHELD);
        itemModelGenerator.register(ModItems.ENDERITE_HOE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.ENDERITE_SWORD, Models.HANDHELD);
        itemModelGenerator.register(ModItems.ENDERITE_PICKAXE, Models.HANDHELD);


        itemModelGenerator.registerArmor(((ArmorItem) ModItems.ENDERITE_BOOTS));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.ENDERITE_LEGGINGS));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.ENDERITE_CHESTPLATE));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.ENDERITE_HELMET));

        itemModelGenerator.register(ModItems.END_BRUTE_SPAWN_EGG,
                new Model(Optional.of(Identifier.of("item/template_spawn_egg")), Optional.empty()));
    }
}
