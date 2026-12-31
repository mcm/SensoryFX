package io.mcmaster.sensoryfx.config;

/**
 * Parameters for a single sound-triggered camera-shake preset.
 * {@code fadeOutTicks == -1} uses the full preset duration as the fade-out window.
 */
public class ShakeEntryData {

    public float radiusScale = 1.0f;

    public float rotStrength = 0.1f;
    public float posStrength = 0.1f;
    public float fovStrength = 0.1f;

    public float rotFrequency = 6.0f;
    public float posFrequency = 6.0f;
    public float fovFrequency = 6.0f;

    public int durationTicks = 12;
    public int fadeInTicks = 0;
    public int fadeOutTicks = -1;

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private final ShakeEntryData entry = new ShakeEntryData();

        public Builder radiusScale(float v) {
            entry.radiusScale = v;
            return this;
        }

        public Builder rotStrength(float v) {
            entry.rotStrength = v;
            return this;
        }

        public Builder posStrength(float v) {
            entry.posStrength = v;
            return this;
        }

        public Builder fovStrength(float v) {
            entry.fovStrength = v;
            return this;
        }

        public Builder rotFrequency(float v) {
            entry.rotFrequency = v;
            return this;
        }

        public Builder posFrequency(float v) {
            entry.posFrequency = v;
            return this;
        }

        public Builder fovFrequency(float v) {
            entry.fovFrequency = v;
            return this;
        }

        public Builder durationTicks(int v) {
            entry.durationTicks = v;
            return this;
        }

        public Builder fadeInTicks(int v) {
            entry.fadeInTicks = v;
            return this;
        }

        public Builder fadeOutTicks(int v) {
            entry.fadeOutTicks = v;
            return this;
        }

        public ShakeEntryData build() {
            return entry;
        }
    }
}
