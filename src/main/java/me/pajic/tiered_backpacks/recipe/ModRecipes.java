package me.pajic.tiered_backpacks.recipe;

import net.minecraft.world.item.crafting.RecipeSerializer;
//? <26.1 {
/*import com.mojang.serialization.MapCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.crafting.Recipe;
*///?}

public class ModRecipes {

	//~ if <26.1 'new RecipeSerializer' -> 'new SimpleSerializer' {
	public static RecipeSerializer<AttachBackpackRecipe> ATTACH_BACKPACK = new RecipeSerializer<>(AttachBackpackRecipe.MAP_CODEC, AttachBackpackRecipe.STREAM_CODEC);
	public static RecipeSerializer<DetachBackpackRecipe> DETACH_BACKPACK = new RecipeSerializer<>(DetachBackpackRecipe.MAP_CODEC, DetachBackpackRecipe.STREAM_CODEC);
	//~}

	//? <26.1
	//private record SimpleSerializer<T extends Recipe<?>>(MapCodec<T> codec, StreamCodec<RegistryFriendlyByteBuf, T> streamCodec) implements RecipeSerializer<T> {}
}
