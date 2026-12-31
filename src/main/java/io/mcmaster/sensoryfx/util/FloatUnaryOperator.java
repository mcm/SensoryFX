package io.mcmaster.sensoryfx.util;

/**
 * Float-valued unary operator (the JDK provides no FloatUnaryOperator). Used for
 * easing curves in the shake envelope math.
 */
@FunctionalInterface
public interface FloatUnaryOperator {

    float applyAsFloat(float value);
}