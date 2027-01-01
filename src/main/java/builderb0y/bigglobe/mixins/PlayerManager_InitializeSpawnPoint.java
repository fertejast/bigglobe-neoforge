package builderb0y.bigglobe.mixins;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

import com.llamalad7.mixinextras.sugar.Local;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.server.PlayerManager;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

import builderb0y.bigglobe.chunkgen.BigGlobeScriptedChunkGenerator;
import builderb0y.bigglobe.config.BigGlobeConfig;
import builderb0y.bigglobe.spawning.BigGlobeSpawnLocator;
import builderb0y.bigglobe.spawning.BigGlobeSpawnLocator.SpawnPoint;
import builderb0y.bigglobe.versions.GameProfileVersions;

	@Mixin(PlayerManager.class)
public abstract class PlayerManager_InitializeSpawnPoint {


		@Inject(method = "loadPlayerData", at = @At("RETURN"))
		private void bigglobe_setPerPlayerSpawnIfEnabled(
			ServerPlayerEntity player,
			CallbackInfoReturnable<Optional<?>> callback
		) {
			if (callback.getReturnValue() == null) { //player's first time on the server.
				BigGlobeSpawnLocator.initPlayerSpawn(player);
			}
		}

}