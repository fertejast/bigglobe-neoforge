package builderb0y.bigglobe.versions;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.chunk.Chunk;

public class ChunkVersions {

	public static void setBlockState(Chunk chunk, BlockPos pos, BlockState state, int flags) {
			chunk.setBlockState(pos, state, (flags & Block.MOVED) != 0);
	}
}