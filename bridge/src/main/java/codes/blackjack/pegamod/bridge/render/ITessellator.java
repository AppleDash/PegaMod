package codes.blackjack.pegamod.bridge.render;

public interface ITessellator {
    /**
     * Begins drawing geometry with the specified mode.
     *
     * @param mode drawing mode (e.g., GL11.GL_QUADS, GL11.GL_TRIANGLES)
     */
    void bridge$begin(int mode);

    /**
     * Finishes drawing and submits buffered vertices.
     */
    void bridge$end();

    /**
     * Adds a vertex to the current buffer.
     *
     * @param x x-coordinate
     * @param y y-coordinate
     * @param z z-coordinate
     */
    void bridge$vertex(double x, double y, double z);
}
