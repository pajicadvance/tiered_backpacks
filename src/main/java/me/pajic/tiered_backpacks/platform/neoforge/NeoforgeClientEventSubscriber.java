package me.pajic.tiered_backpacks.platform.neoforge;

//? neoforge {

/*import me.pajic.tiered_backpacks.TieredBackpacks;
import me.pajic.tiered_backpacks.keybind.ModKeybinds;
import me.pajic.tiered_backpacks.menu.ModMenuTypes;
import me.pajic.tiered_backpacks.render.BackpackTintSource;
import me.pajic.tiered_backpacks.ui.BackpackScreen;
import me.pajic.tiered_backpacks.util.BackpackClientUtil;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;

//? >=26.1 {
import java.util.List;
//?} else {
/^import me.pajic.tiered_backpacks.block.ModBlocks;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
^///?}

@EventBusSubscriber(modid = TieredBackpacks.MOD_ID, value = Dist.CLIENT)
public class NeoforgeClientEventSubscriber {

	@SubscribeEvent
	public static void onClientSetup(final FMLCommonSetupEvent event) {
        ModKeybinds.init();
	}

    @SubscribeEvent
    private static void initMenuTypes(RegisterMenuScreensEvent event) {
        event.register(ModMenuTypes.BACKPACK_MENU, BackpackScreen::new);
    }

    //? >=26.1 {
    @SubscribeEvent
    private static void initBlockTints(RegisterColorHandlersEvent.BlockTintSources event) {
        event.register(List.of(new BackpackTintSource()), BackpackTintSource.getTintedBlocks());
    }
    //?} else {
    /^@SubscribeEvent
    private static void initBlockTints(RegisterColorHandlersEvent.Block event) {
        event.register(new BackpackTintSource(), BackpackTintSource.getTintedBlocks());
    }

    @SubscribeEvent
    private static void initItemTints(RegisterColorHandlersEvent.Item event) {
        event.register(BackpackTintSource::getItemColor, BackpackTintSource.getTintedBlocks());
    }

    @SubscribeEvent
    private static void initRenderLayers(FMLClientSetupEvent event) {
        event.enqueueWork(() -> ModBlocks.BACKPACKS.values().forEach(block -> ItemBlockRenderTypes.setRenderLayer(block, RenderType.cutout())));
    }
    ^///?}

    @SubscribeEvent
    private static void initKeybinds(RegisterKeyMappingsEvent event) {
        //? >=26.1
        event.registerCategory(ModKeybinds.MOD_KEYS);
        event.register(ModKeybinds.OPEN_BACKPACK);
    }

    @SubscribeEvent
    private static void onClientTick(ClientTickEvent.Post event) {
        BackpackClientUtil.onClientTick(Minecraft.getInstance());
    }
}
*///?}
