package builderb0y.bigglobe.versions;

import builderb0y.bigglobe.BigGlobeMod;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class BlockEntityVersions {


	public static void readFromNbt(BlockEntity blockEntity, CompoundTag nbt) {
			blockEntity.loadWithComponents(nbt, BigGlobeMod.getCurrentServer().registryAccess());
	}

	public static CompoundTag writeToNbt(BlockEntity blockEntity) {
			return blockEntity.saveWithFullMetadata(BigGlobeMod.getCurrentServer().registryAccess());
	}

	public static BlockEntity createFromNbt(BlockPos pos, BlockState state, CompoundTag nbt) {
		return BlockEntity.loadStatic(pos, state, nbt  , BigGlobeMod.getCurrentServer().registryAccess() );
	}
}