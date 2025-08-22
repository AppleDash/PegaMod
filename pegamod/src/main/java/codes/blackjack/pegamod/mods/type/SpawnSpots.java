package codes.blackjack.pegamod.mods.type;

import codes.blackjack.pegamod.bridge.IMinecraft;
import codes.blackjack.pegamod.bridge.entity.player.ILocalPlayer;
import codes.blackjack.pegamod.bridge.render.ITessellator;
import codes.blackjack.pegamod.bridge.world.IWorld;
import codes.blackjack.pegamod.BridgeImpl;
import codes.blackjack.pegamod.mods.Mod;
import codes.blackjack.pegamod.util.Mth;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;

public class SpawnSpots extends Mod {
    public SpawnSpots() {
        super("Spawn Spots", 0xFF0000, Keyboard.KEY_F7);
    }

    @Override
    public void onRenderWorld(IMinecraft mc, float partialTicks) {
        ILocalPlayer player = mc.bridge$getLocalPlayer();

        drawMobSpawningCrosses(
            mc,
            Mth.floor(player.bridge$getX()),
            Mth.floor(player.bridge$getY()),
            Mth.floor(player.bridge$getZ()),
            partialTicks
        );
    }

    private static void drawMobSpawningCrosses(IMinecraft mc, int centerX, int centerY, int centerZ, float partialTicks) {
        final int radius = 7;

        GL11.glEnable(GL11.GL_BLEND);
        GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
        GL11.glColor4f(1.0F, 0.0F, 0.0F, 1.0F);
        GL11.glLineWidth(7.5F);
        GL11.glDisable(GL11.GL_TEXTURE_2D);
        GL11.glDepthMask(false);

        IWorld world = mc.bridge$getWorld();
        for (int x = (centerX - radius); x <= (centerX + radius); x++) {
            for (int y = (centerY - radius); y <= (centerY + 4); y++) {
                for (int z = (centerZ - radius); z <= (centerZ + radius); z++) {
                    if (world.bridge$isAir(x, y, z) && !world.bridge$isAir(x, y - 1, z)) {
                        // getBlockLightValue_do
                        if (/* world.method_3604(x, y, z, true) < 8 */ world.bridge$getLightLevel(x, y, z) < 8) {
                            if (world.bridge$getBlock(x, y - 1, z).bridge$isSolid()) {
                                renderCrossOnBlock(mc.bridge$getLocalPlayer(), x, y, z, partialTicks);
                            }
                        }
                    }
                }
            }
        }

        GL11.glDepthMask(true);
        GL11.glEnable(GL11.GL_TEXTURE_2D);
        GL11.glDisable(GL11.GL_BLEND);
    }

    private static void renderCrossOnBlock(ILocalPlayer player, double x, double y, double z, float partialTicks) {
        double offX = player.bridge$getLastTickX() + (player.bridge$getX() - player.bridge$getLastTickX()) * (double) partialTicks;
        double offY = player.bridge$getLastTickY() + (player.bridge$getY() - player.bridge$getLastTickY()) * (double) partialTicks;
        double offZ = player.bridge$getLastTickZ() + (player.bridge$getZ() - player.bridge$getLastTickZ()) * (double) partialTicks;

        float yOffset = 0.002F;

        ITessellator tessellator = BridgeImpl.getTessellator();
        tessellator.bridge$begin(3); // What if we use GL_LINES instead of GL_LINE_STRIP lol

        tessellator.bridge$vertex(x - offX, y - offY + yOffset, z - offZ);
        tessellator.bridge$vertex(x + 1 - offX, y - offY + yOffset, z + 1 - offZ);

        tessellator.bridge$end();

        tessellator.bridge$begin(3);

        tessellator.bridge$vertex(x + 1 - offX, y - offY + yOffset, z - offZ);
        tessellator.bridge$vertex(x - offX, y - offY + yOffset, z + 1 - offZ);

        tessellator.bridge$end();
    }
}
