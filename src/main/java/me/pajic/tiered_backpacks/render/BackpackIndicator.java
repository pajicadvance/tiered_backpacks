package me.pajic.tiered_backpacks.render;

import me.pajic.tiered_backpacks.TieredBackpacks;
import me.pajic.tiered_backpacks.component.ModDataComponents;
import me.pajic.tiered_backpacks.util.BackpackTier;
import me.pajic.tiered_backpacks.util.BackpackUtil;
//? >=26.1 {
import net.minecraft.client.gui.GuiGraphicsExtractor;
//?} else {
/*import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.GuiGraphics;
*///?}
//? >26.3 {
import net.minecraft.client.gui.GuiPipeline;
//?} else if >=26.1 {
/*import net.minecraft.client.renderer.RenderPipelines;
*///?}
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.DyedItemColor;

import java.util.EnumMap;
import java.util.Map;

public class BackpackIndicator {

	private static final int SIZE = 7;
	private static final Identifier BACKPACK = TieredBackpacks.id("backpack_indicator/backpack");
	private static final Identifier NETHERITE_BACKPACK = TieredBackpacks.id("backpack_indicator/netherite_backpack");
	private static final Map<BackpackTier, Identifier> OVERLAYS = new EnumMap<>(BackpackTier.class);

	static {
		for (BackpackTier tier : BackpackTier.values()) {
			if (tier != BackpackTier.NETHERITE) {
				OVERLAYS.put(tier, TieredBackpacks.id("backpack_indicator/" + tier.getSerializedName() + "_overlay"));
			}
		}
	}

	//~ if <26.1 'GuiGraphicsExtractor g' -> 'GuiGraphics g'
	public static void render(GuiGraphicsExtractor g, ItemStack stack, int x, int y) {
		if (!BackpackUtil.isChestplateWithBackpackAttached(stack)) return;
		int left = x + 16 - SIZE;
		BackpackTier tier = stack.getOrDefault(ModDataComponents.BACKPACK_TIER, BackpackTier.LEATHER);
		//? <26.1 {
		/*g.pose().pushPose();
		g.pose().translate(0, 0, 200);
		RenderSystem.enableBlend();
		*///?}
		if (tier == BackpackTier.NETHERITE) blit(g, NETHERITE_BACKPACK, left, y, 0xFFFFFF);
		else {
			DyedItemColor dye = stack.get(ModDataComponents.STORED_BACKPACK_DYE);
			blit(g, BACKPACK, left, y, dye != null ? dye.rgb() : DyedItemColor.LEATHER_COLOR);
			blit(g, OVERLAYS.get(tier), left, y, 0xFFFFFF);
		}
		//? <26.1 {
		/*RenderSystem.disableBlend();
		g.pose().popPose();
		*///?}
	}

	//? >=26.1 {
	private static void blit(GuiGraphicsExtractor g, Identifier sprite, int x, int y, int rgb) {
		//~ if <=26.3 'GuiPipeline.TEXTURED' -> 'RenderPipelines.GUI_TEXTURED'
		g.blitSprite(GuiPipeline.TEXTURED, sprite, x, y, SIZE, SIZE, 0xFF000000 | rgb);
	}
	//?} else {
	/*private static void blit(GuiGraphics g, Identifier sprite, int x, int y, int rgb) {
		g.setColor((rgb >> 16 & 255) / 255F, (rgb >> 8 & 255) / 255F, (rgb & 255) / 255F, 1);
		g.blitSprite(sprite, x, y, SIZE, SIZE);
		g.setColor(1, 1, 1, 1);
	}
	*///?}
}
