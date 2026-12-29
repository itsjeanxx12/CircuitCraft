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

public class NotGateBlock extends Block {
    public NotGateBlock(BlockBehaviour.Properties properties) {
        super(properties);
        BlockState startingState = this.getStateDefinition().any();
        registerDefaultState(
                startingState.setValue(FACING, Direction.NORTH)
                        .setValue(POWERED, true)
                        .setValue(INPUT, false)
        );
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState placementState = this.defaultBlockState().setValue(FACING, context.getHorizontalDirection());
        return calculateState(context.getLevel(), context.getClickedPos(), placementState);
    }

    public static final EnumProperty<Direction> FACING = BlockStateProperties.HORIZONTAL_FACING;
    public static final BooleanProperty POWERED = BlockStateProperties.POWERED;
    public static final BooleanProperty INPUT = BooleanProperty.create("input");

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(FACING,POWERED,INPUT);
    }


    @Override
    protected boolean isSignalSource(BlockState state) {
        return true;
    }

    @Override
    protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block block, @Nullable Orientation orientation, boolean movedByPiston) {
        if (level.isClientSide()){
            return;
        }
        BlockState newState = calculateState(level,pos,state);
        if (state != newState){
            level.setBlock(pos,newState,Block.UPDATE_ALL);
        }
        super.neighborChanged(state, level, pos, block, orientation, movedByPiston);
    }

    @Override
    protected int getSignal(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        Direction facing = state.getValue(FACING);
        Direction opposite = facing.getOpposite();
        boolean powered = state.getValue(POWERED);
        if (powered && direction == opposite) {
            return 15;
        }
        return 0;
    }

    private BlockState calculateState(Level level, BlockPos pos, BlockState state){
        Direction facing = state.getValue(FACING);
        Direction opposite = facing.getOpposite();
        int southSignal = level.getSignal(pos.relative(opposite), opposite);
        boolean input = southSignal > 0;
        return state.setValue(INPUT, input).setValue(POWERED, !input);
    }

    private static final VoxelShape SHAPE = Block.box(0,0,0,16,2,16);

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }
}

