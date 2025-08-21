package codes.blackjack.pegamod.impl.mixin.bridge;

import codes.blackjack.pegamod.bridge.IPlayerControllerMP;
import codes.blackjack.pegamod.bridge.entity.player.ILocalPlayer;
import net.minecraft.client.interaction.ClientPlayerInteractionManager;
import net.minecraft.entity.living.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(ClientPlayerInteractionManager.class)
public abstract class MixinBridgeClientPlayerInteractionManager implements IPlayerControllerMP {

    @Shadow public abstract ItemStack clickSlot(int menuId, int slot, int button, boolean quickMove, PlayerEntity player);

    @Override
    public void bridge$windowClick(int windowId, int slot, int leftOrRight, int shiftDown, ILocalPlayer player) {
        this.clickSlot(windowId, slot, leftOrRight, shiftDown == 1, (PlayerEntity) player);
    }
}
