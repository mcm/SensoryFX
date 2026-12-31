package io.mcmaster.sensoryfx.mixin;

import io.mcmaster.sensoryfx.config.FxConfigHub;
import io.mcmaster.sensoryfx.preset.AberrationPreset;
import io.mcmaster.sensoryfx.preset.FxPresets;
import it.hurts.shatterbyte.shatterlib.module.chromatic_aberration.ChromaticAberration;
import it.hurts.shatterbyte.shatterlib.module.chromatic_aberration.ChromaticAberrationManager;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Spawns a configured chromatic-aberration pulse when a matching client sound plays. */
@Mixin(ClientLevel.class)
public abstract class SoundAberrationHook {

    @Inject(method = "playSound", at = @At("HEAD"))
    private void sensoryfx$onPlaySound(double x, double y, double z, SoundEvent event,
                                       SoundSource source, float volume, float pitch,
                                       boolean distant, long seed, CallbackInfo ci) {
        if (FxConfigHub.main == null || !FxConfigHub.main.enableChromaticAberration) {
            return;
        }
        float strength = FxConfigHub.main.chromaticAberrationStrength;
        if (strength <= 0.0f) {
            return;
        }
        AberrationPreset entry = FxPresets.CHROMATIC_ABERRATION.get(event.location());
        if (entry == null) {
            return;
        }
        int fadeOut = entry.fadeOutTicks() == -1 ? entry.durationTicks() : entry.fadeOutTicks();
        ChromaticAberrationManager.add((Level) (Object) this, ChromaticAberration.builder(new Vec3(x, y, z))
                .radius(event.getRange(volume) * entry.radiusScale())
                .duration((int) (entry.durationTicks() / pitch))
                .fadeInTime((int) (entry.fadeInTicks() / pitch))
                .fadeOutTime(fadeOut)
                .strength(entry.intensity() * strength)
                .build());
    }
}
