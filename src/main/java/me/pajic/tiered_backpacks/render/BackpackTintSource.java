package me.pajic.tiered_backpacks.render;

import me.pajic.tiered_backpacks.block.BackpackBlockEntity;
import me.pajic.tiered_backpacks.block.ModBlocks;
import me.pajic.tiered_backpacks.util.BackpackTier;
//? >=26.1 {
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
//?} else {
/*import net.minecraft.client.color.block.BlockColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.DyedItemColor;
import net.minecraft.world.level.BlockAndTintGetter;
import org.jetbrains.annotations.Nullable;
*///?}
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

import java.util.Map;

//~ if <26.1 'BlockTintSource {' -> 'BlockColor {'
public class BackpackTintSource implements BlockTintSource {

	public static Block[] getTintedBlocks() {
		return ModBlocks.BACKPACKS.entrySet().stream()
				.filter(entry -> entry.getKey() != BackpackTier.NETHERITE)
				.map(Map.Entry::getValue)
				.toArray(Block[]::new);
	}

	//? >=26.1 {
	@Override
	public int color(@NotNull BlockState state) {
		return BackpackTier.LEATHER.getColor();
	}

	@Override
	public int colorInWorld(@NotNull BlockState state, @NotNull BlockAndTintGetter level, @NotNull BlockPos pos) {
		return level.getBlockEntity(pos) instanceof BackpackBlockEntity backpack ? backpack.getColor(color(state)) : color(state);
	}
	//?} else {
	/*@Override
	public int getColor(@NotNull BlockState state, @Nullable BlockAndTintGetter level, @Nullable BlockPos pos, int tintIndex) {
		int defaultColor = BackpackTier.LEATHER.getColor();
		return level != null && pos != null && level.getBlockEntity(pos) instanceof BackpackBlockEntity backpack ? backpack.getColor(defaultColor) : defaultColor;
	}

	public static int getItemColor(ItemStack stack, int tintIndex) {
		return tintIndex == 0 ? DyedItemColor.getOrDefault(stack, BackpackTier.LEATHER.getColor()) : -1;
	}
	*///?}
}
