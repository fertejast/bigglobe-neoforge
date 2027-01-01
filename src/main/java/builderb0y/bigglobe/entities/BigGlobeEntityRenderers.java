package builderb0y.bigglobe.entities;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import builderb0y.bigglobe.BigGlobeMod;

@Environment(EnvType.CLIENT)
public class BigGlobeEntityRenderers {

	public static void init() {
		BigGlobeMod.LOGGER.debug("Registering entity renderers...");
			EntityRendererRegistry.register(BigGlobeEntityTypes.TORCH_ARROW,  TorchArrowRenderer::new);
			EntityRendererRegistry.register(BigGlobeEntityTypes.ROCK,   ThrownItemRenderer::new);
			EntityRendererRegistry.register(BigGlobeEntityTypes.STRING,     StringEntityRenderer::new);
			EntityRendererRegistry.register(BigGlobeEntityTypes.WAYPOINT, WaypointEntityRenderer::new);
		BigGlobeMod.LOGGER.debug("Done registering entity renderers.");
	}
}