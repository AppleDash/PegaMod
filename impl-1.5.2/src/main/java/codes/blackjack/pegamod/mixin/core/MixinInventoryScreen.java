package codes.blackjack.pegamod.mixin.core;

import codes.blackjack.pegamod.bridge.IMinecraft;
import codes.blackjack.pegamod.bridge.screen.IScreenHandler;
import codes.blackjack.pegamod.invsorter.InvSorter;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.screen.ScreenHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InventoryScreen.class)
public abstract class MixinInventoryScreen extends HandledScreen {
    public MixinInventoryScreen(ScreenHandler screenHandler) {
        super(screenHandler);
    }

    @Inject(method = "init", at = @At("TAIL"))
    private void onInit(CallbackInfo info) {
        this.buttons.add(new ButtonWidget(
            1337, this.x - 52, this.y + 2, 50, 20, "Sort"
        ));
    }

    @ModifyVariable(
        method = "drawStatusEffects",
        at = @At(
            value = "STORE",
            ordinal = 0
        )
    )
    private int lowerStatusEffects(int value) {
        return value + 60;
    }

    @Override
    protected void buttonClicked(ButtonWidget button) {
        if (button.id == 1337) {
            InvSorter.PLAYER.sortInventory((IMinecraft) this.mc, (IScreenHandler) this.screenHandler);
        }
    }
}
