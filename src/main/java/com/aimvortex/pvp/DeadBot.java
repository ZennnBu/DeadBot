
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
                                    "§d/deadbot npc §7- Open NPC GUI\n" +
                                    "§d/deadbot immortal §7- Toggle Immortal Mode\n" +
                                    "§d/deadbot continuous §7- Toggle Continuous Shield\n" +
                                    "§d/deadbot info §7- Mod Information"
                                );
                                return 1;
                            })
                        )

                        .then(ClientCommands.literal("info")
                            .executes(context -> {
                                send(
                                    "§5DeadBot §7v1.0.0\n" +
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

    public static void openGUI() {
        Minecraft.getInstance().setScreen(new DeadBotScreen());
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
            client.player.displayClientMessage(
                Component.literal(message),
                false
            );
        }
    }
}
