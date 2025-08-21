package codes.blackjack.pegamod.mixin.bridge;

import codes.blackjack.pegamod.bridge.IPlayerControllerMP;
import codes.blackjack.pegamod.bridge.render.IFontRenderer;
import codes.blackjack.pegamod.bridge.util.IHitResult;
import codes.blackjack.pegamod.bridge.entity.player.ILocalPlayer;
import codes.blackjack.pegamod.bridge.IMinecraft;
import codes.blackjack.pegamod.bridge.world.IWorld;
import net.minecraft.client.Minecraft;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.player.ControllablePlayerEntity;
import net.minecraft.util.hit.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(Minecraft.class)
public abstract class MixinBridgeMinecraft implements IMinecraft {
    @Shadow public ControllablePlayerEntity playerEntity;

    @Shadow public BlockHitResult result;

    @Shadow public ClientWorld world;

    @Shadow public abstract void method_2941(int i);

    @Shadow public ClientPlayerInteractionManager interactionManager;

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
        return (ILocalPlayer) this.playerEntity;
    }

    @Override
    public IHitResult bridge$getHitResult() {
        return (IHitResult) this.result;
    }

    @Override
    public IFontRenderer bridge$getFontRenderer() {
        return (IFontRenderer) this.textRenderer;
    }

    @Override
    public void bridge$clickMouse(int button) {
        this.method_2941(button);
    }

    @Override
    public String bridge$getDebugFps() {
        return this.fpsDebugString.split(" fps")[0];
    }
}
