package builderb0y.bigglobe.hyperspace;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.DimensionSpecialEffects;
import net.minecraft.world.phys.Vec3;
import net.fabricmc.api.EnvType;
	import org.jetbrains.annotations.Nullable;
import builderb0y.bigglobe.BigGlobeMod;

	@Environment(EnvType.CLIENT)
	public class HyperspaceDimensionEffects extends DimensionSpecialEffects {

		public HyperspaceDimensionEffects() {
				super(Float.NaN, false, DimensionSpecialEffects.SkyType.NONE, true, false);
		}

		public static void init() {
				net.fabricmc.fabric.api.client.rendering.v1.DimensionRenderingRegistry.registerDimensionEffects(BigGlobeMod.modID("hyperspace"), new HyperspaceDimensionEffects());
				net.fabricmc.fabric.api.client.rendering.v1.DimensionRenderingRegistry.registerCloudRenderer(HyperspaceConstants.WORLD_KEY, context -> {});
		}

		@Override
		public Vec3 getBrightnessDependentFogColor(Vec3 color, float sunHeight) {
			return Vec3.ZERO;
		}

		@Override
		public boolean isFoggyAt(int camX, int camY) {
			return false;
		}


			@Override
			public float @Nullable [] getSunriseColor(float skyAngle, float tickDelta) {
				return null;
			}

	}

