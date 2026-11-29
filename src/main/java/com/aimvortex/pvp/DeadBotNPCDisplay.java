
package com.aimvortex.pvp;

public final class DeadBotNPCDisplay {

    private DeadBotNPCDisplay() {}

    public static String getName(DeadBotNPCProfile profile) {
        if (profile == null) return "Unknown NPC";
        return profile.getSettings().isShowName()
            ? profile.getData().getName()
            : "";
    }

    public static String getHealth(DeadBotNPCProfile profile) {
        if (profile == null ||
            !profile.getSettings().isShowHealth()) {
            return "";
        }

        DeadBotNPCData data = profile.getData();

        return String.format(
            "❤ %.1f / %.1f",
            data.getCurrentHealth(),
            data.getMaxHealth()
        );
    }

    public static String getStatus(DeadBotNPCProfile profile) {
        if (profile == null ||
            !profile.getSettings().isShowStatus()) {
            return "";
        }

        return profile.getData().isSpawned()
            ? "Spawned"
            : "Not Spawned";
    }

    public static String getEquipment(DeadBotNPCProfile profile) {
        if (profile == null ||
            !profile.getSettings().isShowEquipment()) {
            return "";
        }

        DeadBotEquipment equipment = profile.getEquipment();

        return "Helmet: " + equipment.getHelmet()
            + "\nChestplate: " + equipment.getChestplate()
            + "\nLeggings: " + equipment.getLeggings()
            + "\nBoots: " + equipment.getBoots()
            + "\nMain Hand: " + equipment.getMainHand()
            + "\nOff Hand: " + equipment.getOffHand();
    }
}
