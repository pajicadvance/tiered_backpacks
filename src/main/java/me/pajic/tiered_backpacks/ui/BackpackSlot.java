package me.pajic.tiered_backpacks.ui;

import me.pajic.tiered_backpacks.TieredBackpacks;
import me.pajic.tiered_backpacks.util.BackpackUtil;
//? >=26.1 {
import net.minecraft.tags.ItemTags;
//?} else {
/*import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ShulkerBoxBlock;
*///?}
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

public class BackpackSlot extends Slot {

    public BackpackSlot(Container container, int slot, int x, int y) {
        //? >26.3 {
        super(container, slot, x, y, section(container, slot));
        //?} else {
        /*super(container, slot, x, y);
        *///?}
    }

    //? >26.3 {
    private static Section section(Container container, int slot) {
        if (!(container instanceof Inventory)) return Section.CONTAINER;
        return Inventory.isHotbarSlot(slot) ? Section.HOTBAR : Section.INVENTORY;
    }
    //?}

    @Override
    public boolean mayPickup(@NotNull Player player) {
        return check(getItem());
    }

    @Override
    public boolean mayPlace(@NotNull ItemStack stack) {
        return check(stack);
    }

    private boolean check(ItemStack stack) {
        if (BackpackUtil.isValidContainerHolder(stack)) return false;
        //? >=26.1 {
        return TieredBackpacks.CONFIG.canStoreShulkers.get() || !stack.is(ItemTags.SHULKER_BOXES);
        //?} else {
        /*return TieredBackpacks.CONFIG.canStoreShulkers.get() || !(Block.byItem(stack.getItem()) instanceof ShulkerBoxBlock);
        *///?}
    }
}
