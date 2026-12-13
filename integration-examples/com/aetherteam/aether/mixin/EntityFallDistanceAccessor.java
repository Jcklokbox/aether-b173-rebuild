package com.aetherteam.aether.mixin;

import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Narrow accessor for the original parachute and Peaceful void-fall behavior. */
@Mixin(Entity.class)
public interface EntityFallDistanceAccessor {
    @Accessor("fallDistance")
    void aether_setFallDistance(float fallDistance);
}
