package com.aetherteam.aether.mixin.client;

import net.minecraft.client.gui.widget.ButtonWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ButtonWidget.class)
public interface ButtonWidgetAccessor {
    @Accessor("width") int aether_getWidth();
    @Accessor("width") void aether_setWidth(int width);
}
