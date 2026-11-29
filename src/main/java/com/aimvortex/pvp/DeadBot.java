
package com.aimvortex.pvp;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

public final class DeadBot implements ClientModInitializer {

    public static final String MOD_ID = "deadbot";

    private static boolean immortal = false;
    private static boolean continuousShield = false;
    private static boolean npcSpawned = false;

    private static String npcName = "Wemmbu";

    @Override
    public void onInitializeClient() {

        ClientCommandRegistrationCallback.EVENT.register(
            (dispatcher, registryAccess) -> {

                dispatcher.register(
                    ClientCommands.literal("deadbot")

                        .executes(context -> {
                            openGUI();
                            return 1;
                        })

                        .then(ClientCommands.literal("npc")
                            .executes(context -> {
                                openGUI();
                                return 1;
                            })
                        )

                        .then(ClientCommands.literal("spawn")
                            .executes(context -> {
                                spawnNPC();
                                return 1;
                            })
                        )

                        .then(ClientCommands.literal("remove")
                            .executes(context -> {
                                removeNPC();
                                return 1;
                            })
                        )

                        .then(ClientCommands.literal("armor")
                            .executes(context -> {
                                DeadBotEquipmentManager.equipDiamondKit();
                                return 1;
                            })
                        )

                        .then(ClientCommands.literal("immortal")
                            .executes(context -> {
                                immortal = !immortal;
                                send("§5Immortal: " + status(immortal));
                                return 1;
                            })
                        )

                        .then(ClientCommands.literal("continuous")
                            .executes(context -> {
                                continuousShield = !continuousShield;
                                send("§5Continuous Shield: " + status(continuousShield));
                                return 1;
                            })
                        )

                        .then(ClientCommands.literal("name")
                            .then(ClientCommands.argument(
                                "name",
                                com.mojang.brigadier.arguments.StringArgumentType.word()
                            ).executes(context -> {
                                npcName =
                                    com.mojang.brigadier.arguments.StringArgumentType.getString(
                                        context, "name"
                                    );

                                send("§dNPC Name: §f" + npcName);
                                return 1;
                            }))
                        )

                        .then(ClientCommands.literal("help")
                            .executes(context -> {
                                send(
                                    "§5§lDEADBOT COMMANDS\n" +
                                    "§d/deadbot npc §7- Open GUI\n" +
                                    "§d/deadbot spawn §7- Spawn NPC\n" +
                                    "§d/deadbot remove §7- Remove NPC\n" +
                                    "§d/deadbot armor §7- Apply Diamond Kit\n" +
                                    "§d/deadbot immortal §7- Toggle Immortal\n" +
                                    "§d/deadbot continuous §7- Toggle Shield\n" +
                                    "§d/deadbot name <name> §7- Rename NPC\n"
                                );
                                return 1;
                            })
                        )
                );
            }
        );

        System.out.println("[DeadBot] Initialized!");
    }

    public static void spawnNPC() {
        runServerCommand(
            "summon minecraft:mannequin ~ ~ ~ " +
            "{CustomName:'{\"text\":\"" + npcName + "\",\"color\":\"light_purple\"}'," +
            "CustomNameVisible:1b," +
            "immovable:1b," +
            "Tags:[\"deadbot_npc\"]}"
        );

        DeadBotEquipmentManager.equipDiamondKit();

        npcSpawned = true;
        send("§aDeadBot NPC spawn command sent!");
    }

    public static void removeNPC() {
        runServerCommand(
            "kill @e[type=minecraft:mannequin,tag=deadbot_npc]"
        );

        npcSpawned = false;
        send("§cDeadBot NPC removal command sent!");
    }

    private static void runServerCommand(String command) {
        Minecraft client = Minecraft.getInstance();

        if (client.player == null || client.getConnection() == null) {
            send("§cYou must be in a world!");
            return;
        }

        client.getConnection().sendCommand(command);
    }

    public static void openGUI() {
        Minecraft.getInstance().gui.setScreen(new DeadBotScreen());
    }

    public static boolean isImmortal() {
        return immortal;
    }

    public static boolean hasContinuousShield() {
        return continuousShield;
    }

    public static boolean isNPCSpawned() {
        return npcSpawned;
    }

    public static String getNPCName() {
        return npcName;
    }

    public static void toggleImmortal() {
        immortal = !immortal;
    }

    public static void toggleContinuousShield() {
        continuousShield = !continuousShield;
    }

    public static String status(boolean value) {
        return value ? "§aON" : "§cOFF";
    }

    public static void send(String message) {
        Minecraft client = Minecraft.getInstance();

        if (client.player != null) {
            client.gui.hud.getChat().addClientSystemMessage(
                Component.literal(message)
            );
        }
    }
}
