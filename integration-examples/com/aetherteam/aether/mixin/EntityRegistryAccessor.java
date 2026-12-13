package com.aetherteam.aether.mixin;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityRegistry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.Map;

/** Load-only access to the legacy string aliases used by original ModLoader saves. */
@Mixin(EntityRegistry.class)
public interface EntityRegistryAccessor {
    @Accessor("idToClass")
    static Map<String, Class<? extends Entity>> aether_getIdToClass() {
        throw new AssertionError();
    }
}
