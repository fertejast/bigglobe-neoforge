package builderb0y.bigglobe.versions;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.WorldProperties;

public class WorldPropertiesVersions {

	public static int getSpawnX(WorldProperties properties) {
			return properties.getSpawnPos().getX();
	}

	public static int getSpawnY(WorldProperties properties) {
			return properties.getSpawnPos().getY();
	}

	public static int getSpawnZ(WorldProperties properties) {
			return properties.getSpawnPos().getZ();
	}

	public static BlockPos getSpawnPos(WorldProperties properties) {
			return properties.getSpawnPos();
	}

	public static float getSpawnYaw(WorldProperties properties) {
			return properties.getSpawnAngle();
	}
}