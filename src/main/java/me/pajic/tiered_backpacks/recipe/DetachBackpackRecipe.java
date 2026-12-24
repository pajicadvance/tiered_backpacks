package me.pajic.tiered_backpacks.recipe;

import com.mojang.serialization.MapCodec;
import me.pajic.tiered_backpacks.component.ModDataComponents;
import me.pajic.tiered_backpacks.util.BackpackUtil;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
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
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
*///?}

public class DetachBackpackRecipe extends CustomRecipe {

	private static final DetachBackpackRecipe INSTANCE = new DetachBackpackRecipe();
	public static final MapCodec<DetachBackpackRecipe> MAP_CODEC = MapCodec.unit(INSTANCE);
	public static final StreamCodec<RegistryFriendlyByteBuf, DetachBackpackRecipe> STREAM_CODEC = StreamCodec.unit(INSTANCE);

	private final List<ItemStack> exampleInputs;
	private final ItemStack exampleOutput;

	private DetachBackpackRecipe() {
		this(List.of(), ItemStack.EMPTY);
	}

	private DetachBackpackRecipe(List<ItemStack> exampleInputs, ItemStack exampleOutput) {
		//? <26.1
		//super(CraftingBookCategory.MISC);
		this.exampleInputs = exampleInputs.stream().map(ItemStack::copy).toList();
		this.exampleOutput = exampleOutput.copy();
	}

	public static @Nullable DetachBackpackRecipe example(List<ItemStack> inputs, Level level) {
		ItemStack output = RecipeExamples.craft(INSTANCE, inputs, level);
		return output == null ? null : new DetachBackpackRecipe(inputs, output);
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
		return width * height >= 1;
	}
	*///?}

	@Override
	public boolean isSpecial() {
		return exampleOutput.isEmpty();
	}

	@Override
	public boolean matches(@NotNull CraftingInput input, @NotNull Level level) {
		if (input.size() != 1) return false;
		ItemStack itemStack = input.getItem(0);
		return !itemStack.isEmpty() && BackpackUtil.isChestplateWithBackpackAttached(itemStack);
	}

	@Override
	//~ if <26.1 'CraftingInput inputStacks' -> 'CraftingInput inputStacks, @NotNull HolderLookup.Provider registries'
	public @NotNull ItemStack assemble(CraftingInput inputStacks) {
		ItemStack backpack = ItemStack.EMPTY;
		ItemStack input = inputStacks.getItem(0);
		if (BackpackUtil.isChestplateWithBackpackAttached(input)) {
			backpack = BackpackUtil.stackByTier(input);
			backpack.set(DataComponents.CONTAINER, input.getOrDefault(DataComponents.CONTAINER, ItemContainerContents.EMPTY));
			DyedItemColor dye = input.get(ModDataComponents.STORED_BACKPACK_DYE);
			if (dye != null) backpack.set(DataComponents.DYED_COLOR, dye);
		}
		return backpack;
	}

	@Override
	public @NotNull NonNullList<ItemStack> getRemainingItems(@NotNull CraftingInput inputStacks) {
		NonNullList<ItemStack> nonNullList = NonNullList.withSize(inputStacks.size(), ItemStack.EMPTY);
		for (int i = 0; i < nonNullList.size(); i++) {
			ItemStack input = inputStacks.getItem(i);
			if (BackpackUtil.isChestplateWithBackpackAttached(input)) {
				ItemStack chestplate = input.copy();
				chestplate.remove(ModDataComponents.BACKPACK_TIER);
				chestplate.remove(DataComponents.CONTAINER);
				chestplate.remove(ModDataComponents.STORED_BACKPACK_DYE);
				nonNullList.set(i, chestplate);
			}
		}
		return nonNullList;
	}

	@Override
	public @NotNull RecipeSerializer<? extends CustomRecipe> getSerializer() {
		return ModRecipes.DETACH_BACKPACK;
	}
}
