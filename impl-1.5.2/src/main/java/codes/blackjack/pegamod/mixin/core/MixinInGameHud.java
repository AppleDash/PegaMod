package codes.blackjack.pegamod.mixin.core;

import codes.blackjack.pegamod.PegaMod;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.hud.InGameHud;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public class MixinInGameHud {
    @Inject(
        method = "render",
        at = @At(
            value = "FIELD",
            opcode = Opcodes.GETFIELD,
            target = "Lnet/minecraft/client/gui/hud/InGameHud;overlayRemaining:I",
            ordinal = 0,
            shift = At.Shift.BEFORE
        )
    )
    private void onRenderOverlay(float inScreen, boolean mouseX, int mouseY, int par4, CallbackInfo ci) {
        Minecraft mc = Minecraft.getMinecraft();
        if (!mc.options.debugEnabled) {
            String fps = mc.fpsDebugString.toLowerCase().split(" fps")[0];
            mc.textRenderer.draw(
                PegaMod.CLIENT_NAME + " \2473" + PegaMod.CLIENT_VERSION + " \2472(" + fps + " FPS)",
                2, 2,
                0x9b79ce
            );

            int y = 13;
            for (int ii = 0; ii <= 1; ii++) {
                if (PegaMod.modStates[ii]) {
                    mc.textRenderer.draw(PegaMod.modNames[ii], 2, y, PegaMod.modColors[ii]);
                    y += 11;
                }
            }
        }
    }
}
