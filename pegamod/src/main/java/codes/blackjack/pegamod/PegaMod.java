package codes.blackjack.pegamod;

import codes.blackjack.pegamod.bridge.block.IBlock;
import codes.blackjack.pegamod.bridge.render.ITessellator;
import codes.blackjack.pegamod.bridge.util.IHitResult;
import codes.blackjack.pegamod.bridge.item.IItem;
import codes.blackjack.pegamod.bridge.item.IItemStack;
import codes.blackjack.pegamod.bridge.entity.player.ILocalPlayer;
import codes.blackjack.pegamod.bridge.IMinecraft;
import codes.blackjack.pegamod.bridge.entity.player.IPlayerInventory;
import codes.blackjack.pegamod.bridge.world.IWorld;
import codes.blackjack.pegamod.impl.BridgeImpl;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;

public final class PegaMod {
    private static final int idxSpawnSpots = 0;
    private static final int idxAutoFarm = 1;

    private static int autoFarmDelay = 0;

    public static final String CLIENT_NAME = "Pega Client";
    public static final String CLIENT_VERSION = "rel-0.2.0";
    public static int[] modKeys = { Keyboard.KEY_F7, Keyboard.KEY_SEMICOLON };
    public static boolean[] modStates = { false, false };
    public static String[] modNames = { "Spawn Spots", "Auto Farm" };
    public static int[] modColors = { 0xFF0000, 0x00FF00 };

    /* Handlers */
    public static void handleKeyPress(int key) {
        for (int i = 0; i < modKeys.length; i++) {
            if (key == modKeys[i]) {
                modStates[i] = !modStates[i];
                break;
            }
        }
    }

    public static void handleGameTick(IMinecraft mc) {
        if (mc.bridge$getWorld() == null) {
            return;
        }

        if (modStates[idxAutoFarm]) {
            handleAutoFarm(mc);
        }
    }

    private static void handleAutoFarm(IMinecraft mc) {
        if (autoFarmDelay > 0) {
            autoFarmDelay--;
            return;
        }

        IHitResult mop = mc.bridge$getHitResult();

        if (mop == null || !mop.bridge$isTile()) {
            return;
        }

        IWorld world = mc.bridge$getWorld();
        ILocalPlayer player = mc.bridge$getLocalPlayer();

        IBlock hitBlock = world.bridge$getBlock(mop.bridge$blockX(),  mop.bridge$blockY(), mop.bridge$blockZ());

        if (hitBlock.bridge$isFarmland()) {
            /* Make sure we're holding a seeds */
            if (!switchToType(player, BridgeImpl.getItems().bridge$seeds(), 0) &&
                !switchToType(player, BridgeImpl.getItems().bridge$carrot(), 0) &&
                !switchToType(player, BridgeImpl.getItems().bridge$potato(), 0)) {
                return;
            }

            mc.bridge$clickMouse(1);
            // mc.method_2941(1);
            autoFarmDelay = 4;
        } else if (hitBlock.bridge$isGrownCrop()) {
            int growthState = world.bridge$getBlockData(mop.bridge$blockX(),  mop.bridge$blockY(), mop.bridge$blockZ());

            if (growthState == 0) {
                /* Make sure we're holding bone meal */
                if (!switchToType(player, BridgeImpl.getItems().bridge$dyes(), 15)) {
                    return;
                }

                mc.bridge$clickMouse(1);
                // mc.method_2941(1);
                autoFarmDelay = 4;
            } else if (growthState == 7) {
                mc.bridge$clickMouse(0);
                // mc.method_2941(0);
                autoFarmDelay = 4;
            }
        }
    }

    private static boolean switchToType(ILocalPlayer player, IItem item, int damage) {
        IPlayerInventory inv = player.bridge$getInventory();
        IItemStack heldItem = inv.bridge$getMainHandStack();

        if (heldItem != null && heldItem.bridge$getItem() == item && heldItem.bridge$getDamage() == damage) {
            return true;
        }

        for (int i = 0; i < 9; i++) {
            IItemStack stack = player.bridge$getInventory().bridge$getInvStack(i);
            if (stack != null &&
                stack.bridge$getItem() == item &&
                stack.bridge$getDamage() == damage) {
                player.bridge$getInventory().bridge$setSelectedSlot(i);
                return true;
            }
        }

        return false;
    }

    public static void drawMobSpawningCrosses(IMinecraft mc, int centerX, int centerY, int centerZ, float partialTicks) {
        final int radius = 7;

        if (!modStates[idxSpawnSpots]) {
            return;
        }

        System.out.println("Is this being called?");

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
