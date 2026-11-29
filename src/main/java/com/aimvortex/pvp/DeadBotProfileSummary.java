
package com.aimvortex.pvp;

import java.util.UUID;

public final class DeadBotProfileSummary {

    private DeadBotProfileSummary() {}

    public static String create(UUID uuid) {
        DeadBotNPCProfile profile =
            DeadBotProfileManager.get(uuid);

        if (profile == null) {
            return "§cProfile not found";
        }

        DeadBotNPCData data = profile.getData();

        return "§5§lDEADBOT PROFILE\n"
            + "§dName: §f" + data.getName() + "\n"
            + "§dHealth: §f" + data.getHealth()
            + "/" + data.getMaxHealth() + "\n"
            + "§dImmortal: §f"
            + DeadBot.status(data.isImmortal()) + "\n"
            + "§dContinuous Shield: §f"
            + DeadBot.status(data.hasContinuousShield()) + "\n"
            + "§dProfiles: §f"
            + DeadBotProfileManager.size();
    }
}
