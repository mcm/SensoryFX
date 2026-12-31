package io.mcmaster.sensoryfx.mixin;

import io.mcmaster.sensoryfx.shake.ShakeRegistry;
import net.minecraft.client.player.AbstractClientPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * H4: adds the summed shake FOV amplitude to the vanilla FOV modifier.
 * The FOV speed value and partial-tick interpolation are intentionally unused.
 */
@Mixin(AbstractClientPlayer.class)
public abstract class FovShakeHook {

    @Inject(method = "getFieldOfViewModifier", at = @At("RETURN"), cancellable = true)
    private void sensoryfx$fov(boolean blurred, float modifier, CallbackInfoReturnable<Float> cir) {
        float sum = ShakeRegistry.cumulativeFovAmplitude(((AbstractClientPlayer) (Object) this).position());
        if (sum != 0.0f) {
            cir.setReturnValue(cir.getReturnValue() + sum);
        }
    }
}