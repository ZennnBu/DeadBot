
package com.aimvortex.pvp;

import java.util.UUID;

public final class DeadBotProfileSearch {

    private DeadBotProfileSearch() {}

    public static UUID findByName(String name) {
        if (name == null || name.isBlank()) {
            return null;
        }

        for (UUID uuid : DeadBotProfileManager.getAllUUIDs()) {
            DeadBotNPCProfile profile =
                DeadBotProfileManager.get(uuid);

            if (profile != null &&
                profile.getData().getName().equalsIgnoreCase(name)) {
                return uuid;
            }
        }

        return null;
    }
}
