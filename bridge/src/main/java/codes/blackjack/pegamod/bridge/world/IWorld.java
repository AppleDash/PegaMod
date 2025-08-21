package codes.blackjack.pegamod.bridge.world;

import codes.blackjack.pegamod.bridge.block.IBlock;

public interface IWorld {
    /**
     * Gets the numeric id for the block at the given world coordinates.
     *
     * @param x block x-coordinate
     * @param y block y-coordinate
     * @param z block z-coordinate
     * @return implementation-specific block ID
     */
    int bridge$getBlockId(int x, int y, int z);

    /**
     * Gets the actual block instance for the block at the given coordinates.
     *
     * @param x block x-coordinate
     * @param y block y-coordinate
     * @param z block z-coordinate
     * @return block instance
     */
    IBlock bridge$getBlock(int x, int y, int z);

    /**
     * Gets the metadata/data value for the block at the given coordinates.
     * For example, this is the crop growth stage for wheat.
     *
     * @param x block x-coordinate
     * @param y block y-coordinate
     * @param z block z-coordinate
     * @return block data/metadata value
     */
    int bridge$getBlockData(int x, int y, int z);

    /**
     * Checks whether the position contains air.
     *
     * @param x block x-coordinate
     * @param y block y-coordinate
     * @param z block z-coordinate
     * @return true if the block is air
     */
    boolean bridge$isAir(int x, int y, int z);

    /**
     * Gets the light level at the given coordinates.
     *
     * @param x block x-coordinate
     * @param y block y-coordinate
     * @param z block z-coordinate
     * @return light level
     */
    int bridge$getLightLevel(int x, int y, int z);
}
