package io.mcmaster.sensoryfx.shake;

import io.mcmaster.sensoryfx.config.FxConfigHub;
import net.minecraft.world.entity.player.Player;
import org.joml.Vector3f;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;

/**
 * Active camera-shake store keyed by UUID. Insertion is gated by the screen-shake
 * master toggle and output is scaled by the global strength setting; ticking steps and prunes expired effects at 20 Hz.
 */
public final class ShakeRegistry {

    private static final HashMap<UUID, CameraShakeEffect> EFFECTS = new HashMap<>();

    private ShakeRegistry() {
    }

    public static void add(CameraShakeEffect effect) {
        if (FxConfigHub.main == null || FxConfigHub.main.enableScreenShake) {
            EFFECTS.put(effect.getId(), effect);
        }
    }

    public static boolean contains(UUID uuid) {
        return EFFECTS.containsKey(uuid);
    }

    public static int size() {
        return EFFECTS.size();
    }

    public static void clear() {
        EFFECTS.clear();
    }

    /** 20 Hz tick: step active effects and remove expired instances. */
    public static void tick(Player player) {
        Iterator<Map.Entry<UUID, CameraShakeEffect>> it = EFFECTS.entrySet().iterator();
        while (it.hasNext()) {
            CameraShakeEffect effect = it.next().getValue();
            effect.tick(player);
            if (effect.isExpired()) {
                it.remove();
            }
        }
    }

    /** Global strength multiplier, applied on read so config changes affect running shakes. */
    private static float globalStrength() {
        return FxConfigHub.main == null ? 1.0f : Math.max(0.0f, FxConfigHub.main.screenShakeStrength);
    }

    /** Accumulate partial-tick-interpolated rotation and offset sums across active effects. */
    public static void accumulate(Vector3f rotationSum, Vector3f offsetSum, float partialTicks) {
        float strength = globalStrength();
        for (CameraShakeEffect effect : EFFECTS.values()) {
            rotationSum.add(new Vector3f(effect.prevRotation()).lerp(effect.currRotation(), partialTicks).mul(strength));
            offsetSum.add(new Vector3f(effect.prevOffset()).lerp(effect.currOffset(), partialTicks).mul(strength));
        }
    }

    /** Summed FOV amplitude envelope over all active effects. */
    public static float cumulativeFovAmplitude(net.minecraft.world.phys.Vec3 playerPos) {
        float sum = 0.0f;
        for (CameraShakeEffect effect : EFFECTS.values()) {
            sum += effect.fovContribution(playerPos);
        }
        return sum * globalStrength();
    }
}
