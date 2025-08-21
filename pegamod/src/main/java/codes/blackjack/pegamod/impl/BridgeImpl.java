package codes.blackjack.pegamod.impl;

import codes.blackjack.pegamod.bridge.IItems;
import codes.blackjack.pegamod.bridge.render.ITessellator;

public class BridgeImpl {
    private static IItems items;
    private static ITessellator tessellator;

    public static void setItems(IItems items) {
        BridgeImpl.items = items;
    }

    public static IItems getItems() {
        return items;
    }

    public static void setTessellator(ITessellator tessellator) {
        BridgeImpl.tessellator = tessellator;
    }

    public static ITessellator getTessellator() {
        return tessellator;
    }
}
