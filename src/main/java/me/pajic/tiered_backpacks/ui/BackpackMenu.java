package me.pajic.tiered_backpacks.ui;

import me.pajic.tiered_backpacks.menu.ModMenuTypes;
import me.pajic.tiered_backpacks.network.ModNetworking;
import me.pajic.tiered_backpacks.util.BackpackDimensions;
import me.pajic.tiered_backpacks.util.BackpackUtil;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.function.Predicate;

public class BackpackMenu extends AbstractContainerMenu {

    private final ItemStack backpack;
    private final int padding = 8;
    private final int titleSpace = 10;
    @Nullable private final BackpackContainer container;
    private final Predicate<Player> validator;

    public BackpackMenu(int containerId, Inventory playerInventory, ItemStack backpack) {
        this(
                containerId, playerInventory, backpack,
                BackpackUtil.isValidContainerHolder(backpack) ? new BackpackContainer(backpack, playerInventory.player) : null,
                player -> true
        );
    }

    public BackpackMenu(
            int containerId,
            Inventory playerInventory,
            ItemStack backpack,
            @Nullable BackpackContainer container,
            Predicate<Player> validator
    ) {
        super(ModMenuTypes.BACKPACK_MENU, containerId);
        this.backpack = backpack;
        this.container = container;
        this.validator = validator;
        if (container != null) {
            BackpackDimensions dimensions = BackpackUtil.getBackpackDimensions(backpack);
            int rows = dimensions.rows.get();
            int columns = dimensions.columns.get();
            int width = getWidth(columns);
            int height = getHeight(rows);
            for (int y = 0; y < rows; y++) {
                for (int x = 0; x < columns; x++) {
                    int slotX = width / 2 - columns * 9 + x * 18 + 1;
                    int slotY = padding + titleSpace + y * 18 - 1;
                    addSlot(new BackpackSlot(container, y * columns + x, slotX, slotY));
                }
            }
            for (int y = 0; y < 3; ++y) {
                for (int x = 0; x < 9; ++x) {
                    int slotX = width / 2 - 9 * 9 + x * 18 + 1;
                    int slotY = height - padding - 4 * 18 - 3 + y * 18 - 1;
                    this.addSlot(new BackpackSlot(playerInventory, x + y * 9 + 9, slotX, slotY));
                }
            }
            for (int x = 0; x < 9; ++x) {
                int slotX = width / 2 - 9 * 9 + x * 18 + 1;
                int slotY = height - padding - 4 * 18 - 3 + 3 * 18 + 4 - 1;
                this.addSlot(new BackpackSlot(playerInventory, x, slotX, slotY));
            }
        }
    }

    public BackpackMenu(int containerId, Inventory playerInventory, ModNetworking.S2CBackpackScreenPayload payload) {
        this(containerId, playerInventory, payload.backpack());
    }

    public int getWidth(int columns) {
        return padding * 2 + Math.max(columns, 9) * 18;
    }

    public int getHeight(int rows) {
        return padding * 2 + titleSpace * 2 + 8 + (rows + 4) * 18;
    }

    @SuppressWarnings("ConstantValue")
    @Override
    public @NotNull ItemStack quickMoveStack(@NotNull Player player, int index) {
        ItemStack itemStack = ItemStack.EMPTY;
        Slot slot = slots.get(index);
        if (slot != null && slot.hasItem()) {
            ItemStack itemStack2 = slot.getItem();
            itemStack = itemStack2.copy();
            BackpackDimensions dimensions = BackpackUtil.getBackpackDimensions(backpack);
            int rows = dimensions.rows.get();
            int columns = dimensions.columns.get();
            if (index < rows * columns) {
                if (!moveItemStackTo(itemStack2, rows * columns, slots.size(), true)) {
                    return ItemStack.EMPTY;
                }
            } else if (!moveItemStackTo(itemStack2, 0, rows * columns, false)) {
                return ItemStack.EMPTY;
            }
            if (itemStack2.isEmpty()) {
                slot.setByPlayer(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }
        }
        return itemStack;
    }

    @Override
    public void removed(@NotNull Player player) {
        super.removed(player);
        if (container != null && validator.test(player)) container.saveContents();
    }

    @Override
    public boolean stillValid(@NotNull Player player) {
        return BackpackUtil.isValidContainerHolder(backpack) && validator.test(player);
    }

    public ItemStack getBackpack() {
        return backpack;
    }
}
