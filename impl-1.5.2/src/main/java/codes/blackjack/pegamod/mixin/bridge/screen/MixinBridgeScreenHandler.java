package codes.blackjack.pegamod.mixin.bridge.screen;

import codes.blackjack.pegamod.bridge.item.IItemStack;
import codes.blackjack.pegamod.bridge.screen.IScreenHandler;
import net.minecraft.inventory.slot.Slot;
import net.minecraft.screen.ScreenHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import static codes.blackjack.pegamod.bridge.PrettySafe.cast;

@Mixin(ScreenHandler.class)
public abstract class MixinBridgeScreenHandler implements IScreenHandler {
    @Shadow public abstract Slot getSlot(int index);

    @Override
    public IItemStack bridge$getStackInSlot(int slot) {
        return cast(this.getSlot(slot).getStack());
    }
}
