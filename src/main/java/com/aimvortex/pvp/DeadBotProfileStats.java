
package com.aimvortex.pvp;

import java.util.UUID;

public final class DeadBotProfileStats {

    private DeadBotProfileStats() {}

    public static int getTotalProfiles() {
        return DeadBotProfileManager.size();
    }

    public static boolean hasProfile(UUID uuid) {
        return DeadBotProfileManager.exists(uuid);
    }

    public static String getProfileName(UUID uuid) {
        DeadBotNPCProfile profile =
            DeadBotProfileManager.get(uuid);

        if (profile == null) {
            return "Unknown";
        }

        return profile.getData().getName();
    }

    public static double getHealth(UUID uuid) {
        DeadBotNPCProfile profile =
            DeadBotProfileManager.get(uuid);

        if (profile == null) {
            return 0.0;
        }

        return profile.getData().getHealth();
    }

    public static boolean isImmortal(UUID uuid) {
        DeadBotNPCProfile profile =
            DeadBotProfileManager.get(uuid);

        return profile != null &&
            profile.getData().isImmortal();
    }
}
