package io.mcmaster.sensoryfx.config;

import it.hurts.shatterbyte.shatterlib.module.config.ConfigManager;
import it.hurts.shatterbyte.shatterlib.platform.ShatterLibServices;

import java.nio.file.Path;

/**
 * Registers and loads the client config file of the {@code sensoryfx} mod.
 * Loaded once at client init with default-backfill; there is no hot-reload hook.
 */
public final class FxConfigHub {

    public static final String MOD_ID = "sensoryfx";

    public static MainConfigData main;

    private FxConfigHub() {
    }

    public static void init() {
        Path configDir = ShatterLibServices.platform().getConfigDirectory();

        main = new MainConfigData();

        ConfigManager.register(MOD_ID, main);

        main.load(configDir, true);
    }
}