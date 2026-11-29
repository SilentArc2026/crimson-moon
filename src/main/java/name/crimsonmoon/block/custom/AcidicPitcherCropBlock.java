package name.crimsonmoon.block.custom;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.PitcherCropBlock;
import net.minecraft.block.enums.DoubleBlockHalf;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.RavagerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.GameRules;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;

public class AcidicPitcherCropBlock extends PitcherCropBlock {
    public AcidicPitcherCropBlock(Settings settings) {
        super(settings);
    }

    @Override
    public void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity) {
        if (entity instanceof RavagerEntity && world.getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING)) {
            world.breakBlock(pos, true, entity);
        }
    }

    @Override
    public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state, boolean isClient) {
        if (state.get(HALF) == DoubleBlockHalf.UPPER) {
            BlockPos lowerPos = pos.down();
            BlockState lowerState = world.getBlockState(lowerPos);
            return lowerState.isOf(this) && this.isFertilizable(world, lowerPos, lowerState, isClient);
        }

        int age = state.get(AGE);
        if (age >= 4) {
            return false;
        }
        if (age + 1 >= 3) {
            BlockState upState = world.getBlockState(pos.up());
            return upState.isAir() || upState.isOf(this);
        }
        return true;
    }

    @Override
    public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
        if (state.get(HALF) == DoubleBlockHalf.UPPER) {
            BlockPos lowerPos = pos.down();
            BlockState lowerState = world.getBlockState(lowerPos);
            if (lowerState.isOf(this)) {
                this.grow(world, random, lowerPos, lowerState);
            }
            return;
        }

        int nextAge = Math.min(4, state.get(AGE) + 1);
        if (nextAge >= 3) {
            BlockState upState = world.getBlockState(pos.up());
            if (!upState.isAir() && !upState.isOf(this)) {
                return;
            }
            world.setBlockState(pos, state.with(AGE, nextAge), Block.NOTIFY_LISTENERS);
            world.setBlockState(pos.up(), this.getDefaultState()
                    .with(AGE, nextAge)
                    .with(HALF, DoubleBlockHalf.UPPER), Block.NOTIFY_ALL);
        } else {
            world.setBlockState(pos, state.with(AGE, nextAge), Block.NOTIFY_LISTENERS);
        }
    }

}
