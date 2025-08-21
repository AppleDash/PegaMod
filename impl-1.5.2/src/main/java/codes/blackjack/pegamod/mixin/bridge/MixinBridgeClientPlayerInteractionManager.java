package codes.blackjack.pegamod.mixin.bridge;

import codes.blackjack.pegamod.bridge.IPlayerControllerMP;
import codes.blackjack.pegamod.bridge.entity.player.ILocalPlayer;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(ClientPlayerInteractionManager.class)
public abstract class MixinBridgeClientPlayerInteractionManager implements IPlayerControllerMP {
    @Shadow public abstract ItemStack clickSlot(int syncId, int slotId, int mouseButton, int actionType, PlayerEntity player);

    @Override
    public void bridge$windowClick(int windowId, int slot, int leftOrRight, int shiftDown, ILocalPlayer player) {
        this.clickSlot(windowId, slot, leftOrRight, shiftDown, (PlayerEntity) player);
    }
}
