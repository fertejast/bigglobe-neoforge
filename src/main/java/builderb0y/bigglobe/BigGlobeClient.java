package builderb0y.bigglobe;

import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.ConfigData;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

import builderb0y.bigglobe.blocks.BigGlobeBlocks;
import builderb0y.bigglobe.commands.BigGlobeCommands;
import builderb0y.bigglobe.config.BigGlobeConfig;
import builderb0y.bigglobe.entities.BigGlobeEntityRenderers;
import builderb0y.bigglobe.fluids.BigGlobeFluids;
import builderb0y.bigglobe.hyperspace.HyperspaceDimensionEffects;
import builderb0y.bigglobe.items.BigGlobeItems;
import builderb0y.bigglobe.particles.SporeParticles;
import builderb0y.bigglobe.rendering.lods.LodSystem;
import builderb0y.bigglobe.scripting.ClientPrintSink;
import builderb0y.scripting.environments.BuiltinScriptEnvironment;

@Mod(value = BigGlobeMod.MODID, dist = Dist.CLIENT)
public class BigGlobeClient {

	//the constructor runs before anything is registered,
	//so it must not touch any class which holds registry objects.
	public BigGlobeClient(IEventBus modBus, ModContainer container) {
		BigGlobeMod.LOGGER.info("Initializing client...");
		modBus.addListener((FMLClientSetupEvent event) -> event.enqueueWork(() -> {
			BigGlobeBlocks.initClient();
			BigGlobeItems.initClient();
			LodSystem.init();
		}));
		//lambdas rather than method references, so that these classes are only initialized when the events fire.
		modBus.addListener((RegisterColorHandlersEvent.Block event) -> BigGlobeBlocks.registerColors(event));
		modBus.addListener((RegisterColorHandlersEvent.Item event) -> BigGlobeItems.registerColors(event));
		modBus.addListener((RegisterClientExtensionsEvent event) -> BigGlobeFluids.registerClientExtensions(event));
		BigGlobeEntityRenderers.init(modBus);
		SporeParticles.initClient(modBus);
		HyperspaceDimensionEffects.init(modBus);
		BigGlobeCommands.initClient();
		BuiltinScriptEnvironment.PRINTER = new ClientPrintSink();
		if (ModList.get().isLoaded("cloth_config")) {
			registerConfigScreen(container);
		}
		if (Boolean.getBoolean(BigGlobeMod.MODID + ".clientSmokeTest")) {
			ClientSmokeTest.init();
		}
		BigGlobeMod.LOGGER.info("Done initializing client.");
	}

	private static void registerConfigScreen(ModContainer container) {
		container.registerExtensionPoint(IConfigScreenFactory.class, (ModContainer mod, net.minecraft.client.gui.screens.Screen parent) -> {
			return AutoConfig.getConfigScreen(BigGlobeConfig.class.asSubclass(ConfigData.class), parent).get();
		});
	}
}
