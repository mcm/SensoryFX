package io.mcmaster.sensoryfx.config;

import it.hurts.shatterbyte.shatterlib.module.config.ConfigSide;
import it.hurts.shatterbyte.shatterlib.module.config.ShatterConfig;
import it.hurts.shatterbyte.shatterlib.module.config.type.annotation.Comment;
import it.hurts.shatterbyte.shatterlib.module.config.type.annotation.Exclude;
import it.hurts.shatterbyte.shatterlib.module.config.type.annotation.Range;

/**
 * Root SensoryFX client configuration ({@code sensoryfx}): master toggles, global strength
 * multipliers, and fall shake. Per-sound and per-entity presets come from resource packs.
 */
public class MainConfigData extends ShatterConfig {

    public static final String FILE_NAME = "sensoryfx";

    @Exclude
    public static final int CONFIG_VERSION = 1;

    @Comment("Master toggle for camera screen-shake effects.")
    public boolean enableScreenShake = true;

    @Comment("Multiplies the strength of every camera shake. 0 = none, 1 = as designed by the preset.")
    @Range(min = 0.0, max = 2.0, step = 0.05)
    public float screenShakeStrength = 1.0f;

    @Comment("Optional velocity-based fall shake. Set strength > 0 to enable.")
    public FallShakeEntryData fallShake = new FallShakeEntryData();

    @Comment("Master toggle for entity ribbon trails.")
    public boolean enableEntityTrails = true;

    @Comment("Master toggle for chromatic-aberration pulses.")
    public boolean enableChromaticAberration = true;

    @Comment("Multiplies the strength of every chromatic-aberration pulse. 0 = none, 1 = as designed by the preset.")
    @Range(min = 0.0, max = 2.0, step = 0.05)
    public float chromaticAberrationStrength = 1.0f;

    @Override
    public String getName() {
        return FILE_NAME;
    }

    @Override
    public ConfigSide getSide() {
        return ConfigSide.CLIENT;
    }

    @Override
    public int getSchemaVersion() {
        return CONFIG_VERSION;
    }
}
