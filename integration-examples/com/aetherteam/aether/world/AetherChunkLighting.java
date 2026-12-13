package com.aetherteam.aether.world;

import net.minecraft.world.chunk.Chunk;
import net.modificationstation.stationapi.mixin.flattening.ChunkAccessor;

/** Completes the neighbour-dependent part of vanilla's initial skylight pass after cache insertion. */
public final class AetherChunkLighting {
    private AetherChunkLighting() {
    }

    public static void finishHeightGaps(Chunk chunk) {
        ChunkAccessor accessor = (ChunkAccessor) chunk;
        for (int localX = 0; localX < 16; ++localX) {
            for (int localZ = 0; localZ < 16; ++localZ) {
                accessor.invokeLightGaps(localX, localZ);
            }
        }
    }
}
