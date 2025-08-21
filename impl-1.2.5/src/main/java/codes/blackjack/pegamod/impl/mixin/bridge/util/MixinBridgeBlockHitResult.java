package codes.blackjack.pegamod.impl.mixin.bridge.util;

import codes.blackjack.pegamod.bridge.util.IHitResult;
import net.minecraft.world.HitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(HitResult.class)
public class MixinBridgeBlockHitResult implements IHitResult {

    @Shadow public int x;

    @Shadow public int y;

    @Shadow public int z;

    @Shadow public HitResult.Type type;

    @Override
    public boolean bridge$isTile() {
        return this.type == HitResult.Type.BLOCK;
    }

    @Override
    public int bridge$blockX() {
        return this.x;
    }

    @Override
    public int bridge$blockY() {
        return this.y;
    }

    @Override
    public int bridge$blockZ() {
        return this.z;
    }
}
