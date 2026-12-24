package me.pajic.tiered_backpacks.block;

//? <=26.2
//import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
//? >=26.1
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
//? >=26.1
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
//? <26.1 {
/*import me.pajic.tiered_backpacks.tooltip.BackpackTooltip;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.RenderShape;
*///?}
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

//? <26.1 {
/*import java.util.EnumMap;
import java.util.List;
*///?}
import java.util.Map;

public class BackpackBlock extends BaseEntityBlock implements SimpleWaterloggedBlock {

	public static final EnumProperty<Direction> FACING = HorizontalDirectionalBlock.FACING;
	public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;
	//~ if <26.1 'Shapes.rotateHorizontal' -> 'makeRotatedShapes'
	private static final Map<Direction, VoxelShape> SHAPES = Shapes.rotateHorizontal(Shapes.or(
			box(3, 0, 6, 13, 10, 13),
			box(4, 10, 7, 12, 12, 12),
			box(4, 1, 4, 12, 7, 6),
			box(2, 1, 7, 14, 5, 11)
	));

	public BackpackBlock(Properties properties) {
		super(properties);
		registerDefaultState(stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(WATERLOGGED, false));
	}

	//? <=26.2 {
	/*@Override
	protected @NotNull MapCodec<BackpackBlock> codec() {
		return simpleCodec(BackpackBlock::new);
	}
	*///?}

	@Override @NotNull
	public BlockEntity newBlockEntity(@NotNull BlockPos pos, @NotNull BlockState state) {
		return new BackpackBlockEntity(pos, state);
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(FACING, WATERLOGGED);
	}

	@Override
	public BlockState getStateForPlacement(@NotNull BlockPlaceContext context) {
		return defaultBlockState()
				.setValue(FACING, context.getHorizontalDirection().getOpposite())
				.setValue(WATERLOGGED, context.getLevel().getFluidState(context.getClickedPos()).is(Fluids.WATER));
	}

	@Override
	public void setPlacedBy(
            @NotNull Level level,
            @NotNull BlockPos pos,
            @NotNull BlockState state,
            @Nullable LivingEntity by,
            @NotNull ItemStack stack
    ) {
		super.setPlacedBy(level, pos, state, by, stack);
		if (level.getBlockEntity(pos) instanceof BackpackBlockEntity backpack) backpack.setBackpack(stack.copyWithCount(1));
	}

	@Override @NotNull
	protected InteractionResult useWithoutItem(
            @NotNull BlockState state,
            @NotNull Level level,
            @NotNull BlockPos pos,
            @NotNull Player player,
            @NotNull BlockHitResult hitResult
    ) {
		if (!level.isClientSide() && level.getBlockEntity(pos) instanceof BackpackBlockEntity backpack) backpack.open(player);
		//~ if <26.1 'SUCCESS' -> 'sidedSuccess(level.isClientSide())'
		return InteractionResult.SUCCESS;
	}

	@Override @NotNull
	public BlockState playerWillDestroy(
            @NotNull Level level,
            @NotNull BlockPos pos,
            @NotNull BlockState state,
            @NotNull Player player
    ) {
		//~ if <26.1 'preventsBlockDrops' -> 'isCreative'
		if (player.preventsBlockDrops() && level.getBlockEntity(pos) instanceof BackpackBlockEntity backpack) backpack.discardIfEmpty();
		return super.playerWillDestroy(level, pos, state, player);
	}

