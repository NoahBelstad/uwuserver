package com.noahbelstad.uwuserver.command;

import com.mojang.brigadier.Command;
import com.noahbelstad.uwuserver.config.UwuServerConfig;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public final class UwuServerCommand {
    private UwuServerCommand() {
    }

    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, buildContext, selection) ->
                dispatcher.register(Commands.literal("uwuserver")
                        .executes(ctx -> {
                            String state = UwuServerConfig.isEnabled() ? "ON" : "OFF";
                            ctx.getSource().sendSuccess(() -> Component.literal("UwuServer is " + state + "."), false);
                            return Command.SINGLE_SUCCESS;
                        })
                        .then(Commands.literal("on")
                                .executes(ctx -> {
                                    UwuServerConfig.setEnabled(true);
                                    ctx.getSource().sendSuccess(() -> Component.literal("UwuServer enabled."), true);
                                    return Command.SINGLE_SUCCESS;
                                }))
                        .then(Commands.literal("off")
                                .executes(ctx -> {
                                    UwuServerConfig.setEnabled(false);
                                    ctx.getSource().sendSuccess(() -> Component.literal("UwuServer disabled."), true);
                                    return Command.SINGLE_SUCCESS;
                                }))));
    }
}
