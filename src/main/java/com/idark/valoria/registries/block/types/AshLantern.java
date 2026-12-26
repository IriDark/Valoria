package com.idark.valoria.registries.block.types;

import net.minecraft.core.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.phys.shapes.*;

public class AshLantern extends LanternBlock{
    private static final VoxelShape SHAPE = makeShape(0.0);
    private static final VoxelShape HANGING_SHAPE = makeShape(0.5);

    public AshLantern(Properties pProperties){
        super(pProperties);
    }

    private static VoxelShape makeShape(double yOffset){
        VoxelShape shape = Shapes.empty();
        shape = Shapes.join(shape, Block.box(0.4, Math.max(0.0, -0.1 + yOffset), 0.4, 15.4, 1.9 + yOffset, 15.4), BooleanOp.OR);
        shape = Shapes.join(shape, Block.box(2.5, 2.0 + yOffset, 2.5, 13.5, 8.0 + yOffset, 13.5), BooleanOp.OR);
        shape = Shapes.join(shape, Block.box(1.0, 8.0 + yOffset, 1.0, 15.0, 12.0 + yOffset, 15.0), BooleanOp.OR);
        shape = Shapes.join(shape, Block.box(13.0, 8.0 + yOffset, 13.0, 16.0, 13.0 + yOffset, 16.0), BooleanOp.OR);
        shape = Shapes.join(shape, Block.box(0.0, 8.0 + yOffset, 13.0, 3.0, 13.0 + yOffset, 16.0), BooleanOp.OR);
        shape = Shapes.join(shape, Block.box(0.0, 8.0 + yOffset, 0.0, 3.0, 13.0 + yOffset, 3.0), BooleanOp.OR);
        shape = Shapes.join(shape, Block.box(13.0, 8.0 + yOffset, 0.0, 16.0, 13.0 + yOffset, 3.0), BooleanOp.OR);
        return shape;
    }

    @Override
    public VoxelShape getShape(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext){
        return pState.getValue(HANGING) ? HANGING_SHAPE : SHAPE;
    }
}
