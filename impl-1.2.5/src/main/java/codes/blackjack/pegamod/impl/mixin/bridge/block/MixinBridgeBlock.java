package codes.blackjack.pegamod.impl.mixin.bridge.block;

import codes.blackjack.pegamod.bridge.block.IBlock;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import static codes.blackjack.pegamod.bridge.PrettySafe.cast;

@Mixin(Block.class)
public class MixinBridgeBlock implements IBlock {
    @Shadow @Final public Material material;

    @Override
    public boolean bridge$isFarmland() {
        return cast(this) == Block.FARMLAND;
    }

    @Override
    public boolean bridge$isGrownCrop() {
        //noinspection ConstantValue
        return cast(this) == Block.WHEAT;
    }

    @Override
    public boolean bridge$isSolid() {
        return this.material.isSolid(); // TODO: Is this right?
    }
}
