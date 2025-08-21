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
public class MixinBridgeControllablePlayerEntity extends ClientPlayerEntity implements ILocalPlayer {
    public MixinBridgeControllablePlayerEntity(Minecraft minecraft, World world, Session session, int i) {
        super(minecraft, world, session, i);
    }

    @Override
    public double bridge$getX() {
        return this.x;
    }

    @Override
    public double bridge$getY() {
        return this.y;
    }

    @Override
    public double bridge$getZ() {
        return this.z;
    }

    @Override
    public double bridge$getLastTickX() {
        return this.prevTickX;
    }

    @Override
    public double bridge$getLastTickY() {
        return this.prevTickY;
    }

    @Override
    public double bridge$getLastTickZ() {
        return this.prevTickZ;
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
}
