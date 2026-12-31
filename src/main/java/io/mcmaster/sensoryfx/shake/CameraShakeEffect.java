package io.mcmaster.sensoryfx.shake;

import io.mcmaster.sensoryfx.math.EasingFunctions;
import io.mcmaster.sensoryfx.util.FloatSupplier;
import io.mcmaster.sensoryfx.util.FloatUnaryOperator;
import net.minecraft.client.Camera;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import java.util.Random;
import java.util.UUID;
import java.util.function.BooleanSupplier;

/**
 * Self-contained camera-shake effect: distance falloff, independent rotation/offset/FOV
 * fade envelopes, per-axis oscillation, 20 Hz stepping, and per-frame camera application.
 */
public final class CameraShakeEffect {

    /** Rotation sums are scaled by this factor (degrees) before converting to radians. */
    public static final float ROTATION_SCALE_DEGREES = 10.0f;
    private static final float DEG2RAD = (float) Math.PI / 180.0f;
    private static final Random RNG = new Random();

    private final ShakeAnchor anchor;

    private final float radiusScale;
    private final FloatSupplier rotAmp;
    private final FloatSupplier posAmp;
    private final FloatSupplier fovAmp;
    private final FloatSupplier rotFreq;
    private final FloatSupplier posFreq;
    private final FloatSupplier fovFreq;
    private final int totalTicks;
    private final int fadeInTicks;
    private final int fadeOutTicks;

    private final FloatUnaryOperator distAmpCurve;
    private final FloatUnaryOperator distFreqCurve;
    private final FloatUnaryOperator rotFadeInCurve;
    private final FloatUnaryOperator rotFadeOutCurve;
    private final FloatUnaryOperator posFadeInCurve;
    private final FloatUnaryOperator posFadeOutCurve;
    private final FloatUnaryOperator fovFadeInCurve;
    private final FloatUnaryOperator fovFadeOutCurve;

    private final BooleanSupplier expirationCheck;
    private final UUID id;

    public int ticksElapsed = 0;
    private final Vector3f axisFreqJitter = new Vector3f(
            0.8f + RNG.nextFloat() * 0.4f,
            0.8f + RNG.nextFloat() * 0.4f,
            0.8f + RNG.nextFloat() * 0.4f);
    private final Vector3f prevRotation = new Vector3f();
    private final Vector3f currRotation = new Vector3f();
    private final Vector3f prevOffset = new Vector3f();
    private final Vector3f currOffset = new Vector3f();

    private CameraShakeEffect(Builder b) {
        this.anchor = b.anchor;
        this.radiusScale = b.rangeMultiplier;
        this.rotAmp = b.rotationAmplitude;
        this.posAmp = b.offsetAmplitude;
        this.fovAmp = b.fovAmplitude;
        this.rotFreq = b.rotationSpeed;
        this.posFreq = b.offsetSpeed;
        this.fovFreq = b.fovSpeed;
        this.totalTicks = b.duration;
        this.fadeInTicks = b.fadeInTime;
        this.fadeOutTicks = b.fadeOutTime;
        this.distAmpCurve = b.distanceAmplitudeEasing;
        this.distFreqCurve = b.distanceSpeedEasing;
        this.rotFadeInCurve = b.rotationFadeInEasing;
        this.rotFadeOutCurve = b.rotationFadeOutEasing;
        this.posFadeInCurve = b.offsetFadeInEasing;
        this.posFadeOutCurve = b.offsetFadeOutEasing;
        this.fovFadeInCurve = b.fovFadeInEasing;
        this.fovFadeOutCurve = b.fovFadeOutEasing;
        this.expirationCheck = b.removeCondition;
        this.id = b.uuid != null ? b.uuid : UUID.randomUUID();
    }

    public static Builder builder() {
        return new Builder();
    }

    public UUID getId() {
        return id;
    }

    public int getDurationTicks() {
        return totalTicks;
    }

    /** Raw -1 resolves to {@code totalTicks - fadeInTicks}. */
    public int resolveFadeOutTicks() {
        return fadeOutTicks == -1 ? totalTicks - fadeInTicks : fadeOutTicks;
    }

