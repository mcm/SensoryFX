package io.mcmaster.sensoryfx.shake;

import net.minecraft.world.phys.Vec3;

/** Fixed-position shake anchor. */
public final class PositionShakeAnchor implements ShakeAnchor {

    private final Vec3 pos;

    public PositionShakeAnchor(double x, double y, double z) {
        this(new Vec3(x, y, z));
    }

    public PositionShakeAnchor(Vec3 pos) {
        this.pos = pos;
    }

    @Override
    public Vec3 getPos() {
        return pos;
    }
}