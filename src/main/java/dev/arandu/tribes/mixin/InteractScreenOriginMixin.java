package dev.arandu.tribes.mixin;

import dev.arandu.tribes.OriginUiRenderer;
import net.minecraft.client.gui.GuiGraphics;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Adds the dedicated "Origem" field to MCA's InteractScreen without using Traits.
 */
@Mixin(targets = "forge.net.conczin.mca.client.gui.InteractScreen", remap = false)
public abstract class InteractScreenOriginMixin {
    @Inject(method = "drawTextPopups(Lnet/minecraft/client/gui/GuiGraphics;)V", at = @At("TAIL"), remap = false)
    private void tribes$drawOriginField(GuiGraphics graphics, CallbackInfo ci) {
        OriginUiRenderer.drawOriginFromScreen(this, graphics);
    }
}
