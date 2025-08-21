package codes.blackjack.pegamod.impl.mixin.bridge.entity.player;

import codes.blackjack.pegamod.bridge.entity.player.IPlayerInventory;
import codes.blackjack.pegamod.bridge.item.IItemStack;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import static codes.blackjack.pegamod.bridge.PrettySafe.cast;

@Mixin(PlayerInventory.class)
public abstract class MixinBridgePlayerInventory implements IPlayerInventory {
    @Shadow public abstract ItemStack getMainHandStack();

    @Shadow public int selectedSlot;

    @Shadow public abstract ItemStack getCursorStack();

    @Shadow public ItemStack[] inventorySlots;

    @Override
    public IItemStack bridge$getMainHandStack() {
        return cast(this.getMainHandStack());
    }

    @Override
    public IItemStack bridge$getInvStack(int slot) {
        return cast(this.inventorySlots[slot]);
    }

    @Override
    public IItemStack bridge$getCursorStack() {
        return cast(this.getCursorStack());
    }

    @Override
    public void bridge$setSelectedSlot(int index) {
        this.selectedSlot = index;
    }
}
