package codes.blackjack.pegamod.mixin.bridge.item;

import codes.blackjack.pegamod.bridge.item.IItem;
import codes.blackjack.pegamod.bridge.item.IItemStack;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(ItemStack.class)
public abstract class MixinBridgeItemStack implements IItemStack {
    @Shadow public abstract Item getItem();

    @Shadow public abstract int getDamage();

    @Shadow public int id;

    @Shadow public abstract boolean hasEnchantments();

    @Shadow public abstract String getCustomName();

    @Shadow public abstract int getMaxCount();

    @Override
    public int bridge$getId() {
        return this.id;
    }

    @Override
    public IItem bridge$getItem() {
        return (IItem) this.getItem();
    }

    @Override
    public int bridge$getDamage() {
        return this.getDamage();
    }

    @Override
    public boolean bridge$hasEnchantments() {
        return this.hasEnchantments();
    }

    @Override
    public String bridge$getCustomName() {
        return this.getCustomName();
    }

    @Override
    public int bridge$getMaxCount() {
        return this.getMaxCount();
    }
}
