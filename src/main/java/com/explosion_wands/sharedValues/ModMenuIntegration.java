package com.explosion_wands.sharedValues;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import dev.isxander.yacl3.api.*;
import dev.isxander.yacl3.api.controller.IntegerSliderControllerBuilder;
import dev.isxander.yacl3.api.controller.TickBoxControllerBuilder;
import net.minecraft.network.chat.Component;
import org.jspecify.annotations.NonNull;

import java.util.Collections;

public class ModMenuIntegration implements ModMenuApi {

    @Override
    //Visible config screen
    public @NonNull ConfigScreenFactory<?> getModConfigScreenFactory() {
        //Creating the config screen
        return parent -> YetAnotherConfigLib.createBuilder().title(Component.literal("Mod Settings")).
                //Category
                category(ConfigCategory.createBuilder().name(Component.literal("Fireball Wand Settings"))
                        //First group
                                .group(OptionGroup.createBuilder().name(Component.literal("General")).collapsed(false)
                                        //Fireblock option
                                        .option(Option.<Boolean>createBuilder().name(Component.literal("Disable Fireblocks")).description(OptionDescription.of(Component.literal("Enable or disable fireblocks from spawning from fireball wands"))).
                                binding(true, () -> ModMenuConfiguration.shouldSpawnFire, value -> ModMenuConfiguration.shouldSpawnFire = value)
                                .controller(TickBoxControllerBuilder::create).build()).build())
                        //Second group
                                .group(OptionGroup.createBuilder().name(Component.literal("Fireball")).collapsed(false)
                                .option(Option.<Integer>createBuilder().name(Component.literal("Fireball amount (default: 40)")).binding(40, () -> ModMenuConfiguration.fireballAmountBarrageWand, value -> ModMenuConfiguration.fireballAmountBarrageWand = value)
                                        .controller(opt -> IntegerSliderControllerBuilder.create(opt).range(1, 300).step(1)).build()).build())

                        .build()).save(ModMenuConfiguration::save).
                category(ConfigCategory.createBuilder().name(Component.literal("TNT Wand Settings"))
                                .group(OptionGroup.createBuilder().name(Component.literal("General")).collapsed(false)
                                        //Fireblock option
                                        .option(Option.<Boolean>createBuilder().name(Component.literal("Disable Fireblocks")).description(OptionDescription.of(Component.literal("Enable or disable fireblocks from spawning from fireball wands"))).
                                                binding(true, () -> ModMenuConfiguration.shouldSpawnFire, value -> ModMenuConfiguration.shouldSpawnFire = value)
                                                .controller(TickBoxControllerBuilder::create).build()).build()).build()).save(ModMenuConfiguration::save).build().generateScreen(parent);
    }
}
