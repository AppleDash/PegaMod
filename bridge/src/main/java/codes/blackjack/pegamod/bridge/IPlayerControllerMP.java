package codes.blackjack.pegamod.bridge;

import codes.blackjack.pegamod.bridge.entity.player.ILocalPlayer;

public interface IPlayerControllerMP {
    /**
     * Performs an inventory window click on the server via the player controller.
     * Mirrors vanilla semantics but is abstracted across versions.
     *
     * @param windowId the window/container id
     * @param slot the slot to click on
     * @param leftOrRight 0 for left click, 1 for right click
     * @param shiftDown non-zero to indicate shift is held (shift-click)
     * @param player the local player issuing the action
     */
    void bridge$windowClick(int windowId, int slot, int leftOrRight, int shiftDown, ILocalPlayer player);
}
