
package com.aimvortex.pvp;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.resources.Identifier;

public final class DeadBotEntityRenderer
        extends MobRenderer<DeadBotEntity, AvatarRenderState, PlayerRenderer> {

    private static final Identifier TEXTURE = DeadBotSkin.getSkin();

    public DeadBotEntityRenderer(EntityRendererProvider.Context context) {
        super(
            context,
            new PlayerRenderer(context, false),
            0.5F
        );
    }

    @Override
    public AvatarRenderState createRenderState() {
        return new AvatarRenderState();
    }

    @Override
    public Identifier getTextureLocation(AvatarRenderState state) {
        return TEXTURE;
    }
        }
