package net.crazy_boy29.endupdate.world.biome;

import net.crazy_boy29.endupdate.EndUpdate;
import net.crazy_boy29.endupdate.world.biome.surface.ModMaterialRules;
import terrablender.api.EndBiomeRegistry;
import terrablender.api.SurfaceRuleManager;
import terrablender.api.TerraBlenderApi;

public class ModTerrablenderAPI implements TerraBlenderApi {
    @Override
    public void onTerraBlenderInitialized() {

        SurfaceRuleManager.addSurfaceRules(SurfaceRuleManager.RuleCategory.END, EndUpdate.MOD_ID, ModMaterialRules.makeRules());

        EndBiomeRegistry.registerMidlandsBiome(ModBiomes.END_WILDS, 4);
        EndBiomeRegistry.registerHighlandsBiome(ModBiomes.END_WILDS, 2);
        EndBiomeRegistry.registerMidlandsBiome(ModBiomes.SOIL_LAND, 1);
        EndBiomeRegistry.registerHighlandsBiome(ModBiomes.SOIL_LAND, 3);

    }
}
