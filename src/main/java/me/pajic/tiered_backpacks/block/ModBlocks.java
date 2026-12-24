package me.pajic.tiered_backpacks.block;

import me.pajic.tiered_backpacks.TieredBackpacks;
import me.pajic.tiered_backpacks.util.BackpackTier;
//? fabric && <26.2
//import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
//? >=26.1 {
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
//?}
import net.minecraft.world.level.block.Block;
//~ if >26.3 'SoundType' -> 'sounds.BlockSoundSets'
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

import java.util.EnumMap;
import java.util.Map;
//? neoforge || >=26.2
import java.util.Set;

public class ModBlocks {

	public static final Map<BackpackTier, Block> BACKPACKS = makeBackpacks();
	public static final BlockEntityType<BackpackBlockEntity> BACKPACK_BLOCK_ENTITY =
			//? fabric && <26.2 {
			/*FabricBlockEntityTypeBuilder.create(BackpackBlockEntity::new, BACKPACKS.values().toArray(Block[]::new)).build();
			*///?} else if <26.1 {
			/*new BlockEntityType<>(BackpackBlockEntity::new, Set.copyOf(BACKPACKS.values()), null);
			*///?} else {
			new BlockEntityType<>(BackpackBlockEntity::new, Set.copyOf(BACKPACKS.values()));
			//?}

	private static Map<BackpackTier, Block> makeBackpacks() {
		Map<BackpackTier, Block> backpacks = new EnumMap<>(BackpackTier.class);
		for (BackpackTier tier : BackpackTier.values()) {
			//? >=26.1
			String name = tier.getSerializedName() + "_backpack";
			BlockBehaviour.Properties properties = BlockBehaviour.Properties.of()
					.mapColor(MapColor.COLOR_BROWN)
					.strength(0.5F)
					//~ if >26.3 'SoundType' -> 'BlockSoundSets'
					.sound(BlockSoundSets.WOOL)
					.noOcclusion()
					//? >=26.1 {
					.overrideDescription("item.tiered_backpacks." + name)
					.setId(ResourceKey.create(Registries.BLOCK, TieredBackpacks.id(name)))
					//?}
					.noLootTable();
			//? >=26.1 {
			backpacks.put(tier, new BackpackBlock(properties));
			//?} else {
			/*backpacks.put(tier, TieredBackpacks.CONFIG.canEquipInChestSlot.get() ? new EquipableBackpackBlock(properties) : new BackpackBlock(properties));
			*///?}
		}
		return backpacks;
	}

	public static void init() {}
}
