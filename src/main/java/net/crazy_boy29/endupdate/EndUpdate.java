package net.crazy_boy29.endupdate;

import net.crazy_boy29.endupdate.block.ModBlocks;
import net.crazy_boy29.endupdate.entity.ModEntities;
import net.crazy_boy29.endupdate.entity.custom.EndButeEntity;
import net.crazy_boy29.endupdate.item.ModItemGroups;
import net.crazy_boy29.endupdate.item.ModItems;
import net.crazy_boy29.endupdate.world.gen.ModWorldGeneration;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.fabricmc.fabric.api.registry.StrippableBlockRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class EndUpdate implements ModInitializer {
	public static final String MOD_ID = "endupdate";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
        ModItems.registerModItems();
        ModBlocks.registerModBlocks();
        ModItemGroups.registerModItemGroups();

        ModEntities.registerModEntities();

        ModWorldGeneration.generateModWorldGen();

        FabricDefaultAttributeRegistry.register(ModEntities.END_BRUTE, EndButeEntity.createAttributes());

        StrippableBlockRegistry.register(ModBlocks.CHORUS_LOG, ModBlocks.STRIPPED_CHORUS_LOG);
        StrippableBlockRegistry.register(ModBlocks.CHORUS_WOOD, ModBlocks.STRIPPED_CHORUS_WOOD);

        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.CHORUS_LOG, 5 , 5);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.STRIPPED_CHORUS_LOG, 5 , 5);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.CHORUS_WOOD, 5 , 5);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.STRIPPED_CHORUS_WOOD, 5 , 5);

        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.CHORUS_PLANKS, 5 , 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.CHORUS_LEAVES, 30 , 60);

	}

}