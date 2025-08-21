package codes.blackjack.pegamod.bridge.entity.player;

public interface ILocalPlayer {
    double bridge$getX();
    double bridge$getY();
    double bridge$getZ();

    double bridge$getLastTickX();
    double bridge$getLastTickY();
    double bridge$getLastTickZ();

    IPlayerInventory bridge$getInventory();

    int bridge$getOpenWindowId();
}
