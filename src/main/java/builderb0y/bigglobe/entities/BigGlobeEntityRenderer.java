package builderb0y.bigglobe.entities;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;

public abstract class BigGlobeEntityRenderer<E extends Entity, S extends BigGlobeEntityRenderer.State> extends EntityRenderer<E > {

	public BigGlobeEntityRenderer(EntityRendererFactory.Context context) {
		super(context);
	}

	public abstract S createState();

	public abstract void updateState(E entity, S state, float partialTicks);

	public abstract void doRender(S state, MatrixStack.Entry matrices, VertexConsumer vertexConsumerProvider, Vec3d cameraPosition, int light);

	public abstract RenderLayer getRenderLayer();


		public final S state = this.createState();

		@Override
		public void render(E entity, float yaw, float tickDelta, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light) {
			this.state.x = entity.getX();
			this.state.y = entity.getY();
			this.state.z = entity.getZ();
			this.updateState(entity, this.state, tickDelta);
			super.render(entity, yaw, tickDelta, matrices, vertexConsumers, light);
			this.doRender(this.state, matrices.peek(), vertexConsumers.getBuffer(this.getRenderLayer()), MinecraftClient.getInstance().gameRenderer.getCamera().getPos(), light);
		}

		public static class State {

			public double x, y, z;
		}

}