package builderb0y.bigglobe.entities;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import builderb0y.bigglobe.BigGlobeMod;

public class BigGlobeEntityRenderers {

	public static void init(IEventBus modBus) {
		modBus.addListener((EntityRenderersEvent.RegisterRenderers event) -> {
		BigGlobeMod.LOGGER.debug("Registering entity renderers...");
			event.registerEntityRenderer(BigGlobeEntityTypes.TORCH_ARROW,  TorchArrowRenderer::new);
			event.registerEntityRenderer(BigGlobeEntityTypes.ROCK,   ThrownItemRenderer::new);
			event.registerEntityRenderer(BigGlobeEntityTypes.STRING,     StringEntityRenderer::new);
			event.registerEntityRenderer(BigGlobeEntityTypes.WAYPOINT, WaypointEntityRenderer::new);
		BigGlobeMod.LOGGER.debug("Done registering entity renderers.");
		});
	}
}