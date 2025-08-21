package codes.blackjack.pegamod.invsorter;

import codes.blackjack.pegamod.bridge.IMinecraft;
import codes.blackjack.pegamod.bridge.item.IItem;
import codes.blackjack.pegamod.bridge.item.IItemStack;
import codes.blackjack.pegamod.bridge.screen.IScreenHandler;
import codes.blackjack.pegamod.invsorter.compare.ItemComparator;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * This sorts the inventory using 3 passes.
 * The first pass combines stacks of the same item that have room for other items.
 * The second pass condenses all the stacks so that all the empty slots are at the end of the inventory
 * The third pass then performs a bubble sort on the condensed slots.
 */
public final class InvSorter {
    public static final InvSorter PLAYER = new InvSorter(9, 36);
    public static final InvSorter SINGLE_CHEST = new InvSorter(0, 27);
    public static final InvSorter DOUBLE_CHEST = new InvSorter(0, 54);

    private static final Random RANDOM = new Random();

    private final int minSlot;
    private final int maxSlot;
    private final ItemComparator comparator;

    public InvSorter(final int minSlot, final int maxSlot) {
        this(minSlot, maxSlot, ItemComparator.DEFAULT);
    }

    public InvSorter(final int minSlot, final int maxSlot, final ItemComparator comparator) {
        this.comparator = comparator;
        this.minSlot = minSlot;
        this.maxSlot = maxSlot;
    }

    /**
     * Checks if there are items in an inv arranged in such a way that there are items
     * separated by one or more empty slots.
     * <p>
     * Examples:
     * <p>
     * [*] [*] [*] [*] -> false
     * [*] [ ] [*] [*] -> true
     * [*] [ ] [ ] [*] -> true
     * [*] [*] [*] [ ] -> false
     *
     * @param invScreenHandler ScreenHandler to check
     * @return True if there are empty slots separating items
     */
    private boolean hasEmptySlotsBetweenItems(final IScreenHandler invScreenHandler) {
        boolean encounteredEmptySlot = false;

        for (int i = this.minSlot; i < this.maxSlot; i++) {
            if (invScreenHandler.bridge$getStackInSlot(i) != null) {
                if (encounteredEmptySlot) {
                    return true;
                }
            } else {
                encounteredEmptySlot = true;
            }
        }

        return false;
    }

    private void combineStacks(IMinecraft mc, final IScreenHandler invContainer) {
        final Map<IItem, Integer> slotsWithItems = new HashMap<>();

        for (int i = this.minSlot; i < this.maxSlot; i++) {
            IItemStack stack = invContainer.bridge$getStackInSlot(i);
            if (stack != null && stack.bridge$getMaxCount() > 1 /* Don't try to combine stacks of items that aren't stackable */) {
                if (slotsWithItems.containsKey(stack.bridge$getItem())) {
                    InventoryHelper.combineStacks(mc, slotsWithItems.get(stack.bridge$getItem()), i);
                }

                stack = invContainer.bridge$getStackInSlot(i);
                if (stack != null) { /* Our click didn't remove all the items */
                    slotsWithItems.put(stack.bridge$getItem(), i);
                }
            }
        }
    }

    /**
     * Condense all the stacks in an inventory so all of the items are at the top/front
     * and there are no empty spaces between items.
     *
     * @param invScreenHandler Container
     */
    private void condenseStacks(IMinecraft mc, final IScreenHandler invScreenHandler) {
        int whilst = 0;
        while (whilst < 100 && this.hasEmptySlotsBetweenItems(invScreenHandler)) {
            int firstEmptySlot = -1;

            for (int i = this.minSlot; i < this.maxSlot; i++) {
                if (firstEmptySlot == -1) {
                    if (invScreenHandler.bridge$getStackInSlot(i) == null) {
                        firstEmptySlot = i;
                    }
                } else {
                    if ((i > firstEmptySlot) && invScreenHandler.bridge$getStackInSlot(i) != null) {
                        InventoryHelper.swapSlots(mc, i, firstEmptySlot);
                        firstEmptySlot = -1;
                    }
                }
            }

            whilst++;
        }
    }

    private int getFirstEmptySlot(final IScreenHandler invContainer) {
        for (int i = this.minSlot; i < this.maxSlot; i++) {
            if (invContainer.bridge$getStackInSlot(i) == null) {
                return i;
            }
        }

        return -1;
    }

    private boolean isStackGreater(final IItemStack first, final IItemStack second) {
        if ((first == null) || (second == null)) {
            throw new IllegalArgumentException("Stacks cannot be null");
        }

        return this.comparator.compare(first, second) > 0;
    }

    private void sortStacks(IMinecraft mc, final IScreenHandler invScreenHandler) {
        boolean swapped;

        do {
            swapped = false;

            for (int i = this.minSlot + 1; i < (this.maxSlot - 1); i++) {
                final IItemStack left = invScreenHandler.bridge$getStackInSlot(i - 1);
                final IItemStack right = invScreenHandler.bridge$getStackInSlot(i);

                if (left == null || right == null) {
                    break;
                }

                if (this.isStackGreater(left, right)) {
                    InventoryHelper.swapSlots(mc, i - 1, i);
                    swapped = true;
                }
            }
        } while (swapped);
    }

    private void doSortInventory(IMinecraft mc, final IScreenHandler invScreenHandler) {
        this.combineStacks(mc, invScreenHandler); /* First pass - combine stacks of like items */
        this.condenseStacks(mc, invScreenHandler); /* Second pass - bunch items together */
        this.sortStacks(mc, invScreenHandler); /* Third pass - put items in the right order */
    }

    public void sortInventory(IMinecraft mc, final IScreenHandler invScreenHandler) {
        /* 2 full passes just to make sure it works properly. */
        this.doSortInventory(mc, invScreenHandler);
        this.doSortInventory(mc, invScreenHandler);
    }

    public void randomiseInventory(IMinecraft mc, final IScreenHandler invScreenHandler) {
        this.combineStacks(mc, invScreenHandler);
        this.condenseStacks(mc, invScreenHandler);

        /*
        int last = this.getLastNonEmptySlot(invScreenHandler);

        if (last == -1) {
            return;
        }

        if ((last % 2) != 0) {
            last++;
        }

        // Energetic.log(last);

        for (int i = 0; i < last; i++) {
            InventoryHelper.swapSlots(RANDOM.nextInt(last), RANDOM.nextInt(last));
        }

        if (!PlayerWrapper.getInventory().getCursorStack().isEmpty()) {
            InventoryHelper.leftClickSlot(last + 1);
        }*/

        final int slotCount = this.maxSlot - this.minSlot;

        for (int i = this.minSlot; i < this.maxSlot; i++) {
            InventoryHelper.swapSlots(mc, this.minSlot + RANDOM.nextInt(slotCount), this.minSlot + RANDOM.nextInt(slotCount));
        }

        if (mc.bridge$getLocalPlayer().bridge$getInventory().bridge$getCursorStack() != null) {
            final int emptySlot = this.getFirstEmptySlot(invScreenHandler);

            if (emptySlot != -1) {
                InventoryHelper.leftClickSlot(mc, emptySlot);
            }
        }

        this.condenseStacks(mc, invScreenHandler);
    }
}
