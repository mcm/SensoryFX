package io.mcmaster.sensoryfx.trail;

import io.mcmaster.sensoryfx.config.TrailEntryData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.arrow.Arrow;

/** Arrow trail: fade-in color is the arrow's stored color (config fade-in ignored). */
public class ArrowTrailAdapter extends GenericTrailAdapter {

    public ArrowTrailAdapter(Entity entity, TrailEntryData cfg) {
        super(entity, cfg);
    }

    @Override
    public int getTrailFadeInColor() {
        return ((Arrow) entity).getColor();
    }
}