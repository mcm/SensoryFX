package io.mcmaster.sensoryfx.preset;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PresetTest {

    private static final Path ROOT = Path.of("src/main/resources/assets/minecraft/sensoryfx");

    private static <T> T parse(Codec<T> codec, String json) {
        return codec.parse(JsonOps.INSTANCE, JsonParser.parseString(json)).getOrThrow();
    }

    /** Decodes every bundled file and checks it has no keys the codec does not know. */
    private static <T> Map<String, T> bundled(String table, Codec<T> codec) throws IOException {
        Map<String, T> out = new HashMap<>();
        Set<String> known = Set.copyOf(knownKeys(table));
        try (Stream<Path> files = Files.list(ROOT.resolve(table))) {
            for (Path file : files.toList()) {
                String json = Files.readString(file);
                JsonElement element = JsonParser.parseString(json);
                assertTrue(known.containsAll(element.getAsJsonObject().keySet()), "Unknown key in " + file);
                out.put(file.getFileName().toString().replaceAll("\\.json$", ""), parse(codec, json));
            }
        }
        return out;
    }

    private static List<String> knownKeys(String table) {
        return switch (table) {
            case "screen_shake" -> List.of("enabled", "radius_scale", "rotation_strength", "position_strength",
                    "fov_strength", "rotation_frequency", "position_frequency", "fov_frequency",
                    "duration_ticks", "fade_in_ticks", "fade_out_ticks");
            case "chromatic_aberration" -> List.of("enabled", "radius_scale", "duration_ticks",
                    "fade_in_ticks", "fade_out_ticks", "intensity");
            case "entity_trails" -> List.of("enabled", "width", "segment_count", "speed_threshold",
                    "sample_interval", "head_color", "tail_color", "offset", "camera_pullback", "velocity_lag");
            default -> throw new IllegalArgumentException(table);
        };
    }

    @Test
    void bundledShakePresets() throws IOException {
        Map<String, ShakePreset> presets = bundled("screen_shake", ShakePreset.CODEC);
        assertEquals(17, presets.size());
        assertEquals(new ShakePreset(true, 0.6f, 0.14f, 0.22f, 0.12f, 7.0f, 5.5f, 7.0f, 12, 0, -1),
                presets.get("item.mace.smash_ground_heavy"));
    }

    @Test
    void bundledAberrationPresets() throws IOException {
        Map<String, AberrationPreset> presets = bundled("chromatic_aberration", AberrationPreset.CODEC);
        assertEquals(12, presets.size());
        assertEquals(new AberrationPreset(true, 1.0f, 55, 8, 22, 0.055f), presets.get("entity.warden.sonic_boom"));
    }

    @Test
    void bundledTrailPresets() throws IOException {
        Map<String, TrailPreset> presets = bundled("entity_trails", TrailPreset.CODEC);
        assertEquals(17, presets.size());
        assertEquals(new TrailPreset(true, 0.08f, 16, 0.002f, 1, 0x99FFF8E8, 0xCCFF5522,
                new Vec3(0.0, 0.22, 0.0), 0.0f, 0.85f), presets.get("firework_rocket"));
    }

    @Test
    void omittedFieldsUseDefaults() {
        assertEquals(new ShakePreset(true, 1.0f, 0.1f, 0.1f, 0.1f, 6.0f, 6.0f, 6.0f, 12, 0, -1),
                parse(ShakePreset.CODEC, "{}"));
        assertEquals(new AberrationPreset(true, 1.0f, 12, 0, -1, 0.03f), parse(AberrationPreset.CODEC, "{}"));
        assertEquals(new TrailPreset(true, 0.09f, 6, 0.02f, 1, 0xFFFFFFFF, 0x44FFFFFF, Vec3.ZERO, 0.0f, 0.2f),
                parse(TrailPreset.CODEC, "{}"));
    }

    @Test
    void invalidValuesAreRejected() {
        for (String json : List.of("{\"duration_ticks\": 0}", "{\"fade_out_ticks\": -2}", "{\"radius_scale\": 0}")) {
            assertTrue(ShakePreset.CODEC.parse(JsonOps.INSTANCE, JsonParser.parseString(json)).isError(), json);
        }
        assertTrue(TrailPreset.CODEC.parse(JsonOps.INSTANCE,
                JsonParser.parseString("{\"head_color\": \"#FFFFFF\"}")).isError());
    }

    @Test
    void disabledPresetsAreDroppedAndReloadReplacesTheTable() {
        PresetTable<AberrationPreset> table = new PresetTable<>("chromatic_aberration", AberrationPreset.CODEC);
        Identifier on = Identifier.parse("minecraft:on");
        Identifier off = Identifier.parse("minecraft:off");
        AberrationPreset preset = parse(AberrationPreset.CODEC, "{}");

        table.set(Map.of(on, preset, off, parse(AberrationPreset.CODEC, "{\"enabled\": false}")));
        assertEquals(Set.of(on), table.ids());
        assertNull(table.get(off));

        table.set(Map.of(off, preset));
        assertNull(table.get(on));
        assertEquals(preset, table.get(off));
    }
}
