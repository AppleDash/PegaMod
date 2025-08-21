package codes.blackjack.pegamod.impl.mixin.bridge.entity.player;

import codes.blackjack.pegamod.bridge.entity.player.ILocalPlayer;
import codes.blackjack.pegamod.bridge.entity.player.IPlayerInventory;
import net.minecraft.client.entity.living.player.InputPlayerEntity;
import net.minecraft.entity.living.player.PlayerEntity;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(InputPlayerEntity.class)
public abstract class MixinBridgeInputPlayerEntity extends PlayerEntity implements ILocalPlayer {
    public MixinBridgeInputPlayerEntity(World world) {
        super(world);
    }

    @Override
    public IPlayerInventory bridge$getInventory() {
        return (IPlayerInventory) this.inventory;
    }

    @Override
    public int bridge$getOpenWindowId() {
        return this.menu != null
            ? this.menu.networkId
            : 0;
    }
}
