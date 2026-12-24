package me.pajic.tiered_backpacks.item;

import me.pajic.tiered_backpacks.TieredBackpacks;
import me.pajic.tiered_backpacks.block.ModBlocks;
import me.pajic.tiered_backpacks.platform.MultiLoaderUtil;
import me.pajic.tiered_backpacks.util.BackpackTier;
import me.pajic.tiered_backpacks.util.BackpackUtil;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.context.UseOnContext;
//? <26.1 {
/*import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Equipable;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.DispenserBlock;
*///?}
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public class BackpackItem extends BlockItem {

    public BackpackItem(BackpackTier tier) {
        super(ModBlocks.BACKPACKS.get(tier), BackpackUtil.createProperties(tier));
        //? <26.1
        //if (getBlock() instanceof Equipable) DispenserBlock.registerBehavior(this, ArmorItem.DISPENSE_ITEM_BEHAVIOR);
    }

    @Override @NotNull
    public InteractionResult useOn(@NotNull UseOnContext context) {
        return context.isSecondaryUseActive() ? super.useOn(context) : InteractionResult.PASS;
    }

    //? >=26.1 {
    @Override @NotNull
    public InteractionResult use(@NotNull Level level, @NotNull Player player, @NotNull InteractionHand hand) {
		if (TieredBackpacks.CONFIG.canOpenWithRightClick.get()) {
			player.playSound(SoundEvents.BUNDLE_INSERT);
			MultiLoaderUtil.INSTANCE.openBackpackScreen(player, player.getItemInHand(hand));
			return InteractionResult.SUCCESS;
		}
        return super.use(level, player, hand);
    }
    //?} else {
    /*@Override @NotNull
    public InteractionResultHolder<ItemStack> use(@NotNull Level level, @NotNull Player player, @NotNull InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (TieredBackpacks.CONFIG.canOpenWithRightClick.get()) {
            player.playSound(SoundEvents.BUNDLE_INSERT);
            MultiLoaderUtil.INSTANCE.openBackpackScreen(player, stack);
            return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
        }
        if (getBlock() instanceof Equipable equipable) return equipable.swapWithEquipmentSlot(this, level, player, hand);
        return super.use(level, player, hand);
    }

    @Override @NotNull
    public String getDescriptionId() {
        return getOrCreateDescriptionId();
    }
    *///?}

    @Override
    public void onDestroyed(@NotNull ItemEntity entity) {}

    @Override
    public boolean canFitInsideContainerItems() {
        return false;
    }
}
