package codes.blackjack.pegamod.bridge.screen;

import codes.blackjack.pegamod.bridge.item.IItemStack;

public interface IScreenHandler {
    /**
     * Gets the item stack present at a GUI/container slot index.
     *
     * @param slot container slot index
     * @return stack at slot, or null if no item is in the slot
     */
    IItemStack bridge$getStackInSlot(int slot);
}
