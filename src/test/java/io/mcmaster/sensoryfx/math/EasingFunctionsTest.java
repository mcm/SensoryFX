package io.mcmaster.sensoryfx.math;

import io.mcmaster.sensoryfx.util.FloatUnaryOperator;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class EasingFunctionsTest {

    private static final float EPS = 1.0E-4f;

    private static void assertBoundaries(String name, FloatUnaryOperator f) {
        assertEquals(0.0f, f.applyAsFloat(0.0f), EPS, name + " f(0)");
        assertEquals(1.0f, f.applyAsFloat(1.0f), EPS, name + " f(1)");
    }

    private static void assertInOutHalf(String name, FloatUnaryOperator f) {
        assertEquals(0.5f, f.applyAsFloat(0.5f), EPS, name + " f(0.5)");
        float before = f.applyAsFloat(0.5f - 1.0E-6f);
        float after = f.applyAsFloat(0.5f + 1.0E-6f);
        assertTrue(Math.abs(before - after) < 1.0E-2f, name + " continuous at 0.5");
    }

    @Test
    void allFunctionsSatisfyBoundaryContract() {
        List<FloatUnaryOperator> all = List.of(
                EasingFunctions::linear,
                EasingFunctions::easeInSine, EasingFunctions::easeOutSine, EasingFunctions::easeInOutSine,
                EasingFunctions::easeInQuad, EasingFunctions::easeOutQuad, EasingFunctions::easeInOutQuad,
                EasingFunctions::easeInCubic, EasingFunctions::easeOutCubic, EasingFunctions::easeInOutCubic,
                EasingFunctions::easeInQuart, EasingFunctions::easeOutQuart, EasingFunctions::easeInOutQuart,
                EasingFunctions::easeInQuint, EasingFunctions::easeOutQuint, EasingFunctions::easeInOutQuint,
                EasingFunctions::easeInExpo, EasingFunctions::easeOutExpo, EasingFunctions::easeInOutExpo,
                EasingFunctions::easeInCirc, EasingFunctions::easeOutCirc, EasingFunctions::easeInOutCirc,
                EasingFunctions::easeInBack, EasingFunctions::easeOutBack, EasingFunctions::easeInOutBack,
                EasingFunctions::easeInElastic, EasingFunctions::easeOutElastic, EasingFunctions::easeInOutElastic,
                EasingFunctions::easeOutBounce, EasingFunctions::easeInBounce, EasingFunctions::easeInOutBounce);
        assertEquals(31, all.size());
        for (int i = 0; i < all.size(); i++) {
            assertBoundaries("fn#" + i, all.get(i));
        }
    }

    @Test
    void inOutCurvesHitHalfAtMidpoint() {
        assertInOutHalf("inOutSine", EasingFunctions::easeInOutSine);
        assertInOutHalf("inOutQuad", EasingFunctions::easeInOutQuad);
        assertInOutHalf("inOutCubic", EasingFunctions::easeInOutCubic);
        assertInOutHalf("inOutQuart", EasingFunctions::easeInOutQuart);
        assertInOutHalf("inOutQuint", EasingFunctions::easeInOutQuint);
        assertInOutHalf("inOutExpo", EasingFunctions::easeInOutExpo);
        assertInOutHalf("inOutCirc", EasingFunctions::easeInOutCirc);
        assertInOutHalf("inOutBack", EasingFunctions::easeInOutBack);
        assertInOutHalf("inOutElastic", EasingFunctions::easeInOutElastic);
        assertInOutHalf("inOutBounce", EasingFunctions::easeInOutBounce);
    }

    @Test
    void quarterPointsMatchClosedForms() {
        assertEquals(0.25f, EasingFunctions.linear(0.25f), EPS);
        assertEquals(0.0625f, EasingFunctions.easeInQuad(0.25f), EPS);
        assertEquals(1.0f - 0.5625f, EasingFunctions.easeOutQuad(0.25f), EPS);
        assertEquals(2.0f * 0.0625f, EasingFunctions.easeInOutQuad(0.25f), EPS);
        assertEquals(0.015625f, EasingFunctions.easeInCubic(0.25f), EPS);
        assertEquals(0.00390625f, EasingFunctions.easeInQuart(0.25f), EPS);
        assertEquals(0.0009765625f, EasingFunctions.easeInQuint(0.25f), EPS);
        assertEquals(0.0f, EasingFunctions.easeInExpo(0.0f), EPS);
        assertEquals((float) Math.pow(2.0, -7.5), EasingFunctions.easeInExpo(0.25f), EPS);
        assertEquals(1.0f - (float) Math.pow(2.0, -2.5), EasingFunctions.easeOutExpo(0.25f), EPS);
    }

    @Test
    void bounceThresholdsAreExact() {
        float d1 = 2.75f;
        assertEquals(7.5625f * (1.0f / d1) * (1.0f / d1), EasingFunctions.easeOutBounce(1.0f / d1), 1.0E-4f);
        float p2 = 2.0f / d1;
        float q = p2 - 1.5f / d1;
        assertEquals(7.5625f * q * q + 0.75f, EasingFunctions.easeOutBounce(p2), 1.0E-4f);
        float p3 = 2.5f / d1;
        float q3 = p3 - 2.25f / d1;
        assertEquals(7.5625f * q3 * q3 + 0.9375f, EasingFunctions.easeOutBounce(p3), 1.0E-4f);
        assertEquals(1.0f, EasingFunctions.easeOutBounce(1.0f), EPS);
        assertEquals(0.0f, EasingFunctions.easeInBounce(0.0f), EPS);
        assertEquals(1.0f, EasingFunctions.easeInBounce(1.0f), EPS);
    }

    @Test
    void backCurvesOvershoot() {
        assertTrue(EasingFunctions.easeInBack(0.25f) < 0.0f, "easeInBack dips below 0");
        assertTrue(EasingFunctions.easeOutBack(0.75f) > 1.0f, "easeOutBack overshoots 1");
    }
}