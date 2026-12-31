package io.mcmaster.sensoryfx.preset;

import io.mcmaster.sensoryfx.config.FxConfigHub;
import io.mcmaster.sensoryfx.trail.TrailProviderHub;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.profiling.ProfilerFiller;
import net.neoforged.neoforge.client.event.AddClientReloadListenersEvent;

import java.util.Map;

/** The three preset tables supplied by resource packs, including the mod's own defaults. */
public final class FxPresets {

    public static final PresetTable<ShakePreset> SCREEN_SHAKE =
            new PresetTable<>("screen_shake", ShakePreset.CODEC);

    public static final PresetTable<AberrationPreset> CHROMATIC_ABERRATION =
            new PresetTable<>("chromatic_aberration", AberrationPreset.CODEC);

    public static final PresetTable<TrailPreset> ENTITY_TRAILS =
            new PresetTable<>("entity_trails", TrailPreset.CODEC) {
                @Override
                protected void apply(Map<Identifier, TrailPreset> loaded, ResourceManager manager, ProfilerFiller profiler) {
                    super.apply(loaded, manager, profiler);
                    TrailProviderHub.registerMissing(ids());
                }
            };

    private FxPresets() {
    }

    public static void registerReloadListeners(AddClientReloadListenersEvent event) {
        register(event, SCREEN_SHAKE);
        register(event, CHROMATIC_ABERRATION);
        register(event, ENTITY_TRAILS);
    }

    private static void register(AddClientReloadListenersEvent event, PresetTable<?> table) {
        event.addListener(Identifier.fromNamespaceAndPath(FxConfigHub.MOD_ID, table.name()), table);
    }
}