    /** Distance attenuation factor; 0 beyond the radius, else eased clamp(1 - d/radius). */
    public static float distanceFactor(float d, float radius, FloatUnaryOperator easing) {
        if (d > radius) {
            return 0.0f;
        }
        float t = 1.0f - d / radius;
        if (t < 0.0f) {
            t = 0.0f;
        } else if (t > 1.0f) {
            t = 1.0f;
        }
        return easing.applyAsFloat(t);
    }

    /** Time envelope factor; 1 inside the sustain window. */
    public static float timeFactor(int elapsed, int fadeIn, int fadeOut, int duration,
                                   FloatUnaryOperator fadeInEasing, FloatUnaryOperator fadeOutEasing) {
        if (elapsed < fadeIn) {
            return fadeIn <= 0 ? 1.0f : fadeInEasing.applyAsFloat(elapsed / (float) fadeIn);
        }
        if (fadeOut > 0 && elapsed > duration - fadeOut) {
            return fadeOutEasing.applyAsFloat((duration - elapsed) / (float) fadeOut);
        }
        return 1.0f;
    }

    /** Evaluates distance * time envelope for a specific channel's fade curves. */
    float channelAmplitudeEnvelope(FloatSupplier amplitude, float d,
                                   FloatUnaryOperator fadeInCurve, FloatUnaryOperator fadeOutCurve) {
        float df = distanceFactor(d, radiusScale, distAmpCurve);
        if (df == 0.0f) {
            return 0.0f;
        }
        return amplitude.getAsFloat() * df
                * timeFactor(ticksElapsed, fadeInTicks, resolveFadeOutTicks(), totalTicks,
                        fadeInCurve, fadeOutCurve);
    }

    public float rotationAmplitudeAt(float d) {
        return channelAmplitudeEnvelope(rotAmp, d, rotFadeInCurve, rotFadeOutCurve);
    }

    public float offsetAmplitudeAt(float d) {
        return channelAmplitudeEnvelope(posAmp, d, posFadeInCurve, posFadeOutCurve);
    }

    private float speedEnvelope(FloatSupplier speed, float d) {
        float df = distanceFactor(d, radiusScale, distFreqCurve);
        if (df == 0.0f) {
            return 0.0f;
        }
        return speed.getAsFloat() * df;
    }

    /** FOV contribution: amplitude envelope only. */
    public float fovContribution(Vec3 playerPos) {
        float d = (float) playerPos.distanceTo(anchor.getPos());
        return channelAmplitudeEnvelope(fovAmp, d, fovFadeInCurve, fovFadeOutCurve);
    }

    /** Pure rotation-signal math; exposed for unit tests. */
    public static Vector3f computeRotationSignal(Vec3 look, Vec3 playerPos, Vec3 sourcePos,
                                                 Vector3f frequency, float t, float amplitude, float speed) {
        Vector3f out = new Vector3f();
        if (amplitude <= 0.0f || speed <= 0.0f) {
            return out;
        }
        Vec3 up = new Vec3(0.0, 1.0, 0.0);
        float pitchFactor = (float) look.dot(up);
        Vec3 toSource = sourcePos.subtract(playerPos);
        float yawFactor = (float) look.cross(up).dot(toSource.normalize());
        float twoPi = (float) (2.0 * Math.PI);
        out.x = (float) Math.sin(twoPi * speed * frequency.x * t) * amplitude * pitchFactor;
        out.y = (float) Math.sin(twoPi * speed * frequency.y * t) * amplitude * yawFactor;
        out.z = (float) Math.sin(twoPi * speed * frequency.z * t) * amplitude;
        return out;
    }

