package me.pajic.tiered_backpacks.block;

import me.pajic.tiered_backpacks.platform.MultiLoaderUtil;
import me.pajic.tiered_backpacks.ui.BackpackContainer;
import me.pajic.tiered_backpacks.ui.BackpackMenu;
import me.pajic.tiered_backpacks.util.BackpackDimensions;
import me.pajic.tiered_backpacks.util.BackpackUtil;
import net.minecraft.core.BlockPos;
//~ if >26.3 'HolderLookup' -> 'HolderGetter'
import net.minecraft.core.HolderGetter;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
//? >=26.1
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.Container;
import net.minecraft.world.Containers;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.DyedItemColor;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
//? >=26.1 {
import net.minecraft.world.level.storage.TagValueOutput;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
//?}
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class BackpackBlockEntity extends BlockEntity {

	private static final String BACKPACK_KEY = "backpack";
	private ItemStack backpack = ItemStack.EMPTY;
	@Nullable private BackpackContainer container;
	private boolean discarded;

	public BackpackBlockEntity(BlockPos pos, BlockState state) {
		super(ModBlocks.BACKPACK_BLOCK_ENTITY, pos, state);
	}

	public ItemStack getBackpack() {
		if (backpack.isEmpty()) backpack = new ItemStack(getBlockState().getBlock());
		return backpack;
	}

	public void setBackpack(ItemStack backpack) {
		this.backpack = backpack;
		container = null;
		setComponents(DataComponentMap.EMPTY);
		setChanged();
	}

	public ItemStack getBackpackWithoutContents() {
		ItemStack stack = getBackpack().copy();
		stack.set(DataComponents.CONTAINER, ItemContainerContents.EMPTY);
		return stack;
	}

	public int getColor(int defaultColor) {
		return DyedItemColor.getOrDefault(backpack, defaultColor);
	}

	public void open(Player player) {
		if (level == null) return;
		level.playSound(null, worldPosition, SoundEvents.BUNDLE_INSERT, SoundSource.BLOCKS, 1.0F, 1.0F);
		MultiLoaderUtil.INSTANCE.openBackpackScreen(player, getBackpack(), (containerId, inventory, user) -> {
			BackpackContainer openContainer = getOrCreateContainer(user);
			return new BackpackMenu(containerId, inventory, getBackpack(), openContainer, viewer ->
					openContainer == container && Container.stillValidBlockEntity(this, viewer)
			);
		});
	}

	private BackpackContainer getOrCreateContainer(Player player) {
		BackpackDimensions dimensions = BackpackUtil.getBackpackDimensions(getBackpack());
		if (container == null || container.getContainerSize() != dimensions.rows.get() * dimensions.columns.get()) {
			container = new BackpackContainer(getBackpack(), player) {
				@Override
				public void setChanged() {
					super.setChanged();
					BackpackBlockEntity.this.setChanged();
				}
			};
		}
		return container;
	}

	public void discardIfEmpty() {
		discarded = ItemStack.isSameItemSameComponents(getBackpack(), new ItemStack(getBlockState().getBlock()));
	}

	//? >=26.1 {
	@Override
	public void preRemoveSideEffects(@NotNull BlockPos pos, @NotNull BlockState state) {
		super.preRemoveSideEffects(pos, state);
		if (level != null && !level.isClientSide() && !discarded) {
			Containers.dropItemStack(level, pos.getX(), pos.getY(), pos.getZ(), getBackpack().copy());
		}
	}
	//?} else {
	/*public void dropBackpack() {
		if (level != null && !level.isClientSide() && !discarded) {
			Containers.dropItemStack(level, worldPosition.getX(), worldPosition.getY(), worldPosition.getZ(), getBackpack().copy());
		}
	}
	*///?}

	//? >=26.1 {
	@Override
	protected void loadAdditional(@NotNull ValueInput input) {
		super.loadAdditional(input);
		backpack = input.read(BACKPACK_KEY, ItemStack.CODEC).orElse(ItemStack.EMPTY);
		container = null;
		if (level != null && level.isClientSide()) {
			level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), Block.UPDATE_ALL);
		}
	}

	@Override
	protected void saveAdditional(@NotNull ValueOutput output) {
		super.saveAdditional(output);
		output.store(BACKPACK_KEY, ItemStack.CODEC, getBackpack());
	}

	@Override
	@SuppressWarnings("deprecation")
	public void removeComponentsFromTag(@NotNull ValueOutput output) {
		super.removeComponentsFromTag(output);
		output.discard(BACKPACK_KEY);
	}

	@Override @NotNull
    //~ if >26.3 'HolderLookup' -> 'HolderGetter'
	public CompoundTag getUpdateTag(@NotNull HolderGetter.Provider registries) {
		TagValueOutput output = TagValueOutput.createWithContext(ProblemReporter.DISCARDING, registries);
		output.store(BACKPACK_KEY, ItemStack.CODEC, getBackpackWithoutContents());
		return output.buildResult();
	}
	//?} else {
	/*@Override
	protected void loadAdditional(@NotNull CompoundTag tag, @NotNull HolderLookup.Provider registries) {
		super.loadAdditional(tag, registries);
		backpack = ItemStack.parseOptional(registries, tag.getCompound(BACKPACK_KEY));
		container = null;
		if (level != null && level.isClientSide()) {
			level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), Block.UPDATE_ALL);
		}
	}

	@Override
	protected void saveAdditional(@NotNull CompoundTag tag, @NotNull HolderLookup.Provider registries) {
		super.saveAdditional(tag, registries);
		tag.put(BACKPACK_KEY, getBackpack().save(registries));
	}

	@Override
	@SuppressWarnings("deprecation")
	public void removeComponentsFromTag(@NotNull CompoundTag tag) {
		super.removeComponentsFromTag(tag);
		tag.remove(BACKPACK_KEY);
	}

	@Override @NotNull
	public CompoundTag getUpdateTag(@NotNull HolderLookup.Provider registries) {
		CompoundTag tag = new CompoundTag();
		tag.put(BACKPACK_KEY, getBackpackWithoutContents().save(registries));
		return tag;
	}
	*///?}

	@Override
	public Packet<ClientGamePacketListener> getUpdatePacket() {
		return ClientboundBlockEntityDataPacket.create(this);
	}
}
