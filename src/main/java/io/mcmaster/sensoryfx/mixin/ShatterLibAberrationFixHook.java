package io.mcmaster.sensoryfx.mixin;

import it.hurts.shatterbyte.shatterlib.module.post_effect.instances.ChromaticAberrationPostEffect;
import net.minecraft.client.Minecraft;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * Workaround for ShatterLib 0.7.0.2+26.1.2 caching {@code Minecraft.getInstance()}
 * in a static field during early NeoForge mod construction (when the instance is still null).
 * Uses {@code require = 0} so future ShatterLib versions that remove the field stay compatible.
 */
@Mixin(value = ChromaticAberrationPostEffect.class, remap = false)
public abstract class ShatterLibAberrationFixHook {

    @Redirect(
            method = "construct",
            at = @At(
                    value = "FIELD",
                    target = "Lit/hurts/shatterbyte/shatterlib/module/post_effect/instances/ChromaticAberrationPostEffect;MC:Lnet/minecraft/client/Minecraft;",
                    opcode = Opcodes.GETSTATIC
            ),
            require = 0
    )
    private Minecraft sensoryfx$resolveMinecraftInstance() {
        return Minecraft.getInstance();
    }
}
