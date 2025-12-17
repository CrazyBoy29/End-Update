package net.crazy_boy29.endupdate.block.custom;

import com.mojang.serialization.MapCodec;
import net.crazy_boy29.endupdate.block.ModBlocks;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.PlantBlock;
import net.minecraft.block.TallPlantBlock;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;

public class TallEndGrass extends PlantBlock {
    public TallEndGrass(Settings settings) {
        super(settings);
    }

    @Override
    protected MapCodec<? extends PlantBlock> getCodec() {
        return null;
    }

    @Override
    protected boolean canPlantOnTop(BlockState floor, BlockView world, BlockPos pos) {
        return floor.isIn(BlockTags.DIRT)
                || floor.isOf(Blocks.GRASS_BLOCK)
                || floor.isOf(ModBlocks.END_GRASS_BLOCK)
                || floor.isOf(Blocks.END_STONE)
                || floor.isOf(Blocks.DIRT);
    }
}
