package net.crazy_boy29.endupdate.item;

import net.crazy_boy29.endupdate.EndUpdate;
import net.crazy_boy29.endupdate.block.ModBlocks;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {

    public static final ItemGroup END_UPDATE_GROUP = Registry.register(Registries.ITEM_GROUP, Identifier.of(EndUpdate.MOD_ID, "end_update_items"),
            FabricItemGroup.builder().icon(() -> new ItemStack(ModItems.ENDERITE_INGOT))
                    .displayName(Text.translatable("itemgroup.endupdate.end_update_items"))
                    .entries((displayContext, entries) -> {
                        entries.add(ModItems.ENDERITE_INGOT);

                        entries.add(ModItems.ENDERITE_SWORD);
                        entries.add(ModItems.ENDERITE_PICKAXE);
                        entries.add(ModItems.ENDERITE_AXE);
                        entries.add(ModItems.ENDERITE_SHOVEL);
                        entries.add(ModItems.ENDERITE_HOE);

                        entries.add(ModItems.END_BRUTE_SPAWN_EGG);

                        entries.add(ModItems.ENDERITE_HELMET);
                        entries.add(ModItems.ENDERITE_CHESTPLATE);
                        entries.add(ModItems.ENDERITE_LEGGINGS);
                        entries.add(ModItems.ENDERITE_BOOTS);

                        entries.add(ModBlocks.END_GRASS_BLOCK);
                        entries.add(ModBlocks.ENDSTONE_PILLAR);
                        entries.add(ModBlocks.SMOOTH_ENDSTONE);
                        entries.add(ModBlocks.ENDSLATE);
                        entries.add(ModBlocks.CRACKED_ENDSTONE);
                        entries.add(ModBlocks.END_SOIL);
                        entries.add(ModBlocks.PACKED_END_SOIL);
                        entries.add(ModBlocks.END_SOIL_BRICKS);
                        entries.add(ModBlocks.END_LANTERN);

                        entries.add(ModBlocks.CHORUS_PLANKS);
                        entries.add(ModBlocks.CHORUS_SAPLING);
                        entries.add(ModBlocks.CHORUS_LOG);
                        entries.add(ModBlocks.STRIPPED_CHORUS_LOG);
                        entries.add(ModBlocks.CHORUS_WOOD);
                        entries.add(ModBlocks.STRIPPED_CHORUS_WOOD);

                        entries.add(ModBlocks.END_SOIL_BRICKS_STAIRS);
                        entries.add(ModBlocks.END_SOIL_BRICKS_SLAB);
                        entries.add(ModBlocks.END_SOIL_BRICKS_WALL);

                        entries.add(ModBlocks.TALL_END_GRASS);
                        entries.add(ModBlocks.END_GRASS);
                    })
                    .build());

    public static void registerModItemGroups() {
        EndUpdate.LOGGER.info("Registering Item Groups for " + EndUpdate.MOD_ID);
    }
}
