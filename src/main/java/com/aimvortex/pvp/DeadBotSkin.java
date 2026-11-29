
package com.aimvortex.pvp;

import net.minecraft.resources.Identifier;

public final class DeadBotSkin {

    public static final Identifier WEMMBU =
        Identifier.fromNamespaceAndPath(
            DeadBot.MOD_ID,
            "textures/entity/Wemmbu.png"
        );

    public static final String NPC_NAME = "Wemmbu";

    private DeadBotSkin() {
    }

    public static Identifier getSkin() {
        return WEMMBU;
    }

    public static String getName() {
        return NPC_NAME;
    }
}
