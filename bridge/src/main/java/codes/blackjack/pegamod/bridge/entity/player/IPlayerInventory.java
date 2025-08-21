package codes.blackjack.pegamod.bridge.entity.player;

import codes.blackjack.pegamod.bridge.item.IItemStack;

public interface IPlayerInventory {
    /**
     * Gets the item stack currently held in the main hand.
     *
     * @return main hand stack, or null if no item is held
     */
    IItemStack bridge$getMainHandStack();

    /**
     * Gets the item stack at the specified inventory slot index.
     *
     * @param slot inventory slot index
     * @return stack at the given slot, or null if no item is in the slot
     */
    IItemStack bridge$getInvStack(int slot);

    /**
     * Gets the item stack currently held by the cursor in a GUI.
     *
     * @return cursor stack, or null if no item is on the cursor
     */
    IItemStack bridge$getCursorStack();

    /**
     * Sets the selected hotbar slot index for the player.
     *
     * @param index hotbar slot index to select - 0-8
     */
    void bridge$setSelectedSlot(int index);
}
