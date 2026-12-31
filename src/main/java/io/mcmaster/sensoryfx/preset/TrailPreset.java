package io.mcmaster.sensoryfx.preset;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.phys.Vec3;

/** Per-entity ribbon-trail parameters. Colors are {@code "#AARRGGBB"} strings in JSON. */
public record TrailPreset(
        boolean enabled,
        float width,
        int segmentCount,
        float speedThreshold,
        int sampleInterval,
        int headColor,
        int tailColor,
        Vec3 offset,
        float cameraPullback,
        float velocityLag
) implements FxPreset {

    public static final Codec<TrailPreset> CODEC = RecordCodecBuilder.create(i -> i.group(
            Codec.BOOL.optionalFieldOf("enabled", true).forGetter(TrailPreset::enabled),
            ExtraCodecs.POSITIVE_FLOAT.optionalFieldOf("width", 0.09f).forGetter(TrailPreset::width),
            ExtraCodecs.POSITIVE_INT.optionalFieldOf("segment_count", 6).forGetter(TrailPreset::segmentCount),
            ExtraCodecs.NON_NEGATIVE_FLOAT.optionalFieldOf("speed_threshold", 0.02f).forGetter(TrailPreset::speedThreshold),
            ExtraCodecs.POSITIVE_INT.optionalFieldOf("sample_interval", 1).forGetter(TrailPreset::sampleInterval),
            ExtraCodecs.STRING_ARGB_COLOR.optionalFieldOf("head_color", 0xFFFFFFFF).forGetter(TrailPreset::headColor),
            ExtraCodecs.STRING_ARGB_COLOR.optionalFieldOf("tail_color", 0x44FFFFFF).forGetter(TrailPreset::tailColor),
            Vec3.CODEC.optionalFieldOf("offset", Vec3.ZERO).forGetter(TrailPreset::offset),
            Codec.FLOAT.optionalFieldOf("camera_pullback", 0.0f).forGetter(TrailPreset::cameraPullback),
            Codec.FLOAT.optionalFieldOf("velocity_lag", 0.2f).forGetter(TrailPreset::velocityLag)
    ).apply(i, TrailPreset::new));
}
