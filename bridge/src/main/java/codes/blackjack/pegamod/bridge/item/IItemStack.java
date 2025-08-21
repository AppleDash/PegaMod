package codes.blackjack.pegamod.bridge.item;

public interface IItemStack {
    int bridge$getId();
    IItem bridge$getItem();
    int bridge$getDamage();
    boolean bridge$hasEnchantments();
    String bridge$getCustomName();

    int bridge$getMaxCount();
}
