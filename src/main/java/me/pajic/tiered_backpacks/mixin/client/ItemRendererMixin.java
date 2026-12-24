package me.pajic.tiered_backpacks.mixin.client;

//? <26.1 {

/*import me.pajic.tiered_backpacks.render.BackpackModels;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import com.llamalad7.mixinextras.sugar.Local;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ItemRenderer.class)
public class ItemRendererMixin {

	@ModifyVariable(method = "render", at = @At("HEAD"), argsOnly = true)
	private BakedModel useBackpackBlockModel(
			BakedModel model,
			@Local(argsOnly = true) ItemStack stack,
			@Local(argsOnly = true) ItemDisplayContext displayContext
	) {
		return BackpackModels.getModel(model, stack, displayContext);
	}
}
*///?}
