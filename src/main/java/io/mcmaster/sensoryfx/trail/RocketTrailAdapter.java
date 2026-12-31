package io.mcmaster.sensoryfx.trail;

import io.mcmaster.sensoryfx.config.TrailEntryData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;

/** Firework-rocket trail: fade-in color cycles through explosion colors. */
public class RocketTrailAdapter extends GenericTrailAdapter {

    public RocketTrailAdapter(Entity entity, TrailEntryData cfg) {
        super(entity, cfg);
    }

    @Override
    public int getTrailFadeInColor() {
        return RocketTrailColors.cycleColor(((FireworkRocketEntity) entity).getExplosions(), entity.tickCount);
    }
}