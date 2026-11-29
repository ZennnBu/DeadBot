
package com.aimvortex.pvp;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class DeadBotNPCManager {

    private static final Map<UUID, DeadBotNPCProfile> NPCS =
        new HashMap<>();

    private DeadBotNPCManager() {}

    public static DeadBotNPCProfile create(UUID id) {
        if (id == null) {
            throw new IllegalArgumentException("NPC UUID cannot be null");
        }

        DeadBotNPCProfile profile = new DeadBotNPCProfile();
        NPCS.put(id, profile);
        return profile;
    }

    public static DeadBotNPCProfile get(UUID id) {
        return NPCS.get(id);
    }

    public static boolean exists(UUID id) {
        return NPCS.containsKey(id);
    }

    public static void remove(UUID id) {
        NPCS.remove(id);
    }

    public static void clear() {
        NPCS.clear();
    }

    public static int getNPCCount() {
        return NPCS.size();
    }
}
