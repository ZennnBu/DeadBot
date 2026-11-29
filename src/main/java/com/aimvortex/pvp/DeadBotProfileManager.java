
package com.aimvortex.pvp;

import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public final class DeadBotProfileManager {

    private static final Map<UUID, DeadBotNPCProfile> PROFILES =
        new ConcurrentHashMap<>();

    private DeadBotProfileManager() {}

    public static DeadBotNPCProfile create(UUID uuid) {
        if (uuid == null) {
            return null;
        }

        return PROFILES.computeIfAbsent(
            uuid,
            ignored -> new DeadBotNPCProfile()
        );
    }

    public static DeadBotNPCProfile get(UUID uuid) {
        return uuid == null ? null : PROFILES.get(uuid);
    }

    public static boolean exists(UUID uuid) {
        return uuid != null && PROFILES.containsKey(uuid);
    }

    public static void remove(UUID uuid) {
        if (uuid != null) {
            PROFILES.remove(uuid);
        }
    }

    public static void clear() {
        PROFILES.clear();
    }

    public static int size() {
        return PROFILES.size();
    }

    public static Set<UUID> getAllUUIDs() {
        return Set.copyOf(PROFILES.keySet());
    }
}
