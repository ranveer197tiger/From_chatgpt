package com.alivemc.client;

import com.alivemc.client.module.ModuleRegistry;
import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class AliveClient implements ClientModInitializer {
    public static final String MOD_ID = "aliveclient";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        ModuleRegistry.registerDefaults();
        LOGGER.info("Alive Client initialized with {} modules.", ModuleRegistry.getModules().size());
    }
}