    /** Pure offset-signal math; exposed for unit tests. */
    public static Vector3f computeOffsetSignal(Vec3 eyePos, Vec3 sourcePos, float t,
                                               float amplitude, float speed) {
        Vector3f out = new Vector3f();
        if (amplitude <= 0.0f || speed <= 0.0f) {
            return out;
        }
        Vec3 dir = eyePos.subtract(sourcePos);
        if (dir.length() <= 1.0E-4) {
            return out;
        }
        float wave = (float) Math.sin(2.0 * Math.PI * speed * t);
        Vec3 scaled = dir.normalize().scale(amplitude * wave);
        out.set((float) scaled.x, (float) scaled.y, (float) scaled.z);
        return out;
    }

    /** 20 Hz tick: advance elapsed counter and step rotation/offset channels. */
    public void tick(Player player) {
        ticksElapsed++;
        prevRotation.set(currRotation);
        prevOffset.set(currOffset);

        Vec3 playerPos = player.position();
        Vec3 sourcePos = anchor.getPos();
        float d = (float) playerPos.distanceTo(sourcePos);
        float t = ticksElapsed / 20.0f;

        currRotation.set(computeRotationSignal(player.getLookAngle(), playerPos, sourcePos,
                axisFreqJitter, t, rotationAmplitudeAt(d), speedEnvelope(rotFreq, d)));
        currOffset.set(computeOffsetSignal(player.getEyePosition(), sourcePos, t,
                offsetAmplitudeAt(d), speedEnvelope(posFreq, d)));
    }

    public boolean isExpired() {
        return expirationCheck != null ? expirationCheck.getAsBoolean() : ticksElapsed >= totalTicks;
    }

    public Vector3f prevRotation() {
        return prevRotation;
    }

    public Vector3f currRotation() {
        return currRotation;
    }

    public Vector3f prevOffset() {
        return prevOffset;
    }

    public Vector3f currOffset() {
        return currOffset;
    }

    /** Per-frame Minecraft Camera entry point. */
    public static void applyToCamera(Camera camera, Vector3f rotationSum, Vector3f offsetSum, CameraMover mover) {
        applyRotationAndOffset(camera.rotation(), rotationSum, offsetSum, mover);
    }

    /**
     * Pure JOML camera-shake transform (unit-testable without Minecraft Camera):
     * hoists the pre-shake conjugate snapshot once, transforms rotation and offset sums
     * on fresh copies, post-multiplies Euler deltas onto {@code cameraRotation}, and
     * forwards camera-local translation to {@code mover}.
     */
    public static void applyRotationAndOffset(Quaternionf cameraRotation,
                                              Vector3f rotationSum,
                                              Vector3f offsetSum,
                                              CameraMover mover) {
        Quaternionf inverseSnapshot = new Quaternionf(cameraRotation).conjugate();
        if (rotationSum.lengthSquared() != 0.0f) {
            Vector3f localRot = new Vector3f(rotationSum).rotate(inverseSnapshot);
            float rx = localRot.x * ROTATION_SCALE_DEGREES * DEG2RAD;
            float ry = localRot.y * ROTATION_SCALE_DEGREES * DEG2RAD;
            float rz = localRot.z * ROTATION_SCALE_DEGREES * DEG2RAD;
            cameraRotation
                    .mul(new Quaternionf().rotationX(-rx))
                    .mul(new Quaternionf().rotationY(-ry))
                    .mul(new Quaternionf().rotationZ(-rz));
        }
        if (offsetSum.lengthSquared() != 0.0f) {
            Vector3f localPos = new Vector3f(offsetSum).rotate(inverseSnapshot);
            mover.move(-localPos.z, localPos.y, localPos.x);
        }
    }

    /** Callback wrapping protected {@code Camera#move}. */
    @FunctionalInterface
    public interface CameraMover {
        void move(float x, float y, float z);
    }

