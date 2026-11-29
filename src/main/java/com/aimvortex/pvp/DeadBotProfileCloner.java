
package com.aimvortex.pvp;

import java.util.UUID;

public final class DeadBotProfileCloner {

    private DeadBotProfileCloner() {}

    public static DeadBotNPCProfile cloneProfile(
        UUID sourceUUID,
        UUID targetUUID
    ) {
        if (sourceUUID == null || targetUUID == null) {
            return null;
        }

        DeadBotNPCProfile source =
            DeadBotProfileManager.get(sourceUUID);

        if (source == null) {
            return null;
        }

        DeadBotNPCData sourceData = source.getData();

        return DeadBotProfileImporter.importProfile(
            targetUUID,
            sourceData.getName(),
            sourceData.getMaxHealth(),
            sourceData.getHealth()
        );
    }
}
