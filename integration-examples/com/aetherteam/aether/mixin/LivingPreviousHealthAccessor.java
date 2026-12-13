package com.aetherteam.aether.mixin;

import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(LivingEntity.class)
public interface LivingPreviousHealthAccessor {
    @Accessor("prevHealth") void aether_setPreviousHealth(int value);
}
