package com.aetherteam.aether.mixin.client;

import com.aetherteam.aether.client.menu.AetherMenuPreview;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
abstract class MinecraftPreviewWorldMixin {
    @Inject(method = "setWorld(Lnet/minecraft/world/World;Ljava/lang/String;Lnet/minecraft/entity/player/PlayerEntity;)V", at = @At("HEAD"))
    private void aether_detachPreviewBeforeReplacement(
            World world, String message, PlayerEntity player, CallbackInfo ci
    ) {
        AetherMenuPreview.beforeSetWorld((Minecraft) (Object) this, world);
    }
}
