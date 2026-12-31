package io.mcmaster.sensoryfx.preset;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.ExtraCodecs;

/**
 * Parameters for a single sound-triggered chromatic-aberration pulse.
 * {@code fadeOutTicks == -1} uses the full preset duration as the fade-out window.
 */
public record AberrationPreset(
        boolean enabled,
        float radiusScale,
        int durationTicks,
        int fadeInTicks,
        int fadeOutTicks,
        float intensity
) implements FxPreset {

    public static final Codec<AberrationPreset> CODEC = RecordCodecBuilder.create(i -> i.group(
            Codec.BOOL.optionalFieldOf("enabled", true).forGetter(AberrationPreset::enabled),
            ExtraCodecs.POSITIVE_FLOAT.optionalFieldOf("radius_scale", 1.0f).forGetter(AberrationPreset::radiusScale),
            ExtraCodecs.POSITIVE_INT.optionalFieldOf("duration_ticks", 12).forGetter(AberrationPreset::durationTicks),
            ExtraCodecs.NON_NEGATIVE_INT.optionalFieldOf("fade_in_ticks", 0).forGetter(AberrationPreset::fadeInTicks),
            ExtraCodecs.intRange(-1, Integer.MAX_VALUE).optionalFieldOf("fade_out_ticks", -1).forGetter(AberrationPreset::fadeOutTicks),
            ExtraCodecs.NON_NEGATIVE_FLOAT.optionalFieldOf("intensity", 0.03f).forGetter(AberrationPreset::intensity)
    ).apply(i, AberrationPreset::new));
}
