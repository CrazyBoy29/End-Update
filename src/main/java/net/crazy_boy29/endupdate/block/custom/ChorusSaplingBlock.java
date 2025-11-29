package net.crazy_boy29.endupdate.block.custom;

import net.crazy_boy29.endupdate.block.ModBlocks;
import net.minecraft.block.*;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;

public class ChorusSaplingBlock extends SaplingBlock {

    public ChorusSaplingBlock(SaplingGenerator generator, AbstractBlock.Settings settings) {
        super(generator, settings);
    }

    @Override
    protected boolean canPlantOnTop(BlockState floor, BlockView world, BlockPos pos) {
        boolean vanillaGrowBlocks = super.canPlantOnTop(floor, world, pos);

        boolean customGrowBlocks = floor.isOf(ModBlocks.END_GRASS_BLOCK) || floor.isOf(ModBlocks.END_SOIL) || floor.isOf(Blocks.END_STONE);

        return vanillaGrowBlocks || customGrowBlocks;
    }


}
