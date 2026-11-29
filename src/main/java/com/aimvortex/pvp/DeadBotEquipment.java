
package com.aimvortex.pvp;

import java.util.List;

public final class DeadBotEquipment {

    private String helmet = "minecraft:diamond_helmet";
    private String chestplate = "minecraft:diamond_chestplate";
    private String leggings = "minecraft:diamond_leggings";
    private String boots = "minecraft:diamond_boots";
    private String mainHand = "minecraft:diamond_sword";
    private String offHand = "minecraft:shield";

    private final List<String> armorEnchantments = List.of(
        "minecraft:protection:4",
        "minecraft:unbreaking:3",
        "minecraft:mending:1"
    );

    private final List<String> swordEnchantments = List.of(
        "minecraft:sharpness:5",
        "minecraft:unbreaking:3",
        "minecraft:mending:1"
    );

    private final List<String> shieldEnchantments = List.of(
        "minecraft:unbreaking:3",
        "minecraft:mending:1"
    );

    public String getHelmet() { return helmet; }
    public String getChestplate() { return chestplate; }
    public String getLeggings() { return leggings; }
    public String getBoots() { return boots; }
    public String getMainHand() { return mainHand; }
    public String getOffHand() { return offHand; }

    public List<String> getArmorEnchantments() {
        return armorEnchantments;
    }

    public List<String> getSwordEnchantments() {
        return swordEnchantments;
    }

    public List<String> getShieldEnchantments() {
        return shieldEnchantments;
    }

    public void resetDiamondKit() {
        helmet = "minecraft:diamond_helmet";
        chestplate = "minecraft:diamond_chestplate";
        leggings = "minecraft:diamond_leggings";
        boots = "minecraft:diamond_boots";
        mainHand = "minecraft:diamond_sword";
        offHand = "minecraft:shield";
    }

    public void clear() {
        helmet = "none";
        chestplate = "none";
        leggings = "none";
        boots = "none";
        mainHand = "none";
        offHand = "none";
    }
}
