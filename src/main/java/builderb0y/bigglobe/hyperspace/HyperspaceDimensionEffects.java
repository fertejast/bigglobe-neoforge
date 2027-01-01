package builderb0y.bigglobe.hyperspace;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.RegisterDimensionSpecialEffectsEvent;
import net.minecraft.client.multiplayer.ClientLevel;
import com.mojang.blaze3d.vertex.PoseStack;
import org.joml.Matrix4f;
import net.minecraft.client.renderer.DimensionSpecialEffects;
import net.minecraft.world.phys.Vec3;
	import org.jetbrains.annotations.Nullable;
import builderb0y.bigglobe.BigGlobeMod;

	public class HyperspaceDimensionEffects extends DimensionSpecialEffects {

		public HyperspaceDimensionEffects() {
				super(Float.NaN, false, DimensionSpecialEffects.SkyType.NONE, true, false);
		}

		public static void init(IEventBus modBus) {
			modBus.addListener((RegisterDimensionSpecialEffectsEvent event) -> {
				event.register(BigGlobeMod.modID("hyperspace"), new HyperspaceDimensionEffects());
			});
		}

		@Override
		public boolean renderClouds(ClientLevel level, int ticks, float partialTick, PoseStack poseStack, double camX, double camY, double camZ, Matrix4f modelViewMatrix, Matrix4f projectionMatrix) {
			return true;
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

