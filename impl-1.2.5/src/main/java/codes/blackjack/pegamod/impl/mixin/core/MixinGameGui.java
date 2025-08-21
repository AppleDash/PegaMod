package codes.blackjack.pegamod.impl.mixin.core;

import codes.blackjack.pegamod.PegaMod;
import codes.blackjack.pegamod.bridge.IMinecraft;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GameGui;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameGui.class)
public class MixinGameGui {
    @Shadow private Minecraft minecraft;

    @Inject(
        method = "render",
        at = @At(
            value = "FIELD",
            opcode = Opcodes.GETFIELD,
            target = "Lnet/minecraft/client/gui/GameGui;overlayMessageTimer:I",
            ordinal = 0,
            shift = At.Shift.BEFORE
        )
    )
    private void onRenderOverlay(float inScreen, boolean mouseX, int mouseY, int par4, CallbackInfo ci) {
        if (this.minecraft.options.debugEnabled == 0) {
            PegaMod.drawHud((IMinecraft) this.minecraft);
        }
    }
}
