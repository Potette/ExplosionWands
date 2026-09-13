package com.explosion_wands.modMenu;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ConfigManager {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path configPath = FabricLoader.getInstance().getConfigDir().resolve("explosion_wands.json");
    private static ModMenuSettings modMenuSettings;

    public static void save(ModMenuSettings modMenuSettings) {
        try {
            String json = GSON.toJson(modMenuSettings);
            Files.writeString(configPath, json);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    public static void load() {
        ModMenuSettings modMenuSettings = new ModMenuSettings();
        modMenuSettings.shouldSpawnFire = true;

        ConfigManager.save(modMenuSettings);
    }

    public static ModMenuSettings get() {
        return modMenuSettings;
    }

}
