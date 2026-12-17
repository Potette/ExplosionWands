package com.explosion_wands.sharedValues;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import dev.isxander.yacl3.api.*;
import dev.isxander.yacl3.api.controller.FloatSliderControllerBuilder;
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
                        //Group: General
                                .group(OptionGroup.createBuilder().name(Component.literal("General")).collapsed(false)
                                        //Fireblock option
                                        .option(Option.<Boolean>createBuilder().name(Component.literal("Disable Fireblocks")).
                                                description(OptionDescription.of(Component.literal("Enable or disable fireblocks from spawning from fireball wands"))).
                                binding(true, () -> ModMenuConfiguration.shouldSpawnFire, value -> ModMenuConfiguration.shouldSpawnFire = value)
                                .controller(TickBoxControllerBuilder::create).build()).build())

                        //Group: Fireball Barrage
                                .group(OptionGroup.createBuilder().name(Component.literal("Fireball Barrage Wand")).collapsed(false)

                                //Option 1
                                .option(Option.<Integer>createBuilder().name(Component.literal("Amount"))
                                        .description(OptionDescription.of(Component.literal("Fireball amount")))
                                        .binding(40, () -> ModMenuConfiguration.fireballAmountBarrageWand, value -> ModMenuConfiguration.fireballAmountBarrageWand = value)
                                .controller(opt -> IntegerSliderControllerBuilder.create(opt).range(1, 200).step(1)).build())

                                //Option 2
                                .option(Option.<Integer>createBuilder().name(Component.literal("Explosion power"))
                                        .binding(10, () -> ModMenuConfiguration.explosionPowerBarrageWand, value -> ModMenuConfiguration.explosionPowerBarrageWand = value)
                                                .controller(opt -> IntegerSliderControllerBuilder.create(opt).range(1, 200).step(1)).build()).build())

                        //Group: Fireball Hitscan
                        .group(OptionGroup.createBuilder().name(Component.literal("Fireball Hitscan Wand")).collapsed(false)
                                //Option 1
                                .option(Option.<Float>createBuilder().
                                        name(Component.literal("Explosion power entity"))
                                        .description(OptionDescription.of(Component.literal("Explosion power when hitting an entity")))
                                        .binding(50F, () -> ModMenuConfiguration.explosionPowerEntityHitscan, value -> ModMenuConfiguration.explosionPowerOtherHitscan = value)
                                        .controller(opt -> FloatSliderControllerBuilder.create(opt).range(1F, 200F).step(1F)).build())
                                //Option 2
                                .option(Option.<Float>createBuilder().
                                        name(Component.literal("Explosion power other"))
                                        .description(OptionDescription.of(Component.literal("Explosion power when hitting other things than entities")))
                                        .binding(60F, () -> ModMenuConfiguration.explosionPowerEntityHitscan, value -> ModMenuConfiguration.explosionPowerOtherHitscan = value)
                                        .controller(opt -> FloatSliderControllerBuilder.create(opt).range(1F, 300F).step(1F)).build())
                        //Group: Fireball Scatter

                                .build()).build()).save(ModMenuConfiguration::save).build().generateScreen(parent);
    }
}
