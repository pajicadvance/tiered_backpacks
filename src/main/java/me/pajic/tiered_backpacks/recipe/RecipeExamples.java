package me.pajic.tiered_backpacks.recipe;

import net.minecraft.world.item.ItemStack;
//? >=26.1 {
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
//?}
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CraftingRecipe;
//? >=26.1 {
import net.minecraft.world.item.crafting.display.RecipeDisplay;
import net.minecraft.world.item.crafting.display.ShapelessCraftingRecipeDisplay;
import net.minecraft.world.item.crafting.display.SlotDisplay;
//?} else {
/*import net.minecraft.core.NonNullList;
import net.minecraft.world.item.crafting.Ingredient;
*///?}
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public final class RecipeExamples {

    private RecipeExamples() {}

    public static @Nullable ItemStack craft(CraftingRecipe recipe, List<ItemStack> inputs, Level level) {
        if (inputs.stream().anyMatch(ItemStack::isEmpty)) return null;
        CraftingInput input = CraftingInput.of(inputs.size(), 1, inputs.stream().map(ItemStack::copy).toList());
        if (!recipe.matches(input, level)) return null;
        //~ if <26.1 '(input)' -> '(input, level.registryAccess())'
        ItemStack output = recipe.assemble(input);
        return output.isEmpty() ? null : output;
    }

    //? >=26.1 {
    public static List<RecipeDisplay> display(List<ItemStack> inputs, ItemStack output) {
        return List.of(new ShapelessCraftingRecipeDisplay(
                inputs.stream().<SlotDisplay>map(stack -> new SlotDisplay.ItemStackSlotDisplay(ItemStackTemplate.fromNonEmptyStack(stack))).toList(),
                new SlotDisplay.ItemStackSlotDisplay(ItemStackTemplate.fromNonEmptyStack(output)),
                new SlotDisplay.ItemSlotDisplay(Items.CRAFTING_TABLE)
        ));
    }
    //?} else {
    /*public static NonNullList<Ingredient> ingredients(List<ItemStack> inputs) {
        NonNullList<Ingredient> ingredients = NonNullList.create();
        inputs.forEach(stack -> ingredients.add(Ingredient.of(stack)));
        return ingredients;
    }
    *///?}
}
