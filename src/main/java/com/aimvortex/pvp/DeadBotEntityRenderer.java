
package com.aimvortex.pvp;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.resources.Identifier;

public final class DeadBotEntityRenderer extends HumanoidMobRenderer<
        DeadBotEntity,
        HumanoidRenderState,
        HumanoidModel<HumanoidRenderState>
> {

    private static final Identifier TEXTURE = DeadBotSkin.getSkin();

    public DeadBotEntityRenderer(EntityRendererProvider.Context context) {
        super(
            context,
            new HumanoidModel<>(
                context.bakeLayer(ModelLayers.PLAYER)
            ),
            0.5F
        );
    }

    @Override
    public HumanoidRenderState createRenderState() {
        return new HumanoidRenderState();
    }

    @Override
    public Identifier getTextureLocation(HumanoidRenderState state) {
        return TEXTURE;
    }
}
