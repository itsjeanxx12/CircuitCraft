package io.github.jeanxx12.circuitcraft.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.redstone.Orientation;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.Nullable;

public class AndGateBlock extends Block {
    public static final EnumProperty<Direction> FACING = BlockStateProperties.HORIZONTAL_FACING;
    public static final BooleanProperty POWERED = BlockStateProperties.POWERED;
    public static final BooleanProperty INPUT_A = BooleanProperty.create("input_a");
    public static final BooleanProperty INPUT_B = BooleanProperty.create("input_b");

    @Override
    protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block block, @Nullable Orientation orientation, boolean movedByPiston) {
        if (level.isClientSide()){
            return;
        }
        super.neighborChanged(state, level, pos, block, orientation, movedByPiston);
        BlockState newState = calculateState(level,pos,state);
        if (state != newState){
            level.setBlock(pos, newState, Block.UPDATE_ALL);
        }
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);

        builder.add(FACING, POWERED, INPUT_A, INPUT_B);
    }

    @Override
    protected int getSignal(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        Direction facing = state.getValue(FACING);
        Direction opposite = facing.getOpposite();
        if (state.getValue(POWERED) && direction == opposite){
            return 15;
        }
        else {
            return 0;
        }
    }

    @Override
    protected boolean isSignalSource(BlockState state) {
        return true;
    }

    public AndGateBlock(BlockBehaviour.Properties properties){
        super(properties);
        BlockState startingState = this.stateDefinition.any();
        registerDefaultState(
                startingState
                        .setValue(FACING, Direction.NORTH)
                        .setValue(POWERED, false)
                        .setValue(INPUT_A, false)
                        .setValue(INPUT_B, false)
        );

    }
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context){
        BlockState placementState = this.defaultBlockState().setValue(FACING, context.getHorizontalDirection());
        return calculateState(context.getLevel(), context.getClickedPos(), placementState);
    }

    private BlockState calculateState(Level level, BlockPos pos, BlockState state){
        Direction facing = state.getValue(FACING);
        Direction left = facing.getCounterClockWise();
        Direction right = facing.getClockWise();
        int leftSignal = level.getSignal(pos.relative(left), left);
        int rightSignal = level.getSignal(pos.relative(right), right);
        boolean inputA = leftSignal > 0;
        boolean inputB = rightSignal > 0;
        return state.setValue(INPUT_B, inputB).setValue(INPUT_A, inputA).setValue(POWERED, inputA && inputB);
    }

    private static final VoxelShape SHAPE = Block.box(0,0,0,16,2,16);

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }
}