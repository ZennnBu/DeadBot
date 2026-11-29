
package com.aimvortex.pvp;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

public final class DeadBotProfileSearchManager {

    private DeadBotProfileSearchManager() {}

    public static List<UUID> search(String query) {
        List<UUID> results = new ArrayList<>();

        if (query == null || query.isBlank()) {
            return results;
        }

        String search = query.toLowerCase(Locale.ROOT);

        for (UUID uuid : DeadBotProfileManager.getAllUUIDs()) {
            DeadBotNPCProfile profile =
                DeadBotProfileManager.get(uuid);

            if (profile == null) {
                continue;
            }

            String name = profile.getData().getName();

            if (name != null &&
                name.toLowerCase(Locale.ROOT).contains(search)) {
                results.add(uuid);
            }
        }

        return results;
    }
}
