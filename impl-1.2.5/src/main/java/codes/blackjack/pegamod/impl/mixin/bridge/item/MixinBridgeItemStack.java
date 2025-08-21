package codes.blackjack.pegamod.impl.mixin.bridge.item;

import codes.blackjack.pegamod.bridge.item.IItem;
import codes.blackjack.pegamod.bridge.item.IItemStack;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import static codes.blackjack.pegamod.bridge.PrettySafe.cast;

@Mixin(ItemStack.class)
public abstract class MixinBridgeItemStack implements IItemStack {
    @Shadow public abstract Item getItem();

    @Shadow public abstract int getDamage();

    @Shadow public abstract boolean hasEnchantments();

    @Shadow public abstract int getMaxSize();

    @Shadow public int itemId;

    @Override
    public int bridge$getId() {
        return this.itemId;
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
        return this.getItem().getName(cast(this));
    }

    @Override
    public int bridge$getMaxCount() {
        return this.getMaxSize();
    }
}
