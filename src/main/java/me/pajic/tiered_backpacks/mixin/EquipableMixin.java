package me.pajic.tiered_backpacks.mixin;

//? <26.1 {

/*import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import me.pajic.tiered_backpacks.util.BackpackUtil;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Equipable;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(Equipable.class)
public interface EquipableMixin {

    @WrapMethod(method = "swapWithEquipmentSlot")
    private InteractionResultHolder<ItemStack> preventSwappingFilledBackpack(
            Item item,
            Level level,
            Player player,
            InteractionHand hand,
            Operation<InteractionResultHolder<ItemStack>> original
    ) {
        ItemStack inHand = player.getItemInHand(hand);
        ItemStack equipped = player.getItemBySlot(player.getEquipmentSlotForItem(inHand));
        return BackpackUtil.canUnequipBackpack(player, equipped) ? original.call(item, level, player, hand) : InteractionResultHolder.fail(inHand);
    }
}
*///?}
