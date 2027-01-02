package builderb0y.bigglobe;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.AddPackFindersEvent;
import net.neoforged.neoforge.event.RegisterGameTestsEvent;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.LevelChunkSection;

/**
only registered when running the game test server in the development environment.
the game test server always creates a flat world, so this replaces the flat preset
with the Big Globe preset in order to test world generation.
*/
@GameTestHolder(BigGlobeMod.MODID)
@PrefixGameTestTemplate(false)
public class SmokeTest {

	public static void register(IEventBus modBus) {
		modBus.addListener((RegisterGameTestsEvent event) -> event.register(SmokeTest.class));
		modBus.addListener((AddPackFindersEvent event) -> {
			if (event.getPackType() == PackType.SERVER_DATA) {
				event.addPackFinders(BigGlobeMod.modID("smoketest_pack"), PackType.SERVER_DATA, Component.literal("smoke test"), PackSource.BUILT_IN, true, Pack.Position.TOP);
			}
		});
	}

	@GameTest(template = "empty", timeoutTicks = 12000)
	public static void generateChunks(GameTestHelper helper) {
		for (ServerLevel level : helper.getLevel().getServer().getAllLevels()) {
			String dimension = level.dimension().location().toString();
			String generator = level.getChunkSource().getGenerator().getClass().getSimpleName();
			for (int center : new int[] { 0, 1000 }) {
				int nonEmptySections = 0;
				long start = System.currentTimeMillis();
				for (int x = center; x < center + 3; x++) {
					for (int z = center; z < center + 3; z++) {
						ChunkAccess chunk = level.getChunk(x, z);
						for (LevelChunkSection section : chunk.getSections()) {
							if (!section.hasOnlyAir()) nonEmptySections++;
						}
					}
				}
				BigGlobeMod.LOGGER.info("SMOKE " + dimension + " (" + generator + ") at chunk " + center + ": " + nonEmptySections + " non-empty sections, " + (System.currentTimeMillis() - start) + " ms");
			}
		}
		helper.succeed();
	}

	@GameTest(template = "empty")
	public static void soulLavaBurns(GameTestHelper helper) {
		BlockPos pos = new BlockPos(0, 1, 0);
		helper.setBlock(pos.below(), net.minecraft.world.level.block.Blocks.STONE);
		helper.setBlock(pos, builderb0y.bigglobe.blocks.BigGlobeBlocks.SOUL_LAVA);
		var pig = helper.spawnWithNoFreeWill(net.minecraft.world.entity.EntityType.PIG, pos);
		helper.runAfterDelay(10L, () -> {
			BigGlobeMod.LOGGER.info("SMOKE pig in soul lava: health " + pig.getHealth() + "/" + pig.getMaxHealth() + ", in lava " + pig.isInLava() + ", on fire " + pig.isOnFire());
			helper.assertTrue(pig.getHealth() < pig.getMaxHealth(), "soul lava did not hurt");
			helper.succeed();
		});
	}
}
