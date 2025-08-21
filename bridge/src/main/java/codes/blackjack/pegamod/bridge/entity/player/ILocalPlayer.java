package codes.blackjack.pegamod.bridge.entity.player;

public interface ILocalPlayer {
    /**
     * Current X position of the local player
     *
     * @return current x-coordinate
     */
    double bridge$getX();

    /**
     * Current Y position of the local player
     *
     * @return current y-coordinate
     */
    double bridge$getY();

    /**
     * Current Z position of the local player
     *
     * @return current z-coordinate
     */
    double bridge$getZ();

    /**
     * X position during the previous tick.
     *
     * @return previous tick x-coordinate
     */
    double bridge$getLastTickX();

    /**
     * Y position during the previous tick.
     *
     * @return previous tick y-coordinate
     */
    double bridge$getLastTickY();

    /**
     * Z position during the previous tick.
     *
     * @return previous tick z-coordinate
     */
    double bridge$getLastTickZ();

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
