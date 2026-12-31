package io.mcmaster.sensoryfx.mixin;

import io.mcmaster.sensoryfx.config.FxConfigHub;
import io.mcmaster.sensoryfx.config.ShakeEntryData;
import io.mcmaster.sensoryfx.shake.CameraShakeEffect;
import io.mcmaster.sensoryfx.shake.PositionShakeAnchor;
import io.mcmaster.sensoryfx.shake.ShakeRegistry;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Spawns a configured camera shake when a matching client sound plays. */
@Mixin(ClientLevel.class)
public abstract class SoundShakeHook {

    @Inject(method = "playSound", at = @At("HEAD"))
    private void sensoryfx$onPlaySound(double x, double y, double z, SoundEvent event,
                                       SoundSource source, float volume, float pitch,
                                       boolean distant, long seed, CallbackInfo ci) {
        if (FxConfigHub.shake == null) {
            return;
        }
        ShakeEntryData entry = FxConfigHub.shake.soundPresets
                .get(event.location().toString());
        if (entry == null) {
            return;
        }
        int fadeOut = entry.fadeOutTicks == -1 ? entry.durationTicks : entry.fadeOutTicks;
        ShakeRegistry.add(CameraShakeEffect.builder()
                .anchor(new PositionShakeAnchor(x, y, z))
                .rangeMultiplier(event.getRange(volume) * entry.radiusScale)
                .rotationAmplitude(entry.rotStrength)
                .offsetAmplitude(entry.posStrength)
                .fovAmplitude(entry.fovStrength)
                .rotationSpeed(entry.rotFrequency)
                .offsetSpeed(entry.posFrequency)
                .fovSpeed(entry.fovFrequency)
                .duration((int) (entry.durationTicks / pitch))
                .fadeInTime((int) (entry.fadeInTicks / pitch))
                .fadeOutTime(fadeOut)
                .build());
    }
}
