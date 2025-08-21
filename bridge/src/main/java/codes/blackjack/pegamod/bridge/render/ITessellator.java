package codes.blackjack.pegamod.bridge.render;

public interface ITessellator {
    void bridge$begin(int mode);
    void bridge$end();

    void bridge$vertex(double x, double y, double z);
}
