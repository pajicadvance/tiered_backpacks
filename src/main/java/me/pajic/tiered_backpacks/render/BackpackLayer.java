package me.pajic.tiered_backpacks.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.tags.ItemTags;
import org.jetbrains.annotations.NotNull;
//? >=26.1 {
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
//?} else {
/*import me.pajic.tiered_backpacks.util.BackpackUtil;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
*///?}

//? >=26.1 {
public class BackpackLayer extends RenderLayer<AvatarRenderState, PlayerModel> {

	private static final float SCALE = 0.75F;

	public BackpackLayer(RenderLayerParent<AvatarRenderState, PlayerModel> renderer) {
		super(renderer);
	}

	@Override
	public void submit(
			@NotNull PoseStack poseStack, @NotNull SubmitNodeCollector submitNodeCollector, int lightCoords,
			@NotNull AvatarRenderState state, float yRot, float xRot
	) {
		ItemStackRenderState backpack = ((BackpackRenderState) state).ac$getBackpack();
		if (backpack.isEmpty()) return;
		poseStack.pushPose();
		getParentModel().root().translateAndRotate(poseStack);
		getParentModel().body.translateAndRotate(poseStack);
		float bodyOffset = state.chestEquipment.is(ItemTags.CHEST_ARMOR) ? 7.0F : 6.0F;
		poseStack.translate(0.0F, 4.0F / 16.0F, bodyOffset / 16.0F);
		poseStack.scale(SCALE, -SCALE, -SCALE);
		backpack.submit(poseStack, submitNodeCollector, lightCoords, OverlayTexture.NO_OVERLAY, state.outlineColor);
		poseStack.popPose();
	}
}
//?} else {
/*public class BackpackLayer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {

	private static final float SCALE = 0.75F;
	private final ItemRenderer itemRenderer;

	public BackpackLayer(RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> renderer, ItemRenderer itemRenderer) {
		super(renderer);
		this.itemRenderer = itemRenderer;
	}

	@Override
	public void render(
			@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int light, @NotNull AbstractClientPlayer player,
			float limbSwing, float limbSwingAmount, float partialTick, float age, float headYaw, float headPitch
	) {
		if (player.isInvisible()) return;
		ItemStack backpack = BackpackUtil.getWornBackpack(player);
		if (backpack.isEmpty()) return;
		poseStack.pushPose();
		getParentModel().body.translateAndRotate(poseStack);
		float bodyOffset = player.getItemBySlot(EquipmentSlot.CHEST).is(ItemTags.CHEST_ARMOR) ? 7.0F : 6.0F;
		poseStack.translate(0.0F, 4.0F / 16.0F, bodyOffset / 16.0F);
		poseStack.scale(SCALE, -SCALE, -SCALE);
		itemRenderer.renderStatic(
				player, backpack, ItemDisplayContext.NONE, false, poseStack, buffer,
				player.level(), light, OverlayTexture.NO_OVERLAY, player.getId()
		);
		poseStack.popPose();
	}
}
*///?}
