package codes.blackjack.pegamod.impl.mixin.bridge.entity;

import codes.blackjack.pegamod.bridge.entity.player.IEntity;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(Entity.class)
public class MixinBridgeEntity implements IEntity {
    @Shadow private int onFireTimer;

    @Shadow public double x;

    @Shadow public double y;

    @Shadow public double z;

    @Shadow public double prevTickX;

    @Shadow public double prevTickY;

    @Shadow public double prevTickZ;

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
    public int bridge$getFireTicks() {
        return this.onFireTimer;
    }

}
