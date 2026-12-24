package me.pajic.tiered_backpacks.item;

//? fabric && <26.1 {

/*import dev.emi.trinkets.api.SlotReference;
import dev.emi.trinkets.api.Trinket;
import dev.emi.trinkets.api.TrinketsApi;
import me.pajic.tiered_backpacks.util.BackpackTier;
import me.pajic.tiered_backpacks.util.BackpackUtil;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public class BackpackLegacyTrinketItem extends BackpackItem implements Trinket {

	public BackpackLegacyTrinketItem(BackpackTier tier) {
		super(tier);
		TrinketsApi.registerTrinket(this, this);
	}

	@Override
	public boolean canUnequip(ItemStack stack, SlotReference slot, LivingEntity entity) {
		return entity instanceof Player player ? BackpackUtil.canUnequipBackpack(player, stack) : Trinket.super.canUnequip(stack, slot, entity);
	}
}
*///?}
