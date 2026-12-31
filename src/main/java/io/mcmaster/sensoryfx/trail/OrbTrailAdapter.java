package io.mcmaster.sensoryfx.trail;

import io.mcmaster.sensoryfx.config.TrailEntryData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ExperienceOrb;

/** Experience-orb trail: scale = base + base * icon * 0.015. */
public class OrbTrailAdapter extends GenericTrailAdapter {

    public OrbTrailAdapter(Entity entity, TrailEntryData cfg) {
        super(entity, cfg);
    }

    @Override
    public double getTrailScale() {
        double base = cfg.width;
        return base + base * ((ExperienceOrb) entity).getIcon() * 0.015;
    }
}