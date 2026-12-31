package io.mcmaster.sensoryfx.config;

/**
 * Configuration for velocity/fall-driven camera shake.
 */
public class FallShakeEntryData {

    /** Strength multiplier; values <= 0 disable velocity-driven fall shake. */
    public float strength = 0.0f;

    /** Minimum vertical-weighted speed required before fall shake activates. */
    public float speedThreshold = 0.55f;
}
