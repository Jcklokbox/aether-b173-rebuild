package com.aetherteam.aether.entity;

import net.minecraft.world.World;

/** Client adapter for the original poison attachment particle. */
public final class PoisonParticleBridge {
    private static Factory factory = (world, x, y, z) -> { };

    private PoisonParticleBridge() {
    }

    public static void install(Factory factory) {
        PoisonParticleBridge.factory = factory;
    }

    static void spawn(World world, double x, double y, double z) {
        factory.spawn(world, x, y, z);
    }

    @FunctionalInterface
    public interface Factory {
        void spawn(World world, double x, double y, double z);
    }
}
