package codes.blackjack.pegamod.mixin.core;

import codes.blackjack.pegamod.PegaMod;
import codes.blackjack.pegamod.bridge.IMinecraft;
import net.minecraft.client.Minecraft;
import net.minecraft.client.render.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public class MixinGameRenderer {
    @Shadow private Minecraft minecraft;

    @Inject(
        method = "renderWorld",
        at = @At(
            value = "INVOKE",
            /* Looks like good ol' ldc=hand finally failed us... */
            target = "Lnet/minecraft/client/render/GameRenderer;renderSnowAndRain(F)V"
        )
    )
    private void onRenderWorld(float tickDelta, long limitTime, CallbackInfo ci) {
        if (!this.minecraft.options.hudEnabled /* Actually HudDisabled */) {
            PegaMod.handleRenderWorld((IMinecraft) Minecraft.INSTANCE, tickDelta);
        }
    }
}
