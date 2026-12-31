package io.mcmaster.sensoryfx.shake;

import io.mcmaster.sensoryfx.config.FxConfigHub;
import io.mcmaster.sensoryfx.config.MainConfigData;
import net.minecraft.world.phys.Vec3;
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

    @Test
    void globalStrengthScalesFov() {
        ShakeRegistry.add(CameraShakeEffect.builder()
                .anchor(new PositionShakeAnchor(0.0, 0.0, 0.0))
                .rangeMultiplier(16.0f).fovAmplitude(0.4f).build());
        float full = ShakeRegistry.cumulativeFovAmplitude(Vec3.ZERO);
        assertTrue(full > 0.0f);

        FxConfigHub.main.screenShakeStrength = 0.5f;
        assertEquals(full * 0.5f, ShakeRegistry.cumulativeFovAmplitude(Vec3.ZERO), 1.0E-6f);

        FxConfigHub.main.screenShakeStrength = 0.0f;
        assertEquals(0.0f, ShakeRegistry.cumulativeFovAmplitude(Vec3.ZERO));
    }
}
