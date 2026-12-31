package io.mcmaster.sensoryfx.config;

import it.hurts.shatterbyte.shatterlib.module.config.ConfigSide;
import it.hurts.shatterbyte.shatterlib.module.config.ShatterConfig;
import it.hurts.shatterbyte.shatterlib.module.config.type.annotation.Comment;

import java.util.LinkedHashMap;

/**
 * Chromatic-aberration configuration ({@code sensoryfx/chromatic_aberration}):
 * sound registry ID to RGB-split pulse presets.
 */
public class AberrationModuleConfig extends ShatterConfig {

    public static final String FILE_NAME = "sensoryfx/chromatic_aberration";

    @Comment("Sound registry ID -> chromatic-aberration pulse preset. fadeOutTicks = -1 fades across full duration.")
    public LinkedHashMap<String, AberrationEntryData> soundPresets = defaultSoundPresets();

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

    static LinkedHashMap<String, AberrationEntryData> defaultSoundPresets() {
        LinkedHashMap<String, AberrationEntryData> presets = new LinkedHashMap<>();

        // Explosions & weather
        presets.put("minecraft:entity.generic.explode", AberrationEntryData.builder()
                .durationTicks(12).fadeInTicks(2).fadeOutTicks(-1).intensity(0.085f).build());
        presets.put("minecraft:entity.dragon_fireball.explode", AberrationEntryData.builder()
                .durationTicks(12).fadeInTicks(2).fadeOutTicks(-1).intensity(0.085f).build());
        presets.put("minecraft:entity.lightning_bolt.thunder", AberrationEntryData.builder()
                .durationTicks(24).fadeInTicks(3).fadeOutTicks(-1).intensity(0.03f).build());

        // Deep Dark & Warden
        presets.put("minecraft:entity.warden.sonic_boom", AberrationEntryData.builder()
                .durationTicks(55).fadeInTicks(8).fadeOutTicks(22).intensity(0.055f).build());
        presets.put("minecraft:entity.warden.roar", AberrationEntryData.builder()
                .durationTicks(70).fadeInTicks(14).fadeOutTicks(-1).intensity(0.045f).build());
        presets.put("minecraft:entity.warden.heartbeat", AberrationEntryData.builder()
                .durationTicks(6).fadeInTicks(2).fadeOutTicks(-1).intensity(0.04f).build());
        presets.put("minecraft:block.sculk_shrieker.shriek", AberrationEntryData.builder()
                .durationTicks(80).fadeInTicks(6).fadeOutTicks(-1).intensity(0.02f).build());

        // Bosses & portals
        presets.put("minecraft:entity.ender_dragon.growl", AberrationEntryData.builder()
                .durationTicks(55).fadeInTicks(6).fadeOutTicks(-1).intensity(0.025f).build());
        presets.put("minecraft:entity.ender_dragon.death", AberrationEntryData.builder()
                .durationTicks(240).fadeInTicks(16).fadeOutTicks(-1).intensity(0.04f).build());
        presets.put("minecraft:entity.wither.spawn", AberrationEntryData.builder()
                .durationTicks(50).fadeInTicks(4).fadeOutTicks(-1).intensity(0.05f).build());
        presets.put("minecraft:entity.elder_guardian.curse", AberrationEntryData.builder()
                .durationTicks(55).fadeInTicks(4).fadeOutTicks(-1).intensity(0.03f).build());
        presets.put("minecraft:block.end_portal.spawn", AberrationEntryData.builder()
                .durationTicks(90).fadeInTicks(6).fadeOutTicks(-1).intensity(0.045f).build());

        return presets;
    }
}
