package io.mcmaster.sensoryfx.util;

/**
 * Float-valued supplier (the JDK provides no FloatSupplier). Used for live
 * fall-shake amplitude/speed re-evaluation.
 */
@FunctionalInterface
public interface FloatSupplier {

    float getAsFloat();
}