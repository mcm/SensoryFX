package io.mcmaster.sensoryfx.preset;

import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import net.minecraft.resources.FileToIdConverter;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;
import org.slf4j.Logger;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * Presets of one kind, loaded from {@code assets/<namespace>/sensoryfx/<name>/<path>.json}
 * where {@code <namespace>:<path>} is the sound or entity ID. Replaced on every resource reload.
 */
public class PresetTable<T extends FxPreset> extends SimpleJsonResourceReloadListener<T> {

    private static final Logger LOGGER = LogUtils.getLogger();

    private final String name;
    private volatile Map<Identifier, T> presets = Map.of();

    public PresetTable(String name, Codec<T> codec) {
        super(codec, FileToIdConverter.json("sensoryfx/" + name));
        this.name = name;
    }

    public String name() {
        return name;
    }

    /** The active preset for an ID, or null if there is none or it is disabled. */
    public T get(Identifier id) {
        return presets.get(id);
    }

    public Set<Identifier> ids() {
        return presets.keySet();
    }

    @Override
    protected void apply(Map<Identifier, T> loaded, ResourceManager manager, ProfilerFiller profiler) {
        set(loaded);
        LOGGER.info("Loaded {} SensoryFX {} presets", presets.size(), name);
    }

    void set(Map<Identifier, T> loaded) {
        Map<Identifier, T> active = new HashMap<>(loaded);
        active.values().removeIf(preset -> !preset.enabled());
        presets = Map.copyOf(active);
    }
}
