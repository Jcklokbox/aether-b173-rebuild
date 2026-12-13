package com.aetherteam.aether.mixin.client;

import com.aetherteam.aether.world.AetherDimension;
import net.modificationstation.stationapi.api.client.world.dimension.TravelMessageProvider;
import org.spongepowered.asm.mixin.Mixin;

/** Supplies stable, localized travel messages instead of displaying the registry identifier. */
@Mixin(AetherDimension.class)
abstract class AetherDimensionTravelMessageMixin implements TravelMessageProvider {
    @Override
    public String getEnteringTranslationKey() {
        return "gui.aether.entering";
    }

    @Override
    public String getLeavingTranslationKey() {
        return "gui.aether.leaving";
    }
}
