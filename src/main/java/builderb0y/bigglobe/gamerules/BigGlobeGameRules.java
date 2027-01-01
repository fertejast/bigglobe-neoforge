package builderb0y.bigglobe.gamerules;

import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.GameRules.BooleanValue;
import builderb0y.bigglobe.BigGlobeMod;
import builderb0y.bigglobe.networking.packets.DangerousRapidsPacket;
import builderb0y.bigglobe.networking.packets.TimeSpeedS2CPacketHandler;

public class BigGlobeGameRules {

	static { BigGlobeMod.LOGGER.debug("Registering game rules..."); }


		public static final GameRules.Key<DoubleRule> DAYLIGHT_CYCLE_SPEED = (
			GameRules.register(
				"bigglobe:daylightCycleSpeed",
				GameRules.Category.UPDATES,
				DoubleRule.create(1.0D, 0.0D, (MinecraftServer server, DoubleRule rule) -> {
					server.getPlayerList().getPlayers().forEach(
						TimeSpeedS2CPacketHandler.INSTANCE::send
					);
				})
			)
		);
		public static final GameRules.Key<BooleanValue> SOUL_LAVA_SOURCE_CONVERSION = (
			GameRules.register(
				"bigglobe:soulLavaSourceConversion",
				GameRules.Category.UPDATES,
				BooleanValue.create(false)
			)
		);
		public static final GameRules.Key<BooleanValue> DANGEROUS_RAPIDS = (
			GameRules.register(
				"bigglobe:dangerousRapids",
				GameRules.Category.UPDATES,
				BooleanValue.create(true, (MinecraftServer server, BooleanValue rule) -> {
					server.getPlayerList().getPlayers().forEach(
						DangerousRapidsPacket.INSTANCE::send
					);
				})
			)
		);


	static { BigGlobeMod.LOGGER.debug("Done registering game rules."); }

	public static void init() {
		//trigger static initializer.
	}
}