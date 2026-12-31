package io.mcmaster.sensoryfx;

import io.mcmaster.sensoryfx.config.FxConfigHub;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;

/**
 * NeoForge entry point for {@code sensoryfx}: client-only visual feedback effects
 * (screen shake, entity motion trails, and chromatic aberration).
 */
@Mod(FxConfigHub.MOD_ID)
public class SensoryFxMod {

    public SensoryFxMod(IEventBus modBus, ModContainer container) {
        if (FMLEnvironment.getDist() == Dist.CLIENT) {
            SensoryFxClient.init(modBus, container);
        }
    }
}
