package io.mcmaster.sensoryfx.trail;

import net.minecraft.world.item.component.FireworkExplosion;

import java.util.ArrayList;
import java.util.List;

/**
 * Firework-rocket trail color cycling. The color cycles through all explosion
 * colors with period 3 * count ticks: u = tick/total * count, i = floor(u) % count,
 * frac = u - floor(u); RGB linear interpolation between colors[i] and
 * colors[(i+1) % count], alpha forced to 0xFF.
 */
public final class RocketTrailColors {

    private RocketTrailColors() {
    }

    public static int cycleColor(List<FireworkExplosion> explosions, int tickCount) {
        if (explosions == null || explosions.isEmpty()) {
            return 0xFFFFFFFF;
        }
        List<Integer> colors = new ArrayList<>();
        for (FireworkExplosion explosion : explosions) {
            colors.addAll(explosion.colors());
        }
        return cycleColors(colors, tickCount);
    }

    /** Pure color-cycle math over a flattened color list; exposed for unit tests. */
    public static int cycleColors(List<Integer> colors, int tickCount) {
        if (colors == null || colors.isEmpty()) {
            return 0xFFFFFFFF;
        }
        if (colors.size() == 1) {
            return colors.get(0) | 0xFF000000;
        }
        int count = colors.size();
        int total = 3 * count;
        int tick = Math.floorMod(tickCount, total);
        float u = (float) tick / (float) total * (float) count;
        int i = (int) Math.floor(u) % count;
        float frac = u - (float) Math.floor(u);
        int a = colors.get(i);
        int b = colors.get((i + 1) % count);
        int r = lerpChannel((a >> 16) & 0xFF, (b >> 16) & 0xFF, frac);
        int g = lerpChannel((a >> 8) & 0xFF, (b >> 8) & 0xFF, frac);
        int bl = lerpChannel(a & 0xFF, b & 0xFF, frac);
        return 0xFF000000 | (r << 16) | (g << 8) | bl;
    }

    private static int lerpChannel(int from, int to, float frac) {
        return Math.round(from + (to - from) * frac);
    }
}