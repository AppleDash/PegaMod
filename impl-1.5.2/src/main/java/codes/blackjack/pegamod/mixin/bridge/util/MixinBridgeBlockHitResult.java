package codes.blackjack.pegamod.mixin.bridge.util;

import codes.blackjack.pegamod.bridge.util.IHitResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResultType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(BlockHitResult.class)
public class MixinBridgeBlockHitResult implements IHitResult {
    @Shadow public HitResultType hitResult;

    @Shadow public int x;

    @Shadow public int y;

    @Shadow public int z;

    @Override
    public boolean bridge$isTile() {
        return this.hitResult == HitResultType.TILE;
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
