package builderb0y.bigglobe.mixins;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NumericTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.level.BaseSpawner;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BaseSpawner.class)
public abstract class MobSpawnerLogic_SpawnLightning {

	@Unique
	public boolean bigglobe_spawnLightning;


		@Inject(method = "load", at = @At("HEAD"))
		private void bigglobe_readLightning(Level world, BlockPos pos, CompoundTag nbt, CallbackInfo callback) {
			if (nbt.get("bigglobe_SpawnLightning") instanceof NumericTag number) {
				this.bigglobe_spawnLightning = number.getAsByte() != 0;
			}
		}

		@Inject(method = "save", at = @At("HEAD"))
		private void bigglobe_writeLightning(CompoundTag nbt, CallbackInfoReturnable<CompoundTag> callback) {
			nbt.putBoolean("bigglobe_SpawnLightning", this.bigglobe_spawnLightning);
		}


	/** set when at least one entity is spawned by the current tick. */
	@Unique
	private boolean bigglobe_spawned;

	@Inject(method = "serverTick", at = @At("HEAD"))
	private void bigglobe_resetSpawned(ServerLevel world, BlockPos pos, CallbackInfo callback) {
		this.bigglobe_spawned = false;
	}

	//levelEvent() is called once for every successfully spawned entity.
	@Inject(method = "serverTick", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerLevel;levelEvent(ILnet/minecraft/core/BlockPos;I)V"))
	private void bigglobe_markSpawned(ServerLevel world, BlockPos pos, CallbackInfo callback) {
		this.bigglobe_spawned = true;
	}

	@Inject(method = "serverTick", at = @At("TAIL"))
	private void bigglobe_spawnLightning(ServerLevel world, BlockPos pos, CallbackInfo callback) {
		if (this.bigglobe_spawned && this.bigglobe_spawnLightning) {
			LightningBolt lightning = new LightningBolt(EntityType.LIGHTNING_BOLT, world);
			lightning.setPos(pos.getX() + 0.5D, pos.getY(), pos.getZ() + 0.5D);
			lightning.setVisualOnly(true);
			world.addFreshEntity(lightning);
		}
	}
}
