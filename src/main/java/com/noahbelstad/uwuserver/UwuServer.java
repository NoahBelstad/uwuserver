package com.noahbelstad.uwuserver;

import com.noahbelstad.uwuserver.chat.ServerChatHook;
import com.noahbelstad.uwuserver.command.UwuServerCommand;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class UwuServer implements ModInitializer {
	public static final String MOD_ID = "uwuserver";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ServerChatHook.register();
		UwuServerCommand.register();
		LOGGER.info("{} initialized.", MOD_ID);
	}
}
