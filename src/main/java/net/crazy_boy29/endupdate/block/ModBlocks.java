package net.crazy_boy29.endupdate.block;

import net.crazy_boy29.endupdate.EndUpdate;
import net.crazy_boy29.endupdate.block.custom.EndLanternBlock;
import net.fabricmc.fabric.api.block.v1.FabricBlock;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.*;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;

public class ModBlocks {

    public static final Block END_GRASS_BLOCK = registerBlock("end_grass_block",
            new Block(AbstractBlock.Settings.copy(Blocks.STONE)
                    .requiresTool()
            ));

    public static final Block ENDSTONE_PILLAR = registerBlock("endstone_pillar",
            new PillarBlock(AbstractBlock.Settings.create()
                    .requiresTool()
                    .sounds(BlockSoundGroup.STONE)
                    .strength(1.5f, 6.0f)
            ));

    public static final Block SMOOTH_ENDSTONE = registerBlock("smooth_endstone",
            new Block(AbstractBlock.Settings.copy(Blocks.STONE)
            ));

    public static final Block ENDSLATE = registerBlock("endslate",
            new Block(AbstractBlock.Settings.copy(Blocks.DEEPSLATE)
            ));

    public static final Block CRACKED_ENDSTONE = registerBlock("cracked_endstone",
            new Block(AbstractBlock.Settings.copy(Blocks.CRACKED_STONE_BRICKS)
            ));

    public static final Block END_SOIL = registerBlock("end_soil",
            new Block(AbstractBlock.Settings.copy(Blocks.MUD)
            ));

    public static final Block END_SOIL_BRICKS = registerBlock("end_soil_bricks",
            new Block(AbstractBlock.Settings.copy(Blocks.MUD_BRICKS)
            ));

    public static final Block PACKED_END_SOIL = registerBlock("packed_end_soil",
            new Block(AbstractBlock.Settings.copy(Blocks.PACKED_MUD)
            ));

    public static final Block END_LANTERN = registerBlock("end_lantern",
            new EndLanternBlock(AbstractBlock.Settings.create()
                    .strength(2.5F)
                    .luminance(state -> 14)
                    .nonOpaque()
            ));


    public static final Block END_SOIL_BRICKS_STAIRS = registerBlock("end_soil_bricks_stairs",
            new StairsBlock(ModBlocks.END_SOIL_BRICKS.getDefaultState(),
                    AbstractBlock.Settings.create().strength(2f).requiresTool()));
    public static final Block END_SOIL_BRICKS_SLAB = registerBlock("end_soil_bricks_slab",
            new SlabBlock(AbstractBlock.Settings.create().strength(2f).requiresTool()));

    public static final Block END_SOIL_BRICKS_WALL = registerBlock("end_soil_bricks_wall",
            new WallBlock(AbstractBlock.Settings.create().strength(2f).requiresTool()));


    private static Block registerBlock(String name, Block block) {
        registerBlockItem(name, block);
        return Registry.register(Registries.BLOCK, Identifier.of(EndUpdate.MOD_ID, name), block);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(Registries.ITEM, Identifier.of(EndUpdate.MOD_ID, name),
                new BlockItem(block, new Item.Settings()));
    }

    public static void registerModBlocks() {
        EndUpdate.LOGGER.info("Registering Mod Blocks for " + EndUpdate.MOD_ID);
    }
}
