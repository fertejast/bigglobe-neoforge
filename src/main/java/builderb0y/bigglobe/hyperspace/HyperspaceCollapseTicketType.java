package builderb0y.bigglobe.hyperspace;

import java.util.Comparator;

import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.server.world.ChunkTicketType;
import net.minecraft.util.math.ChunkPos;

import builderb0y.bigglobe.BigGlobeMod;

public class HyperspaceCollapseTicketType {


		public static final ChunkTicketType<ChunkPos> TYPE = ChunkTicketType.create(
			"bigglobe_hyperspace_ejection",
			Comparator.comparingLong(ChunkPos::toLong),
			PlayerWaypointManager.COLLAPSE_DURATION_TICKS + 20
		);


	public static void init() {}
}