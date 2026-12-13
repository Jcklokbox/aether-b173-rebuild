package com.aetherteam.aether.mixin.client;

import com.aetherteam.aether.client.menu.AetherMenuPreview;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Screen.class)
abstract class ScreenPreviewPauseMixin {
    @Inject(method = "shouldPause", at = @At("HEAD"), cancellable = true)
    private void aether_allowPreviewWarmup(CallbackInfoReturnable<Boolean> cir) {
        if ((Object) this instanceof TitleScreen && AetherMenuPreview.isActive()) {
            cir.setReturnValue(AetherMenuPreview.shouldPause());
        }
    }

    @Inject(method = "removed", at = @At("TAIL"))
    private void aether_restorePreviewView(CallbackInfo ci) {
        if ((Object) this instanceof TitleScreen) {
            TitleScreen screen = (TitleScreen) (Object) this;
            AetherMenuPreview.leaveScreen(((ScreenAccessor) screen).aether_getMinecraft());
        }
    }
}
