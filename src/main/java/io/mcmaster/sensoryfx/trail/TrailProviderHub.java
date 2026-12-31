package io.mcmaster.sensoryfx.trail;

import io.mcmaster.sensoryfx.config.FxConfigHub;
import io.mcmaster.sensoryfx.preset.FxPresets;
import io.mcmaster.sensoryfx.preset.TrailPreset;
import it.hurts.shatterbyte.shatterlib.module.particle.trail.EntityTrailProvider;
import it.hurts.shatterbyte.shatterlib.module.particle.trail.EntityTrailRegistry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.entity.projectile.arrow.Arrow;
import net.minecraft.world.entity.projectile.throwableitemprojectile.AbstractThrownPotion;

import java.util.HashSet;
import java.util.Set;

/**
 * Registers a trail-provider factory for each entity type that has a trail preset.
 * Factories look the preset up when an entity spawns, so resource reloads apply to
 * new entities; they return null while the preset or the trails module is disabled.
 */
public final class TrailProviderHub {

    /** ShatterLib has no way to unregister, so each type is registered at most once. */
    private static final Set<EntityType<?>> REGISTERED = new HashSet<>();

    private TrailProviderHub() {
    }

    /** Registers factories for preset IDs not seen before. IDs of absent entity types are ignored. */
    public static void registerMissing(Set<Identifier> ids) {
        for (Identifier id : ids) {
            BuiltInRegistries.ENTITY_TYPE.getOptional(id).ifPresent(type -> {
                if (REGISTERED.add(type)) {
                    register(type, id);
                }
            });
        }
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void register(EntityType<?> type, Identifier id) {
        EntityTrailRegistry.registerProvider((EntityType) type, entity -> {
            if (FxConfigHub.main == null || !FxConfigHub.main.enableEntityTrails) {
                return null;
            }
            TrailPreset preset = FxPresets.ENTITY_TRAILS.get(id);
            return preset == null ? null : createAdapter(entity, preset);
        });
    }

    static EntityTrailProvider<Entity> createAdapter(Entity entity, TrailPreset preset) {
        if (entity instanceof Arrow arrow) {
            return new ArrowTrailAdapter(arrow, preset);
        }
        if (entity instanceof ExperienceOrb orb) {
            return new OrbTrailAdapter(orb, preset);
        }
        if (entity instanceof AbstractThrownPotion potion) {
            return new PotionTrailAdapter(potion, preset);
        }
        if (entity instanceof FireworkRocketEntity rocket) {
            return new RocketTrailAdapter(rocket, preset);
        }
        return new GenericTrailAdapter(entity, preset);
    }
}
