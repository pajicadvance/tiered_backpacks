package me.pajic.tiered_backpacks.compat;

//? fabric && <26.1 {

/*import dev.emi.trinkets.api.TrinketsApi;
import me.pajic.tiered_backpacks.item.BackpackItem;
import me.pajic.tiered_backpacks.item.BackpackLegacyTrinketItem;
import me.pajic.tiered_backpacks.util.BackpackTier;
import me.pajic.tiered_backpacks.util.BackpackUtil;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public class TrinketsLegacyCompat implements AccessoryUtil {

	@Override
	public BackpackItem makeBackpack(BackpackTier tier) {
		return new BackpackLegacyTrinketItem(tier);
	}

	@Override
	public ItemStack getBackpack(LivingEntity entity) {
		return TrinketsApi.getTrinketComponent(entity).stream()
				.flatMap(trinkets -> trinkets.getEquipped(stack -> stack.is(BackpackUtil.BACKPACKS)).stream())
				.map(trinket -> trinket.getB())
				.findFirst().orElse(ItemStack.EMPTY);
	}
}
*///?}
