package io.mcmaster.sensoryfx.config;

/**
 * Parameters for a single sound-triggered chromatic-aberration pulse.
 * {@code fadeOutTicks == -1} uses the full preset duration as the fade-out window.
 */
public class AberrationEntryData {

    public float radiusScale = 1.0f;
    public int durationTicks = 12;
    public int fadeInTicks = 0;
    public int fadeOutTicks = -1;
    public float intensity = 0.03f;

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private final AberrationEntryData entry = new AberrationEntryData();

        public Builder radiusScale(float v) {
            entry.radiusScale = v;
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

        public Builder intensity(float v) {
            entry.intensity = v;
            return this;
        }

        public AberrationEntryData build() {
            return entry;
        }
    }
}
