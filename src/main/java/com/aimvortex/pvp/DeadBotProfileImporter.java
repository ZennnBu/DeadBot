
package com.aimvortex.pvp;

import java.util.UUID;

public final class DeadBotProfileImporter {

    private DeadBotProfileImporter() {}

    public static DeadBotNPCProfile importProfile(
        UUID uuid,
        String name,
        double maxHealth,
        double health
    ) {
        if (uuid == null || name == null || name.isBlank()) {
            return null;
        }

        if (maxHealth <= 0 || health < 0 || health > maxHealth) {
            return null;
        }

        DeadBotNPCProfile profile =
            DeadBotProfileManager.create(uuid);

        DeadBotNPCData data = profile.getData();

        data.setName(DeadBotNameFormatter.format(name));
        data.setMaxHealth(maxHealth);
        data.setHealth(health);

        return profile;
    }
}
