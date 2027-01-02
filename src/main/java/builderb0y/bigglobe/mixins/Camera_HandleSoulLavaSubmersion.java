package builderb0y.bigglobe.mixins;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.Camera;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.FogType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import builderb0y.bigglobe.fluids.BigGlobeFluidTags;
import builderb0y.bigglobe.rendering.SoulLavaFogHandler;

@Mixin(Camera.class)
public class Camera_HandleSoulLavaSubmersion {

	@Unique
	private boolean bigglobe_lastFluidWasSoulLava;

	@ModifyExpressionValue(method = "getFluidInCamera", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/BlockGetter;getFluidState(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/material/FluidState;"))
	private FluidState bigglobe_checkFluid(FluidState fluidState) {
		this.bigglobe_lastFluidWasSoulLava = fluidState.is(BigGlobeFluidTags.SOUL_LAVA);
		return fluidState;
	}

	//the lava branches are reached right after the corresponding getFluidState() call.
	@ModifyExpressionValue(method = "getFluidInCamera", at = @At(value = "FIELD", target = "Lnet/minecraft/world/level/material/FogType;LAVA:Lnet/minecraft/world/level/material/FogType;"))
	private FogType bigglobe_handleSoulLavaSubmersion(FogType original) {
		SoulLavaFogHandler.inSoulLava = this.bigglobe_lastFluidWasSoulLava;
		return original;
	}

	@Inject(method = "getFluidInCamera", at = @At("HEAD"))
	private void bigglobe_resetSoulLavaState(CallbackInfoReturnable<FogType> callback) {
		SoulLavaFogHandler.inSoulLava = false;
	}
}