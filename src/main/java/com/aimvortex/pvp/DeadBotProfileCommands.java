
package com.aimvortex.pvp;

import java.util.UUID;

public final class DeadBotProfileCommands {

    private DeadBotProfileCommands() {}

    public static DeadBotNPCProfile createProfile(UUID uuid) {
        if (uuid == null) {
            return null;
        }

        return DeadBotProfileManager.create(uuid);
    }

    public static DeadBotNPCProfile getProfile(UUID uuid) {
        if (uuid == null) {
            return null;
        }

        return DeadBotProfileManager.get(uuid);
    }

    public static boolean hasProfile(UUID uuid) {
        return uuid != null && DeadBotProfileManager.exists(uuid);
    }

    public static void deleteProfile(UUID uuid) {
        if (uuid != null) {
            DeadBotProfileManager.remove(uuid);
        }
    }

    public static int getProfileCount() {
        return DeadBotProfileManager.size();
    }

    public static void resetAllProfiles() {
        DeadBotProfileManager.clear();
    }
}
