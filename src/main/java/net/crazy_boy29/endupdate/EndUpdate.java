package net.crazy_boy29.endupdate;

import net.crazy_boy29.endupdate.block.ModBlocks;
import net.crazy_boy29.endupdate.entity.ModEntities;
import net.crazy_boy29.endupdate.entity.custom.EndButeEntity;
import net.crazy_boy29.endupdate.item.ModItemGroups;
import net.crazy_boy29.endupdate.item.ModItems;
import net.crazy_boy29.endupdate.world.biome.ModBiomes;
import net.crazy_boy29.endupdate.world.biome.ModTerrablenderAPI;
import net.crazy_boy29.endupdate.world.biome.surface.ModMaterialRules;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import terrablender.api.SurfaceRuleManager;
import terrablender.api.TerraBlenderApi;

import static net.crazy_boy29.endupdate.world.biome.ModBiomes.END_WILDS;

public class EndUpdate implements ModInitializer {
	public static final String MOD_ID = "endupdate";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
        ModItems.registerModItems();
        ModBlocks.registerModBlocks();
        ModItemGroups.registerModItemGroups();

        ModEntities.registerModEntities();

        ModMaterialRules.registerSurfaceRules();

        FabricDefaultAttributeRegistry.register(ModEntities.END_BRUTE, EndButeEntity.createAttributes());
	}

}