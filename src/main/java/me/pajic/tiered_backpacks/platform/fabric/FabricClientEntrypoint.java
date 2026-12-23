package me.pajic.tiered_backpacks.platform.fabric;

//? fabric {

import dev.kikugie.fletching_table.annotation.fabric.Entrypoint;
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
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.BlockColorRegistry;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.screens.MenuScreens;
//? >26.3 {
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
//?}

import java.util.List;

@Entrypoint("client")
public class FabricClientEntrypoint implements ClientModInitializer {

	@Override
	public void onInitializeClient() {
        ModKeybinds.init();
        KeyMapping.Category.register(TieredBackpacks.id("keys"));
        KeyMappingHelper.registerKeyMapping(ModKeybinds.OPEN_BACKPACK);
        ClientTickEvents.END_CLIENT_TICK.register(BackpackClientUtil::onClientTick);
        BlockColorRegistry.register(List.of(new BackpackTintSource()), BackpackTintSource.getTintedBlocks());
        //? >26.3 {
        Registry.register(BuiltInClientRegistries.MENU_SCREEN, BuiltInRegistries.MENU.getKey(ModMenuTypes.BACKPACK_MENU), (MenuScreens.ScreenConstructor<BackpackMenu, BackpackScreen>) BackpackScreen::new);
        //?} else {
        /*MenuScreens.register(ModMenuTypes.BACKPACK_MENU, BackpackScreen::new);
        *///?}
	}
}
//?}
