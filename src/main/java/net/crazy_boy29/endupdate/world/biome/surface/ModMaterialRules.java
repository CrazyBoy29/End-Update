package net.crazy_boy29.endupdate.world.biome.surface;

import net.crazy_boy29.endupdate.EndUpdate;
import net.crazy_boy29.endupdate.block.ModBlocks;
import net.crazy_boy29.endupdate.world.biome.ModBiomes;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.VerticalSurfaceType;
import net.minecraft.world.gen.surfacebuilder.MaterialRules;
import terrablender.api.SurfaceRuleManager;

public class ModMaterialRules {

    private static final MaterialRules.MaterialRule END_GRASS_BLOCK = makeStateRule(ModBlocks.END_GRASS_BLOCK);
    private static final MaterialRules.MaterialRule END_STONE = makeStateRule(Blocks.END_STONE);
    private static final MaterialRules.MaterialRule END_SOIL = makeStateRule(ModBlocks.END_SOIL);

    public static MaterialRules.MaterialRule makeRules() {

        MaterialRules.MaterialRule endGrassSurface = MaterialRules.sequence(
                MaterialRules.condition(MaterialRules.STONE_DEPTH_FLOOR, END_GRASS_BLOCK), END_STONE);

        MaterialRules.MaterialRule endSoilUnderground = MaterialRules.condition(
                MaterialRules.stoneDepth(1, true, 5, VerticalSurfaceType.FLOOR), END_SOIL);

        MaterialRules.MaterialRule endSoilSurface = MaterialRules.sequence(
                MaterialRules.condition(MaterialRules.STONE_DEPTH_FLOOR, END_SOIL),
                endSoilUnderground,
                END_STONE);






        return MaterialRules.sequence(
                MaterialRules.condition(MaterialRules.biome(ModBiomes.END_WILDS), endGrassSurface),
                MaterialRules.condition(MaterialRules.biome(ModBiomes.SOIL_LAND), endSoilSurface),

                END_STONE
        );
    }


    private static MaterialRules.MaterialRule makeStateRule(Block block){
        return MaterialRules.block(block.getDefaultState());
    }
}
