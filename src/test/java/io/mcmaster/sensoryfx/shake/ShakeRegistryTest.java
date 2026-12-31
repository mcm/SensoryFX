package io.mcmaster.sensoryfx.shake;

import io.mcmaster.sensoryfx.config.FxConfigHub;
import io.mcmaster.sensoryfx.config.MainConfigData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ShakeRegistryTest {

    @BeforeEach
    void setUp() {
        FxConfigHub.main = new MainConfigData();
        ShakeRegistry.clear();
    }

    @Test
    void addIsGatedByMasterToggle() {
        ShakeRegistry.add(CameraShakeEffect.builder().uuid(UUID.randomUUID()).build());
        assertEquals(1, ShakeRegistry.size());

        FxConfigHub.main.enableScreenShake = false;
        ShakeRegistry.add(CameraShakeEffect.builder().uuid(UUID.randomUUID()).build());
        assertEquals(1, ShakeRegistry.size());

        FxConfigHub.main.enableScreenShake = true;
        ShakeRegistry.add(CameraShakeEffect.builder().uuid(UUID.randomUUID()).build());
        assertEquals(2, ShakeRegistry.size());
    }

    @Test
    void containsTracksUuids() {
        UUID uuid = UUID.randomUUID();
        assertFalse(ShakeRegistry.contains(uuid));
        ShakeRegistry.add(CameraShakeEffect.builder().uuid(uuid).build());
        assertTrue(ShakeRegistry.contains(uuid));
    }
}
