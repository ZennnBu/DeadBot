
package com.aimvortex.pvp;

public final class DeadBotEquipment {

    private String helmet = "minecraft:diamond_helmet";
    private String chestplate = "minecraft:diamond_chestplate";
    private String leggings = "minecraft:diamond_leggings";
    private String boots = "minecraft:diamond_boots";

    private String mainHand = "minecraft:diamond_sword";
    private String offHand = "minecraft:shield";

    private final String enchantments =
        "protection:4,unbreaking:3,mending:1";

    public String getHelmet() {
        return helmet;
    }

    public String getChestplate() {
        return chestplate;
    }

    public String getLeggings() {
        return leggings;
    }

    public String getBoots() {
        return boots;
    }

    public String getMainHand() {
        return mainHand;
    }

    public String getOffHand() {
        return offHand;
    }

    public String getEnchantments() {
        return enchantments;
    }

    public void setHelmet(String item) {
        helmet = safe(item);
    }

    public void setChestplate(String item) {
        chestplate = safe(item);
    }

    public void setLeggings(String item) {
        leggings = safe(item);
    }

    public void setBoots(String item) {
        boots = safe(item);
    }

    public void setMainHand(String item) {
        mainHand = safe(item);
    }

    public void setOffHand(String item) {
        offHand = safe(item);
    }

    public void resetDiamondKit() {
        helmet = "minecraft:diamond_helmet";
        chestplate = "minecraft:diamond_chestplate";
        leggings = "minecraft:diamond_leggings";
        boots = "minecraft:diamond_boots";
        mainHand = "minecraft:diamond_sword";
        offHand = "minecraft:shield";
    }

    private String safe(String item) {
        return item == null || item.isBlank()
            ? "none"
            : item.trim().toLowerCase();
    }
}
