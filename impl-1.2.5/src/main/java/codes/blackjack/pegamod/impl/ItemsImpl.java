package codes.blackjack.pegamod.impl;

import codes.blackjack.pegamod.bridge.IItems;
import codes.blackjack.pegamod.bridge.item.IItem;
import net.minecraft.item.Item;
import org.jetbrains.annotations.Nullable;

public class ItemsImpl implements IItems {
    @Override
    public IItem bridge$seeds() {
        return (IItem) Item.WHEAT_SEEDS;
    }

    @Override
    public IItem bridge$dyes() {
        return (IItem) Item.DYE;
    }

    @Override
    public @Nullable IItem bridge$carrot() {
        return null;
    }

    @Override
    public @Nullable IItem bridge$potato() {
        return null;
    }
}
