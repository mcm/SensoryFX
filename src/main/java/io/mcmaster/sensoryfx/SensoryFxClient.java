package io.mcmaster.sensoryfx;

import io.mcmaster.sensoryfx.config.FxConfigHub;
import io.mcmaster.sensoryfx.preset.FxPresets;
import it.hurts.shatterbyte.shatterlib.client.config.MultipleConfigScreen;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

/**
 * Client bootstrap: initializes the configuration file, registers NeoForge's in-game
 * config screen factory, and registers the resource-pack preset loaders.
 */
public final class SensoryFxClient {

    public static final String DISPLAY_NAME = "SensoryFX";

    private SensoryFxClient() {
    }

    public static void init(IEventBus modBus, ModContainer container) {
        FxConfigHub.init();
        modBus.addListener(FxPresets::registerReloadListeners);
        container.registerExtensionPoint(
                IConfigScreenFactory.class,
                (modContainer, parentScreen) -> new MultipleConfigScreen(FxConfigHub.MOD_ID, parentScreen)
        );
    }
}
