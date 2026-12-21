package com.example.nofireoverlay.mixin;

import net.minecraft.client.gui.hud.InGameOverlayRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * The on-screen fire overlay is drawn only in first person.
 * Cancelling it does not touch flames on the burning entity in third person.
 *
 * The handler intentionally takes only CallbackInfo: Mixin allows omitting the
 * target's parameters, so this survives signature changes between versions.
 */
@Mixin(InGameOverlayRenderer.class)
public class InGameOverlayRendererMixin {

    @Inject(method = "renderFireOverlay", at = @At("HEAD"), cancellable = true)
    private static void nofireoverlay$hideFire(CallbackInfo ci) {
        ci.cancel();
    }
}
