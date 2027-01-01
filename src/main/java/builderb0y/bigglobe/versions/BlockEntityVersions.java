package builderb0y.bigglobe.versions;

import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.math.BlockPos;

import builderb0y.bigglobe.BigGlobeMod;

public class BlockEntityVersions {


	public static void readFromNbt(BlockEntity blockEntity, NbtCompound nbt) {
			blockEntity.read(nbt, BigGlobeMod.getCurrentServer().getRegistryManager());
	}

	public static NbtCompound writeToNbt(BlockEntity blockEntity) {
			return blockEntity.createNbtWithIdentifyingData(BigGlobeMod.getCurrentServer().getRegistryManager());
	}

	public static BlockEntity createFromNbt(BlockPos pos, BlockState state, NbtCompound nbt) {
		return BlockEntity.createFromNbt(pos, state, nbt  , BigGlobeMod.getCurrentServer().getRegistryManager() );
	}
}