package io.mcmaster.sensoryfx.mixin;

import io.mcmaster.sensoryfx.shake.ShakeRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** H6: 20 Hz advancement/removal of all shake effects. */
@Mixin(GameRenderer.class)
public abstract class ShakeTickHook {

    @Inject(method = "tick", at = @At("HEAD"))
    private void sensoryfx$tick(CallbackInfo ci) {
        Player player = Minecraft.getInstance().player;
        if (player != null) {
            ShakeRegistry.tick(player);
        }
    }
}