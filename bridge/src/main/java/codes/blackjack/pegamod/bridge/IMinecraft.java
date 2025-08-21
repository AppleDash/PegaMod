package codes.blackjack.pegamod.bridge;

import codes.blackjack.pegamod.bridge.entity.player.ILocalPlayer;
import codes.blackjack.pegamod.bridge.render.IFontRenderer;
import codes.blackjack.pegamod.bridge.util.IHitResult;
import codes.blackjack.pegamod.bridge.world.IWorld;

public interface IMinecraft {
    IPlayerControllerMP bridge$getPlayerController();
    IWorld bridge$getWorld();
    ILocalPlayer bridge$getLocalPlayer();
    IHitResult bridge$getHitResult();
    IFontRenderer bridge$getFontRenderer();
    void bridge$clickMouse(int button);
}
