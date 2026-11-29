package name.crimsonmoon.block.custom;

import name.crimsonmoon.block.ModBlocks;
import net.minecraft.block.*;
import net.minecraft.fluid.Fluids;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;

public class BuddingTurqiteBlock extends BuddingAmethystBlock {
    private static final Direction[] DIRECTIONS = Direction.values();

    public BuddingTurqiteBlock(Settings settings) {
        super(settings);
    }

    @Override
    public boolean hasRandomTicks(BlockState state) {
        return true;
    }

    @Override
    public void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        if (random.nextInt(5) == 0) {
            Direction direction = DIRECTIONS[random.nextInt(DIRECTIONS.length)];
            BlockPos blockPos = pos.offset(direction);
            BlockState blockState = world.getBlockState(blockPos);
            Block block = null;

            if (canGrowIn(blockState)) {
                block = ModBlocks.SMALL_TURQITE_BUD;
            } else if (blockState.isOf(ModBlocks.SMALL_TURQITE_BUD) && blockState.get(AmethystClusterBlock.FACING) == direction) {
                block = ModBlocks.MEDIUM_TURQITE_BUD;
            } else if (blockState.isOf(ModBlocks.MEDIUM_TURQITE_BUD) && blockState.get(AmethystClusterBlock.FACING) == direction) {
                block = ModBlocks.LARGE_TURQITE_BUD;
            } else if (blockState.isOf(ModBlocks.LARGE_TURQITE_BUD) && blockState.get(AmethystClusterBlock.FACING) == direction) {
                block = ModBlocks.Turqite_Cluster;
            }

            if (block != null) {
                BlockState nextState = block.getDefaultState()
                        .with(AmethystClusterBlock.FACING, direction)
                        .with(AmethystClusterBlock.WATERLOGGED, blockState.getFluidState().getFluid() == Fluids.WATER);
                world.setBlockState(blockPos, nextState);
            }
        }
    }
}