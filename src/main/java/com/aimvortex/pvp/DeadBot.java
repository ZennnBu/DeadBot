
package com.aimvortex.pvp;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public final class DeadBot implements ModInitializer {

    public static final String MOD_ID = "deadbot";

    @Override
    public void onInitialize() {
        registerCommands();

        System.out.println("[DeadBot] Successfully initialized!");
    }

    private void registerCommands() {
        CommandRegistrationCallback.EVENT.register(
            (dispatcher, registryAccess, environment) -> {

                dispatcher.register(
                    Commands.literal("deadbot")

                        .executes(context -> {
                            context.getSource().sendSuccess(
                                () -> Component.literal(
                                    "§5§lDEADBOT §8| §fPvP Training System"
                                ),
                                false
                            );
                            return 1;
                        })

                        .then(Commands.literal("help")
                            .executes(context -> {
                                var source = context.getSource();

                                source.sendSuccess(
                                    () -> Component.literal(
                                        "§5§lDEADBOT COMMANDS\n" +
                                        "§d/deadbot help §7- Show commands\n" +
                                        "§d/deadbot info §7- Mod information"
                                    ),
                                    false
                                );

                                return 1;
                            })
                        )

                        .then(Commands.literal("info")
                            .executes(context -> {
                                context.getSource().sendSuccess(
                                    () -> Component.literal(
                                        "§5DeadBot §7v1.0.0\n" +
                                        "§fMinecraft 26.2\n" +
                                        "§fFabric Server Mod\n" +
                                        "§7Developed by AimVortex"
                                    ),
                                    false
                                );

                                return 1;
                            })
                        )
                );
            }
        );
    }
}
