package codes.blackjack.pegamod.bridge;

import codes.blackjack.pegamod.bridge.item.IItem;
import org.jetbrains.annotations.Nullable;

public interface IItems {
    IItem bridge$seeds();
    IItem bridge$dyes();

    @Nullable IItem bridge$carrot();
    @Nullable IItem bridge$potato();
}
