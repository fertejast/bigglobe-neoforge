package builderb0y.bigglobe.versions;

import com.mojang.blaze3d.systems.RenderSystem;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;

import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.util.math.Vec3d;

@Environment(EnvType.CLIENT)
public class RenderVersions {

	//frapi doesn't provide this for some reason,
	//so it's extracted via mixin instead.
	public static final ThreadLocal<Matrix4f> minecraftProjectionMatrix = ThreadLocal.withInitial(Matrix4f::new);

	public static int glID(Framebuffer framebuffer) {
			return framebuffer.fbo;
	}

	public static int colorAttachment(Framebuffer framebuffer) {
			return framebuffer.getColorAttachment();
	}

	public static int depthAttachment(Framebuffer framebuffer) {
			return framebuffer.getDepthAttachment();
	}

	public static int glID(AbstractTexture texture) {
			return texture.getGlId();
	}

	public static int glID(LightmapTextureManager manager) {
			return manager.texture.getGlId();
	}

	public static Matrix4fc modelViewMatrix(
			net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext context
	) {
			return context.positionMatrix();
	}

	public static Matrix4fc projectionMatrix(
			net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext context
	) {
			return context.projectionMatrix();
	}

	public static float partialTicks(
			net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext context
	) {
			return context.tickCounter().getTickDelta(false);
	}

	public static boolean isTranslucent(RenderLayer layer) {
			return layer.isTranslucent();
	}

	public static Vec3d getCameraPosition(Camera camera) {
			return camera.getPos();
	}
}