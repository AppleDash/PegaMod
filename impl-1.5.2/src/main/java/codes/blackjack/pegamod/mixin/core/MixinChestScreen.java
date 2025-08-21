package codes.blackjack.pegamod.mixin.core;

import codes.blackjack.pegamod.bridge.IMinecraft;
import codes.blackjack.pegamod.bridge.screen.IScreenHandler;
import codes.blackjack.pegamod.invsorter.InvSorter;
import codes.blackjack.pegamod.invsorter.InventoryHelper;
import net.minecraft.client.gui.screen.ingame.ChestScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ScreenHandler;
import org.lwjgl.input.Keyboard;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(ChestScreen.class)
public abstract class MixinChestScreen extends HandledScreen {
    @Shadow
    private int rows;

    public MixinChestScreen(ScreenHandler screenHandler) {
        super(screenHandler);
    }

    @Override
    public void init() {
        super.init();
        this.buttons.add(new ButtonWidget(
            1337, this.x + 2, this.y - 20, 50, 20, "Sort"
        ));

        this.buttons.add(new ButtonWidget(
            1338, this.x + 2 + 50 + 2, this.y - 20, 50, 20, "Steal"
        ));

        this.buttons.add(new ButtonWidget(
            1339, this.x + 2 + 50 + 2 + 50 + 2, this.y - 20, 50, 20, "Store"
        ));
    }

    @Override
    protected void buttonClicked(ButtonWidget button) {
        super.buttonClicked(button);

        if (button.id == 1337) {
            if (this.rows == 3) {
                InvSorter.SINGLE_CHEST.sortInventory((IMinecraft) this.mc, (IScreenHandler) this.screenHandler);
            } else if (this.rows == 6) {
                InvSorter.DOUBLE_CHEST.sortInventory((IMinecraft) this.mc, (IScreenHandler) this.screenHandler);
            }
        } else if (button.id == 1338) {
            int maxSlot = this.rows == 3 ? 26 : 53;
            for (int i = 0; i <= maxSlot; i++) {
                ItemStack stack = this.screenHandler.getSlot(i).getStack();

                // Skip swords etc when shift is held
                if (stack != null && stack.getMaxCount() == 1 && Keyboard.isKeyDown(Keyboard.KEY_LSHIFT)) {
                    continue;
                }

                InventoryHelper.windowClick((IMinecraft) this.mc, i, 0, true);

                // I genuinely have no idea why we sleep here.
                try {
                    Thread.sleep(1);
                } catch (Exception ignored) {
                }
            }
        } else if (button.id == 1339) {
            int minSlot = this.rows == 3 ? 27 : 54;
            int maxSlot = this.rows == 3 ? 53 : 80;
            for (int i = minSlot; i <= maxSlot; i++) {
                InventoryHelper.windowClick((IMinecraft) this.mc, i, 0, true);
                try {
                    Thread.sleep(1);
                } catch (Exception ignored) {
                }
            }
        }
    }
}
