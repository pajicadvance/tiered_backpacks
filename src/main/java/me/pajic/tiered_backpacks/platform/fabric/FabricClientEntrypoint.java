package me.pajic.tiered_backpacks.platform.fabric;

//? fabric {

import dev.kikugie.fletching_table.annotation.fabric.Entrypoint;
//? >=26.1
import me.pajic.tiered_backpacks.TieredBackpacks;
import me.pajic.tiered_backpacks.keybind.ModKeybinds;
import me.pajic.tiered_backpacks.menu.ModMenuTypes;
import me.pajic.tiered_backpacks.render.BackpackTintSource;
//? >26.3 {
import me.pajic.tiered_backpacks.ui.BackpackMenu;
//?}
import me.pajic.tiered_backpacks.ui.BackpackScreen;
import me.pajic.tiered_backpacks.util.BackpackClientUtil;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
//? >=26.1 {
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.BlockColorRegistry;
//?} else {
/*import me.pajic.tiered_backpacks.block.ModBlocks;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.level.block.Block;
*///?}
//? >=26.1
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.screens.MenuScreens;
//? >26.3 {
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
//?}

//? >=26.1
import java.util.List;

@Entrypoint("client")
public class FabricClientEntrypoint implements ClientModInitializer {

	@Override
	public void onInitializeClient() {
        ModKeybinds.init();
        //? >=26.1 {
        KeyMapping.Category.register(TieredBackpacks.id("keys"));
        KeyMappingHelper.registerKeyMapping(ModKeybinds.OPEN_BACKPACK);
        //?} else {
        /*KeyBindingHelper.registerKeyBinding(ModKeybinds.OPEN_BACKPACK);
        *///?}
        ClientTickEvents.END_CLIENT_TICK.register(BackpackClientUtil::onClientTick);
        //? >=26.1 {
        BlockColorRegistry.register(List.of(new BackpackTintSource()), BackpackTintSource.getTintedBlocks());
        //?} else {
        /*ColorProviderRegistry.BLOCK.register(new BackpackTintSource(), BackpackTintSource.getTintedBlocks());
        ColorProviderRegistry.ITEM.register(BackpackTintSource::getItemColor, BackpackTintSource.getTintedBlocks());
        BlockRenderLayerMap.INSTANCE.putBlocks(RenderType.cutout(), ModBlocks.BACKPACKS.values().toArray(Block[]::new));
        *///?}
        //? >26.3 {
        Registry.register(BuiltInClientRegistries.MENU_SCREEN, BuiltInRegistries.MENU.getKey(ModMenuTypes.BACKPACK_MENU), (MenuScreens.ScreenConstructor<BackpackMenu, BackpackScreen>) BackpackScreen::new);
        //?} else {
        /*MenuScreens.register(ModMenuTypes.BACKPACK_MENU, BackpackScreen::new);
        *///?}
	}
}
//?}
