
package com.aimvortex.pvp;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.renderer.entity.EntityRenderers;

public final class DeadBotRendererRegistration implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        EntityRenderers.register(
            DeadBotEntityTypes.WEMMBU,
            DeadBotEntityRenderer::new
        );
    }
}
