
package com.aimvortex.pvp;

import java.util.UUID;

public final class DeadBotProfileValidator {

    private DeadBotProfileValidator() {}

    public static boolean isValid(UUID uuid) {
        if (uuid == null) {
            return false;
        }

        DeadBotNPCProfile profile =
            DeadBotProfileManager.get(uuid);

        if (profile == null) {
            return false;
        }

        DeadBotNPCData data = profile.getData();

        return data.getName() != null
            && !data.getName().isBlank()
            && data.getMaxHealth() > 0
            && data.getHealth() >= 0
            && data.getHealth() <= data.getMaxHealth();
    }

    public static String validate(UUID uuid) {
        if (uuid == null) {
            return "UUID is missing";
        }

        DeadBotNPCProfile profile =
            DeadBotProfileManager.get(uuid);

        if (profile == null) {
            return "Profile not found";
        }

        DeadBotNPCData data = profile.getData();

        if (data.getName() == null || data.getName().isBlank()) {
            return "NPC name is missing";
        }

        if (data.getMaxHealth() <= 0) {
            return "Maximum health must be positive";
        }

        if (data.getHealth() < 0 ||
            data.getHealth() > data.getMaxHealth()) {
            return "Health value is invalid";
        }

        return "Profile is valid";
    }
}
