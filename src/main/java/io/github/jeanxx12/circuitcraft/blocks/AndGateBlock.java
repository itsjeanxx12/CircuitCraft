package io.github.jeanxx12.circuitcraft.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.redstone.Orientation;
import org.jspecify.annotations.Nullable;

public class AndGateBlock extends Block {
    public static final EnumProperty<Direction> FACING = BlockStateProperties.HORIZONTAL_FACING;
    public static final BooleanProperty POWERED = BlockStateProperties.POWERED;

    @Override
    protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block block, @Nullable Orientation orientation, boolean movedByPiston) {
        if (level.isClientSide()){
            return;
        }
        super.neighborChanged(state, level, pos, block, orientation, movedByPiston);
        boolean currentlyPowered = state.getValue(POWERED);
        boolean shouldPower = shouldBePowered(level, pos, state);
        if (currentlyPowered != shouldPower){
            level.setBlock(pos, state.setValue(POWERED, shouldPower), Block.UPDATE_ALL);
        }
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);

        builder.add(FACING, POWERED);
    }

    public AndGateBlock(BlockBehaviour.Properties properties){
        super(properties);
        BlockState startingState = this.stateDefinition.any();
        registerDefaultState(
                startingState
                        .setValue(FACING, Direction.NORTH)
                        .setValue(POWERED, false)
        );

    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context){
        return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection());
    }

    private boolean shouldBePowered(Level level, BlockPos pos, BlockState state){
        Direction facing = state.getValue(FACING);
        Direction left = facing.getCounterClockWise();
        Direction right = facing.getClockWise();
        int leftSignal = level.getSignal(pos.relative(left), left);
        int rightSignal = level.getSignal(pos.relative(right), right);
        return leftSignal > 0 && rightSignal > 0;
    }
}