	//? >=26.1 {
	@Override @NotNull
	protected ItemStack getCloneItemStack(
            @NotNull LevelReader level,
            @NotNull BlockPos pos,
            @NotNull BlockState state,
            boolean includeData
    ) {
		if (level.getBlockEntity(pos) instanceof BackpackBlockEntity backpack) {
			return includeData ? backpack.getBackpack().copy() : backpack.getBackpackWithoutContents();
		}
		return super.getCloneItemStack(level, pos, state, includeData);
	}
	//?} else {
	/*@Override @NotNull
	public ItemStack getCloneItemStack(@NotNull LevelReader level, @NotNull BlockPos pos, @NotNull BlockState state) {
		if (level.getBlockEntity(pos) instanceof BackpackBlockEntity backpack) return backpack.getBackpackWithoutContents();
		return super.getCloneItemStack(level, pos, state);
	}

	@Override
	protected void onRemove(
            @NotNull BlockState state,
            @NotNull Level level,
            @NotNull BlockPos pos,
            @NotNull BlockState newState,
            boolean movedByPiston
    ) {
		if (!state.is(newState.getBlock()) && level.getBlockEntity(pos) instanceof BackpackBlockEntity backpack) backpack.dropBackpack();
		super.onRemove(state, level, pos, newState, movedByPiston);
	}

	@Override @NotNull
	protected RenderShape getRenderShape(@NotNull BlockState state) {
		return RenderShape.MODEL;
	}

	@Override @NotNull
	public String getDescriptionId() {
		return asItem().getDescriptionId();
	}

	@Override
	public void appendHoverText(
            @NotNull ItemStack stack,
            @NotNull Item.TooltipContext context,
            @NotNull List<Component> lines,
            @NotNull TooltipFlag flag
    ) {
		super.appendHoverText(stack, context, lines, flag);
		BackpackTooltip.addContents(stack, lines);
	}

	private static Map<Direction, VoxelShape> makeRotatedShapes(VoxelShape north) {
		Map<Direction, VoxelShape> shapes = new EnumMap<>(Direction.class);
		VoxelShape shape = north;
		for (Direction direction : new Direction[]{Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST}) {
			shapes.put(direction, shape);
			shape = shape.toAabbs().stream()
					.map(box -> Shapes.box(1 - box.maxZ, box.minY, box.minX, 1 - box.minZ, box.maxY, box.maxX))
					.reduce(Shapes.empty(), Shapes::or);
		}
		return shapes;
	}
	*///?}

	@Override @NotNull
	protected VoxelShape getShape(
            @NotNull BlockState state,
            @NotNull BlockGetter level,
            @NotNull BlockPos pos,
            @NotNull CollisionContext context
    ) {
		return SHAPES.get(state.getValue(FACING));
	}

	//? >=26.1 {
	@Override @NotNull
	protected BlockState updateShape(
			@NotNull BlockState state,
            @NotNull LevelReader level,
            @NotNull ScheduledTickAccess ticks,
            @NotNull BlockPos pos,
			@NotNull Direction direction,
            @NotNull BlockPos neighbourPos,
            @NotNull BlockState neighbourState,
            @NotNull RandomSource random
	) {
		if (state.getValue(WATERLOGGED)) ticks.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
		return super.updateShape(state, level, ticks, pos, direction, neighbourPos, neighbourState, random);
	}
	//?} else {
	/*@Override @NotNull
	protected BlockState updateShape(
			@NotNull BlockState state,
            @NotNull Direction direction,
            @NotNull BlockState neighbourState,
            @NotNull LevelAccessor level,
            @NotNull BlockPos pos,
            @NotNull BlockPos neighbourPos
	) {
		if (state.getValue(WATERLOGGED)) level.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
		return super.updateShape(state, direction, neighbourState, level, pos, neighbourPos);
	}
	*///?}

	@Override @NotNull
	protected FluidState getFluidState(@NotNull BlockState state) {
		return state.getValue(WATERLOGGED) ? Fluids.WATER.defaultFluidState() : super.getFluidState(state);
	}

	@Override @NotNull
	protected BlockState rotate(@NotNull BlockState state, @NotNull Rotation rotation) {
		return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
	}

	@Override @NotNull
	protected BlockState mirror(@NotNull BlockState state, @NotNull Mirror mirror) {
		return state.rotate(mirror.getRotation(state.getValue(FACING)));
	}

	@Override
	protected boolean isPathfindable(@NotNull BlockState state, @NotNull PathComputationType type) {
		return false;
	}
}
