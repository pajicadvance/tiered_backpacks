package me.pajic.tiered_backpacks.compat.jei;

import dev.kikugie.fletching_table.annotation.fabric.Entrypoint;
import me.pajic.tiered_backpacks.TieredBackpacks;
import me.pajic.tiered_backpacks.item.ModItems;
import me.pajic.tiered_backpacks.recipe.AttachBackpackRecipe;
import me.pajic.tiered_backpacks.recipe.DetachBackpackRecipe;
import me.pajic.tiered_backpacks.util.BackpackUtil;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.RecipeTypes;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.BuiltInRegistries;
//? >=26.1
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
//? >=26.1
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

@JeiPlugin
@Entrypoint("jei_mod_plugin")
public class TieredBackpacksJeiPlugin implements IModPlugin {

    @Override
    public @NotNull Identifier getPluginUid() {
        return TieredBackpacks.id("jei");
    }

    @Override
    public void registerRecipes(@NotNull IRecipeRegistration registration) {
        Level level = Minecraft.getInstance().level;
        if (level == null) return;
        List<RecipeHolder<CraftingRecipe>> recipes = new ArrayList<>();
        BuiltInRegistries.ITEM.getTagOrEmpty(BackpackUtil.BACKPACKS).forEach(holder -> {
            Item backpack = holder.value();
            ItemStack chestplate = new ItemStack(backpack == ModItems.NETHERITE_BACKPACK ? Items.NETHERITE_CHESTPLATE : Items.IRON_CHESTPLATE);
            String name = BuiltInRegistries.ITEM.getKey(backpack).getPath();
            AttachBackpackRecipe attach = AttachBackpackRecipe.example(List.of(chestplate, new ItemStack(backpack)), level);
            if (attach == null) return;
            recipes.add(holder("attach_backpack/" + name, attach));
            DetachBackpackRecipe detach = DetachBackpackRecipe.example(List.of(attach.exampleOutput()), level);
            if (detach != null) recipes.add(holder("detach_backpack/" + name, detach));
        });
        registration.addRecipes(RecipeTypes.CRAFTING, recipes);
    }

    private static RecipeHolder<CraftingRecipe> holder(String path, CraftingRecipe recipe) {
        //? >=26.1 {
        return new RecipeHolder<>(ResourceKey.create(Registries.RECIPE, TieredBackpacks.id("jei/" + path)), recipe);
        //?} else {
        /*return new RecipeHolder<>(TieredBackpacks.id("jei/" + path), recipe);
        *///?}
    }
}
