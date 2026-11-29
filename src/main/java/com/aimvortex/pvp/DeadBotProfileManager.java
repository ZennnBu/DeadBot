
package com.aimvortex.pvp;

import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

public final class DeadBotProfileManager {

    private static final Map<UUID, DeadBotNPCProfile> PROFILES =
        new ConcurrentHashMap<>();

    private DeadBotProfileManager() {}

    public static DeadBotNPCProfile create(UUID uuid) {
        return PROFILES.computeIfAbsent(
            uuid,
            ignored -> new DeadBotNPCProfile()
        );
    }

    public static DeadBotNPCProfile get(UUID uuid) {
        return PROFILES.get(uuid);
    }

    public static boolean exists(UUID uuid) {
        return PROFILES.containsKey(uuid);
    }

    public static void remove(UUID uuid) {
        PROFILES.remove(uuid);
    }

    public static void clear() {
        PROFILES.clear();
    }

    public static int size() {
        return PROFILES.size();
    }
}
