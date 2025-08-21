package codes.blackjack.pegamod.bridge;

import codes.blackjack.pegamod.bridge.entity.player.ILocalPlayer;
import codes.blackjack.pegamod.bridge.render.IFontRenderer;
import codes.blackjack.pegamod.bridge.util.IHitResult;
import codes.blackjack.pegamod.bridge.world.IWorld;

public interface IMinecraft {
    /**
     * Gets the player controller.
     *
     * @return the player controller.
     */
    IPlayerControllerMP bridge$getPlayerController();

    /**
     * Gets the current game world - either a singleplayer world, or a multiplayer client world.
     *
     * @return the world the client is currently in
     */
    IWorld bridge$getWorld();

    /**
     * Gets the local (client) player entity.
     * This is the singleplayer player entity, or the client player entity in multiplayer.
     *
     * @return the local player handle
     */
    ILocalPlayer bridge$getLocalPlayer();

    /**
     * Gets the current crosshair hit result (block/entity) if computed.
     *
     * @return the last computed hit result for the crosshair
     */
    IHitResult bridge$getHitResult();

    /**
     * Gets the font renderer instance.
     *
     * @return the font renderer instance
     */
    IFontRenderer bridge$getFontRenderer();

    /**
     * Simulates a mouse click within the game client.
     *
     * @param button mouse button index (e.g., 0 left, 1 right)
     */
    void bridge$clickMouse(int button);

    /**
     * Gets the debug FPS string.
     *
     * @return Debug FPS string - probably a valid integer.
     */
    String bridge$getDebugFps();
}
