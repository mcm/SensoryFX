package io.mcmaster.sensoryfx.config;

import it.hurts.shatterbyte.shatterlib.module.config.ConfigManager;
import it.hurts.shatterbyte.shatterlib.platform.ShatterLibServices;

import java.nio.file.Path;

/**
 * Registers and loads the four client config files of the {@code sensoryfx} mod.
 * Loaded once at client init with default-backfill; there is no hot-reload hook.
 */
public final class FxConfigHub {

    public static final String MOD_ID = "sensoryfx";

    public static MainConfigData main;
    public static ShakeModuleConfig shake;
    public static TrailModuleConfig trail;
    public static AberrationModuleConfig aberration;

    private FxConfigHub() {
    }

    public static void init() {
        Path configDir = ShatterLibServices.platform().getConfigDirectory();

        main = new MainConfigData();
        shake = new ShakeModuleConfig();
        trail = new TrailModuleConfig();
        aberration = new AberrationModuleConfig();

        ConfigManager.register(MOD_ID, main);
        ConfigManager.register(MOD_ID, shake);
        ConfigManager.register(MOD_ID, trail);
        ConfigManager.register(MOD_ID, aberration);

        main.load(configDir, true);
        shake.load(configDir, true);
        trail.load(configDir, true);
        aberration.load(configDir, true);
    }
}