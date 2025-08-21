package codes.blackjack.pegamod.bridge.render;

public interface IFontRenderer {
    /**
     * Draws plain text at the given screen coordinates.
     *
     * @param text text to render
     * @param x screen x position (pixels)
     * @param y screen y position (pixels)
     * @param color ARGB/RGB integer color
     */
    void bridge$drawString(String text, int x, int y, int color);

    /**
     * Draws text with a drop shadow at the given screen coordinates.
     *
     * @param text text to render
     * @param x screen x position (pixels)
     * @param y screen y position (pixels)
     * @param color ARGB/RGB integer color
     */
    void bridge$drawStringWithShadow(String text, int x, int y, int color);
}
