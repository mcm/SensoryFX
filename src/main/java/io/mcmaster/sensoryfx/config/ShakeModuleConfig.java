package io.mcmaster.sensoryfx.config;

import it.hurts.shatterbyte.shatterlib.module.config.ConfigSide;
import it.hurts.shatterbyte.shatterlib.module.config.ShatterConfig;
import it.hurts.shatterbyte.shatterlib.module.config.type.annotation.Comment;

import java.util.LinkedHashMap;

/**
 * Screen-shake configuration ({@code sensoryfx/screen_shake}): fall-shake settings
 * and sound-triggered camera shake presets.
 */
public class ShakeModuleConfig extends ShatterConfig {

    public static final String FILE_NAME = "sensoryfx/screen_shake";

    @Comment("Optional velocity-based fall shake. Set strength > 0 to enable.")
    public FallShakeEntryData fallShake = new FallShakeEntryData();

    @Comment("Sound registry ID -> camera shake preset. fadeOutTicks = -1 fades across the full duration.")
    public LinkedHashMap<String, ShakeEntryData> soundPresets = defaultSoundPresets();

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

    static LinkedHashMap<String, ShakeEntryData> defaultSoundPresets() {
        LinkedHashMap<String, ShakeEntryData> presets = new LinkedHashMap<>();

        // Explosions & heavy impacts
        presets.put("minecraft:entity.generic.explode", ShakeEntryData.builder()
                .radiusScale(0.35f)
                .rotStrength(0.12f).posStrength(0.42f).fovStrength(0.14f)
                .rotFrequency(6.0f).posFrequency(4.2f).fovFrequency(8.0f)
                .durationTicks(9).fadeInTicks(0).fadeOutTicks(-1).build());
        presets.put("minecraft:entity.dragon_fireball.explode", ShakeEntryData.builder()
                .radiusScale(0.2f)
                .rotStrength(0.10f).posStrength(0.38f).fovStrength(0.12f)
                .rotFrequency(6.0f).posFrequency(4.0f).fovFrequency(8.0f)
                .durationTicks(8).fadeInTicks(0).fadeOutTicks(-1).build());
        presets.put("minecraft:item.mace.smash_ground_heavy", ShakeEntryData.builder()
                .radiusScale(0.6f)
                .rotStrength(0.14f).posStrength(0.22f).fovStrength(0.12f)
                .rotFrequency(7.0f).posFrequency(5.5f).fovFrequency(7.0f)
                .durationTicks(12).fadeInTicks(0).fadeOutTicks(-1).build());
        presets.put("minecraft:block.anvil.place", ShakeEntryData.builder()
                .radiusScale(1.0f)
                .rotStrength(0.09f).posStrength(0.09f).fovStrength(0.08f)
                .rotFrequency(8.0f).posFrequency(8.0f).fovFrequency(8.0f)
                .durationTicks(6).fadeInTicks(0).fadeOutTicks(-1).build());
        presets.put("minecraft:block.anvil.land", ShakeEntryData.builder()
                .radiusScale(1.0f)
                .rotStrength(0.08f).posStrength(0.08f).fovStrength(0.06f)
                .rotFrequency(8.5f).posFrequency(8.5f).fovFrequency(8.5f)
                .durationTicks(6).fadeInTicks(0).fadeOutTicks(-1).build());

        // Weather & world events
        presets.put("minecraft:entity.lightning_bolt.thunder", ShakeEntryData.builder()
                .radiusScale(1.0f)
                .rotStrength(0.06f).posStrength(0.08f).fovStrength(0.06f)
                .rotFrequency(4.5f).posFrequency(4.0f).fovFrequency(5.0f)
                .durationTicks(45).fadeInTicks(3).fadeOutTicks(-1).build());
        presets.put("minecraft:block.end_portal.spawn", ShakeEntryData.builder()
                .radiusScale(1.0f)
                .rotStrength(0.03f).posStrength(0.09f).fovStrength(0.22f)
                .rotFrequency(8.0f).posFrequency(8.0f).fovFrequency(8.0f)
                .durationTicks(75).fadeInTicks(5).fadeOutTicks(-1).build());

        // Deep Dark & Warden
        presets.put("minecraft:entity.warden.sonic_boom", ShakeEntryData.builder()
                .radiusScale(1.0f)
                .rotStrength(0.22f).posStrength(0.24f).fovStrength(0.22f)
                .rotFrequency(8.0f).posFrequency(7.5f).fovFrequency(8.0f)
                .durationTicks(48).fadeInTicks(2).fadeOutTicks(-1).build());
        presets.put("minecraft:entity.warden.roar", ShakeEntryData.builder()
                .radiusScale(1.0f)
                .rotStrength(0.14f).posStrength(0.14f).fovStrength(0.12f)
                .rotFrequency(13.0f).posFrequency(13.0f).fovFrequency(13.0f)
                .durationTicks(56).fadeInTicks(8).fadeOutTicks(-1).build());
        presets.put("minecraft:entity.warden.emerge", ShakeEntryData.builder()
                .radiusScale(1.0f)
                .rotStrength(0.13f).posStrength(0.14f).fovStrength(0.12f)
                .rotFrequency(9.5f).posFrequency(9.5f).fovFrequency(9.5f)
                .durationTicks(110).fadeInTicks(10).fadeOutTicks(-1).build());
        presets.put("minecraft:entity.warden.dig", ShakeEntryData.builder()
                .radiusScale(1.0f)
                .rotStrength(0.09f).posStrength(0.09f).fovStrength(0.08f)
                .rotFrequency(12.5f).posFrequency(12.5f).fovFrequency(12.5f)
                .durationTicks(75).fadeInTicks(35).fadeOutTicks(25).build());
        presets.put("minecraft:entity.warden.heartbeat", ShakeEntryData.builder()
                .radiusScale(1.0f)
                .rotStrength(0.04f).posStrength(0.06f).fovStrength(0.02f)
                .rotFrequency(9.0f).posFrequency(9.0f).fovFrequency(9.0f)
                .durationTicks(6).fadeInTicks(0).fadeOutTicks(-1).build());
        presets.put("minecraft:block.sculk_shrieker.shriek", ShakeEntryData.builder()
                .radiusScale(1.0f)
                .rotStrength(0.03f).posStrength(0.03f).fovStrength(0.04f)
                .rotFrequency(11.0f).posFrequency(11.0f).fovFrequency(11.0f)
                .durationTicks(72).fadeInTicks(4).fadeOutTicks(-1).build());

        // Boss encounters
        presets.put("minecraft:entity.ender_dragon.growl", ShakeEntryData.builder()
                .radiusScale(1.0f)
                .rotStrength(0.06f).posStrength(0.05f).fovStrength(0.06f)
                .rotFrequency(9.0f).posFrequency(9.0f).fovFrequency(9.0f)
                .durationTicks(55).fadeInTicks(4).fadeOutTicks(-1).build());
        presets.put("minecraft:entity.ender_dragon.death", ShakeEntryData.builder()
                .radiusScale(1.0f)
                .rotStrength(0.07f).posStrength(0.07f).fovStrength(0.16f)
                .rotFrequency(8.5f).posFrequency(8.5f).fovFrequency(8.5f)
                .durationTicks(240).fadeInTicks(15).fadeOutTicks(-1).build());
        presets.put("minecraft:entity.wither.spawn", ShakeEntryData.builder()
                .radiusScale(1.0f)
                .rotStrength(0.08f).posStrength(0.08f).fovStrength(0.14f)
                .rotFrequency(9.5f).posFrequency(9.5f).fovFrequency(9.5f)
                .durationTicks(65).fadeInTicks(5).fadeOutTicks(-1).build());
        presets.put("minecraft:entity.elder_guardian.curse", ShakeEntryData.builder()
                .radiusScale(1.0f)
                .rotStrength(0.12f).posStrength(0.06f).fovStrength(0.18f)
                .rotFrequency(3.0f).posFrequency(3.0f).fovFrequency(8.0f)
                .durationTicks(36).fadeInTicks(4).fadeOutTicks(-1).build());

        return presets;
    }
}
