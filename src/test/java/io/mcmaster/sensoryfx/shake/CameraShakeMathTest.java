package io.mcmaster.sensoryfx.shake;

import io.mcmaster.sensoryfx.math.EasingFunctions;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CameraShakeMathTest {

    private static final float EPS = 1.0E-4f;

    @Test
    void distanceFactorAttenuatesAndClamps() {
        assertEquals(0.0f, CameraShakeEffect.distanceFactor(2.0f, 1.0f, EasingFunctions::linear));
        assertEquals(1.0f, CameraShakeEffect.distanceFactor(0.0f, 1.0f, EasingFunctions::linear));
        assertEquals(0.5f, CameraShakeEffect.distanceFactor(0.5f, 1.0f, EasingFunctions::linear));
        assertEquals(0.0f, CameraShakeEffect.distanceFactor(1.0f, 1.0f, EasingFunctions::linear));
    }

    @Test
    void timeFactorEnvelopes() {
        assertEquals(0.0f, CameraShakeEffect.timeFactor(0, 10, 5, 100, EasingFunctions::linear, EasingFunctions::linear));
        assertEquals(0.5f, CameraShakeEffect.timeFactor(5, 10, 5, 100, EasingFunctions::linear, EasingFunctions::linear));
        assertEquals(1.0f, CameraShakeEffect.timeFactor(50, 10, 5, 100, EasingFunctions::linear, EasingFunctions::linear));
        assertEquals(0.4f, CameraShakeEffect.timeFactor(98, 10, 5, 100, EasingFunctions::linear, EasingFunctions::linear));
        assertEquals(1.0f, CameraShakeEffect.timeFactor(0, 0, 0, 100, EasingFunctions::linear, EasingFunctions::linear));
    }

    @Test
    void offsetChannelUsesOwnFadeEasings() {
        CameraShakeEffect effect = CameraShakeEffect.builder()
                .duration(20)
                .fadeInTime(10)
                .fadeOutTime(0)
                .rotationAmplitude(1.0f)
                .offsetAmplitude(1.0f)
                .rotationFadeInEasing(EasingFunctions::linear)
                .offsetFadeInEasing(EasingFunctions::easeInQuad)
                .build();
        effect.ticksElapsed = 5; // progress = 0.5
        assertEquals(0.5f, effect.rotationAmplitudeAt(0.0f), EPS);
        assertEquals(0.25f, effect.offsetAmplitudeAt(0.0f), EPS);
    }

    @Test
    void fadeOutResolution() {
        CameraShakeEffect e = CameraShakeEffect.builder().duration(20).fadeInTime(5).fadeOutTime(-1).build();
        assertEquals(15, e.resolveFadeOutTicks());
        CameraShakeEffect e2 = CameraShakeEffect.builder().duration(20).fadeInTime(5).fadeOutTime(7).build();
        assertEquals(7, e2.resolveFadeOutTicks());
    }

    @Test
    void builderDefaults() {
        CameraShakeEffect e = CameraShakeEffect.builder().build();
        assertEquals(20, e.getDurationTicks());
        assertEquals(20, e.resolveFadeOutTicks());
        assertTrue(e.getId() != null);
    }

    @Test
    void rotationSignalLookingStraightUp() {
        Vec3 look = new Vec3(0.0, 1.0, 0.0);
        Vec3 playerPos = Vec3.ZERO;
        Vec3 source = new Vec3(1.0, 0.0, 0.0);
        Vector3f freq = new Vector3f(1.0f, 1.0f, 1.0f);
        Vector3f out = CameraShakeEffect.computeRotationSignal(look, playerPos, source, freq, 0.25f, 1.0f, 1.0f);
        assertEquals(1.0f, out.x, EPS);
        assertEquals(0.0f, out.y, EPS);
        assertEquals(1.0f, out.z, EPS);
    }

    @Test
    void rotationSignalZeroedWhenAmplitudeOrSpeedNonPositive() {
        Vector3f out = CameraShakeEffect.computeRotationSignal(Vec3.ZERO, Vec3.ZERO, Vec3.ZERO,
                new Vector3f(1.0f, 1.0f, 1.0f), 0.25f, 0.0f, 1.0f);
        assertTrue(out.lengthSquared() == 0.0f);
        out = CameraShakeEffect.computeRotationSignal(Vec3.ZERO, Vec3.ZERO, Vec3.ZERO,
                new Vector3f(1.0f, 1.0f, 1.0f), 0.25f, 1.0f, 0.0f);
        assertTrue(out.lengthSquared() == 0.0f);
    }

    @Test
    void offsetSignalAlongViewDirection() {
        Vec3 eye = new Vec3(1.0, 0.0, 0.0);
        Vec3 source = Vec3.ZERO;
        Vector3f out = CameraShakeEffect.computeOffsetSignal(eye, source, 0.25f, 1.0f, 1.0f);
        assertEquals(1.0f, out.x, EPS);
        assertEquals(0.0f, out.y, EPS);
        assertEquals(0.0f, out.z, EPS);
    }

    @Test
    void offsetSignalZeroAtCoincidentPositions() {
        Vector3f out = CameraShakeEffect.computeOffsetSignal(Vec3.ZERO, Vec3.ZERO, 0.25f, 1.0f, 1.0f);
        assertTrue(out.lengthSquared() == 0.0f);
    }

    @Test
    void applyRotationAndOffsetPreservesLiveQuaternionOnZeroShakeAndHoistsSnapshot() {
        Quaternionf initial = new Quaternionf().rotationYXZ(0.4f, 0.3f, 0.0f);
        Quaternionf cam = new Quaternionf(initial);
        float[] moved = new float[3];
        CameraShakeEffect.applyRotationAndOffset(cam, new Vector3f(), new Vector3f(),
                (x, y, z) -> { moved[0] = x; moved[1] = y; moved[2] = z; });
        assertEquals(initial.x, cam.x, EPS);
        assertEquals(initial.y, cam.y, EPS);
        assertEquals(initial.z, cam.z, EPS);
        assertEquals(initial.w, cam.w, EPS);

        // Non-zero rotation + offset: offset must use pre-rotation snapshot, and input vectors stay unmutated
        Vector3f rotIn = new Vector3f(0.5f, 0.0f, 0.0f);
        Vector3f offIn = new Vector3f(1.0f, 0.0f, 0.0f);
        Vector3f expectedLocalOff = new Vector3f(offIn).rotate(new Quaternionf(initial).conjugate());

        CameraShakeEffect.applyRotationAndOffset(cam, rotIn, offIn,
                (x, y, z) -> { moved[0] = x; moved[1] = y; moved[2] = z; });

        assertEquals(0.5f, rotIn.x, EPS);
        assertEquals(1.0f, offIn.x, EPS);
        assertNotEquals(initial.x, cam.x);
        assertEquals(-expectedLocalOff.z, moved[0], EPS);
        assertEquals(expectedLocalOff.y, moved[1], EPS);
        assertEquals(expectedLocalOff.x, moved[2], EPS);
    }
}
