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

    public static void leftClickSlot(IMinecraft mc, final int slot) {
        InventoryHelper.windowClick(mc, slot, LEFT_CLICK, false);
    }

    public static void swapSlots(IMinecraft mc, final int firstSlot, final int secondSlot) {
        InventoryHelper.leftClickSlot(mc, firstSlot);
        InventoryHelper.leftClickSlot(mc, secondSlot);
        InventoryHelper.leftClickSlot(mc, firstSlot);
    }

    public static void combineStacks(IMinecraft mc, final int firstSlot, final int secondSlot) {
        InventoryHelper.swapSlots(mc, secondSlot, firstSlot);
    }

    public static void rightClickSlot(IMinecraft mc, final int slot) {
        InventoryHelper.windowClick(mc, slot, RIGHT_CLICK, false);
    }

    public static void windowClick(IMinecraft mc, final int slot, final int leftOrRightClick, boolean isHeHoldingShift) {
        InventoryHelper.windowClick(mc, InventoryHelper.getWindowId(mc.bridge$getLocalPlayer()),
                                    slot, leftOrRightClick, isHeHoldingShift, mc.bridge$getLocalPlayer());
    }

    public static void windowClick(IMinecraft mc, final int slot, boolean isHeHoldingShift) {
        InventoryHelper.windowClick(mc, slot, LEFT_CLICK, isHeHoldingShift);
    }

    public static void windowClick(final IMinecraft mc, final int windowId, final int slot,
                                   final int leftOrRightClick, final boolean isHeHoldingShift, final ILocalPlayer player) {
        mc.bridge$getPlayerController().bridge$windowClick(windowId, slot, leftOrRightClick, isHeHoldingShift ? 1 : 0, player);
    }
}
