package com.aetherteam.aether.world;

import com.aetherteam.aether.Aether;
import net.mine_diver.unsafeevents.listener.EventListener;
import net.modificationstation.stationapi.api.event.registry.DimensionRegistryEvent;
import net.modificationstation.stationapi.api.mod.entrypoint.EntrypointManager;
import net.modificationstation.stationapi.api.registry.DimensionContainer;

import java.lang.invoke.MethodHandles;

/** Registers the Aether under legacy dimension ID 3. */
public final class AetherDimensions {
    static {
        EntrypointManager.registerLookup(MethodHandles.lookup());
    }

    public static final int LEGACY_ID = 3;
    public static final DimensionContainer<AetherDimension> AETHER = new DimensionContainer<>(AetherDimension::new);

    public AetherDimensions() {
    }

    @EventListener
    private static void registerDimensions(DimensionRegistryEvent event) {
        event.registry.register(Aether.NAMESPACE.id("aether"), LEGACY_ID, AETHER);
    }
}
