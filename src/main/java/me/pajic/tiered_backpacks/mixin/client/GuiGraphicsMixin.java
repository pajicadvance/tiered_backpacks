package me.pajic.tiered_backpacks.mixin.client;

import me.pajic.tiered_backpacks.render.BackpackIndicator;
import net.minecraft.client.gui.Font;
//~ if <26.1 'GuiGraphicsExtractor;' -> 'GuiGraphics;'
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

//~ if <26.1 'GuiGraphicsExtractor' -> 'GuiGraphics'
@Mixin(GuiGraphicsExtractor.class)
public class GuiGraphicsMixin {

	@Inject(
			//~ if <26.1 'itemDecorations' -> 'renderItemDecorations'
			method = "itemDecorations(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;IILjava/lang/String;)V",
			at = @At("TAIL")
	)
	private void renderBackpackIndicator(Font font, ItemStack itemStack, int x, int y, @Nullable String overrideItemCount, CallbackInfo ci) {
		//~ if <26.1 'GuiGraphicsExtractor' -> 'GuiGraphics'
		BackpackIndicator.render((GuiGraphicsExtractor) (Object) this, itemStack, x, y);
	}
}
