package codes.blackjack.pegamod.impl.mixin.bridge.render;

import codes.blackjack.pegamod.bridge.render.ITessellator;
import com.mojang.blaze3d.vertex.BufferBuilder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(BufferBuilder.class)
public abstract class MixinBridgeBufferBuilder implements ITessellator {

    @Shadow public abstract int end();

    @Shadow public abstract void vertex(double x, double y, double z, double u, double v);

    @Shadow public abstract void start(int drawMode);

    @Override
    public void bridge$begin(int mode) {
        this.start(mode);
    }

    @Override
    public void bridge$end() {
        this.end();
    }

    @Override
    public void bridge$vertex(double x, double y, double z) {
        this.vertex(x, y, z, 0.0f, 0.0f);
    }
}
