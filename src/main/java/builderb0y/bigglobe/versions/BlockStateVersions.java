package builderb0y.bigglobe.versions;

import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;

public class BlockStateVersions {

	public static boolean isReplaceable(BlockState state) {
		return state.isReplaceable();
	}

	public static boolean canSpawnInside(BlockState state) {
		return state.getBlock().canMobSpawnInside(state);
	}

	public static boolean isOpaqueFullCube(BlockState state, BlockView world, BlockPos pos) {
			return state.isOpaqueFullCube(world, pos);
	}

	public static int getOpacity(BlockState state, BlockView world, BlockPos pos) {
			return state.getOpacity(world, pos);
	}

	public static VoxelShape getCullingShape(BlockState state, BlockView world, BlockPos pos) {
			return state.getCullingShape(world, pos);
	}
}