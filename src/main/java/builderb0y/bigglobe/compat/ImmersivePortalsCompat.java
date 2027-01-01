package builderb0y.bigglobe.compat;

import java.util.function.BiConsumer;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.jetbrains.annotations.Nullable;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.registry.RegistryKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.World;

import builderb0y.bigglobe.mixinInterfaces.LodSystemHolder;
import builderb0y.bigglobe.versions.EntityVersions;

/** Immersive Portals integration is not ported yet. */
public class ImmersivePortalsCompat {

	public static void init() {}

	@Environment(EnvType.CLIENT)
	public static void initClient() {}

	public static void forEachDimension(MinecraftServer server, ServerPlayerEntity player, BiConsumer<ServerWorld, ServerPlayerEntity> action) {
		action.accept(EntityVersions.getServerWorld(player), player);
	}

	@Environment(EnvType.CLIENT)
	public static @Nullable LodSystemHolder getLodSystem(RegistryKey<World> dimensionKey) {
		ClientWorld world = MinecraftClient.getInstance().world;
		if (world != null && world.getRegistryKey() == dimensionKey) {
			return LodSystemHolder.of(MinecraftClient.getInstance().worldRenderer);
		}
		return null;
	}
}
