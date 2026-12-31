package io.mcmaster.sensoryfx.trail;

import io.mcmaster.sensoryfx.preset.TrailPreset;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.arrow.Arrow;

/** Arrow trail: fade-in color is the arrow's stored color (preset head color ignored). */
public class ArrowTrailAdapter extends GenericTrailAdapter {

    public ArrowTrailAdapter(Entity entity, TrailPreset cfg) {
        super(entity, cfg);
    }

    @Override
    public int getTrailFadeInColor() {
        return ((Arrow) entity).getColor();
    }
}