package io.mcmaster.sensoryfx.shake;

import org.joml.Vector3f;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FallShakeMathTest {

    private static final float EPS = 1.0E-5f;

    @Test
    void speedMetricWeightsVerticalMovement() {
        assertEquals(1.0f, FallShakeTrigger.speedMetric(new Vector3f(0.0f, -1.0f, 0.0f)), EPS);
        assertEquals(0.5f, FallShakeTrigger.speedMetric(new Vector3f(0.0f, 1.0f, 0.0f)), EPS);
        assertEquals(0.15f, FallShakeTrigger.speedMetric(new Vector3f(1.0f, 0.0f, 0.0f)), EPS);
        assertEquals(0.0f, FallShakeTrigger.speedMetric(new Vector3f(0.0f, 0.0f, 0.0f)), EPS);
    }

    @Test
    void amplitudeFormula() {
        assertEquals((float) Math.tanh(0.025), FallShakeTrigger.amplitude(1.0f, 0.5f, 0.0f, 1.0f), EPS);
        assertEquals((float) Math.tanh(0.75f * 0.05f), FallShakeTrigger.amplitude(10.0f, 0.5f, 0.0f, 1.0f), EPS);
        assertEquals((float) Math.tanh(0.025 + 10.0f * 5.0E-4f) * 0.5f,
                FallShakeTrigger.amplitude(1.0f, 0.5f, 10.0f, 0.5f), EPS);
    }

    @Test
    void speedFormula() {
        assertEquals(4.0f + (float) Math.log1p(0.00375), FallShakeTrigger.speed(1.0f, 0.5f, 0.0f, 1.0f), EPS);
        assertEquals(4.0f, FallShakeTrigger.speed(0.5f, 0.5f, 0.0f, 1.0f), EPS);
    }
}