package io.mcmaster.sensoryfx.preset;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.ExtraCodecs;

/**
 * Parameters for a single sound-triggered camera shake.
 * {@code fadeOutTicks == -1} uses the full preset duration as the fade-out window.
 */
public record ShakePreset(
        boolean enabled,
        float radiusScale,
        float rotationStrength,
        float positionStrength,
        float fovStrength,
        float rotationFrequency,
        float positionFrequency,
        float fovFrequency,
        int durationTicks,
        int fadeInTicks,
        int fadeOutTicks
) implements FxPreset {

    public static final Codec<ShakePreset> CODEC = RecordCodecBuilder.create(i -> i.group(
            Codec.BOOL.optionalFieldOf("enabled", true).forGetter(ShakePreset::enabled),
            ExtraCodecs.POSITIVE_FLOAT.optionalFieldOf("radius_scale", 1.0f).forGetter(ShakePreset::radiusScale),
            ExtraCodecs.NON_NEGATIVE_FLOAT.optionalFieldOf("rotation_strength", 0.1f).forGetter(ShakePreset::rotationStrength),
            ExtraCodecs.NON_NEGATIVE_FLOAT.optionalFieldOf("position_strength", 0.1f).forGetter(ShakePreset::positionStrength),
            ExtraCodecs.NON_NEGATIVE_FLOAT.optionalFieldOf("fov_strength", 0.1f).forGetter(ShakePreset::fovStrength),
            ExtraCodecs.NON_NEGATIVE_FLOAT.optionalFieldOf("rotation_frequency", 6.0f).forGetter(ShakePreset::rotationFrequency),
            ExtraCodecs.NON_NEGATIVE_FLOAT.optionalFieldOf("position_frequency", 6.0f).forGetter(ShakePreset::positionFrequency),
            ExtraCodecs.NON_NEGATIVE_FLOAT.optionalFieldOf("fov_frequency", 6.0f).forGetter(ShakePreset::fovFrequency),
            ExtraCodecs.POSITIVE_INT.optionalFieldOf("duration_ticks", 12).forGetter(ShakePreset::durationTicks),
            ExtraCodecs.NON_NEGATIVE_INT.optionalFieldOf("fade_in_ticks", 0).forGetter(ShakePreset::fadeInTicks),
            ExtraCodecs.intRange(-1, Integer.MAX_VALUE).optionalFieldOf("fade_out_ticks", -1).forGetter(ShakePreset::fadeOutTicks)
    ).apply(i, ShakePreset::new));
}
