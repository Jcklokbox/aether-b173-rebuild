package com.aetherteam.aether.mixin;

import com.aetherteam.aether.world.AetherChunkLighting;
import com.aetherteam.aether.world.AetherDimensions;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkCache;
import net.modificationstation.stationapi.impl.world.chunk.FlattenedChunk;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/** Moves only the neighbour-dependent skylight finalization across the ChunkCache insertion boundary. */
@Mixin(ChunkCache.class)
abstract class AetherChunkCacheMixin {
    @Shadow private World world;

    @Redirect(
            method = "loadChunk",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/chunk/Chunk;populateBlockLight()V")
    )
    private void aether_finishInitialSkylightAfterCacheInsert(Chunk chunk) {
        chunk.populateBlockLight();
        if (world.dimension.id == AetherDimensions.LEGACY_ID && chunk instanceof FlattenedChunk) {
            AetherChunkLighting.finishHeightGaps(chunk);
        }
    }
}
