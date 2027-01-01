package builderb0y.bigglobe.mixins;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import builderb0y.bigglobe.chunkgen.BigGlobeScriptedChunkGenerator;
import net.minecraft.server.level.ServerChunkCache;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;

@Mixin(value = Level.class, priority = 2000)
public abstract class World_UseCorrectSeaLevel implements LevelAccessor {

	@Inject(method = "getSeaLevel", at = @At("HEAD"), cancellable = true)
	private void bigglobe_useCorrectSeaLevel(CallbackInfoReturnable<Integer> callback) {
		if (this.getChunkSource() instanceof ServerChunkCache serverChunkManager && serverChunkManager.getGenerator() instanceof BigGlobeScriptedChunkGenerator generator) {
			callback.setReturnValue(generator.getSeaLevel() - 1);
		}
	}
}