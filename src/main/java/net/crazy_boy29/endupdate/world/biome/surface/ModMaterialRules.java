package net.crazy_boy29.endupdate.world.biome.surface;

import net.crazy_boy29.endupdate.EndUpdate;
import net.crazy_boy29.endupdate.block.ModBlocks;
import net.crazy_boy29.endupdate.world.biome.ModBiomes;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.world.gen.surfacebuilder.MaterialRules;
import terrablender.api.SurfaceRuleManager;

public class ModMaterialRules {

    private static final MaterialRules.MaterialRule END_GRASS = makeStateRule(ModBlocks.END_GRASS_BLOCK);
    private static final MaterialRules.MaterialRule END_SOIL = makeStateRule(ModBlocks.END_SOIL);
    private static final MaterialRules.MaterialRule PACKED_END_SOIL = makeStateRule(ModBlocks.PACKED_END_SOIL);
    private static final MaterialRules.MaterialRule END_STONE = makeStateRule(Blocks.END_STONE);

    public static MaterialRules.MaterialRule makeRules() {

        MaterialRules.MaterialRule endGrassSurface = MaterialRules.sequence(
                MaterialRules.condition(MaterialRules.surface(), END_GRASS),END_STONE);
        MaterialRules.MaterialRule endSoilSurface = MaterialRules.sequence(
                MaterialRules.condition(MaterialRules.surface(), END_SOIL),END_STONE);


        return MaterialRules.sequence(
                MaterialRules.condition(
                        MaterialRules.biome(ModBiomes.END_WILDS),
                        endGrassSurface
                ),

                MaterialRules.condition(
                        MaterialRules.biome(ModBiomes.SOIL_LAND),
                        endSoilSurface
                ),

                END_STONE
        );
    }

    private static MaterialRules.MaterialRule makeStateRule(Block block) {
        return MaterialRules.block(block.getDefaultState());
    }

    public static void registerSurfaceRules() {
        SurfaceRuleManager.addSurfaceRules(
                SurfaceRuleManager.RuleCategory.END,
                EndUpdate.MOD_ID,
                makeRules()
        );
    }

}
