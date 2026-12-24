package me.pajic.tiered_backpacks.mixin.client;

//? >=26.1 {

import me.pajic.tiered_backpacks.render.BackpackRenderState;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(AvatarRenderState.class)
public class AvatarRenderStateMixin implements BackpackRenderState {

	@Unique private final ItemStackRenderState ac$backpack = new ItemStackRenderState();

	@Override
	public ItemStackRenderState ac$getBackpack() {
		return ac$backpack;
	}
}
//?}
