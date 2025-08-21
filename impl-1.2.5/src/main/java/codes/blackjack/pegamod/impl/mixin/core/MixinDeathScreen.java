package codes.blackjack.pegamod.impl.mixin.core;

import codes.blackjack.pegamod.PegaMod;
import net.minecraft.client.gui.screen.DeathScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DeathScreen.class)
public class MixinDeathScreen {
    @Inject(
        method = "init",
        at = @At("HEAD")
    )
    private void onInit(CallbackInfo ci) {
        PegaMod.setDeathTime(System.currentTimeMillis());
    }
}
