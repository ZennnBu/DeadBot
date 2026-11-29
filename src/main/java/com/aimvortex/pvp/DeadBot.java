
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
                                runServerCommand(
                                    "summon minecraft:mannequin ~ ~ ~ " +
                                    "{profile:{texture:\"deadbot:entity/Wemmbu.png\"," +
                                    "model:\"wide\"}," +
                                    "CustomName:'{\"text\":\"Wemmbu\",\"color\":\"light_purple\"}'," +
                                    "CustomNameVisible:1b," +
                                    "immovable:1b," +
                                    "Tags:[\"deadbot_npc\"]}"
                                );
                                return 1;
                            })
                        )

                        .then(ClientCommands.literal("remove")
                            .executes(context -> {
                                runServerCommand(
                                    "kill @e[type=minecraft:mannequin,tag=deadbot_npc]"
                                );
                                return 1;
                            })
                        )

                        .then(ClientCommands.literal("immortal")
                            .executes(context -> {
                                immortal = !immortal;
                                send("§5Immortal Mode: " + status(immortal));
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

                        .then(ClientCommands.literal("help")
                            .executes(context -> {
                                send(
                                    "§5§lDEADBOT COMMANDS\n" +
                                    "§d/deadbot npc §7- Open GUI\n" +
                                    "§d/deadbot spawn §7- Spawn Wemmbu NPC\n" +
                                    "§d/deadbot remove §7- Remove Wemmbu NPC\n" +
                                    "§d/deadbot immortal §7- Toggle Immortal\n" +
                                    "§d/deadbot continuous §7- Toggle Shield\n" +
                                    "§d/deadbot info §7- Mod Information"
                                );
                                return 1;
                            })
                        )

                        .then(ClientCommands.literal("info")
                            .executes(context -> {
                                send(
                                    "§5DeadBot v1.0.0\n" +
                                    "§fMinecraft 26.2\n" +
                                    "§fFabric Single-player Mod\n" +
                                    "§7Developed by AimVortex"
                                );
                                return 1;
                            })
                        )
                );
            }
        );

        System.out.println("[DeadBot] Client initialized!");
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
        Minecraft.getInstance().gui.setScreen(
            new DeadBotScreen()
        );
    }

    public static boolean isImmortal() {
        return immortal;
    }

    public static boolean hasContinuousShield() {
        return continuousShield;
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
