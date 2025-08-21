package codes.blackjack.pegamod.impl.mixin.core;

import codes.blackjack.pegamod.bridge.IMinecraft;
import codes.blackjack.pegamod.bridge.screen.IScreenHandler;
import codes.blackjack.pegamod.invsorter.InvSorter;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.inventory.menu.InventoryMenuScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.inventory.menu.InventoryMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InventoryMenuScreen.class)
public abstract class MixinInventoryScreen extends Screen {

    @Shadow public InventoryMenu menu;

    @Shadow protected int x;

    @Shadow protected int y;

    @Inject(method = "init", at = @At("TAIL"))
    private void onInit(CallbackInfo info) {
        this.buttons.add(new ButtonWidget(
            1337, this.x - 52, this.y + 2, 50, 20, "Sort"
        ));
    }

    @Override
    protected void buttonClicked(ButtonWidget button) {
        if (button.id == 1337) {
            InvSorter.PLAYER.sortInventory((IMinecraft) this.minecraft, (IScreenHandler) this.menu);
        }
    }
}
