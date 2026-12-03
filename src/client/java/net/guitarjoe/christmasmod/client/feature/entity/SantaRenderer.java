package net.guitarjoe.christmasmod.client.feature.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.guitarjoe.christmasmod.Christmasmod;
import net.guitarjoe.christmasmod.feature.entity.santa.SantaEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class SantaRenderer extends MobRenderer<SantaEntity, SantaRenderState, SantaModel> {
    public SantaRenderer(EntityRendererProvider.Context context) {
        super(context, new SantaModel(context.bakeLayer(ModModelLayerLocations.SANTA)), 0.8f);
    }

    @Override
    public Identifier getTextureLocation(SantaRenderState state) {
        return Identifier.fromNamespaceAndPath(Christmasmod.MOD_ID, "textures/entity/santa/santa.png");
    }

    @Override
    public SantaRenderState createRenderState() {
        return new SantaRenderState();
    }

    @Override
    public void extractRenderState(SantaEntity entity, SantaRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.idleAnimationState.copyFrom(entity.idleAnimationState);
    }

    @Override
    protected void setupRotations(SantaRenderState state, PoseStack poseStack, float bodyRot, float entityScale) {
        super.setupRotations(state, poseStack, bodyRot, entityScale);
        poseStack.mulPose(Axis.YP.rotationDegrees(90.0F));
    }
}