    public static final class Builder {
        private ShakeAnchor anchor;
        private float rangeMultiplier = 1.0f;
        private FloatSupplier rotationAmplitude = () -> 1.0f;
        private FloatSupplier offsetAmplitude = () -> 1.0f;
        private FloatSupplier fovAmplitude = () -> 1.0f;
        private FloatSupplier rotationSpeed = () -> 5.0f;
        private FloatSupplier offsetSpeed = () -> 5.0f;
        private FloatSupplier fovSpeed = () -> 5.0f;
        private int duration = 20;
        private int fadeInTime = 0;
        private int fadeOutTime = -1;
        private FloatUnaryOperator distanceAmplitudeEasing = EasingFunctions::easeOutCubic;
        private FloatUnaryOperator distanceSpeedEasing = EasingFunctions::easeOutQuad;
        private FloatUnaryOperator rotationFadeInEasing = EasingFunctions::linear;
        private FloatUnaryOperator rotationFadeOutEasing = EasingFunctions::linear;
        private FloatUnaryOperator offsetFadeInEasing = EasingFunctions::linear;
        private FloatUnaryOperator offsetFadeOutEasing = EasingFunctions::linear;
        private FloatUnaryOperator fovFadeInEasing = EasingFunctions::linear;
        private FloatUnaryOperator fovFadeOutEasing = EasingFunctions::linear;
        private BooleanSupplier removeCondition;
        private UUID uuid;

        public Builder anchor(ShakeAnchor v) {
            anchor = v;
            return this;
        }

        public Builder rangeMultiplier(float v) {
            rangeMultiplier = v;
            return this;
        }

        public Builder rotationAmplitude(float v) {
            rotationAmplitude = () -> v;
            return this;
        }

        public Builder rotationAmplitude(FloatSupplier v) {
            rotationAmplitude = v;
            return this;
        }

        public Builder offsetAmplitude(float v) {
            offsetAmplitude = () -> v;
            return this;
        }

        public Builder offsetAmplitude(FloatSupplier v) {
            offsetAmplitude = v;
            return this;
        }

        public Builder fovAmplitude(float v) {
            fovAmplitude = () -> v;
            return this;
        }

        public Builder fovAmplitude(FloatSupplier v) {
            fovAmplitude = v;
            return this;
        }

        public Builder rotationSpeed(float v) {
            rotationSpeed = () -> v;
            return this;
        }

        public Builder rotationSpeed(FloatSupplier v) {
            rotationSpeed = v;
            return this;
        }

        public Builder offsetSpeed(float v) {
            offsetSpeed = () -> v;
            return this;
        }

        public Builder offsetSpeed(FloatSupplier v) {
            offsetSpeed = v;
            return this;
        }

        public Builder fovSpeed(float v) {
            fovSpeed = () -> v;
            return this;
        }

        public Builder fovSpeed(FloatSupplier v) {
            fovSpeed = v;
            return this;
        }

        public Builder duration(int v) {
            duration = v;
            return this;
        }

        public Builder fadeInTime(int v) {
            fadeInTime = v;
            return this;
        }

        public Builder fadeOutTime(int v) {
            fadeOutTime = v;
            return this;
        }

        public Builder distanceAmplitudeEasing(FloatUnaryOperator v) {
            distanceAmplitudeEasing = v;
            return this;
        }

        public Builder distanceSpeedEasing(FloatUnaryOperator v) {
            distanceSpeedEasing = v;
            return this;
        }

        public Builder rotationFadeInEasing(FloatUnaryOperator v) {
            rotationFadeInEasing = v;
            return this;
        }

        public Builder rotationFadeOutEasing(FloatUnaryOperator v) {
            rotationFadeOutEasing = v;
            return this;
        }

        public Builder offsetFadeInEasing(FloatUnaryOperator v) {
            offsetFadeInEasing = v;
            return this;
        }

        public Builder offsetFadeOutEasing(FloatUnaryOperator v) {
            offsetFadeOutEasing = v;
            return this;
        }

        public Builder fovFadeInEasing(FloatUnaryOperator v) {
            fovFadeInEasing = v;
            return this;
        }

        public Builder fovFadeOutEasing(FloatUnaryOperator v) {
            fovFadeOutEasing = v;
            return this;
        }

        public Builder removeCondition(BooleanSupplier v) {
            removeCondition = v;
            return this;
        }

        public Builder uuid(UUID v) {
            uuid = v;
            return this;
        }

        public CameraShakeEffect build() {
            return new CameraShakeEffect(this);
        }
    }
}
