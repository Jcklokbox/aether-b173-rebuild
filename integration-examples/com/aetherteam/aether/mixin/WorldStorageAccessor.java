package com.aetherteam.aether.mixin;

import net.minecraft.world.World;
import net.minecraft.world.storage.WorldStorage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Exposes the concrete storage field without depending on World's mapped getter ABI. */
@Mixin(World.class)
public interface WorldStorageAccessor {
    @Accessor("storage")
    WorldStorage aether_getStorage();
}
