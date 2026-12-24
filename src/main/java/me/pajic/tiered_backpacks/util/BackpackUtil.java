package me.pajic.tiered_backpacks.util;

import me.pajic.tiered_backpacks.TieredBackpacks;
import me.pajic.tiered_backpacks.compat.AccessoryUtil;
import me.pajic.tiered_backpacks.component.ModDataComponents;
import me.pajic.tiered_backpacks.item.ModItems;
import me.pajic.tiered_backpacks.platform.MultiLoaderUtil;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
//? >=26.1
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;
//? >=26.1
import net.minecraft.world.level.GameType;

public class BackpackUtil {

	public static final TagKey<Item> BACKPACKS = TagKey.create(Registries.ITEM, TieredBackpacks.id("backpacks"));

	public static void tryOpenBackpack(int openMethod, ServerPlayer player) {
		ItemStack backpack = switch (openMethod) {
			case 0 -> TieredBackpacks.CONFIG.canOpenFromInventory.get() ?
					//~ if <26.1 'getNonEquipmentItems()' -> 'items'
					player.getInventory().getNonEquipmentItems().stream()
							.filter(stack -> stack.is(BACKPACKS))
							.findFirst().orElse(ItemStack.EMPTY) :
					ItemStack.EMPTY;
			case 1 -> player.getItemBySlot(EquipmentSlot.CHEST);
			case 2 -> {
                if (AccessoryUtil.INSTANCE != null) yield AccessoryUtil.INSTANCE.getBackpack(player);
				yield ItemStack.EMPTY;
			}
			default -> ItemStack.EMPTY;
		};
		if (isValidContainerHolder(backpack)) {
			player.playSound(SoundEvents.BUNDLE_INSERT);
			MultiLoaderUtil.INSTANCE.openBackpackScreen(player, backpack);
		}
	}

	public static BackpackDimensions getBackpackDimensions(ItemStack backpack) {
		return switch (backpack.getOrDefault(ModDataComponents.BACKPACK_TIER, BackpackTier.LEATHER)) {
			case LEATHER -> TieredBackpacks.CONFIG.leatherSize.get();
			case COPPER -> TieredBackpacks.CONFIG.copperSize.get();
			case IRON -> TieredBackpacks.CONFIG.ironSize.get();
			case GOLDEN -> TieredBackpacks.CONFIG.goldenSize.get();
			case DIAMOND -> TieredBackpacks.CONFIG.diamondSize.get();
			case NETHERITE -> TieredBackpacks.CONFIG.netheriteSize.get();
		};
	}

	//? >=26.1 {
	public static Item.Properties createProperties(BackpackTier tier) {
		return tier == BackpackTier.NETHERITE ?
				TieredBackpacks.CONFIG.canEquipInChestSlot.get() ? new Item.Properties()
						.stacksTo(1)
						.component(DataComponents.CONTAINER, ItemContainerContents.EMPTY)
						.component(ModDataComponents.BACKPACK_TIER, tier)
						.equippable(EquipmentSlot.CHEST)
						.fireResistant()
						.setId(ResourceKey.create(Registries.ITEM, TieredBackpacks.id(tier.getSerializedName() + "_backpack"))) :
						new Item.Properties()
						.stacksTo(1)
						.component(DataComponents.CONTAINER, ItemContainerContents.EMPTY)
						.component(ModDataComponents.BACKPACK_TIER, tier)
						.fireResistant()
						.setId(ResourceKey.create(Registries.ITEM, TieredBackpacks.id(tier.getSerializedName() + "_backpack")))
				: TieredBackpacks.CONFIG.canEquipInChestSlot.get() ? new Item.Properties()
						.stacksTo(1)
						.component(DataComponents.CONTAINER, ItemContainerContents.EMPTY)
						.component(ModDataComponents.BACKPACK_TIER, tier)
						.equippable(EquipmentSlot.CHEST)
						.setId(ResourceKey.create(Registries.ITEM, TieredBackpacks.id(tier.getSerializedName() + "_backpack"))) :
						new Item.Properties()
						.stacksTo(1)
						.component(DataComponents.CONTAINER, ItemContainerContents.EMPTY)
						.component(ModDataComponents.BACKPACK_TIER, tier)
						.setId(ResourceKey.create(Registries.ITEM, TieredBackpacks.id(tier.getSerializedName() + "_backpack")));
	}
	//?} else {
	/*public static Item.Properties createProperties(BackpackTier tier) {
		Item.Properties properties = new Item.Properties()
				.stacksTo(1)
				.component(DataComponents.CONTAINER, ItemContainerContents.EMPTY)
				.component(ModDataComponents.BACKPACK_TIER, tier);
		return tier == BackpackTier.NETHERITE ? properties.fireResistant() : properties;
	}
	*///?}

	public static boolean canUnequipBackpack(Player player, ItemStack backpack) {
		//? >=26.1 {
		GameType mode = player.gameMode();
		boolean survival = mode != null && mode.isSurvival();
		//?} else {
		/*boolean survival = !player.isCreative() && !player.isSpectator();
		*///?}
		if (survival && TieredBackpacks.CONFIG.preventUnequipWhenNotEmpty.get() && BackpackUtil.isValidContainerHolder(backpack)) {
			return ItemContainerContents.EMPTY.equals(backpack.getOrDefault(DataComponents.CONTAINER, ItemContainerContents.EMPTY));
		}
		return true;
	}

	public static void giveOrDrop(LivingEntity entity, ItemStack stack) {
		if (entity instanceof Player player && player.addItem(stack)) return;
		//~ if <26.1 '(level, stack)' -> '(stack)'
		if (!stack.isEmpty() && entity.level() instanceof ServerLevel level) entity.spawnAtLocation(level, stack);
	}

	public static ItemStack getWornBackpack(LivingEntity entity) {
		if (AccessoryUtil.INSTANCE != null) {
			ItemStack backpack = AccessoryUtil.INSTANCE.getVisibleBackpack(entity);
			if (!backpack.isEmpty()) return backpack;
		}
		ItemStack chestStack = entity.getItemBySlot(EquipmentSlot.CHEST);
		if (chestStack.is(BACKPACKS)) return chestStack;
		if (!isChestplateWithBackpackAttached(chestStack)) return ItemStack.EMPTY;
		ItemStack backpack = stackByTier(chestStack);
		backpack.set(DataComponents.DYED_COLOR, chestStack.get(ModDataComponents.STORED_BACKPACK_DYE));
		return backpack;
	}

	public static boolean isValidContainerHolder(ItemStack stack) {
		return stack.is(BACKPACKS) || isChestplateWithBackpackAttached(stack);
	}

	public static boolean isChestplateWithBackpackAttached(ItemStack stack) {
		return stack.is(ItemTags.CHEST_ARMOR) &&
				stack.has(DataComponents.CONTAINER) &&
				stack.has(ModDataComponents.BACKPACK_TIER);
	}

	public static ItemStack stackByTier(ItemStack input) {
		return switch (input.getOrDefault(ModDataComponents.BACKPACK_TIER, BackpackTier.LEATHER)) {
			case LEATHER -> new ItemStack(ModItems.LEATHER_BACKPACK);
			case COPPER -> new ItemStack(ModItems.COPPER_BACKPACK);
			case IRON -> new ItemStack(ModItems.IRON_BACKPACK);
			case GOLDEN -> new ItemStack(ModItems.GOLDEN_BACKPACK);
			case DIAMOND -> new ItemStack(ModItems.DIAMOND_BACKPACK);
			case NETHERITE -> new ItemStack(ModItems.NETHERITE_BACKPACK);
		};
	}
}
