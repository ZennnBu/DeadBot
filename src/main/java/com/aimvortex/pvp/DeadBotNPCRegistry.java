
package com.aimvortex.pvp;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class DeadBotNPCRegistry {

    private static final Map<UUID, DeadBotNPCProfile> PROFILES =
        new HashMap<>();

    private DeadBotNPCRegistry() {}

    public static DeadBotNPCProfile register(UUID id) {
        if (id == null) {
            throw new IllegalArgumentException("UUID cannot be null");
        }

        return PROFILES.computeIfAbsent(
            id,
            ignored -> new DeadBotNPCProfile()
        );
    }

    public static DeadBotNPCProfile get(UUID id) {
        return PROFILES.get(id);
    }

    public static boolean isRegistered(UUID id) {
        return PROFILES.containsKey(id);
    }

    public static boolean unregister(UUID id) {
        return PROFILES.remove(id) != null;
    }

    public static int size() {
        return PROFILES.size();
    }

    public static Collection<UUID> getIds() {
        return Collections.unmodifiableSet(PROFILES.keySet());
    }

    public static void clear() {
        PROFILES.clear();
    }
}
