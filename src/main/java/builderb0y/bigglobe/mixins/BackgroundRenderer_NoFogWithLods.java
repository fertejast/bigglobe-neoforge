package builderb0y.bigglobe.mixins;

import java.util.List;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.systems.RenderSystem;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import builderb0y.bigglobe.rendering.lods.LodSystem;
import builderb0y.bigglobe.mixinInterfaces.LodSystemHolder;

	@Mixin(net.minecraft.client.renderer.FogRenderer.class)
public abstract class BackgroundRenderer_NoFogWithLods {


		@Shadow private static float fogRed;
		@Shadow private static float fogGreen;
		@Shadow private static float fogBlue;

		@Inject(method = "setupFog", at = @At("HEAD"), cancellable = true)
		private static void bigglobe_disableFogWhenRenderingLODs(
			Camera camera,
			net.minecraft.client.renderer.FogRenderer.FogMode fogType,
			float viewDistance,
			boolean thickFog,
			float tickDelta,
			CallbackInfo callback
		) {
			LodSystem system = LodSystemHolder.of(Minecraft.getInstance().levelRenderer).bigglobe_getLodSystem();
			if (fogType == net.minecraft.client.renderer.FogRenderer.FogMode.FOG_TERRAIN && system != null && system.renderingThisFrame) {
				system.renderState.fogR = fogRed;
				system.renderState.fogG = fogGreen;
				system.renderState.fogB = fogBlue;
				//clearFog() works by setting the fog start to Float.MAX_VALUE,
				//while leaving the fog end unchanged.
				//this basically inverts the range where fog exists,
				//so that it exists LESS THAN Float.MAX_VALUE blocks away from the player.
				//which is to say, it exists everywhere.
				//and this problem is visible with create, but for some reason, it's not visible in vanilla.
				//nevertheless, setting the fog start and end to large numbers without inverting them fixes create.
				RenderSystem.setShaderFogStart(30_000_000.0F * 4.0F);
				RenderSystem.setShaderFogEnd(30_000_000.0F * 8.0F);
				callback.cancel();
			}
		}

}