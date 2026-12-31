package io.mcmaster.sensoryfx.shake;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

/** Live-entity shake anchor; position is re-read every tick. */
public final class EntityShakeAnchor implements ShakeAnchor {

    private final Entity entity;

    public EntityShakeAnchor(Entity entity) {
        this.entity = entity;
    }

    @Override
    public Vec3 getPos() {
        return entity.position();
    }
}