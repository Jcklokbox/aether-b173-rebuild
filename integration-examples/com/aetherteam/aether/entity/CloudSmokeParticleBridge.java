package com.aetherteam.aether.entity;

import net.minecraft.world.World;

/** Keeps the original parachute particle implementation on the client classpath. */
public final class CloudSmokeParticleBridge {
    private static Factory factory = (world, x, y, z) -> { };

    private CloudSmokeParticleBridge() {
    }

    public static void install(Factory factory) {
        CloudSmokeParticleBridge.factory = factory;
    }

    static void spawn(World world, double x, double y, double z) {
        factory.spawn(world, x, y, z);
    }

    @FunctionalInterface
    public interface Factory {
        void spawn(World world, double x, double y, double z);
    }
}
