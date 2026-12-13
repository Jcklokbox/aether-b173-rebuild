package com.aetherteam.aether.mixin.client;

import net.minecraft.client.sound.SoundManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import paulscode.sound.SoundSystem;

@Mixin(SoundManager.class)
public interface SoundManagerAccessor {
    @Accessor("soundSystem")
    static SoundSystem aether_getSoundSystem() {
        throw new AssertionError();
    }

    @Accessor("soundSourceSuffix")
    int aether_getSoundSourceSuffix();

    @Accessor("timeUntilNextSong")
    void aether_setTimeUntilNextSong(int ticks);
}
