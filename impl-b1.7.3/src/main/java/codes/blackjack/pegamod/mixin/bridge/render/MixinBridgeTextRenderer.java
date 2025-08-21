package codes.blackjack.pegamod.mixin.bridge.render;

import codes.blackjack.pegamod.bridge.render.IFontRenderer;
import net.minecraft.client.render.TextRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(TextRenderer.class)
public abstract class MixinBridgeTextRenderer implements IFontRenderer {
    @Shadow public abstract void draw(String text, int x, int y, int color);

    @Shadow public abstract void drawWithShadow(String par1, int par2, int par3, int par4);

    @Override
    public void bridge$drawString(String text, int x, int y, int color) {
        this.draw(text, x, y, color);
    }

    @Override
    public void bridge$drawStringWithShadow(String text, int x, int y, int color) {
        this.drawWithShadow(text, x, y, color);
    }
}
