package com.explosion_wands.sharedValues;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ModMenuConfiguration {

    //General
    public static boolean shouldSpawnFire = true;

    //Fireball Barrage Wand
    public static int fireballAmountBarrageWand = 40;
    public static int explosionPowerBarrageWand = 10;

    //Fireball Hitscan Wand
    public static float explosionPowerEntityHitscan = 50F;
    public static float explosionPowerOtherHitscan = 30F;

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    //The JSON configuration path
    private static final Path CONFIG_PATH = FabricLoader.getInstance().getConfigDir().resolve("explosion_wands.json");

    private static class Settings {
        //General
        boolean shouldSpawnFire = true;

        //Fireball Barrage
        int fireballAmountBarrageWand = 40;
        int explosionPowerBarrageWand = 10;

        //Fireball Hitscan
        float explosionPowerEntityHitscan = 50F;
        float explosionPowerOtherHitscan = 30F;
    }

    //Writes the current settings
    public static void save() {
        Settings settings = new Settings();

        //General
        settings.shouldSpawnFire = shouldSpawnFire;

        //Fireball Barrage
        settings.fireballAmountBarrageWand = fireballAmountBarrageWand;
        settings.explosionPowerBarrageWand = explosionPowerBarrageWand;

        //Fireball Hitscan
        settings.explosionPowerEntityHitscan = explosionPowerEntityHitscan;
        settings.explosionPowerOtherHitscan = explosionPowerOtherHitscan;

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

                //General
                shouldSpawnFire = settings.shouldSpawnFire;

                //Fireball Barrage
                fireballAmountBarrageWand = settings.fireballAmountBarrageWand;
                explosionPowerBarrageWand = settings.explosionPowerBarrageWand;

                //Fireball Hitscan
                explosionPowerEntityHitscan = settings.explosionPowerEntityHitscan;
                explosionPowerOtherHitscan = settings.explosionPowerOtherHitscan;
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
