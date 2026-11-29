
package com.aimvortex.pvp;

import net.minecraft.client.Minecraft;

public final class DeadBotEquipmentManager {

    private DeadBotEquipmentManager() {}

    public static void equipDiamondKit() {
        Minecraft client = Minecraft.getInstance();

        if (client.player == null || client.getConnection() == null) {
            DeadBot.send("§cYou must be in a world!");
            return;
        }

        for (String command :
                DeadBotEquipmentCommands.getDiamondArmorCommands()) {
            client.getConnection().sendCommand(command);
        }

        DeadBot.send("§aDiamond enchanted equipment commands sent!");
    }
}
