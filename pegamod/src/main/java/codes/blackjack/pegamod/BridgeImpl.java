package codes.blackjack.pegamod;

import codes.blackjack.pegamod.bridge.IItems;
import codes.blackjack.pegamod.bridge.render.ITessellator;
import lombok.Getter;
import lombok.experimental.UtilityClass;

@UtilityClass
public class BridgeImpl {
    @Getter
    private static IItems items;
    @Getter
    private static ITessellator tessellator;

    public static void setItems(IItems items) {
        BridgeImpl.items = items;
    }

    public static void setTessellator(ITessellator tessellator) {
        BridgeImpl.tessellator = tessellator;
    }

}
