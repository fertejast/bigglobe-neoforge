package builderb0y.bigglobe.versions;

import java.util.Collections;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.GameMode;
import net.minecraft.world.TeleportTarget;
import net.minecraft.world.World;

import builderb0y.bigglobe.math.BigGlobeMath;


public class EntityVersions {

	public static World getWorld(Entity entity) {
			return entity.getWorld();
	}

	public static ServerWorld getServerWorld(ServerPlayerEntity player) {
			return player.getServerWorld();
	}

	@Environment(EnvType.CLIENT)
	public static ClientWorld getClientWorld(ClientPlayerEntity player) {
			return player.clientWorld;
	}

	public static MinecraftServer getServer(ServerPlayerEntity player) {
			return player.getServer();
	}

	public static Vec3d getPos(Entity entity) {
			return entity.getPos();
	}

	public static boolean isOnGround(Entity entity) {
		return entity.isOnGround();
	}

	public static ItemStack getAmmunition(PlayerEntity player, ItemStack weapon) {
		return player.getProjectileType(weapon);
	}

	public static double getBlockReachDistance(PlayerEntity player) {
			return player.getAttributeValue(EntityAttributes.PLAYER_BLOCK_INTERACTION_RANGE);
	}

	public static double getBlockReachDistanceSquared(PlayerEntity player) {
		return BigGlobeMath.squareD(getBlockReachDistance(player));
	}

	public static double getEntityReachDistance(PlayerEntity player) {
			return player.getAttributeValue(EntityAttributes.PLAYER_ENTITY_INTERACTION_RANGE);
	}

	public static double getEntityReachDistanceSquared(PlayerEntity player) {
		return BigGlobeMath.squareD(getEntityReachDistance(player));
	}

	public static void setPortalCooldown(Entity entity, int cooldown) {
		entity.setPortalCooldown(cooldown);
	}

	public static Box getBoundingBox(EntityType<?> type, double x, double y, double z) {
			return type.getSpawnBox(x, y, z);
	}

	public static ServerPlayerEntity teleport(ServerPlayerEntity player, ServerWorld destinationWorld, Vec3d position, Vec3d velocity, float yaw, float pitch) {
			return (ServerPlayerEntity)(
				player.teleportTo(
					new TeleportTarget(
						destinationWorld,
						position,
						velocity,
						yaw,
						pitch,
						false,
						TeleportTarget.NO_OP
					)
				)
			);
	}

	public static RegistryKey<World> getRespawnDimension(ServerPlayerEntity player) {
			return player.getSpawnPointDimension();
	}

	public static BlockPos getRespawnPosition(ServerPlayerEntity player) {
			return player.getSpawnPointPosition();
	}

	public static boolean isRespawnForced(ServerPlayerEntity player) {
			return player.isSpawnForced();
	}

	public static float getRespawnAngle(ServerPlayerEntity player) {
			return player.getSpawnAngle();
	}

	public static double prevX(Entity entity) {
		return entity. prevX ;
	}

	public static double prevY(Entity entity) {
		return entity. prevY ;
	}

	public static double prevZ(Entity entity) {
		return entity. prevZ ;
	}

	public static GameMode getGameMode(ServerPlayerEntity player) {
			return player.interactionManager.getGameMode();
	}
}