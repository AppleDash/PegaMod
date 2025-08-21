package codes.blackjack.pegamod.mixin.bridge.entity.player;

import codes.blackjack.pegamod.bridge.entity.player.ILocalPlayer;
import codes.blackjack.pegamod.bridge.entity.player.IPlayerInventory;
import net.minecraft.client.Minecraft;
import net.minecraft.client.util.Session;
import net.minecraft.entity.player.ClientPlayerEntity;
import net.minecraft.entity.player.ControllablePlayerEntity;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(ControllablePlayerEntity.class)
public abstract class MixinBridgeControllablePlayerEntity extends ClientPlayerEntity implements ILocalPlayer {
    public MixinBridgeControllablePlayerEntity(Minecraft minecraft, World world, Session session, int i) {
        super(minecraft, world, session, i);
    }

    @Override
    public IPlayerInventory bridge$getInventory() {
        return (IPlayerInventory) this.inventory;
    }

    @Override
    public int bridge$getOpenWindowId() {
        return this.openScreenHandler != null
            ? this.openScreenHandler.syncId
            : 0;
    }

    @Override
    public int bridge$getFireTicks() {
        return this.fireTicks;
    }
}
