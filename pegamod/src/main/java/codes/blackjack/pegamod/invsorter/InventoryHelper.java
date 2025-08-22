package codes.blackjack.pegamod.invsorter;


import codes.blackjack.pegamod.bridge.IMinecraft;
import codes.blackjack.pegamod.bridge.entity.player.ILocalPlayer;

public final class InventoryHelper {
    private static final int LEFT_CLICK = 0;
    private static final int RIGHT_CLICK = 1;

    private InventoryHelper() {
        throw new IllegalStateException();
    }

    private static int getWindowId(ILocalPlayer player) {
        return player.bridge$getOpenWindowId();
    }

    public static void leftClickSlot(IMinecraft mc, int slot) {
        InventoryHelper.windowClick(mc, slot, LEFT_CLICK, false);
    }

    public static void swapSlots(IMinecraft mc, int firstSlot, int secondSlot) {
        InventoryHelper.leftClickSlot(mc, firstSlot);
        InventoryHelper.leftClickSlot(mc, secondSlot);
        InventoryHelper.leftClickSlot(mc, firstSlot);
    }

    public static void combineStacks(IMinecraft mc, int firstSlot, int secondSlot) {
        InventoryHelper.swapSlots(mc, secondSlot, firstSlot);
    }

    public static void rightClickSlot(IMinecraft mc, int slot) {
        InventoryHelper.windowClick(mc, slot, RIGHT_CLICK, false);
    }

    public static void windowClick(IMinecraft mc, int slot, int leftOrRightClick, boolean isHeHoldingShift) {
        InventoryHelper.windowClick(mc, InventoryHelper.getWindowId(mc.bridge$getLocalPlayer()),
                                    slot, leftOrRightClick, isHeHoldingShift, mc.bridge$getLocalPlayer());
    }

    public static void windowClick(IMinecraft mc, int slot, boolean isHeHoldingShift) {
        InventoryHelper.windowClick(mc, slot, LEFT_CLICK, isHeHoldingShift);
    }

    public static void windowClick(IMinecraft mc, int windowId, int slot,
                                   int leftOrRightClick, boolean isHeHoldingShift, ILocalPlayer player) {
        mc.bridge$getPlayerController().bridge$windowClick(windowId, slot, leftOrRightClick, isHeHoldingShift ? 1 : 0, player);
    }
}
