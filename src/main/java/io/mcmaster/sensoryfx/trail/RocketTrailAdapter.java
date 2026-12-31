package io.mcmaster.sensoryfx.trail;

import io.mcmaster.sensoryfx.preset.TrailPreset;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;

/** Firework-rocket trail: fade-in color cycles through explosion colors. */
public class RocketTrailAdapter extends GenericTrailAdapter {

    public RocketTrailAdapter(Entity entity, TrailPreset cfg) {
        super(entity, cfg);
    }

    @Override
    public int getTrailFadeInColor() {
        return RocketTrailColors.cycleColor(((FireworkRocketEntity) entity).getExplosions(), entity.tickCount);
    }
}