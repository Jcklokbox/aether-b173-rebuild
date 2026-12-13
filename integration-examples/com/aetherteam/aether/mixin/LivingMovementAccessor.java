package com.aetherteam.aether.mixin;

import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(LivingEntity.class)
public interface LivingMovementAccessor {
    @Accessor("forwardSpeed") float aether_getForwardSpeed();
    @Accessor("forwardSpeed") void aether_setForwardSpeed(float speed);
    @Accessor("sidewaysSpeed") float aether_getSidewaysSpeed();
    @Accessor("sidewaysSpeed") void aether_setSidewaysSpeed(float speed);
    @Accessor("jumping") boolean aether_isJumping();
}
