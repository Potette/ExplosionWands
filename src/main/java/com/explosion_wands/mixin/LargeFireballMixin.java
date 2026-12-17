package com.explosion_wands.mixin;

import com.explosion_wands.sharedValues.ModMenuConfiguration;
import com.explosion_wands.sharedValues.ModMenuIntegration;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.hurtingprojectile.LargeFireball;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(LargeFireball.class)

public abstract class LargeFireballMixin {
    //Commented out, since having fireballs make fireblocks makes them way more fun, with performance that's not too noticeable without the fireblocks spawning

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
            boolean shouldSpawnFire = ModMenuConfiguration.shouldSpawnFire;
            LargeFireball spawnedFireball = (LargeFireball)(Object)this;
            if(spawnedFireball.entityTags().contains("fireball")) {
                instance.explode(source, x, y, z, r, !shouldSpawnFire, blockInteraction);
            } else {
                instance.explode(source, x, y, z, r, shouldSpawnFire, blockInteraction);
            }
            //boolean shouldSpawnFire = spawnedFireball.entityTags().contains("fireball");
    }


}
