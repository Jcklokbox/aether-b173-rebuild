package com.aetherteam.aether.mixin;

import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Read-only adapter for the original Sun Spirit aura's fire-immunity check. */
@Mixin(Entity.class)
public interface EntityFireImmuneAccessor {
    @Accessor("fireImmune")
    boolean aether_isFireImmune();

    @Accessor("fireImmune")
    void aether_setFireImmune(boolean fireImmune);
}
