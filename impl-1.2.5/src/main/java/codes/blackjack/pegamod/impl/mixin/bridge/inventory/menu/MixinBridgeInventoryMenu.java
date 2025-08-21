package codes.blackjack.pegamod.impl.mixin.bridge.inventory.menu;

import codes.blackjack.pegamod.bridge.item.IItemStack;
import codes.blackjack.pegamod.bridge.screen.IScreenHandler;
import net.minecraft.inventory.menu.InventoryMenu;
import net.minecraft.inventory.slot.InventorySlot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import static codes.blackjack.pegamod.bridge.PrettySafe.cast;

@Mixin(InventoryMenu.class)
public abstract class MixinBridgeInventoryMenu implements IScreenHandler {
    @Shadow public abstract InventorySlot getSlot(int id);

    @Override
    public IItemStack bridge$getStackInSlot(int slot) {
        return cast(this.getSlot(slot).getStack());
    }
}
