package net.crazy_boy29.endupdate.entity.client;

import net.crazy_boy29.endupdate.EndUpdate;
import net.crazy_boy29.endupdate.entity.custom.EndButeEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

public class EndBruteRenderer extends MobEntityRenderer<EndButeEntity, EndBruteModel<EndButeEntity>> {

    public EndBruteRenderer(EntityRendererFactory.Context context) {
        super(context, new EndBruteModel<>(context.getPart(EndBruteModel.END_BRUTE)), 0.75f);
    }

    @Override
    public Identifier getTexture(EndButeEntity entity) {
        return Identifier.of(EndUpdate.MOD_ID, "textures/entity/end_brute/end_brute.png");
    }

    @Override
    public void render(EndButeEntity livingEntity, float f, float g, MatrixStack matrixStack, VertexConsumerProvider vertexConsumerProvider, int i) {
        super.render(livingEntity, f, g, matrixStack, vertexConsumerProvider, i);
    }

}
