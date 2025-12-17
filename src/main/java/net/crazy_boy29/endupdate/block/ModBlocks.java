package net.crazy_boy29.endupdate.block;

import net.crazy_boy29.endupdate.EndUpdate;
import net.crazy_boy29.endupdate.block.custom.ChorusSaplingBlock;
import net.crazy_boy29.endupdate.block.custom.EndGrass;
import net.crazy_boy29.endupdate.block.custom.EndLanternBlock;
import net.crazy_boy29.endupdate.block.custom.TallEndGrass;
import net.crazy_boy29.endupdate.world.tree.ModSaplingGenerator;
import net.minecraft.block.*;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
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

    public static final Block TALL_END_GRASS = registerBlock(
            "tall_end_grass",
            new TallEndGrass(
                    AbstractBlock.Settings.create()
                            .mapColor(MapColor.PALE_YELLOW)
                            .replaceable()
                            .noCollision()
                            .nonOpaque()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .burnable()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );

    public static final Block END_GRASS = registerBlock(
            "end_grass",
            new EndGrass(
                    AbstractBlock.Settings.create()
                            .mapColor(MapColor.PALE_YELLOW)
                            .replaceable()
                            .noCollision()
                            .nonOpaque()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .burnable()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );


    public static final Block CHORUS_LOG = registerBlock("chorus_log",
            new PillarBlock(AbstractBlock.Settings.copy(Blocks.OAK_LOG)));
    public static final Block CHORUS_WOOD = registerBlock("chorus_wood",
            new PillarBlock(AbstractBlock.Settings.copy(Blocks.OAK_WOOD)));
    public static final Block STRIPPED_CHORUS_LOG = registerBlock("stripped_chorus_log",
            new PillarBlock(AbstractBlock.Settings.copy(Blocks.STRIPPED_OAK_LOG)));
    public static final Block STRIPPED_CHORUS_WOOD = registerBlock("stripped_chorus_wood",
            new PillarBlock(AbstractBlock.Settings.copy(Blocks.STRIPPED_OAK_WOOD)));

    public static final Block CHORUS_PLANKS = registerBlock("chorus_planks",
            new Block(AbstractBlock.Settings.copy(Blocks.OAK_PLANKS)));
    public static final Block CHORUS_LEAVES = registerBlock("chorus_leaves",
            new LeavesBlock(AbstractBlock.Settings.copy(Blocks.OAK_LEAVES)));

    public static final Block CHORUS_SAPLING = registerBlock("chorus_sapling",
            new ChorusSaplingBlock(ModSaplingGenerator.CHORUS, AbstractBlock.Settings.copy(Blocks.OAK_SAPLING)));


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
