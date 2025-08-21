package codes.blackjack.pegamod.bridge;

import codes.blackjack.pegamod.bridge.item.IItem;
import org.jetbrains.annotations.Nullable;

public interface IItems {
    /**
     * Gets the seeds item. Available in all versions.
     *
     * @return the seeds item.
     */
    IItem bridge$seeds();

    /**
     * Gets the dyes item. Available in all versions.
     * This item is also used for bonemeal!
     *
     * @return the dyes item.
     */
    IItem bridge$dyes();

    /**
     * Gets the carrot item if available in the current version.
     *
     * @return the carrot item, or null if carrots do not exist in this version
     */
    @Nullable IItem bridge$carrot();

    /**
     * Gets the potato item if available in the current version.
     *
     * @return the potato item, or null if potatoes do not exist in this version
     */
    @Nullable IItem bridge$potato();
}
