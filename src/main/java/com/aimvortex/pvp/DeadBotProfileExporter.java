
package com.aimvortex.pvp;

import java.util.UUID;

public final class DeadBotProfileExporter {

    private DeadBotProfileExporter() {}

    public static String export(UUID uuid) {
        DeadBotNPCProfile profile =
            DeadBotProfileManager.get(uuid);

        if (profile == null) {
            return "Profile not found";
        }

        DeadBotNPCData data = profile.getData();

        return "DeadBot Profile\n"
            + "UUID: " + uuid + "\n"
            + "Name: " + data.getName() + "\n"
            + "Health: " + data.getHealth() + "\n"
            + "Max Health: " + data.getMaxHealth() + "\n"
            + "Immortal: " + data.isImmortal() + "\n"
            + "Continuous Shield: "
            + data.hasContinuousShield() + "\n";
    }
}
