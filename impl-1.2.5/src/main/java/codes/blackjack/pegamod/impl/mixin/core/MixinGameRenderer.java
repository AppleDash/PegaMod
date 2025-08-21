package codes.blackjack.pegamod.impl.mixin.core;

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
            value = "INVOKE_STRING",
            target = "Lnet/minecraft/util/profiler/Profiler;swap(Ljava/lang/String;)V",
            args = "ldc=hand"
        )
    )
    private void onRenderWorld(float tickDelta, long limitTime, CallbackInfo ci) {
        Minecraft mc = this.minecraft;
        if (!this.minecraft.options.hudEnabled /* Actually HudDisabled */) {
            PegaMod.handleRenderWorld((IMinecraft) this.minecraft, tickDelta);
        }
    }
}
