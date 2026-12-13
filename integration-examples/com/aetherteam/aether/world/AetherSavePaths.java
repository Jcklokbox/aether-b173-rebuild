package com.aetherteam.aether.world;

import com.aetherteam.aether.mixin.AlphaWorldStorageAccessor;
import com.aetherteam.aether.mixin.WorldStorageAccessor;
import net.minecraft.world.World;
import net.minecraft.world.storage.AlphaWorldStorage;
import net.minecraft.world.storage.WorldStorage;

import java.io.File;

/** Compatibility boundary for original files stored directly below the Alpha world root. */
public final class AetherSavePaths {
    private AetherSavePaths() {
    }

    public static File worldRoot(World world) {
        WorldStorage storage = ((WorldStorageAccessor) world).aether_getStorage();
        return storage instanceof AlphaWorldStorage
                ? ((AlphaWorldStorageAccessor) storage).aether_getDirectory()
                : null;
    }

    public static boolean existsInWorldRoot(World world, String name) {
        File root = worldRoot(world);
        return root != null && new File(root, name).exists();
    }
}
