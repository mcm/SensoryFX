package io.mcmaster.sensoryfx;

import io.mcmaster.sensoryfx.config.FxConfigHub;
import io.mcmaster.sensoryfx.trail.TrailProviderHub;
import it.hurts.shatterbyte.shatterlib.client.config.MultipleConfigScreen;
import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

/**
 * Client bootstrap: initializes configuration files, registers NeoForge's in-game
 * config screen factory, and binds entity-trail providers.
 */
public final class SensoryFxClient {

    public static final String DISPLAY_NAME = "SensoryFX";

    private SensoryFxClient() {
    }

    public static void init(ModContainer container) {
        FxConfigHub.init();
        TrailProviderHub.registerAll(FxConfigHub.trail.entityPresets);
        container.registerExtensionPoint(
                IConfigScreenFactory.class,
                (modContainer, parentScreen) -> new MultipleConfigScreen(FxConfigHub.MOD_ID, parentScreen)
        );
    }
}
