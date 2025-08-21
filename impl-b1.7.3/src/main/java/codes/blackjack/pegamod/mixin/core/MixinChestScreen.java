package codes.blackjack.pegamod.mixin.core;

import codes.blackjack.pegamod.bridge.IMinecraft;
import codes.blackjack.pegamod.bridge.screen.IScreenHandler;
import codes.blackjack.pegamod.invsorter.InvSorter;
import codes.blackjack.pegamod.invsorter.InventoryHelper;
import net.minecraft.client.gui.screen.inventory.menu.ChestScreen;
import net.minecraft.client.gui.screen.inventory.menu.InventoryMenuScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.inventory.menu.InventoryMenu;
import net.minecraft.item.ItemStack;
import org.lwjgl.input.Keyboard;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(ChestScreen.class)
public abstract class MixinChestScreen extends InventoryMenuScreen {
    @Shadow
    private int rows;

    public MixinChestScreen(InventoryMenu menu) {
        super(menu);
    }

    @Override
    public void init() {
        int x = (this.width - this.backgroundWidth) / 2;
        int y = (this.height - this.backgroundHeight) / 2;
        super.init();
        this.buttons.add(new ButtonWidget(
            1337, x + 2, y - 20, 50, 20, "Sort"
        ));

        this.buttons.add(new ButtonWidget(
            1338, x + 2 + 50 + 2, y - 20, 50, 20, "Steal"
        ));

        this.buttons.add(new ButtonWidget(
            1339, x + 2 + 50 + 2 + 50 + 2, y - 20, 50, 20, "Store"
        ));
    }

    @Override
    protected void buttonClicked(ButtonWidget button) {
        super.buttonClicked(button);

        if (button.id == 1337) {
            if (this.rows == 3) {
                InvSorter.SINGLE_CHEST.sortInventory((IMinecraft) this.minecraft, (IScreenHandler) this.menu);
            } else if (this.rows == 6) {
                InvSorter.DOUBLE_CHEST.sortInventory((IMinecraft) this.minecraft, (IScreenHandler) this.menu);
            }
        } else if (button.id == 1338) {
            int maxSlot = this.rows == 3 ? 26 : 53;
            for (int i = 0; i <= maxSlot; i++) {
                ItemStack stack = this.menu.getSlot(i).getStack();

                // Skip swords etc when shift is held
                if (stack != null && stack.getMaxSize() == 1 && Keyboard.isKeyDown(Keyboard.KEY_LSHIFT)) {
                    continue;
                }

                InventoryHelper.windowClick((IMinecraft) this.minecraft, i, 0, true);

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
                InventoryHelper.windowClick((IMinecraft) this.minecraft, i, 0, true);
                try {
                    Thread.sleep(1);
                } catch (Exception ignored) {
                }
            }
        }
    }
}
