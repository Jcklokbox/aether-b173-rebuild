package com.aetherteam.aether.mixin.client;

import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(World.class)
public interface WorldSaveIntervalAccessor {
    @Accessor("saveInterval")
    void aether_setSaveInterval(int interval);
}
