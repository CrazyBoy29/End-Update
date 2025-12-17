package net.crazy_boy29.endupdate.entity.client;

import net.crazy_boy29.endupdate.EndUpdate;
import net.crazy_boy29.endupdate.entity.custom.EndButeEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;

public class EndBruteModel<T extends EndButeEntity> extends SinglePartEntityModel<T> {
    public static final EntityModelLayer END_BRUTE = new EntityModelLayer(Identifier.of(EndUpdate.MOD_ID, "end_brute"), "main");

    private final ModelPart end_brute;
    private final ModelPart head;

    public EndBruteModel(ModelPart root) {
        this.end_brute = root.getChild("end_brute");
        this.head = this.end_brute.getChild("head");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();
        ModelPartData end_brute = modelPartData.addChild("end_brute", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 24.0F, 0.0F));

        ModelPartData left_leg = end_brute.addChild("left_leg", ModelPartBuilder.create().uv(26, 49).cuboid(-1.0F, 0.0F, -1.0F, 3.0F, 30.0F, 2.0F, new Dilation(0.0F)), ModelTransform.pivot(2.0F, -30.0F, 0.0F));

        ModelPartData body = end_brute.addChild("body", ModelPartBuilder.create().uv(1, 1).cuboid(-8.0F, -4.0F, -3.0F, 16.0F, 21.0F, 7.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, -39.0F, 0.0F));

        ModelPartData head = end_brute.addChild("head", ModelPartBuilder.create().uv(0, 29).cuboid(-7.0F, -17.0F, -5.0F, 12.0F, 10.0F, 10.0F, new Dilation(0.0F))
                .uv(44, 29).cuboid(-7.0F, -8.0F, -7.0F, 12.0F, 1.0F, 12.0F, new Dilation(0.0F))
                .uv(48, 0).cuboid(-7.0F, -8.0F, -7.0F, 12.0F, 1.0F, 1.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, -36.0F, 0.0F));

        ModelPartData right_arm = end_brute.addChild("right_arm", ModelPartBuilder.create().uv(44, 42).cuboid(-7.0F, -5.0F, -2.0F, 4.0F, 36.0F, 4.0F, new Dilation(0.0F))
                .uv(60, 67).cuboid(-8.0F, 22.0F, -3.0F, 6.0F, 9.0F, 6.0F, new Dilation(0.0F)), ModelTransform.pivot(-5.0F, -37.0F, 0.0F));

        ModelPartData left_arm = end_brute.addChild("left_arm", ModelPartBuilder.create().uv(0, 49).cuboid(3.0F, -5.0F, -2.0F, 4.0F, 36.0F, 4.0F, new Dilation(0.0F))
                .uv(60, 42).cuboid(2.0F, 22.0F, -3.0F, 6.0F, 9.0F, 6.0F, new Dilation(0.0F)), ModelTransform.pivot(5.0F, -37.0F, 0.0F));

        ModelPartData right_leg = end_brute.addChild("right_leg", ModelPartBuilder.create().uv(16, 49).cuboid(-2.0F, 0.0F, -1.0F, 3.0F, 30.0F, 2.0F, new Dilation(0.0F)), ModelTransform.pivot(-2.0F, -30.0F, 0.0F));
        return TexturedModelData.of(modelData, 128, 128);
    }
    @Override
    public void setAngles(EndButeEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.getPart().traverse().forEach(ModelPart::resetTransform);
        this.setHeadAngles(netHeadYaw, headPitch);

        this.animateMovement(EndBruteAnimations.ANIM_END_BRUTE_WALK, limbSwing, limbSwingAmount, 2f, 2.5f);
        this.updateAnimation(entity.idleAnimationState, EndBruteAnimations.ANIM_END_BRUTE_IDLE, ageInTicks, 1f);
        if (entity.isAttacking()) {
            if (entity.getRandom().nextBoolean()) {
                this.updateAnimation(entity.attackAnimationState, EndBruteAnimations.ANIM_END_BRUTE_ATTACK, ageInTicks, 1f);
            } else {
                this.updateAnimation(entity.attackAnimationState, EndBruteAnimations.ANIM_END_BRUTE_ATTACKSECOND, ageInTicks, 1f);
            }
        }

    }

    private void setHeadAngles(float headYaw, float headPitch) {
        headYaw = MathHelper.clamp(headYaw, -30.0F, 30.0F);
        headPitch = MathHelper.clamp(headPitch, -25.0F, 45.0F);

        this.head.yaw = headYaw * 0.017453292F;
        this.head.pitch = headPitch * 0.017453292F;
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, int color) {
        end_brute.render(matrices, vertexConsumer, light, overlay, color);
    }


    @Override
    public ModelPart getPart() {
        return end_brute;
    }
}
