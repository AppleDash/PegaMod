package codes.blackjack.pegamod;

import codes.blackjack.pegamod.bridge.item.IItem;
import codes.blackjack.pegamod.bridge.IItems;
import net.minecraft.item.Item;
import org.jetbrains.annotations.Nullable;

public class ItemsImpl implements IItems {
    @Override
    public IItem bridge$seeds() {
        return (IItem) Item.WHEAT_SEEDS;
    }

    @Override
    public IItem bridge$dyes() {
        return (IItem) Item.DYES;
    }

    @Override
    public @Nullable IItem bridge$carrot() {
        return (IItem) Item.CARROTS;
    }

    @Override
    public @Nullable IItem bridge$potato() {
        return (IItem) Item.POTATO;
    }
}
