package io.mcmaster.sensoryfx.trail;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RocketTrailColorTest {

    @Test
    void noColorsYieldsWhite() {
        assertEquals(0xFFFFFFFF, RocketTrailColors.cycleColors(List.of(), 0));
        assertEquals(0xFFFFFFFF, RocketTrailColors.cycleColors(null, 5));
    }

    @Test
    void singleColorForcesAlpha() {
        assertEquals(0xFF123456, RocketTrailColors.cycleColors(List.of(0x123456), 0));
        assertEquals(0xFF123456, RocketTrailColors.cycleColors(List.of(0x123456), 7));
    }

    @Test
    void twoColorsCycleWithPeriodThreeTimesCount() {
        List<Integer> colors = List.of(0xFFFF0000, 0xFF0000FF);
        assertEquals(0xFFFF0000, RocketTrailColors.cycleColors(colors, 0));
        // tick 3 -> u = 3/6*2 = 1.0 exactly -> index 1, frac 0 -> pure blue
        assertEquals(0xFF0000FF, RocketTrailColors.cycleColors(colors, 3));
        // tick 4 -> u = 4/3 -> index 1, frac 1/3 -> one third blue->red
        assertEquals(0xFF5500AA, RocketTrailColors.cycleColors(colors, 4));
        for (int t = 0; t < 6; t++) {
            assertEquals(RocketTrailColors.cycleColors(colors, t), RocketTrailColors.cycleColors(colors, t + 6));
        }
        for (int t = 0; t < 20; t++) {
            assertEquals(0xFF000000, RocketTrailColors.cycleColors(colors, t) & 0xFF000000);
        }
    }

    @Test
    void threeColorsLinearInterpolation() {
        List<Integer> colors = List.of(0xFF000000, 0xFF00FF00, 0xFF0000FF);
        // tick 0 -> u=0 -> black
        assertEquals(0xFF000000, RocketTrailColors.cycleColors(colors, 0));
        // tick 1 -> u = 1/3 -> one third toward green
        int c = RocketTrailColors.cycleColors(colors, 1);
        assertEquals(85, (c >> 8) & 0xFF);
        // period 9
        assertEquals(RocketTrailColors.cycleColors(colors, 0), RocketTrailColors.cycleColors(colors, 9));
    }
}