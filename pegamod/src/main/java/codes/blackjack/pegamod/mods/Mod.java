package codes.blackjack.pegamod.mods;

import codes.blackjack.pegamod.bridge.IMinecraft;
import lombok.Getter;
import lombok.Setter;

public abstract class Mod {
    @Getter
    private final String name;
    @Getter
    private final int color;
    @Getter
    private final int key;

    @Setter
    @Getter
    private boolean enabled;

    protected Mod(String name, int color, int key) {
        this.name = name;
        this.color = color;
        this.key = key;
    }

    public void onGameTick(IMinecraft mc) {
    }

    public void onRenderWorld(IMinecraft mc, float partialTicks) {
    }
}
