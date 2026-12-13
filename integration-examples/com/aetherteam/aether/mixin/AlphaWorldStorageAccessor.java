package com.aetherteam.aether.mixin;

import net.minecraft.world.storage.AlphaWorldStorage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.io.File;

/** Exposes the original Alpha save root without invoking a mapped storage method. */
@Mixin(AlphaWorldStorage.class)
public interface AlphaWorldStorageAccessor {
    @Accessor("dir")
    File aether_getDirectory();
}
