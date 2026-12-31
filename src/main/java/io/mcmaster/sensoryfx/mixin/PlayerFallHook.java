package io.mcmaster.sensoryfx.mixin;

import io.mcmaster.sensoryfx.shake.FallShakeTrigger;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** H7: 20 Hz fall-shake trigger with client-side guard. */
@Mixin(Player.class)
public abstract class PlayerFallHook {

    @Inject(method = "tick", at = @At("HEAD"))
    private void sensoryfx$fall(CallbackInfo ci) {
        Player self = (Player) (Object) this;
        if (!(self.level() instanceof ClientLevel)) {
            return;
        }
        FallShakeTrigger.onTick(self);
    }
}