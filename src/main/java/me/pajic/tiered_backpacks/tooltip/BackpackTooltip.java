package me.pajic.tiered_backpacks.tooltip;

//? <26.1 {

/*import me.pajic.tiered_backpacks.component.ModDataComponents;
import me.pajic.tiered_backpacks.util.BackpackTier;
import me.pajic.tiered_backpacks.util.BackpackUtil;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;

import java.util.List;

public class BackpackTooltip {

	private static final int MAX_LISTED_ITEMS = 5;

	public static void addAttachedBackpack(ItemStack stack, List<Component> lines) {
		if (!BackpackUtil.isChestplateWithBackpackAttached(stack)) return;
		BackpackTier tier = stack.getOrDefault(ModDataComponents.BACKPACK_TIER, BackpackTier.LEATHER);
		lines.add(Component.translatable(
				"text.tiered_backpacks.attachment",
				Component.translatable("tiered_backpacks.backpackTier." + tier.name()).withColor(tier.getColor())
		).withStyle(ChatFormatting.BLUE));
		addContents(stack, lines);
	}

	public static void addContents(ItemStack stack, List<Component> lines) {
		List<ItemStack> items = stack.getOrDefault(DataComponents.CONTAINER, ItemContainerContents.EMPTY).nonEmptyStream().toList();
		items.stream().limit(MAX_LISTED_ITEMS).forEach(item ->
				lines.add(Component.translatable("container.shulkerBox.itemCount", item.getHoverName(), item.getCount()))
		);
		if (items.size() > MAX_LISTED_ITEMS) {
			lines.add(Component.translatable("container.shulkerBox.more", items.size() - MAX_LISTED_ITEMS).withStyle(ChatFormatting.ITALIC));
		}
	}
}
*///?}
