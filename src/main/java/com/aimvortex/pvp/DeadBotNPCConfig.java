
package com.aimvortex.pvp;

public final class DeadBotNPCConfig {

    public static final String DEFAULT_NAME = "Wemmbu";

    public static final double DEFAULT_MAX_HEALTH = 20.0;
    public static final double DEFAULT_WALK_SPEED = 0.12;
    public static final double DEFAULT_RUN_SPEED = 0.25;

    public static final double DEFAULT_FOLLOW_DISTANCE = 3.0;
    public static final double DEFAULT_STOP_DISTANCE = 2.0;

    public static final boolean DEFAULT_SHOW_NAME = true;
    public static final boolean DEFAULT_SHOW_HEALTH = true;
    public static final boolean DEFAULT_SHOW_EQUIPMENT = true;

    public static final String[] DEFAULT_ARMOR = {
        "minecraft:diamond_helmet",
        "minecraft:diamond_chestplate",
        "minecraft:diamond_leggings",
        "minecraft:diamond_boots"
    };

    public static final String DEFAULT_WEAPON =
        "minecraft:diamond_sword";

    public static final String DEFAULT_OFFHAND =
        "minecraft:shield";

    private DeadBotNPCConfig() {}
}
