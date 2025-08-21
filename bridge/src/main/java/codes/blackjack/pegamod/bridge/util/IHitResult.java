package codes.blackjack.pegamod.bridge.util;

public interface IHitResult {
    /**
     * Indicates whether the crosshair is currently targeting a block (tile).
     *
     * @return true if the hit result is a block
     */
    boolean bridge$isTile();

    /**
     * X coordinate of the targeted block.
     *
     * @return block x-coordinate
     */
    int bridge$blockX();

    /**
     * Y coordinate of the targeted block.
     *
     * @return block y-coordinate
     */
    int bridge$blockY();

    /**
     * Z coordinate of the targeted block.
     *
     * @return block z-coordinate
     */
    int bridge$blockZ();
}
