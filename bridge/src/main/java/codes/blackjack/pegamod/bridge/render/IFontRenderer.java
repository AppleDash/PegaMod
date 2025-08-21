package codes.blackjack.pegamod.bridge.render;

public interface IFontRenderer {
    void bridge$drawString(String text, int x, int y, int color);

    void bridge$drawStringWithShadow(String text, int x, int y, int color);
}
