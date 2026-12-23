package me.pajic.tiered_backpacks.ui;

import me.pajic.tiered_backpacks.util.BackpackDimensions;
import me.pajic.tiered_backpacks.util.BackpackUtil;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;

import java.util.List;

public class BackpackContainer extends SimpleContainer {

	private static final int MAX_CONTENTS_SIZE = 256;
	private final ItemStack backpack;
	private final boolean loaded;

	public BackpackContainer(ItemStack backpack, Player player) {
		this(backpack, BackpackUtil.getBackpackDimensions(backpack), player);
	}

	private BackpackContainer(ItemStack backpack, BackpackDimensions dimensions, Player player) {
		super(dimensions.rows.get() * dimensions.columns.get());
		this.backpack = backpack;
		int size = getContainerSize();
		NonNullList<ItemStack> items = NonNullList.withSize(Math.max(size, MAX_CONTENTS_SIZE), ItemStack.EMPTY);
		backpack.getOrDefault(DataComponents.CONTAINER, ItemContainerContents.EMPTY).copyInto(items);
		for (int i = 0; i < size; i++) setItem(i, items.get(i));
		if (!player.level().isClientSide()) {
			List<ItemStack> overflow = items.subList(size, items.size()).stream().filter(stack -> !stack.isEmpty()).toList();
			if (!overflow.isEmpty()) {
				saveContents();
				overflow.forEach(stack -> BackpackUtil.giveOrDrop(player, stack));
			}
		}
		loaded = true;
	}

	@Override
	public void setChanged() {
		super.setChanged();
		if (loaded) saveContents();
	}

	public void saveContents() {
		backpack.set(DataComponents.CONTAINER, ItemContainerContents.fromItems(getItems()));
	}
}
