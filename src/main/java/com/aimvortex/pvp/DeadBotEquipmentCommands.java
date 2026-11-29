
package com.aimvortex.pvp;

import java.util.List;

public final class DeadBotEquipmentCommands {

    private DeadBotEquipmentCommands() {}

    private static final String TARGET =
        "@e[type=minecraft:mannequin,tag=deadbot_npc,limit=1,sort=nearest]";

    private static final String ARMOR_ENCHANTMENTS =
        "minecraft:enchantments={levels:{"
        + "\"minecraft:protection\":4,"
        + "\"minecraft:unbreaking\":3,"
        + "\"minecraft:mending\":1"
        + "}}";

    private static final String SWORD_ENCHANTMENTS =
        "minecraft:enchantments={levels:{"
        + "\"minecraft:sharpness\":5,"
        + "\"minecraft:unbreaking\":3,"
        + "\"minecraft:mending\":1"
        + "}}";

    public static List<String> getDiamondArmorCommands() {
        return List.of(
            "item replace entity " + TARGET
                + " armor.head with minecraft:diamond_helmet["
                + ARMOR_ENCHANTMENTS + "]",
            "item replace entity " + TARGET
                + " armor.chest with minecraft:diamond_chestplate["
                + ARMOR_ENCHANTMENTS + "]",
            "item replace entity " + TARGET
                + " armor.legs with minecraft:diamond_leggings["
                + ARMOR_ENCHANTMENTS + "]",
            "item replace entity " + TARGET
                + " armor.feet with minecraft:diamond_boots["
                + ARMOR_ENCHANTMENTS + "]",
            "item replace entity " + TARGET
                + " weapon.mainhand with minecraft:diamond_sword["
                + SWORD_ENCHANTMENTS + "]",
            "item replace entity " + TARGET
                + " weapon.offhand with minecraft:shield"
        );
    }
}
