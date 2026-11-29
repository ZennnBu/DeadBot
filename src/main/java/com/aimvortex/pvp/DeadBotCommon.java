
package com.aimvortex.pvp;

import net.fabricmc.api.ModInitializer;

public final class DeadBotCommon implements ModInitializer {

    @Override
    public void onInitialize() {
        DeadBotEntityTypes.initialize();
    }
}
