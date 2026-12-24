package me.pajic.tiered_backpacks.render;

//? <26.1 {

/*import me.pajic.tiered_backpacks.item.BackpackItem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

public class BackpackModels {

	public static BakedModel getModel(BakedModel model, ItemStack stack, ItemDisplayContext displayContext) {
		if (!(stack.getItem() instanceof BackpackItem backpack)) return model;
		return switch (displayContext) {
			case GUI, GROUND, FIXED -> model;
			default -> Minecraft.getInstance().getBlockRenderer().getBlockModel(backpack.getBlock().defaultBlockState());
		};
	}
}
*///?}
