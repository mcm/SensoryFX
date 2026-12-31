package io.mcmaster.sensoryfx.mixin;

import io.mcmaster.sensoryfx.shake.CameraShakeEffect;
import io.mcmaster.sensoryfx.shake.ShakeRegistry;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** H5: applies summed shake rotation/offset to the camera after alignWithEntity. */
@Mixin(Camera.class)
public abstract class CameraShakeHook {

    @Shadow
    protected abstract void move(float x, float y, float z);

    @Shadow
    public abstract float getCameraEntityPartialTicks(DeltaTracker tracker);

    @Inject(method = "update",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Camera;alignWithEntity(F)V", shift = At.Shift.AFTER))
    private void sensoryfx$applyShake(DeltaTracker tracker, CallbackInfo ci) {
        float partialTicks = getCameraEntityPartialTicks(tracker);
        Vector3f rotationSum = new Vector3f();
        Vector3f offsetSum = new Vector3f();
        ShakeRegistry.accumulate(rotationSum, offsetSum, partialTicks);
        CameraShakeEffect.applyToCamera((Camera) (Object) this, rotationSum, offsetSum, this::move);
    }
}