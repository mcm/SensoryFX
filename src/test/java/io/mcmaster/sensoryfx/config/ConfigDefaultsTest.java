package io.mcmaster.sensoryfx.config;

import it.hurts.shatterbyte.shatterlib.module.config.ShatterConfig;
import it.hurts.shatterbyte.shatterlib.module.config.type.annotation.Exclude;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ConfigDefaultsTest {

    @Test
    void fileNamesAndVersions() {
        assertEquals("sensoryfx", new MainConfigData().getName());
        assertEquals("sensoryfx/screen_shake", new ShakeModuleConfig().getName());
        assertEquals("sensoryfx/entity_trails", new TrailModuleConfig().getName());
        assertEquals("sensoryfx/chromatic_aberration", new AberrationModuleConfig().getName());
        assertEquals(1, new MainConfigData().getSchemaVersion());
        assertEquals(1, new ShakeModuleConfig().getSchemaVersion());
        assertEquals(1, new TrailModuleConfig().getSchemaVersion());
        assertEquals(1, new AberrationModuleConfig().getSchemaVersion());
    }

    @Test
    void mainConfigDefaults() {
        MainConfigData c = new MainConfigData();
        assertTrue(c.enableScreenShake);
        assertTrue(c.enableEntityTrails);
        assertTrue(c.enableChromaticAberration);
    }

    @Test
    void fallShakeDefaults() {
        FallShakeEntryData f = new ShakeModuleConfig().fallShake;
        assertEquals(0.0f, f.strength);
        assertEquals(0.55f, f.speedThreshold);
    }

    @Test
    void soundShakePresetsPresentAndValid() {
        ShakeModuleConfig c = new ShakeModuleConfig();
        List<String> keys = new ArrayList<>(c.soundPresets.keySet());
        assertEquals(17, keys.size());
        assertTrue(keys.contains("minecraft:entity.generic.explode"));
        assertTrue(keys.contains("minecraft:block.anvil.place"));
        assertTrue(keys.contains("minecraft:block.anvil.land"));
        assertTrue(keys.contains("minecraft:item.mace.smash_ground_heavy"));
        assertTrue(keys.contains("minecraft:entity.lightning_bolt.thunder"));
        assertTrue(keys.contains("minecraft:entity.warden.sonic_boom"));

        for (ShakeEntryData entry : c.soundPresets.values()) {
            assertTrue(entry.radiusScale > 0.0f);
            assertTrue(entry.durationTicks > 0);
            assertTrue(entry.fadeInTicks >= 0);
            assertTrue(entry.fadeOutTicks == -1 || entry.fadeOutTicks >= 0);
        }

        ShakeEntryData mace = c.soundPresets.get("minecraft:item.mace.smash_ground_heavy");
        assertNotNull(mace);
        assertEquals(0.6f, mace.radiusScale);
        assertEquals(12, mace.durationTicks);
    }

    @Test
    void trailPresetsPresentAndValid() {
        TrailModuleConfig c = new TrailModuleConfig();
        List<String> keys = new ArrayList<>(c.entityPresets.keySet());
        assertEquals(17, keys.size());
        assertTrue(keys.contains("minecraft:arrow"));
        assertTrue(keys.contains("minecraft:trident"));
        assertTrue(keys.contains("minecraft:firework_rocket"));
        assertTrue(keys.contains("minecraft:experience_orb"));

        for (TrailEntryData entry : c.entityPresets.values()) {
            assertTrue(entry.width > 0.0f);
            assertTrue(entry.segmentCount > 0);
            assertTrue(entry.sampleInterval > 0);
        }

        TrailEntryData trident = c.entityPresets.get("minecraft:trident");
        assertEquals(0xFF2CE6D8, trident.headColor);
        assertEquals(0x44006B73, trident.tailColor);

        TrailEntryData rocket = c.entityPresets.get("minecraft:firework_rocket");
        assertEquals(0.22f, rocket.offsetY);

        TrailEntryData defaults = new TrailEntryData();
        assertEquals(0.09f, defaults.width);
        assertEquals(6, defaults.segmentCount);
        assertEquals(0.02f, defaults.speedThreshold);
        assertEquals(1, defaults.sampleInterval);
    }

    @Test
    void aberrationPresetsPresentAndValid() {
        AberrationModuleConfig c = new AberrationModuleConfig();
        List<String> keys = new ArrayList<>(c.soundPresets.keySet());
        assertEquals(12, keys.size());
        assertTrue(keys.contains("minecraft:entity.generic.explode"));
        assertTrue(keys.contains("minecraft:entity.lightning_bolt.thunder"));
        assertTrue(keys.contains("minecraft:entity.warden.sonic_boom"));

        for (AberrationEntryData entry : c.soundPresets.values()) {
            assertTrue(entry.radiusScale > 0.0f);
            assertTrue(entry.durationTicks > 0);
            assertTrue(entry.intensity > 0.0f);
        }

        AberrationEntryData defaults = new AberrationEntryData();
        assertEquals(1.0f, defaults.radiusScale);
        assertEquals(12, defaults.durationTicks);
        assertEquals(0, defaults.fadeInTicks);
        assertEquals(-1, defaults.fadeOutTicks);
        assertEquals(0.03f, defaults.intensity);
    }

    @Test
    void allConfigFieldsDecodeDefaultValuesAndRoundTrip(@TempDir Path tempDir) {
        List<ShatterConfig> configs = List.of(
                new MainConfigData(),
                new ShakeModuleConfig(),
                new TrailModuleConfig(),
                new AberrationModuleConfig()
        );
        for (ShatterConfig cfg : configs) {
            for (Field field : cfg.getClass().getDeclaredFields()) {
                if (Modifier.isStatic(field.getModifiers()) || field.isAnnotationPresent(Exclude.class)) {
                    continue;
                }
                Optional<?> defVal = cfg.getDefaultValue(field.getName(), field.getGenericType());
                assertTrue(defVal.isPresent(),
                        "ShatterConfig.getDefaultValue failed for " + cfg.getClass().getSimpleName() + "." + field.getName());
            }
            cfg.save(tempDir);
            cfg.load(tempDir, true);
        }
    }
}
