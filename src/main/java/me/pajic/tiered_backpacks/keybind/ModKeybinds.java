package me.pajic.tiered_backpacks.keybind;

import com.mojang.blaze3d.platform.InputConstants;
//? >=26.1
import me.pajic.tiered_backpacks.TieredBackpacks;
import net.minecraft.client.KeyMapping;

public class ModKeybinds {

    //? >=26.1 {
    public static final KeyMapping.Category MOD_KEYS = new KeyMapping.Category(TieredBackpacks.id("keys"));
    //?} else {
    /*public static final String MOD_KEYS = "key.category.tiered_backpacks.keys";
    *///?}

    public static final KeyMapping OPEN_BACKPACK = new KeyMapping(
			"key.tiered_backpacks.open_backpack",
            //~ if >26.2 'KEYSYM' -> 'KEYBOARD'
			InputConstants.Type.KEYBOARD,
            InputConstants.KEY_B,
			MOD_KEYS
	);

    public static void init() {}
}
