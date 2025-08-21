package codes.blackjack.pegamod.bridge.entity.player;

import codes.blackjack.pegamod.bridge.item.IItemStack;

public interface IPlayerInventory {
    IItemStack bridge$getMainHandStack();
    IItemStack bridge$getInvStack(int slot);
    IItemStack bridge$getCursorStack();
    void bridge$setSelectedSlot(int index);
}
