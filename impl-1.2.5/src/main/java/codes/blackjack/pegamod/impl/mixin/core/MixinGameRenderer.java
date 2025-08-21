package codes.blackjack.pegamod.impl.mixin.core;

import codes.blackjack.pegamod.PegaMod;
import codes.blackjack.pegamod.bridge.IMinecraft;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.Minecraft;
import net.minecraft.client.render.GameRenderer;import net.minecraft.entity.living.player.PlayerEntity;
import net.minecraft.util.math.MathHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public class MixinGameRenderer {
    @Inject(
        method = "renderWorld",
        at = @At(
            value = "INVOKE_STRING",
            target = "Lnet/minecraft/util/profiler/Profiler;swap(Ljava/lang/String;)V",
            args = "ldc=hand"
        )
    )
    private void onRenderWorld(float tickDelta, long limitTime, CallbackInfo ci) {
        PlayerEntity var4 = Minecraft.INSTANCE.player;
        if (!Minecraft.INSTANCE.options.hudEnabled /* Actually HudDisabled */) {
            PegaMod.drawMobSpawningCrosses(
                (IMinecraft) Minecraft.INSTANCE,
                MathHelper.floor(var4.x), MathHelper.floor(var4.y), MathHelper.floor(var4.z),
                tickDelta
            );
        }
    }
}
