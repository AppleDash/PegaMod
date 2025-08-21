package codes.blackjack.pegamod.mixin.bridge.font;

import codes.blackjack.pegamod.bridge.render.IFontRenderer;
import net.minecraft.client.font.TextRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(TextRenderer.class)
public abstract class MixinBridgeTextRenderer implements IFontRenderer {
    @Shadow public abstract int draw(String text, int x, int y, int color);

    @Shadow public abstract int method_956(String text, int x, int y, int color);

    @Override
    public void bridge$drawString(String text, int x, int y, int color) {
        this.draw(text, x, y, color);
    }

    @Override
    public void bridge$drawStringWithShadow(String text, int x, int y, int color) {
        this.method_956(text, x, y, color);
    }
}
