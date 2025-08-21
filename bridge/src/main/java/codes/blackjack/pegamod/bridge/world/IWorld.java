package codes.blackjack.pegamod.bridge.world;

import codes.blackjack.pegamod.bridge.block.IBlock;

public interface IWorld {
    int bridge$getBlockId(int x, int y, int z);
    IBlock bridge$getBlock(int x, int y, int z);
    int bridge$getBlockData(int x, int y, int z);
    boolean bridge$isAir(int x, int y, int z);

    int bridge$getLightLevel(int x, int y, int z);
}
