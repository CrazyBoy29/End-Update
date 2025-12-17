package net.crazy_boy29.endupdate;


import net.crazy_boy29.endupdate.block.ModBlocks;
import net.crazy_boy29.endupdate.entity.ModEntities;
import net.crazy_boy29.endupdate.entity.client.EndBruteModel;
import net.crazy_boy29.endupdate.entity.client.EndBruteRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.entity.EntityRenderer;

public class EndUpdateClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {

        EntityModelLayerRegistry.registerModelLayer(EndBruteModel.END_BRUTE, EndBruteModel::getTexturedModelData);
        EntityRendererRegistry.register(ModEntities.END_BRUTE, EndBruteRenderer::new);

        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.CHORUS_SAPLING, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.END_GRASS, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.TALL_END_GRASS, RenderLayer.getCutout());


    }
}
