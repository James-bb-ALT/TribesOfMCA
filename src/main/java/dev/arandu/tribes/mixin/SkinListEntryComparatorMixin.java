package dev.arandu.tribes.mixin;

import dev.arandu.tribes.SkinIdentifierOrder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Fixes MCA SkinListEntry.compareIdentifiers non-transitivity bug triggered when combining
 * numeric vanilla identifiers (e.g. mca:.../2.png) with modded non-numeric outfit IDs
 * (e.g. townstead:.../mill.png, tribesofmca:.../variant_01.png).
 */
@Mixin(targets = "forge.net.conczin.mca.resources.data.skin.SkinListEntry", remap = false)
public abstract class SkinListEntryComparatorMixin {
    @Inject(method = "compareIdentifiers(Ljava/lang/String;Ljava/lang/String;)I", at = @At("HEAD"), cancellable = true, remap = false)
    private static void tribes$enforceTotalOrderCompare(String a, String b, CallbackInfoReturnable<Integer> cir) {
        cir.setReturnValue(SkinIdentifierOrder.compareTotalOrder(a, b));
    }
}
