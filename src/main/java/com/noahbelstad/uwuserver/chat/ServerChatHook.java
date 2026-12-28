package com.noahbelstad.uwuserver.chat;

import com.noahbelstad.uwuserver.config.UwuServerConfig;
import net.fabricmc.fabric.api.message.v1.ServerMessageDecoratorEvent;
import net.minecraft.network.chat.Component;

public final class ServerChatHook {
    private ServerChatHook() {
    }

    public static void register() {
        ServerMessageDecoratorEvent.EVENT.register(
                ServerMessageDecoratorEvent.CONTENT_PHASE,
                (sender, message) -> {
                    if (!UwuServerConfig.isEnabled()) {
                        return message;
                    }
                    // Plain-string transformation preserves protected tokens (@, :, _, \, §, links, commands)
                    // and caps output at 256 characters.
                    String transformed = Uwufier.transformChatMessage(message.getString());
                    return Component.literal(transformed);
                }
        );
    }
}
