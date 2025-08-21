package codes.blackjack.pegamod.mixin.bridge.render;

import codes.blackjack.pegamod.bridge.render.ITessellator;
import net.minecraft.client.render.Tessellator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(Tessellator.class)
public abstract class MixinBridgeTessellator implements ITessellator {
    @Shadow public abstract void begin(int mode);

    @Shadow public abstract int end();

    @Shadow public abstract void vertex(double x, double y, double z, double u, double v);

    @Override
    public void bridge$begin(int mode) {
        this.begin(mode);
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
