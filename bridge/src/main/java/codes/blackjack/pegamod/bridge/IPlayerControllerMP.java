package codes.blackjack.pegamod.bridge;

import codes.blackjack.pegamod.bridge.entity.player.ILocalPlayer;

public interface IPlayerControllerMP {
    void bridge$windowClick(int windowId, int slot, int leftOrRight, int shiftDown, ILocalPlayer player);
}
