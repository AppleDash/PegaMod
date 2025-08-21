package codes.blackjack.pegamod.mods;

import codes.blackjack.pegamod.bridge.IMinecraft;

public abstract class Mod {
    private final String name;
    private final int color;
    private final int key;

    private boolean enabled;

    protected Mod(String name, int color, int key) {
        this.name = name;
        this.color = color;
        this.key = key;
    }

    public String getName() {
        return this.name;
    }

    public int getColor() {
        return this.color;
    }

    public int getKey() {
        return this.key;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public void onGameTick(IMinecraft mc) {
    }

    public void onRenderWorld(IMinecraft mc, float partialTicks) {
    }
}
