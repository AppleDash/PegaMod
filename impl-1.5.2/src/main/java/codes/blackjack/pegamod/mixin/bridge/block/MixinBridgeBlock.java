package codes.blackjack.pegamod.mixin.bridge.block;

import codes.blackjack.pegamod.bridge.block.IBlock;
import net.minecraft.block.Block;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import static codes.blackjack.pegamod.bridge.PrettySafe.cast;

@Mixin(Block.class)
public class MixinBridgeBlock implements IBlock {
    @Shadow @Final public int id;

    @Override
    public boolean bridge$isFarmland() {
        return cast(this) == Block.FARMLAND;
    }

    @Override
    public boolean bridge$isGrownCrop() {
        //noinspection ConstantValue
        return cast(this) == Block.WHEAT
            || cast(this) == Block.CARROTS
            || cast(this) == Block.POTATOES;
    }

    @Override
    public boolean bridge$isSolid() {
        return Block.isSolid(this.id);
    }
}
