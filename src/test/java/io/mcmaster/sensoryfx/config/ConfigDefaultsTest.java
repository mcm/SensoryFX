package io.mcmaster.sensoryfx.config;

import it.hurts.shatterbyte.shatterlib.module.config.type.annotation.Exclude;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ConfigDefaultsTest {

    @Test
    void defaults() {
        MainConfigData c = new MainConfigData();
        assertEquals("sensoryfx", c.getName());
        assertEquals(1, c.getSchemaVersion());
        assertTrue(c.enableScreenShake);
        assertTrue(c.enableEntityTrails);
        assertTrue(c.enableChromaticAberration);
        assertEquals(1.0f, c.screenShakeStrength);
        assertEquals(1.0f, c.chromaticAberrationStrength);
        assertEquals(0.0f, c.fallShake.strength);
        assertEquals(0.55f, c.fallShake.speedThreshold);
    }

    @Test
    void allFieldsHaveDecodableDefaults() {
        MainConfigData c = new MainConfigData();
        for (Field field : MainConfigData.class.getDeclaredFields()) {
            if (Modifier.isStatic(field.getModifiers()) || field.isAnnotationPresent(Exclude.class)) {
                continue;
            }
            assertTrue(c.getDefaultValue(field.getName(), field.getGenericType()).isPresent(),
                    "ShatterConfig.getDefaultValue failed for " + field.getName());
        }
    }

    @Test
    void changedValuesRoundTrip(@TempDir Path tempDir) {
        MainConfigData saved = new MainConfigData();
        saved.enableEntityTrails = false;
        saved.screenShakeStrength = 0.25f;
        saved.chromaticAberrationStrength = 0.5f;
        saved.fallShake.strength = 1.5f;
        saved.save(tempDir);

        MainConfigData loaded = new MainConfigData();
        loaded.load(tempDir, true);
        assertFalse(loaded.enableEntityTrails);
        assertEquals(0.25f, loaded.screenShakeStrength);
        assertEquals(0.5f, loaded.chromaticAberrationStrength);
        assertEquals(1.5f, loaded.fallShake.strength);
    }
}
