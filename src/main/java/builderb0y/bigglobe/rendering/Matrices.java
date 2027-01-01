package builderb0y.bigglobe.rendering;

import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import builderb0y.bigglobe.math.BigGlobeMath;
import builderb0y.bigglobe.versions.RenderVersions;

public class Matrices {

	public static double
		cameraX,
		cameraY,
		cameraZ;
	public static Matrix4f
		modelView         = new Matrix4f(),
		modelViewInverse  = new Matrix4f(),
		projection        = new Matrix4f(),
		projectionInverse = new Matrix4f();
	public static float
		partialTicks,
		dayTimeInSeconds;

	public static void init() {
			NeoForge.EVENT_BUS.addListener(net.neoforged.bus.api.EventPriority.HIGH, (RenderLevelStageEvent event) -> {
			if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_SKY) return;
			update(new builderb0y.bigglobe.rendering.WorldRenderContext(event));
		});
	}

	public static void update(
			builderb0y.bigglobe.rendering.WorldRenderContext context
	) {
		Vec3 cameraPos = RenderVersions.getCameraPosition(context.camera());
		cameraX = cameraPos.x;
		cameraY = cameraPos.y;
		cameraZ = cameraPos.z;
		modelView.set(RenderVersions.modelViewMatrix(context)).invert(modelViewInverse);
		projection.set(RenderVersions.projectionMatrix(context)).invert(projectionInverse);
		partialTicks = RenderVersions.partialTicks(context);
		dayTimeInSeconds = (
			(
				(
					(float)(
						BigGlobeMath.modulus_BP(
							context.world().getGameTime(),
							24000L
						)
					)
				)
				+ partialTicks
			)
			/ 20.0F
		);
	}
}