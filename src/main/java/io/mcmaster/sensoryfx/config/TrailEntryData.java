package io.mcmaster.sensoryfx.config;

/**
 * Per-entity ribbon-trail parameters. Colors are packed {@code 0xAARRGGBB} integers.
 */
public class TrailEntryData {

    public float width = 0.09f;
    public int segmentCount = 6;
    public float speedThreshold = 0.02f;
    public int sampleInterval = 1;
    public int headColor = 0xFFFFFFFF;
    public int tailColor = 0x44FFFFFF;
    public float offsetX = 0.0f;
    public float offsetY = 0.0f;
    public float offsetZ = 0.0f;
    public float cameraPullback = 0.0f;
    public float velocityLag = 0.2f;

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private final TrailEntryData entry = new TrailEntryData();

        public Builder width(float v) {
            entry.width = v;
            return this;
        }

        public Builder segmentCount(int v) {
            entry.segmentCount = v;
            return this;
        }

        public Builder speedThreshold(float v) {
            entry.speedThreshold = v;
            return this;
        }

        public Builder sampleInterval(int v) {
            entry.sampleInterval = v;
            return this;
        }

        public Builder headColor(int v) {
            entry.headColor = v;
            return this;
        }

        public Builder tailColor(int v) {
            entry.tailColor = v;
            return this;
        }

        public Builder offset(float x, float y, float z) {
            entry.offsetX = x;
            entry.offsetY = y;
            entry.offsetZ = z;
            return this;
        }

        public Builder cameraPullback(float v) {
            entry.cameraPullback = v;
            return this;
        }

        public Builder velocityLag(float v) {
            entry.velocityLag = v;
            return this;
        }

        public TrailEntryData build() {
            return entry;
        }
    }
}
