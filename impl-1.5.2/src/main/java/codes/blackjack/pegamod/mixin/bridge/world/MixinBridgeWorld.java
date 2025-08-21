package codes.blackjack.pegamod.mixin.bridge.world;

import codes.blackjack.pegamod.bridge.block.IBlock;
import codes.blackjack.pegamod.bridge.world.IWorld;
import net.minecraft.block.Block;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(World.class)
public abstract class MixinBridgeWorld implements IWorld {
    @Shadow public abstract int getBlock(int x, int y, int z);

    @Shadow public abstract boolean isAir(int x, int y, int z);

    @Shadow public abstract int method_3604(int x, int y, int z, boolean bl);

    @Override
    public int bridge$getBlockId(int x, int y, int z) {
        return this.getBlock(x, y, z);
    }

    @Override
    public IBlock bridge$getBlock(int x, int y, int z) {
        return (IBlock) Block.BLOCKS[this.getBlock(x, y, z)];
    }

    @Override
    public int bridge$getBlockData(int x, int y, int z) {
        return this.getBlock(x, y, z);
    }

    @Override
    public boolean bridge$isAir(int x, int y, int z) {
        return this.isAir(x, y, z);
    }

    @Override
    public int bridge$getLightLevel(int x, int y, int z) {
        return this.method_3604(x, y, z, true);
    }
}
