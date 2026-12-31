package io.mcmaster.sensoryfx.trail;

import io.mcmaster.sensoryfx.config.TrailEntryData;
import it.hurts.shatterbyte.shatterlib.module.particle.trail.EntityTrailProvider;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

/**
 * Base entity-trail adapter: position interpolation, speed gate, alive check, and configured palette.
 */
public class GenericTrailAdapter extends EntityTrailProvider<Entity> {

    protected final TrailEntryData cfg;

    public GenericTrailAdapter(Entity entity, TrailEntryData cfg) {
        super(entity);
        this.cfg = cfg;
    }

    @Override
    public int getTrailMaxLength() {
        return cfg.segmentCount;
    }

    @Override
    public int getTrailUpdateFrequency() {
        return cfg.sampleInterval;
    }

    @Override
    public double getTrailScale() {
        return cfg.width;
    }

    @Override
    public boolean isTrailGrowing() {
        return entity.getDeltaMovement().length() >= cfg.speedThreshold;
    }

    @Override
    public boolean isTrailAlive() {
        return entity.isAlive();
    }

    @Override
    public int getTrailFadeInColor() {
        return cfg.headColor;
    }

    @Override
    public int getTrailFadeOutColor() {
        return cfg.tailColor;
    }

    @Override
    public Vec3 getTrailPosition(float partialTicks) {
        Vec3 base = entity.tickCount > 1
                ? new Vec3(
                        Mth.lerp((double) partialTicks, entity.xo, entity.getX()),
                        Mth.lerp((double) partialTicks, entity.yo, entity.getY()),
                        Mth.lerp((double) partialTicks, entity.zo, entity.getZ()))
                : entity.position();
        Vec3 p = base
                .add(entity.getDeltaMovement().normalize().scale(-cfg.velocityLag))
                .add(cfg.offsetX, cfg.offsetY, cfg.offsetZ);
        Player player = nearestPlayer();
        if (player != null) {
            Vec3 away = p.subtract(player.getEyePosition(partialTicks));
            if (away.length() > 1.0E-4) {
                p = p.add(away.normalize().scale(cfg.cameraPullback));
            }
        }
        return p;
    }

    /** Nearest player within the trail render distance, or null. */
    protected Player nearestPlayer() {
        if (!(entity.level() instanceof ClientLevel clientLevel)) {
            return null;
        }
        double renderDistance = getTrailRenderDistance();
        Player nearest = null;
        double nearestDistSq = Double.MAX_VALUE;
        for (Player player : clientLevel.players()) {
            double distSq = player.position().distanceToSqr(entity.position());
            if (distSq <= renderDistance * renderDistance && distSq < nearestDistSq) {
                nearest = player;
                nearestDistSq = distSq;
            }
        }
        return nearest;
    }
}
