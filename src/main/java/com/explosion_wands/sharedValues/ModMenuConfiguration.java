package com.explosion_wands.sharedValues;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ModMenuConfiguration {
    public static boolean shouldSpawnFire = true;
    public static int fireballAmountBarrageWand = 40;

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    //The JSON configuration path
    private static final Path CONFIG_PATH = FabricLoader.getInstance().getConfigDir().resolve("explosion_wands.json");

    private static class Settings {
        boolean shouldSpawnFire = true;
        int fireballAmountBarrageWand = 40;
    }

    //Writes the current settings
    public static void save() {
        Settings settings = new Settings();

        settings.shouldSpawnFire = shouldSpawnFire;
        settings.fireballAmountBarrageWand = fireballAmountBarrageWand;
        try {
            Files.createDirectories(CONFIG_PATH.getParent());
            Files.writeString(CONFIG_PATH, GSON.toJson(settings));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    //Loads the settings
    public static void load() {
        if(!Files.exists(CONFIG_PATH)) {
            save();
        }

        try {
            Settings settings = GSON.fromJson(
                    Files.readString(CONFIG_PATH),
                    Settings.class
            );

            if(settings != null) {
                shouldSpawnFire = settings.shouldSpawnFire;
                fireballAmountBarrageWand = settings.fireballAmountBarrageWand;
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
