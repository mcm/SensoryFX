package io.mcmaster.sensoryfx.config;

import it.hurts.shatterbyte.shatterlib.module.config.ConfigSide;
import it.hurts.shatterbyte.shatterlib.module.config.ShatterConfig;
import it.hurts.shatterbyte.shatterlib.module.config.type.annotation.Comment;
import it.hurts.shatterbyte.shatterlib.module.config.type.annotation.Exclude;

/**
 * Root SensoryFX client configuration ({@code sensoryfx}): per-module master toggles.
 */
public class MainConfigData extends ShatterConfig {

    public static final String FILE_NAME = "sensoryfx";

    @Exclude
    public static final int CONFIG_VERSION = 1;

    @Comment("Master toggle for camera screen-shake effects.")
    public boolean enableScreenShake = true;

    @Comment("Master toggle for entity ribbon trails.")
    public boolean enableEntityTrails = true;

    @Comment("Master toggle for chromatic-aberration pulses.")
    public boolean enableChromaticAberration = true;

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
