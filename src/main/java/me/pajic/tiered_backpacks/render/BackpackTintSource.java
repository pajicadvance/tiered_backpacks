package me.pajic.tiered_backpacks.render;

import me.pajic.tiered_backpacks.block.BackpackBlockEntity;
import me.pajic.tiered_backpacks.block.ModBlocks;
import me.pajic.tiered_backpacks.util.BackpackTier;
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

import java.util.Map;

public class BackpackTintSource implements BlockTintSource {

	public static Block[] getTintedBlocks() {
		return ModBlocks.BACKPACKS.entrySet().stream()
				.filter(entry -> entry.getKey() != BackpackTier.NETHERITE)
				.map(Map.Entry::getValue)
				.toArray(Block[]::new);
	}

	@Override
	public int color(@NotNull BlockState state) {
		return BackpackTier.LEATHER.getColor();
	}

	@Override
	public int colorInWorld(@NotNull BlockState state, @NotNull BlockAndTintGetter level, @NotNull BlockPos pos) {
		return level.getBlockEntity(pos) instanceof BackpackBlockEntity backpack ? backpack.getColor(color(state)) : color(state);
	}
}
