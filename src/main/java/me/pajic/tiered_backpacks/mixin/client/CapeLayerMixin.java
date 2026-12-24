package me.pajic.tiered_backpacks.mixin.client;

//? <26.1 {

/*import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.vertex.PoseStack;
import me.pajic.tiered_backpacks.util.BackpackUtil;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.layers.CapeLayer;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(CapeLayer.class)
public class CapeLayerMixin {

	@WrapMethod(method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/client/player/AbstractClientPlayer;FFFFFF)V")
	private void hideCapeBehindBackpack(
			PoseStack poseStack, MultiBufferSource buffer, int light, AbstractClientPlayer player,
			float limbSwing, float limbSwingAmount, float partialTick, float age, float headYaw, float headPitch,
			Operation<Void> original
	) {
		if (BackpackUtil.getWornBackpack(player).isEmpty()) {
			original.call(poseStack, buffer, light, player, limbSwing, limbSwingAmount, partialTick, age, headYaw, headPitch);
		}
	}
}
*///?}
