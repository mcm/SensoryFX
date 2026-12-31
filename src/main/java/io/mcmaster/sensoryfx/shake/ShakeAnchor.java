package io.mcmaster.sensoryfx.shake;

import net.minecraft.world.phys.Vec3;

/**
 * Anchor of a camera-shake effect: either a fixed position or a live entity.
 */
public interface ShakeAnchor {

    Vec3 getPos();
}