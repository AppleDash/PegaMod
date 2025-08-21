package codes.blackjack.pegamod.impl.mixin.core;

import net.minecraft.client.gui.screen.TitleScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(TitleScreen.class)
public class MixinTitleScreen {
    @ModifyArgs(method = "render", at = @At(
        value = "INVOKE",
        target = "Lnet/minecraft/client/gui/screen/TitleScreen;drawString(Lnet/minecraft/client/render/TextRenderer;Ljava/lang/String;III)V",
        ordinal = 1
    ))
    private void overwriteTitleText(Args args) {
        args.set(1, "This is a test!");
    }
}
