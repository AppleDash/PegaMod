package codes.blackjack.pegamod.bridge.item;

public interface IItemStack {
    /**
     * Gets the numeric ID for the item type of this stack.
     *
     * @return item ID
     */
    int bridge$getId();

    /**
     * Gets the actual item type for this stack.
     *
     * @return item type
     */
    IItem bridge$getItem();

    /**
     * Gets the damage/metadata value for this stack.
     *
     * @return damage or metadata value
     */
    int bridge$getDamage();

    /**
     * Indicates whether this stack has any enchantments applied.
     *
     * @return true if enchanted
     */
    boolean bridge$hasEnchantments();

    /**
     * Gets the custom display name for this stack, or the default item name if no custom name is set.
     *
     * @return custom name string, or the default item name if no custom name is set
     */
    String bridge$getCustomName();

    /**
     * Maximum stack size allowed for this item type.
     *
     * @return max stack count
     */
    int bridge$getMaxCount();
}
