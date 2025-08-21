package codes.blackjack.pegamod.bridge.block;

public interface IBlock {
    /**
     * Determines whether this block is farmland (tilled soil).
     *
     * @return true if the block represents farmland
     */
    boolean bridge$isFarmland();

    /**
     * Determines whether this block is a grown crop type, such as wheat or carrots.
     *
     * @return true if the block is a grown crop type
     */
    boolean bridge$isGrownCrop();

    /**
     * Checks whether this block is solid - ie, can mobs spawn on it?
     *
     * @return true if the block is solid
     */
    boolean bridge$isSolid();
}
