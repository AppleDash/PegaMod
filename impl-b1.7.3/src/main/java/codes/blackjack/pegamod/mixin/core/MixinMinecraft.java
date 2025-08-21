package codes.blackjack.pegamod.mixin.core;

import codes.blackjack.pegamod.ItemsImpl;
import codes.blackjack.pegamod.PegaMod;
import codes.blackjack.pegamod.bridge.IMinecraft;
import codes.blackjack.pegamod.bridge.render.ITessellator;
import codes.blackjack.pegamod.impl.BridgeImpl;
import com.mojang.blaze3d.vertex.BufferBuilder;
import net.minecraft.client.Minecraft;
import org.lwjgl.input.Keyboard;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public class MixinMinecraft {
    @Inject(
        method = "tick",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/entity/living/player/InputPlayerEntity;m_3741133(IZ)V"
        )
    )
    private void onKeyPress(CallbackInfo ci) {
        if (Keyboard.getEventKeyState()) {
            PegaMod.handleKeyPress(Keyboard.getEventKey());
        }
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void onTickEnd(CallbackInfo ci) {
        PegaMod.handleGameTick((IMinecraft) this);
    }

    @Inject(method = "init", at = @At("TAIL"))
    private void onGameStart(CallbackInfo ci) {
        BridgeImpl.setItems(new ItemsImpl());
        BridgeImpl.setTessellator((ITessellator) BufferBuilder.INSTANCE);
        System.out.println("[PegaMod] PegaMod has successfully initialized.");
    }
}
