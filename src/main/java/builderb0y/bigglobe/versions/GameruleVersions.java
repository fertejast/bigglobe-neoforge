package builderb0y.bigglobe.versions;

import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.World;

import builderb0y.bigglobe.gamerules.BigGlobeGameRules;

	import net.minecraft.world.GameRules;

public class GameruleVersions {


		public static boolean entityDrops(World world) {
			return world.getGameRules().getBoolean(GameRules.DO_ENTITY_DROPS);
		}

		public static boolean tileDrops(World world) {
			return world.getGameRules().getBoolean(GameRules.DO_TILE_DROPS);
		}

		public static boolean soulLavaSourceConversion(World world) {
			return world.getGameRules().getBoolean(BigGlobeGameRules.SOUL_LAVA_SOURCE_CONVERSION);
		}

		public static double daylightCycleSpeed(World world) {
			return world.getGameRules().get(BigGlobeGameRules.DAYLIGHT_CYCLE_SPEED).get();
		}

		public static boolean dangerousRapids(World world) {
			return world.getGameRules().getBoolean(BigGlobeGameRules.DANGEROUS_RAPIDS);
		}

}