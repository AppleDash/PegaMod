package codes.blackjack.pegamod.mixin.core;

import codes.blackjack.pegamod.bridge.IMinecraft;
import codes.blackjack.pegamod.bridge.screen.IScreenHandler;
import codes.blackjack.pegamod.invsorter.InvSorter;
import net.minecraft.client.gui.screen.inventory.menu.InventoryMenuScreen;
import net.minecraft.client.gui.screen.inventory.menu.SurvivalInventoryScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.inventory.menu.InventoryMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SurvivalInventoryScreen.class)
public abstract class MixinSurvivalInventoryScreen extends InventoryMenuScreen {
    public MixinSurvivalInventoryScreen(InventoryMenu menu) {
        super(menu);
    }

    @Inject(method = "init", at = @At("TAIL"))
    private void onInit(CallbackInfo info) {
        int x = (this.width - this.backgroundWidth) / 2;
        int y = (this.height - this.backgroundHeight) / 2;

        this.buttons.add(new ButtonWidget(
            1337, x - 52, y + 2, 50, 20, "Sort"
        ));
    }

    @Override
    public void buttonClicked(ButtonWidget button) {
        if (button.id == 1337) {
            InvSorter.PLAYER.sortInventory((IMinecraft) this.minecraft, (IScreenHandler) this.menu);
        }
    }
}
