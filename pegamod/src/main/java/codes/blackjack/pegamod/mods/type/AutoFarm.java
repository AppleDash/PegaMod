package codes.blackjack.pegamod.mods.type;

import codes.blackjack.pegamod.bridge.IMinecraft;
import codes.blackjack.pegamod.bridge.block.IBlock;
import codes.blackjack.pegamod.bridge.entity.player.ILocalPlayer;
import codes.blackjack.pegamod.bridge.entity.player.IPlayerInventory;
import codes.blackjack.pegamod.bridge.item.IItem;
import codes.blackjack.pegamod.bridge.item.IItemStack;
import codes.blackjack.pegamod.bridge.util.IHitResult;
import codes.blackjack.pegamod.bridge.world.IWorld;
import codes.blackjack.pegamod.impl.BridgeImpl;
import codes.blackjack.pegamod.mods.Mod;
import org.lwjgl.input.Keyboard;

public class AutoFarm extends Mod {
    private int autoFarmDelay;

    public AutoFarm() {
        super("Auto Farm", 0x00FF00, Keyboard.KEY_SEMICOLON);
    }

    @Override
    public void onGameTick(IMinecraft mc) {
        this.handleAutoFarm(mc);
    }

    public void handleAutoFarm(IMinecraft mc) {
        if (this.autoFarmDelay > 0) {
            this.autoFarmDelay--;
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
            this.autoFarmDelay = 4;
        } else if (hitBlock.bridge$isGrownCrop()) {
            int growthState = world.bridge$getBlockData(mop.bridge$blockX(),  mop.bridge$blockY(), mop.bridge$blockZ());

            if (growthState == 0) {
                /* Make sure we're holding bone meal */
                if (!switchToType(player, BridgeImpl.getItems().bridge$dyes(), 15)) {
                    return;
                }

                mc.bridge$clickMouse(1);
                // mc.method_2941(1);
                this.autoFarmDelay = 4;
            } else if (growthState == 7) {
                mc.bridge$clickMouse(0);
                // mc.method_2941(0);
                this.autoFarmDelay = 4;
            }
        }
    }

    /**
     * Attempt to switch to an item.
     *
     * @param player Player instance.
     * @param item Item type to attempt to switch to.
     * @param damage Item damage to attempt to switch to.
     * @return True if we were already holding that item or managed to switch to it, false otherwise.
     */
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
}
