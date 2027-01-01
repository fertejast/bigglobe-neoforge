package builderb0y.bigglobe.mixins;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import builderb0y.bigglobe.rendering.SoulLavaFogHandler;

@Environment(EnvType.CLIENT)
	@Mixin(net.minecraft.client.renderer.FogRenderer.class)
public class BackgroundRenderer_SoulLavaFogColor {


		@Shadow private static float fogRed;
		@Shadow private static float fogBlue;

		@Inject(method = "setupColor", at = @At(value = "INVOKE", target = "net/minecraft/client/render/BackgroundRenderer.getFogModifier(Lnet/minecraft/entity/Entity;F)Lnet/minecraft/client/render/BackgroundRenderer$StatusEffectFogModifier;"))
		private static void bigglobe_useBlueFogColorInSoulLava(Camera camera, float tickDelta, ClientLevel world, int viewDistance, float skyDarkness, CallbackInfo callback) {
			if (SoulLavaFogHandler.inSoulLava) {
				float tmp = fogRed;
				fogRed = fogBlue;
				fogBlue = tmp;
			}
		}

}