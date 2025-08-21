package codes.blackjack.pegamod.bridge.entity.player;

public interface ILocalPlayer extends IEntity {
    /**
     * Gets the player's inventory.
     *
     * @return inventory for the local player
     */
    IPlayerInventory bridge$getInventory();

    /**
     * Gets the currently open container window id.
     *
     * @return window id, or 0 when nothing is open
     */
    int bridge$getOpenWindowId();
}
