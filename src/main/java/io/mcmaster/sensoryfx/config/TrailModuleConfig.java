package io.mcmaster.sensoryfx.config;

import it.hurts.shatterbyte.shatterlib.module.config.ConfigSide;
import it.hurts.shatterbyte.shatterlib.module.config.ShatterConfig;
import it.hurts.shatterbyte.shatterlib.module.config.type.annotation.Comment;

import java.util.LinkedHashMap;

/**
 * Entity-trail configuration ({@code sensoryfx/entity_trails}): entity registry ID
 * to ribbon-trail styling presets.
 */
public class TrailModuleConfig extends ShatterConfig {

    public static final String FILE_NAME = "sensoryfx/entity_trails";

    @Comment("Entity registry ID -> ribbon trail parameters. Colors use packed 0xAARRGGBB.")
    public LinkedHashMap<String, TrailEntryData> entityPresets = defaultEntityPresets();

    @Override
    public String getName() {
        return FILE_NAME;
    }

    @Override
    public ConfigSide getSide() {
        return ConfigSide.CLIENT;
    }

    @Override
    public int getSchemaVersion() {
        return MainConfigData.CONFIG_VERSION;
    }

    static LinkedHashMap<String, TrailEntryData> defaultEntityPresets() {
        LinkedHashMap<String, TrailEntryData> presets = new LinkedHashMap<>();

        // Projectiles & weapons
        presets.put("minecraft:arrow", TrailEntryData.builder()
                .width(0.065f).segmentCount(6).speedThreshold(0.002f).sampleInterval(1)
                .headColor(0x00000000).tailColor(0x66101820)
                .offset(0.0f, 0.0f, 0.0f).cameraPullback(0.0f).velocityLag(0.0f).build());
        presets.put("minecraft:spectral_arrow", TrailEntryData.builder()
                .width(0.07f).segmentCount(11).speedThreshold(0.002f).sampleInterval(1)
                .headColor(0xFFFFE04A).tailColor(0x44FFAA00)
                .offset(0.0f, 0.0f, 0.0f).cameraPullback(0.0f).velocityLag(0.0f).build());
        presets.put("minecraft:trident", TrailEntryData.builder()
                .width(0.055f).segmentCount(12).speedThreshold(0.002f).sampleInterval(1)
                .headColor(0xFF2CE6D8).tailColor(0x44006B73)
                .offset(0.0f, 0.0f, 0.0f).cameraPullback(0.0f).velocityLag(0.0f).build());
        presets.put("minecraft:firework_rocket", TrailEntryData.builder()
                .width(0.08f).segmentCount(16).speedThreshold(0.002f).sampleInterval(1)
                .headColor(0x99FFF8E8).tailColor(0xCCFF5522)
                .offset(0.0f, 0.22f, 0.0f).cameraPullback(0.0f).velocityLag(0.85f).build());
        presets.put("minecraft:splash_potion", TrailEntryData.builder()
                .width(0.08f).segmentCount(6).speedThreshold(0.002f).sampleInterval(1)
                .headColor(0x99C4DCF0).tailColor(0x55182030)
                .offset(0.0f, 0.14f, 0.0f).cameraPullback(0.0f).velocityLag(0.0f).build());
        presets.put("minecraft:lingering_potion", TrailEntryData.builder()
                .width(0.08f).segmentCount(6).speedThreshold(0.002f).sampleInterval(1)
                .headColor(0x99C4DCF0).tailColor(0x55182030)
                .offset(0.0f, 0.14f, 0.0f).cameraPullback(0.0f).velocityLag(0.0f).build());

        // Elemental & boss projectiles
        presets.put("minecraft:fireball", TrailEntryData.builder()
                .width(0.32f).segmentCount(7).speedThreshold(0.002f).sampleInterval(1)
                .headColor(0xFFFF9A1F).tailColor(0x66B01800)
                .offset(0.0f, 0.32f, 0.0f).cameraPullback(0.0f).velocityLag(0.0f).build());
        presets.put("minecraft:small_fireball", TrailEntryData.builder()
                .width(0.18f).segmentCount(6).speedThreshold(0.002f).sampleInterval(1)
                .headColor(0xFFFFB438).tailColor(0x66A62000)
                .offset(0.0f, 0.14f, 0.0f).cameraPullback(0.0f).velocityLag(0.0f).build());
        presets.put("minecraft:dragon_fireball", TrailEntryData.builder()
                .width(0.42f).segmentCount(7).speedThreshold(0.002f).sampleInterval(1)
                .headColor(0xFFE05CF5).tailColor(0x668C00CC)
                .offset(0.0f, 0.32f, 0.0f).cameraPullback(0.0f).velocityLag(0.0f).build());
        presets.put("minecraft:wither_skull", TrailEntryData.builder()
                .width(0.11f).segmentCount(6).speedThreshold(0.002f).sampleInterval(1)
                .headColor(0xFF424B4E).tailColor(0x55141618)
                .offset(0.0f, 0.12f, 0.0f).cameraPullback(0.0f).velocityLag(0.0f).build());
        presets.put("minecraft:wind_charge", TrailEntryData.builder()
                .width(0.08f).segmentCount(11).speedThreshold(0.002f).sampleInterval(1)
                .headColor(0xFFDDF0FF).tailColor(0x4488B8E0)
                .offset(0.0f, 0.06f, 0.0f).cameraPullback(0.0f).velocityLag(0.0f).build());
        presets.put("minecraft:breeze_wind_charge", TrailEntryData.builder()
                .width(0.08f).segmentCount(11).speedThreshold(0.002f).sampleInterval(1)
                .headColor(0xFFDDF0FF).tailColor(0x4488B8E0)
                .offset(0.0f, 0.06f, 0.0f).cameraPullback(0.0f).velocityLag(0.0f).build());

        // Orbs & airborne entities
        presets.put("minecraft:experience_orb", TrailEntryData.builder()
                .width(0.07f).segmentCount(6).speedThreshold(0.002f).sampleInterval(1)
                .headColor(0xFF52F238).tailColor(0x55A8FF2E)
                .offset(0.0f, 0.16f, 0.0f).cameraPullback(0.0f).velocityLag(0.08f).build());
        presets.put("minecraft:eye_of_ender", TrailEntryData.builder()
                .width(0.08f).segmentCount(12).speedThreshold(0.002f).sampleInterval(1)
                .headColor(0xFF28B89A).tailColor(0x664A1C8F)
                .offset(0.0f, 0.12f, 0.0f).cameraPullback(0.0f).velocityLag(0.0f).build());
        presets.put("minecraft:allay", TrailEntryData.builder()
                .width(0.14f).segmentCount(18).speedThreshold(0.002f).sampleInterval(1)
                .headColor(0xFF4FE8FF).tailColor(0x441B6FA8)
                .offset(0.0f, 0.28f, 0.0f).cameraPullback(0.0f).velocityLag(0.0f).build());
        presets.put("minecraft:vex", TrailEntryData.builder()
                .width(0.13f).segmentCount(18).speedThreshold(0.002f).sampleInterval(1)
                .headColor(0xFF7B90A8).tailColor(0x441A2430)
                .offset(0.0f, 0.38f, 0.0f).cameraPullback(0.0f).velocityLag(0.0f).build());
        presets.put("minecraft:phantom", TrailEntryData.builder()
                .width(0.14f).segmentCount(24).speedThreshold(0.002f).sampleInterval(1)
                .headColor(0xFF24145C).tailColor(0x44080418)
                .offset(0.0f, 0.24f, 0.0f).cameraPullback(0.0f).velocityLag(0.0f).build());

        return presets;
    }
}
