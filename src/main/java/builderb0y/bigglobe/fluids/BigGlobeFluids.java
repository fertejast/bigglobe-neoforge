package builderb0y.bigglobe.fluids;

import net.minecraft.world.level.pathfinder.PathType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import builderb0y.bigglobe.BigGlobeMod;

public class BigGlobeFluids {


	public static final FluidType SOUL_LAVA_TYPE = Registry.register(
		NeoForgeRegistries.FLUID_TYPES,
		BigGlobeMod.modID("soul_lava"),
		new SoulLavaFluidType(
			FluidType.Properties
			.create()
			.lightLevel(15)
			.density(3000)
			.viscosity(6000)
			.temperature(1300)
			.canSwim(false)
			.canDrown(false)
			.fallDistanceModifier(0.5F)
			.motionScale(0.0023333333333333335D)
			.pathType(PathType.LAVA)
			.adjacentPathType(null)
		)
	);

	public static final FlowingFluid
		SOUL_LAVA         = register("soul_lava",         new SoulLavaFluid.Still()),
		FLOWING_SOUL_LAVA = register("flowing_soul_lava", new SoulLavaFluid.Flowing());

	public static void init() {}

	public static void registerClientExtensions(RegisterClientExtensionsEvent event) {
			event.registerFluidType(
				new IClientFluidTypeExtensions() {

					@Override
					public ResourceLocation getStillTexture() {
						return BigGlobeMod.modID("block/soul_lava_still");
					}

					@Override
					public ResourceLocation getFlowingTexture() {
						return BigGlobeMod.modID("block/soul_lava_flowing");
					}
				},
				SOUL_LAVA_TYPE
			);
	}

	public static <F extends Fluid> F register(String name, F fluid) {
		return Registry.register(BuiltInRegistries.FLUID, BigGlobeMod.modID(name), fluid);
	}
}