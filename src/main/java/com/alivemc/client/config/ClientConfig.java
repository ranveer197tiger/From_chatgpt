package com.alivemc.client.config;

import com.alivemc.client.module.Module;
import com.alivemc.client.module.ModuleRegistry;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/** Persists module states and key codes in config/aliveclient.properties. */
public final class ClientConfig {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("aliveclient.properties");
    private static final Properties VALUES = new Properties();
    private static boolean loading;

    private ClientConfig() {}

    public static void load() {
        loading = true;
        try {
            if (Files.exists(FILE)) {
                try (Reader reader = Files.newBufferedReader(FILE)) {
                    VALUES.load(reader);
                }
            }
            for (Module module : ModuleRegistry.getModules()) {
                module.setEnabled(Boolean.parseBoolean(VALUES.getProperty("module." + module.getName(), "false")));
            }
        } catch (IOException exception) {
            System.err.println("[Alive Client] Could not load config: " + exception.getMessage());
        } finally {
            loading = false;
        }
    }

    public static int getKeyCode(String moduleName) {
        try {
            return Integer.parseInt(VALUES.getProperty("key." + moduleName, "-1"));
        } catch (NumberFormatException ignored) {
            return -1;
        }
    }

    public static void setKeyCode(String moduleName, int keyCode) {
        VALUES.setProperty("key." + moduleName, Integer.toString(keyCode));
        save();
    }

    public static void save() {
        if (loading) return;
        for (Module module : ModuleRegistry.getModules()) {
            VALUES.setProperty("module." + module.getName(), Boolean.toString(module.isEnabled()));
        }
        try {
            Files.createDirectories(FILE.getParent());
            try (Writer writer = Files.newBufferedWriter(FILE)) {
                VALUES.store(writer, "Alive Client configuration");
            }
        } catch (IOException exception) {
            System.err.println("[Alive Client] Could not save config: " + exception.getMessage());
        }
    }
}
