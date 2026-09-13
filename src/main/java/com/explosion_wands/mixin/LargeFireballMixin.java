package com.explosion_wands.mixin;

import com.explosion_wands.modMenu.ConfigManager;
import com.explosion_wands.modMenu.ModMenuSettings;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.hurtingprojectile.LargeFireball;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(LargeFireball.class)

public abstract class LargeFireballMixin {
    //Commented out, since having fireballs make fireblocks makes them way more fun, with performance that's not too noticeable without the fireblocks spawning
    ConfigManager configManager = new ConfigManager();

    @Redirect(
            method = "onHit",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/Level;explode(" +
                            "Lnet/minecraft/world/entity/Entity;" +
                            "D" +
                            "D" +
                            "D" +
                            "F" +
                            "Z" +
                            "Lnet/minecraft/world/level/Level$ExplosionInteraction;" +
                            ")V"
            )
    )

    private void cancelExplosionFire(Level instance, Entity source, double x, double y, double z, float r, boolean fire, Level.ExplosionInteraction blockInteraction) {
            LargeFireball spawnedFireball = (LargeFireball)(Object)this;
            boolean fireballTag = spawnedFireball.entityTags().contains("fireball");
            if(!ConfigManager.get().shouldSpawnFire) {
                fireballTag = false;
        }
                instance.explode(source, x, y, z, r, fireballTag, blockInteraction);
    }

}
