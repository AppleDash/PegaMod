package codes.blackjack.pegamod.bridge.entity.player;

public interface IEntity {
    /**
     * Current X position of the entity.
     *
     * @return current x-coordinate
     */
    double bridge$getX();

    /**
     * Current Y position of the entity.
     *
     * @return current y-coordinate
     */
    double bridge$getY();

    /**
     * Current Z position of the entity.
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
     * Gets the number of ticks the entity has left to be on fire.
     *
     * @return Fire ticks, or 0 when not on fire.
     */
    int bridge$getFireTicks();
}
