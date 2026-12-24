package me.pajic.tiered_backpacks.mixin.client;

//? >=26.1 {

import me.pajic.tiered_backpacks.render.BackpackLayer;
import me.pajic.tiered_backpacks.render.BackpackRenderState;
import me.pajic.tiered_backpacks.util.BackpackUtil;
import net.minecraft.client.entity.ClientAvatarEntity;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AvatarRenderer.class)
public abstract class AvatarRendererMixin<T extends Avatar & ClientAvatarEntity> extends LivingEntityRenderer<T, AvatarRenderState, PlayerModel> {

	private AvatarRendererMixin(EntityRendererProvider.Context context, PlayerModel model, float shadow) {
		super(context, model, shadow);
	}

	@Inject(method = "<init>", at = @At("TAIL"))
	private void addBackpackLayer(CallbackInfo ci) {
		addLayer(new BackpackLayer(this));
	}

	@Inject(
			method = "extractRenderState(Lnet/minecraft/world/entity/Avatar;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;F)V",
			at = @At("TAIL")
	)
	private void extractBackpack(T entity, AvatarRenderState state, float partialTicks, CallbackInfo ci) {
		ItemStack backpack = BackpackUtil.getWornBackpack(entity);
		itemModelResolver.updateForLiving(((BackpackRenderState) state).ac$getBackpack(), backpack, ItemDisplayContext.NONE, entity);
		if (!backpack.isEmpty() && !state.chestEquipment.has(DataComponents.GLIDER)) state.showCape = false;
	}
}
//?}
