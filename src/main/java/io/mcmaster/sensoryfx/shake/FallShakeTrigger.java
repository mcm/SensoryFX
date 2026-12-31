package io.mcmaster.sensoryfx.shake;

import io.mcmaster.sensoryfx.config.FxConfigHub;
import net.minecraft.world.entity.player.Player;
import org.joml.Vector3f;

import java.util.UUID;

/**
 * Velocity-driven fall shake (20 Hz, client-side). Uses a single fixed-UUID effect
 * slot so it does not stack with itself and re-triggers cleanly on subsequent falls.
 */
public final class FallShakeTrigger {

    public static final UUID FALL_SHAKE_UUID = UUID.fromString("8c59ab83-defb-4d3c-831c-ac8e582014fc");

    private FallShakeTrigger() {
    }

    /** Vertical-weighted speed metric: |velocity * (0.15, dy >= 0 ? 0.5 : 1.0, 0.15)|. */
    public static float speedMetric(Vector3f deltaMovement) {
        float yWeight = deltaMovement.y >= 0.0f ? 0.5f : 1.0f;
        return new Vector3f(
                deltaMovement.x * 0.15f,
                deltaMovement.y * yWeight,
                deltaMovement.z * 0.15f).length();
    }

    public static float amplitude(float s, float speedThreshold, float fallDistance, float strength) {
        return (float) Math.tanh(Math.min(s - speedThreshold, 0.75f) * 0.05f + fallDistance * 5.0E-4f) * strength;
    }

    public static float speed(float s, float speedThreshold, float fallDistance, float strength) {
        return 4.0f + (float) Math.log1p((s - speedThreshold) * 0.0075f + fallDistance * 5.0E-4f) * strength;
    }

    public static void onTick(Player player) {
        if (FxConfigHub.shake == null) {
            return;
        }
        float strength = FxConfigHub.shake.fallShake.strength;
        if (strength <= 0.0f) {
            return;
        }
        float threshold = FxConfigHub.shake.fallShake.speedThreshold;
        float s = speedMetric(new Vector3f(
                (float) player.getDeltaMovement().x,
                (float) player.getDeltaMovement().y,
                (float) player.getDeltaMovement().z));
        if (s <= threshold) {
            return;
        }
        if (ShakeRegistry.contains(FALL_SHAKE_UUID)) {
            return;
        }
        float effectiveStrength = player.isFallFlying() ? strength * 0.2f : strength;

        ShakeRegistry.add(CameraShakeEffect.builder()
                .anchor(new EntityShakeAnchor(player))
                .rangeMultiplier(1.0f)
                .rotationAmplitude(() -> amplitude(s, threshold, (float) player.fallDistance, effectiveStrength))
                .offsetAmplitude(() -> amplitude(s, threshold, (float) player.fallDistance, effectiveStrength))
                .fovAmplitude(() -> amplitude(s, threshold, (float) player.fallDistance, effectiveStrength))
                .rotationSpeed(() -> speed(s, threshold, (float) player.fallDistance, effectiveStrength))
                .offsetSpeed(() -> speed(s, threshold, (float) player.fallDistance, effectiveStrength))
                .fovSpeed(() -> speed(s, threshold, (float) player.fallDistance, effectiveStrength))
                .duration(Integer.MAX_VALUE)
                .fadeInTime(0)
                .fadeOutTime(0)
                .removeCondition(() -> speedMetric(new Vector3f(
                        (float) player.getDeltaMovement().x,
                        (float) player.getDeltaMovement().y,
                        (float) player.getDeltaMovement().z)) < threshold)
                .uuid(FALL_SHAKE_UUID)
                .build());
    }
}
