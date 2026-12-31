package io.mcmaster.sensoryfx.math;

/**
 * Pure easing-curve library (33 functions) used by the screen-shake envelope math.
 * Every function maps normalized progress p in [0,1] to a float. Boundary contract:
 * f(0)=0 and f(1)=1 for all functions (back/elastic/bounce included), InOut curves are
 * continuous at p=0.5 with f(0.5)=0.5.
 */
public final class EasingFunctions {

    private EasingFunctions() {
    }

    public static float linear(float p) {
        return p;
    }

    public static float easeInSine(float p) {
        return (float) (1.0 - Math.cos(p * Math.PI / 2.0));
    }

    public static float easeOutSine(float p) {
        return (float) Math.sin(p * Math.PI / 2.0);
    }

    public static float easeInOutSine(float p) {
        return (float) (-(Math.cos(Math.PI * p) - 1.0) / 2.0);
    }

    public static float easeInQuad(float p) {
        return p * p;
    }

    public static float easeOutQuad(float p) {
        float q = 1.0f - p;
        return 1.0f - q * q;
    }

    public static float easeInOutQuad(float p) {
        return p < 0.5f ? 2.0f * p * p : 1.0f - (float) Math.pow(-2.0f * p + 2.0f, 2) / 2.0f;
    }

    public static float easeInCubic(float p) {
        return p * p * p;
    }

    public static float easeOutCubic(float p) {
        float q = 1.0f - p;
        return 1.0f - q * q * q;
    }

    public static float easeInOutCubic(float p) {
        return p < 0.5f ? 4.0f * p * p * p : 1.0f - (float) Math.pow(-2.0f * p + 2.0f, 3) / 2.0f;
    }

    public static float easeInQuart(float p) {
        return p * p * p * p;
    }

    public static float easeOutQuart(float p) {
        float q = 1.0f - p;
        return 1.0f - q * q * q * q;
    }

    public static float easeInOutQuart(float p) {
        return p < 0.5f ? 8.0f * p * p * p * p : 1.0f - (float) Math.pow(-2.0f * p + 2.0f, 4) / 2.0f;
    }

    public static float easeInQuint(float p) {
        return p * p * p * p * p;
    }

    public static float easeOutQuint(float p) {
        float q = 1.0f - p;
        return 1.0f - q * q * q * q * q;
    }

    public static float easeInOutQuint(float p) {
        return p < 0.5f ? 16.0f * p * p * p * p * p : 1.0f - (float) Math.pow(-2.0f * p + 2.0f, 5) / 2.0f;
    }

    public static float easeInExpo(float p) {
        return p == 0.0f ? 0.0f : (float) Math.pow(2.0, 10.0 * p - 10.0);
    }

    public static float easeOutExpo(float p) {
        return p == 1.0f ? 1.0f : 1.0f - (float) Math.pow(2.0, -10.0 * p);
    }

    public static float easeInOutExpo(float p) {
        if (p == 0.0f) {
            return 0.0f;
        }
        if (p == 1.0f) {
            return 1.0f;
        }
        return p < 0.5f
                ? (float) Math.pow(2.0, 20.0 * p - 10.0) / 2.0f
                : (2.0f - (float) Math.pow(2.0, -20.0 * p + 10.0)) / 2.0f;
    }

    public static float easeInCirc(float p) {
        return (float) (1.0 - Math.sqrt(1.0 - p * p));
    }

    public static float easeOutCirc(float p) {
        return (float) Math.sqrt(1.0 - (p - 1.0) * (p - 1.0));
    }

    public static float easeInOutCirc(float p) {
        return p < 0.5f
                ? (1.0f - (float) Math.sqrt(1.0 - (2.0f * p) * (2.0f * p))) / 2.0f
                : ((float) Math.sqrt(1.0 - (-2.0f * p + 2.0f) * (-2.0f * p + 2.0f)) + 1.0f) / 2.0f;
    }

    public static float easeInBack(float p) {
        return 2.70158f * p * p * p - 1.70158f * p * p;
    }

    public static float easeOutBack(float p) {
        float q = p - 1.0f;
        return 1.0f + 2.70158f * q * q * q + 1.70158f * q * q;
    }

    public static float easeInOutBack(float p) {
        return p < 0.5f
                ? ((2.0f * p) * (2.0f * p) * (7.189819f * p - 2.5949094f)) / 2.0f
                : ((2.0f * p - 2.0f) * (2.0f * p - 2.0f) * (3.5949094f * (2.0f * p - 2.0f) + 2.5949094f) + 2.0f) / 2.0f;
    }

    public static float easeInElastic(float p) {
        if (p == 0.0f) {
            return 0.0f;
        }
        if (p == 1.0f) {
            return 1.0f;
        }
        return (float) (-Math.pow(2.0, 10.0 * p - 10.0) * Math.sin((10.0 * p - 10.75) * 2.0 * Math.PI / 3.0));
    }

    public static float easeOutElastic(float p) {
        if (p == 0.0f) {
            return 0.0f;
        }
        if (p == 1.0f) {
            return 1.0f;
        }
        return (float) (Math.pow(2.0, -10.0 * p) * Math.sin((10.0 * p - 0.75) * 2.0 * Math.PI / 3.0) + 1.0);
    }

    public static float easeInOutElastic(float p) {
        if (p == 0.0f) {
            return 0.0f;
        }
        if (p == 1.0f) {
            return 1.0f;
        }
        return p < 0.5f
                ? (float) (-Math.pow(2.0, 20.0 * p - 10.0) * Math.sin((20.0 * p - 11.125) * 4.0 * Math.PI / 9.0)) / 2.0f
                : (float) (Math.pow(2.0, -20.0 * p + 10.0) * Math.sin((20.0 * p - 11.125) * 4.0 * Math.PI / 9.0)) / 2.0f + 1.0f;
    }

    public static float easeOutBounce(float p) {
        float n1 = 7.5625f;
        float d1 = 2.75f;
        if (p < 1.0f / d1) {
            return n1 * p * p;
        }
        if (p < 2.0f / d1) {
            float q = p - 1.5f / d1;
            return n1 * q * q + 0.75f;
        }
        if (p < 2.5f / d1) {
            float q = p - 2.25f / d1;
            return n1 * q * q + 0.9375f;
        }
        float q = p - 2.625f / d1;
        return n1 * q * q + 0.984375f;
    }

    public static float easeInBounce(float p) {
        return 1.0f - easeOutBounce(1.0f - p);
    }

    public static float easeInOutBounce(float p) {
        return p < 0.5f
                ? (1.0f - easeOutBounce(1.0f - 2.0f * p)) / 2.0f
                : (1.0f + easeOutBounce(2.0f * p - 1.0f)) / 2.0f;
    }
}