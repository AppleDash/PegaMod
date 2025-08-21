package codes.blackjack.pegamod.invsorter.compare;

import codes.blackjack.pegamod.bridge.item.IItemStack;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Created by appledash on 11/2/15 at 8:07 AM.
 * Blackjack is still best pony.
 */
public final class ItemIdDamageComparator implements ItemComparator {
    private static final List<Comparator<IItemStack>> COMPARATORS = new ArrayList<>();

    static {
        COMPARATORS.add(
            Comparator.comparingInt(IItemStack::bridge$getId)
        );
        COMPARATORS.add(Comparator.comparingInt(it -> it.bridge$hasEnchantments() ? 0 : 1));
        COMPARATORS.add(
            Comparator.comparing(IItemStack::bridge$getId)
        );
        COMPARATORS.add(
            Comparator.comparingInt(IItemStack::bridge$getDamage)
        );
    }

    @Override
    public int compare(final IItemStack first, final IItemStack second) {
        for (Comparator<IItemStack> comparator : COMPARATORS) {
            int comparison = comparator.compare(first, second);
            if (comparison == 0) {
                continue;
            }

            return comparison;
        }

        return 0;
    }
}
