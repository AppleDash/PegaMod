package codes.blackjack.pegamod.impl.mixin.bridge;

import codes.blackjack.pegamod.bridge.IMinecraft;
import codes.blackjack.pegamod.bridge.IPlayerControllerMP;
import codes.blackjack.pegamod.bridge.entity.player.ILocalPlayer;
import codes.blackjack.pegamod.bridge.render.IFontRenderer;
import codes.blackjack.pegamod.bridge.util.IHitResult;
import codes.blackjack.pegamod.bridge.world.IWorld;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.living.player.InputPlayerEntity;
import net.minecraft.client.interaction.ClientPlayerInteractionManager;
import net.minecraft.client.render.TextRenderer;
import net.minecraft.world.HitResult;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(Minecraft.class)
public abstract class MixinBridgeMinecraft implements IMinecraft {
    @Shadow public InputPlayerEntity player;

    @Shadow public HitResult crosshairTarget;

    @Shadow public World world;


    @Shadow public ClientPlayerInteractionManager interactionManager;

    @Shadow protected abstract void m_1075084(int par1);

    @Shadow public TextRenderer textRenderer;

    @Shadow public String fpsDebugString;

    @Override
    public IPlayerControllerMP bridge$getPlayerController() {
        return (IPlayerControllerMP) this.interactionManager;
    }

    @Override
    public IWorld bridge$getWorld() {
        return (IWorld) this.world;
    }

    @Override
    public ILocalPlayer bridge$getLocalPlayer() {
        return (ILocalPlayer) this.player;
    }

    @Override
    public IHitResult bridge$getHitResult() {
        return (IHitResult) this.crosshairTarget;
    }

    @Override
    public IFontRenderer bridge$getFontRenderer() {
        return (IFontRenderer) this.textRenderer;
    }

    @Override
    public void bridge$clickMouse(int button) {
        this.m_1075084(button);
    }

    @Override
    public String bridge$getDebugFps() {
        return this.fpsDebugString.split(" fps")[0];
    }
}
