package codes.blackjack.pegamod;

import codes.blackjack.pegamod.bridge.IMinecraft;
import codes.blackjack.pegamod.bridge.entity.player.ILocalPlayer;
import codes.blackjack.pegamod.bridge.render.IFontRenderer;
import codes.blackjack.pegamod.mods.type.AutoFarm;
import codes.blackjack.pegamod.mods.Mod;
import codes.blackjack.pegamod.mods.type.SpawnSpots;
import lombok.experimental.UtilityClass;

@UtilityClass
public final class PegaMod {
    private static final String CLIENT_NAME = "Pega Client";
    private static final String CLIENT_VERSION = "rel-0.3.0";
    private static long deathTime = -1;

    private static final Mod[] MODS = {
        new SpawnSpots(),
        new AutoFarm()
    };

    /* Called whenever a key is pressed. */
    public static void handleKeyPress(int key) {
        for (Mod mod : MODS) {
            if (key == mod.getKey()) {
                mod.setEnabled(!mod.isEnabled());
                break;
            }
        }
    }

    /* Called every game tick. */
    public static void handleGameTick(IMinecraft mc) {
        if (mc.bridge$getWorld() == null) {
            return;
        }

        for (Mod mod : MODS) {
            if (mod.isEnabled()) {
                mod.onGameTick(mc);
            }
        }
    }

    /* Called when we render the in-game GUI. */
    public static void drawHud(IMinecraft mc) {
        IFontRenderer fr = mc.bridge$getFontRenderer();
        String fps = mc.bridge$getDebugFps();
        fr.bridge$drawString(
            PegaMod.CLIENT_NAME + " \2473" + PegaMod.CLIENT_VERSION + " \2472(" + fps + " FPS)",
            2, 2,
            0x9b79ce
        );

        int y = 13;
        for (Mod mod : MODS) {
            if (mod.isEnabled()) {
                fr.bridge$drawString(mod.getName(), 2, y, mod.getColor());
                y += 11;
            }
        }

        // Death item loss counter
        if (deathTime != -1) {
            long delta = (System.currentTimeMillis() - deathTime) / 1000;

            if (delta > 60 * 5) {
                deathTime = -1;
            } else {
                long remaining = (60 * 5) - delta;
                long minutes = remaining / 60;
                long seconds = remaining % 60;
                fr.bridge$drawString(
                    String.format("Death: %02d:%02d", minutes, seconds),
                    2, y,
                    0xFF4500
                );
                y += 11;
            }
        }

        ILocalPlayer player = mc.bridge$getLocalPlayer();

        if (player.bridge$getFireTicks() > 0) {
            fr.bridge$drawString(String.format("Fire: %d", player.bridge$getFireTicks()), 2, y, 0xFF8C00);
            y += 11;
        }
    }

    /* Called in a 3D context when we render the world. */
    public static void handleRenderWorld(IMinecraft mc, float partialTicks) {
        for (Mod mod : MODS) {
            if (mod.isEnabled()) {
                mod.onRenderWorld(mc, partialTicks);
            }
        }
    }

    public static void setDeathTime(long deathTime) {
        PegaMod.deathTime = deathTime;
    }
}
