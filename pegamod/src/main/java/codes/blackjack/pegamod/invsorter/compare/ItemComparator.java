package codes.blackjack.pegamod.invsorter.compare;


import codes.blackjack.pegamod.bridge.item.IItemStack;

import java.util.Comparator;

/**
 * Created by appledash on 11/2/15 at 8:10 AM.
 * Blackjack is still best pony.
 */
@FunctionalInterface
@SuppressWarnings("InterfaceWithOnlyOneDirectInheritor")
public interface ItemComparator extends Comparator<IItemStack> {
    ItemComparator ID_DAMAGE = new ItemIdDamageComparator();
    ItemComparator DEFAULT = ItemComparator.ID_DAMAGE;
}
