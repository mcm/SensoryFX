package io.mcmaster.sensoryfx.trail;

import io.mcmaster.sensoryfx.config.TrailEntryData;
import it.hurts.shatterbyte.shatterlib.module.particle.trail.EntityTrailProvider;
import it.hurts.shatterbyte.shatterlib.module.particle.trail.EntityTrailRegistry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.entity.projectile.arrow.Arrow;
import net.minecraft.world.entity.projectile.throwableitemprojectile.AbstractThrownPotion;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Iterates all entity types and registers a trail-provider factory for every type
 * whose registry-key string is a key of the trail table (insertion order preserved).
 * The factory returns null while the trails module is disabled.
 */
public final class TrailProviderHub {

    private TrailProviderHub() {
    }

    public static void registerAll(LinkedHashMap<String, TrailEntryData> table) {
        for (EntityType<?> type : BuiltInRegistries.ENTITY_TYPE) {
            String key = EntityType.getKey(type).toString();
            TrailEntryData entry = table.get(key);
            if (entry == null) {
                continue;
            }
            register(type, entry);
        }
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void register(EntityType<?> type, TrailEntryData entry) {
        EntityTrailRegistry.registerProvider((EntityType) type, entity -> {
            if (io.mcmaster.sensoryfx.config.FxConfigHub.main == null
                    || !io.mcmaster.sensoryfx.config.FxConfigHub.main.enableEntityTrails) {
                return null;
            }
            return createAdapter(entity, entry);
        });
    }

    static EntityTrailProvider<Entity> createAdapter(Entity entity, TrailEntryData entry) {
        if (entity instanceof Arrow arrow) {
            return new ArrowTrailAdapter(arrow, entry);
        }
        if (entity instanceof ExperienceOrb orb) {
            return new OrbTrailAdapter(orb, entry);
        }
        if (entity instanceof AbstractThrownPotion potion) {
            return new PotionTrailAdapter(potion, entry);
        }
        if (entity instanceof FireworkRocketEntity rocket) {
            return new RocketTrailAdapter(rocket, entry);
        }
        return new GenericTrailAdapter(entity, entry);
    }
}