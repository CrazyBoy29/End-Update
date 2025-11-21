package net.crazy_boy29.endupdate.datagen;

import net.crazy_boy29.endupdate.EndUpdate;
import net.crazy_boy29.endupdate.block.ModBlocks;
import net.crazy_boy29.endupdate.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.block.Blocks;
import net.minecraft.data.server.recipe.RecipeExporter;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.data.server.recipe.ShapelessRecipeJsonBuilder;
import net.minecraft.item.Items;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.Identifier;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void generate(RecipeExporter recipeExporter) {

        offerSmelting(recipeExporter, List.of(Blocks.END_STONE_BRICKS), RecipeCategory.MISC, ModBlocks.CRACKED_ENDSTONE, 0.25f, 200, "endstone");
        offerBlasting(recipeExporter, List.of(Blocks.END_STONE_BRICKS), RecipeCategory.MISC, ModBlocks.CRACKED_ENDSTONE, 0.25f, 100, "endstone");
        offerSmelting(recipeExporter, List.of(Blocks.END_STONE), RecipeCategory.MISC, ModBlocks.SMOOTH_ENDSTONE, 0.25f, 200, "endstone");
        offerBlasting(recipeExporter, List.of(Blocks.END_STONE), RecipeCategory.MISC, ModBlocks.SMOOTH_ENDSTONE, 0.25f, 100, "endstone");
        offerStonecuttingRecipe(recipeExporter, RecipeCategory.BUILDING_BLOCKS, ModBlocks.ENDSTONE_PILLAR, Blocks.END_STONE, 1);



        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.ENDERITE_AXE)
                .pattern("EE")
                .pattern("ES")
                .pattern(" S")
                .input('E', ModItems.ENDERITE_INGOT)
                .input('S', Items.STICK)
                .criterion(hasItem(ModItems.ENDERITE_INGOT), conditionsFromItem(ModItems.ENDERITE_INGOT))
                .offerTo(recipeExporter);
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.ENDERITE_AXE)
                .pattern("EE")
                .pattern("SE")
                .pattern("S ")
                .input('E', ModItems.ENDERITE_INGOT)
                .input('S', Items.STICK)
                .criterion(hasItem(ModItems.ENDERITE_INGOT), conditionsFromItem(ModItems.ENDERITE_INGOT))
                .offerTo(recipeExporter, Identifier.of(EndUpdate.MOD_ID, "enderite_axe_two"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.ENDERITE_PICKAXE)
                .pattern("EEE")
                .pattern(" S ")
                .pattern(" S ")
                .input('E', ModItems.ENDERITE_INGOT)
                .input('S', Items.STICK)
                .criterion(hasItem(ModItems.ENDERITE_INGOT), conditionsFromItem(ModItems.ENDERITE_INGOT))
                .offerTo(recipeExporter);
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.ENDERITE_HOE)
                .pattern("EE")
                .pattern(" S")
                .pattern(" S")
                .input('E', ModItems.ENDERITE_INGOT)
                .input('S', Items.STICK)
                .criterion(hasItem(ModItems.ENDERITE_INGOT), conditionsFromItem(ModItems.ENDERITE_INGOT))
                .offerTo(recipeExporter);
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.ENDERITE_HOE)
                .pattern("EE")
                .pattern("S ")
                .pattern("S ")
                .input('E', ModItems.ENDERITE_INGOT)
                .input('S', Items.STICK)
                .criterion(hasItem(ModItems.ENDERITE_INGOT), conditionsFromItem(ModItems.ENDERITE_INGOT))
                .offerTo(recipeExporter, Identifier.of(EndUpdate.MOD_ID, "enderite_hoe_two"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.ENDERITE_SWORD)
                .pattern("E")
                .pattern("E")
                .pattern("S")
                .input('E', ModItems.ENDERITE_INGOT)
                .input('S', Items.STICK)
                .criterion(hasItem(ModItems.ENDERITE_INGOT), conditionsFromItem(ModItems.ENDERITE_INGOT))
                .offerTo(recipeExporter);
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModBlocks.END_LANTERN)
                .pattern("III")
                .pattern("ICI")
                .pattern("III")
                .input('I', Items.IRON_NUGGET)
                .input('C', Items.CHORUS_FRUIT)
                .criterion(hasItem(Items.CHORUS_FRUIT), conditionsFromItem(Items.CHORUS_FRUIT))
                .offerTo(recipeExporter);
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModBlocks.END_SOIL_BRICKS, 4)
                .pattern("EE")
                .pattern("EE")
                .input('E', ModBlocks.PACKED_END_SOIL)
                .criterion(hasItem(ModBlocks.PACKED_END_SOIL), conditionsFromItem(ModBlocks.PACKED_END_SOIL))
                .offerTo(recipeExporter);
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModBlocks.ENDSTONE_PILLAR, 2)
                .pattern("E")
                .pattern("E")
                .input('E', Blocks.END_STONE)
                .criterion(hasItem(Blocks.END_STONE), conditionsFromItem(Blocks.END_STONE))
                .offerTo(recipeExporter);
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.ENDERITE_BOOTS)
                .pattern("E E")
                .pattern("E E")
                .input('E', ModItems.ENDERITE_INGOT)
                .criterion(hasItem(ModItems.ENDERITE_INGOT), conditionsFromItem(ModItems.ENDERITE_INGOT))
                .offerTo(recipeExporter);
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.ENDERITE_HELMET)
                .pattern("EEE")
                .pattern("E E")
                .input('E', ModItems.ENDERITE_INGOT)
                .criterion(hasItem(ModItems.ENDERITE_INGOT), conditionsFromItem(ModItems.ENDERITE_INGOT))
                .offerTo(recipeExporter);
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.ENDERITE_LEGGINGS)
                .pattern("EEE")
                .pattern("E E")
                .pattern("E E")
                .input('E', ModItems.ENDERITE_INGOT)
                .criterion(hasItem(ModItems.ENDERITE_INGOT), conditionsFromItem(ModItems.ENDERITE_INGOT))
                .offerTo(recipeExporter);
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.ENDERITE_CHESTPLATE)
                .pattern("E E")
                .pattern("EEE")
                .pattern("EEE")
                .input('E', ModItems.ENDERITE_INGOT)
                .criterion(hasItem(ModItems.ENDERITE_INGOT), conditionsFromItem(ModItems.ENDERITE_INGOT))
                .offerTo(recipeExporter);
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.END_SOIL_BRICKS_STAIRS, 4)
                .pattern("B  ")
                .pattern("BB ")
                .pattern("BBB")
                .input('B', ModBlocks.END_SOIL_BRICKS)
                .criterion("has_end_soil_bricks", conditionsFromItem(ModBlocks.END_SOIL_BRICKS))
                .offerTo(recipeExporter);
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.END_SOIL_BRICKS_STAIRS, 4)
                .pattern("B  ")
                .pattern("BB ")
                .pattern("BBB")
                .input('B', ModBlocks.END_SOIL_BRICKS)
                .criterion("has_end_soil_bricks", conditionsFromItem(ModBlocks.END_SOIL_BRICKS))
                .offerTo(recipeExporter, Identifier.of(EndUpdate.MOD_ID, "end_soil_bricks_stair_two"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.END_SOIL_BRICKS_SLAB, 6)
                .pattern("BBB")
                .input('B', ModBlocks.END_SOIL_BRICKS)
                .criterion("has_end_soil_bricks", conditionsFromItem(ModBlocks.END_SOIL_BRICKS))
                .offerTo(recipeExporter);
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.END_SOIL_BRICKS_WALL, 3)
                .pattern("BBB")
                .pattern("BBB")
                .input('B', ModBlocks.END_SOIL_BRICKS)
                .criterion("has_end_soil_bricks", conditionsFromItem(ModBlocks.END_SOIL_BRICKS))
                .offerTo(recipeExporter);



        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, ModBlocks.PACKED_END_SOIL,1)
                .input(ModBlocks.END_SOIL)
                .input(Items.WHEAT)
                .criterion(hasItem(ModBlocks.END_SOIL), conditionsFromItem(ModBlocks.END_SOIL))
                .offerTo(recipeExporter);



    }
}
