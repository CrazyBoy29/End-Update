package net.crazy_boy29.endupdate.world.biome;

import net.crazy_boy29.endupdate.EndUpdate;
import net.crazy_boy29.endupdate.world.biome.surface.ModMaterialRules;
import net.minecraft.util.Identifier;
import terrablender.api.EndBiomeRegistry;
import terrablender.api.Regions;
import terrablender.api.SurfaceRuleManager;
import terrablender.api.TerraBlenderApi;

public class ModTerrablenderAPI implements TerraBlenderApi {
    @Override
    public void onTerraBlenderInitialized() {
        EndBiomeRegistry.registerMidlandsBiome(ModBiomes.END_WILDS, 2);
        EndBiomeRegistry.registerHighlandsBiome(ModBiomes.SOIL_LAND, 2);
        SurfaceRuleManager.addSurfaceRules(SurfaceRuleManager.RuleCategory.END, EndUpdate.MOD_ID, ModMaterialRules.makeRules());
    }
}
