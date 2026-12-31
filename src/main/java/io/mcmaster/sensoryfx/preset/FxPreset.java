package io.mcmaster.sensoryfx.preset;

/** A resource-pack preset. Packs disable a preset from a lower pack with {@code "enabled": false}. */
public interface FxPreset {

    boolean enabled();
}
