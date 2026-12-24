package me.pajic.tiered_backpacks.recipe;

import com.mojang.serialization.MapCodec;
import me.pajic.tiered_backpacks.TieredBackpacks;
import me.pajic.tiered_backpacks.component.ModDataComponents;
import me.pajic.tiered_backpacks.item.ModItems;
import me.pajic.tiered_backpacks.util.BackpackTier;
import me.pajic.tiered_backpacks.util.BackpackUtil;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
//? >=26.1
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
//? >=26.1
import net.minecraft.world.item.component.DamageResistant;
import net.minecraft.world.item.component.DyedItemColor;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import java.util.List;
import org.jetbrains.annotations.Nullable;
//? >=26.1 {
import net.minecraft.world.item.crafting.display.RecipeDisplay;
//?} else {
/*import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
*///?}

import java.util.function.Predicate;

public class AttachBackpackRecipe extends CustomRecipe {

	private static final AttachBackpackRecipe INSTANCE = new AttachBackpackRecipe();
	public static final MapCodec<AttachBackpackRecipe> MAP_CODEC = MapCodec.unit(INSTANCE);
	public static final StreamCodec<RegistryFriendlyByteBuf, AttachBackpackRecipe> STREAM_CODEC = StreamCodec.unit(INSTANCE);

	private final List<ItemStack> exampleInputs;
	private final ItemStack exampleOutput;

	private AttachBackpackRecipe() {
		this(List.of(), ItemStack.EMPTY);
	}

	private AttachBackpackRecipe(List<ItemStack> exampleInputs, ItemStack exampleOutput) {
		//? <26.1
		//super(CraftingBookCategory.MISC);
		this.exampleInputs = exampleInputs.stream().map(ItemStack::copy).toList();
		this.exampleOutput = exampleOutput.copy();
	}

	public static @Nullable AttachBackpackRecipe example(List<ItemStack> inputs, Level level) {
		ItemStack output = RecipeExamples.craft(INSTANCE, inputs, level);
		return output == null ? null : new AttachBackpackRecipe(inputs, output);
	}

	public ItemStack exampleOutput() {
		return exampleOutput.copy();
	}

	//? >=26.1 {
	@Override
	public @NotNull List<RecipeDisplay> display() {
		return exampleOutput.isEmpty() ? super.display() : RecipeExamples.display(exampleInputs, exampleOutput);
	}
	//?} else {
	/*@Override
	public @NotNull NonNullList<Ingredient> getIngredients() {
		return RecipeExamples.ingredients(exampleInputs);
	}

	@Override
	public @NotNull ItemStack getResultItem(@NotNull HolderLookup.Provider registries) {
		return exampleOutput();
	}

	@Override
	public boolean canCraftInDimensions(int width, int height) {
		return width * height >= 2;
	}
	*///?}

	@Override
	public boolean isSpecial() {
		return exampleOutput.isEmpty();
	}

	@Override
	public boolean matches(@NotNull CraftingInput input, @NotNull Level level) {
		if (!TieredBackpacks.CONFIG.canAttachToChestplate.get() || input.size() != 2) return false;
		ItemStack chestplate = findChestplate(input);
		ItemStack backpack = findBackpack(input);
		if (chestplate.isEmpty() || backpack.isEmpty() || BackpackUtil.isChestplateWithBackpackAttached(chestplate)) return false;
		if (backpack.is(ModItems.NETHERITE_BACKPACK)) {
			//? >=26.1 {
			DamageResistant resist = chestplate.get(DataComponents.DAMAGE_RESISTANT);
			return resist != null && resist.types().stream().anyMatch(type -> type.is(DamageTypeTags.IS_FIRE));
			//?} else {
			/*return chestplate.has(DataComponents.FIRE_RESISTANT);
			*///?}
		}
		return true;
	}

	@Override
	//~ if <26.1 'CraftingInput input' -> 'CraftingInput input, @NotNull HolderLookup.Provider registries'
	public @NotNull ItemStack assemble(@NotNull CraftingInput input) {
		ItemStack chestplate = findChestplate(input);
		ItemStack backpack = findBackpack(input);
		if (chestplate.isEmpty() || backpack.isEmpty()) return ItemStack.EMPTY;
		ItemStack itemStack = chestplate.copy();
		itemStack.set(ModDataComponents.BACKPACK_TIER, backpack.getOrDefault(ModDataComponents.BACKPACK_TIER, BackpackTier.LEATHER));
		itemStack.set(DataComponents.CONTAINER, backpack.getOrDefault(DataComponents.CONTAINER, ItemContainerContents.EMPTY));
		DyedItemColor dye = backpack.get(DataComponents.DYED_COLOR);
		if (dye != null) itemStack.set(ModDataComponents.STORED_BACKPACK_DYE, dye);
		return itemStack;
	}

	private static ItemStack findChestplate(CraftingInput input) {
		return findSingle(input, stack -> stack.is(ItemTags.CHEST_ARMOR));
	}

	private static ItemStack findBackpack(CraftingInput input) {
		return findSingle(input, stack -> stack.is(BackpackUtil.BACKPACKS));
	}

	private static ItemStack findSingle(CraftingInput input, Predicate<ItemStack> predicate) {
		ItemStack found = ItemStack.EMPTY;
		for (int i = 0; i < input.size(); i++) {
			ItemStack itemStack = input.getItem(i);
			if (!itemStack.isEmpty() && predicate.test(itemStack)) {
				if (!found.isEmpty()) return ItemStack.EMPTY;
				found = itemStack;
			}
		}
		return found;
	}

	@Override
	public @NotNull RecipeSerializer<? extends CustomRecipe> getSerializer() {
		return ModRecipes.ATTACH_BACKPACK;
	}
}
