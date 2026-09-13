package com.explosion_wands.Dependencies;

import com.explosion_wands.modMenu.ConfigManager;
import net.fabricmc.api.ModInitializer;

public class ModMenuApiImpl implements ModInitializer {
    @Override
    public void onInitialize() {
        ConfigManager.load();
    }
}
