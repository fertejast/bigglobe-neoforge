package builderb0y.bigglobe;

import java.io.File;
import java.nio.file.Files;

import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.ConfigData;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import builderb0y.bigglobe.config.BigGlobeConfig;
import builderb0y.bigglobe.config.BigGlobeConfigLoader;

import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Screenshot;
import net.minecraft.client.gui.screens.AccessibilityOnboardingScreen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.Difficulty;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.LevelSettings;
import net.minecraft.world.level.WorldDataConfiguration;
import net.minecraft.world.level.levelgen.WorldOptions;

/**
only used in the development environment: creates a Big Globe world from the title screen,
waits in it for a while, takes screenshots, and closes the game.
*/
public class ClientSmokeTest {

	private static boolean created;
	private static int totalTicks, worldTicks;

	public static void init() {
		NeoForge.EVENT_BUS.addListener((ClientTickEvent.Post event) -> tick(Minecraft.getInstance()));
	}

	private static void tick(Minecraft client) {
		if (++totalTicks % 200 == 0) {
			BigGlobeMod.LOGGER.info("SMOKE tick " + totalTicks + ", screen " + (client.screen == null ? "none" : client.screen.getClass().getName()) + ", fps " + client.getFps());
		}
		if (totalTicks > 24000) {
			BigGlobeMod.LOGGER.error("SMOKE gave up waiting for the world");
			client.stop();
			return;
		}
		client.options.pauseOnLostFocus = false;
		if (!created) {
			if ((client.screen instanceof TitleScreen || client.screen instanceof AccessibilityOnboardingScreen) && client.getOverlay() == null) {
				created = true;
				client.options.renderDistance().set(6);
				LevelSettings settings = new LevelSettings("smoke", GameType.CREATIVE, false, Difficulty.PEACEFUL, true, new GameRules(), WorldDataConfiguration.DEFAULT);
				client.createWorldOpenFlows().createFreshLevel(
					"smoke",
					settings,
					new WorldOptions(1234L, true, false),
					(RegistryAccess registries) -> registries
						.registryOrThrow(Registries.WORLD_PRESET)
						.getHolderOrThrow(ResourceKey.create(Registries.WORLD_PRESET, BigGlobeMod.modID("bigglobe")))
						.value()
						.createWorldDimensions(),
					client.screen
				);
			}
		}
		else if (client.level != null && client.player != null) {
			worldTicks++;
			client.player.setXRot(20.0F);
			if (worldTicks == 20) {
				client.player.getAbilities().flying = true;
				client.player.setPos(client.player.getX(), client.player.getY() + 40.0D, client.player.getZ());
			}
			if (worldTicks == 3600) {
				screenshot(client, "smoke.png");
			}
			if (worldTicks == 3620) {
				//the same factory which the "Config" button in the mod list uses.
				var container = ModList.get().getModContainerById(BigGlobeMod.MODID).orElseThrow();
				var factory = IConfigScreenFactory.getForMod(container.getModInfo());
				BigGlobeMod.LOGGER.info("SMOKE config screen factory present: " + factory.isPresent() + ", file exists: " + Files.exists(BigGlobeConfigLoader.CONFIG_FILE));
				factory.ifPresent((IConfigScreenFactory present) -> client.setScreen(present.createScreen(container, null)));
			}
			if (worldTicks == 3660) {
				BigGlobeMod.LOGGER.info("SMOKE config screen: " + (client.screen == null ? "none" : client.screen.getClass().getName()));
				screenshot(client, "config.png");
				AutoConfig.getConfigHolder(BigGlobeConfig.class.asSubclass(ConfigData.class)).save();
				BigGlobeMod.LOGGER.info("SMOKE saved config, file exists: " + Files.exists(BigGlobeConfigLoader.CONFIG_FILE));
			}
			if (worldTicks == 3680) {
				BigGlobeMod.LOGGER.info("SMOKE finished in world at " + client.player.blockPosition() + " in " + client.level.dimension().location());
				client.stop();
			}
		}
	}

	private static void screenshot(Minecraft client, String name) {
		try (var image = Screenshot.takeScreenshot(client.getMainRenderTarget())) {
			File file = new File(client.gameDirectory, name);
			image.writeToFile(file);
		}
		catch (Exception exception) {
			BigGlobeMod.LOGGER.error("SMOKE could not take a screenshot", exception);
		}
	}
}
