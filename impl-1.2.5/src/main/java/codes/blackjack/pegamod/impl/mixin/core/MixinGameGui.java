package codes.blackjack.pegamod.impl.mixin.core;

import codes.blackjack.pegamod.PegaMod;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GameGui;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameGui.class)
public class MixinGameGui {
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
        Minecraft mc = Minecraft.INSTANCE;
        if (mc.options.debugEnabled == 0) {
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
