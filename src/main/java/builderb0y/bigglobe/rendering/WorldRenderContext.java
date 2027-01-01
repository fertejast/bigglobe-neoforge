package builderb0y.bigglobe.rendering;

import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.util.profiling.ProfilerFiller;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;
import org.joml.Matrix4f;

public record WorldRenderContext(RenderLevelStageEvent event) {

	public Camera camera() { return this.event.getCamera(); }
	public Matrix4f positionMatrix() { return this.event.getModelViewMatrix(); }
	public Matrix4f projectionMatrix() { return this.event.getProjectionMatrix(); }
	public DeltaTracker tickCounter() { return this.event.getPartialTick(); }
	public LevelRenderer worldRenderer() { return this.event.getLevelRenderer(); }
	public ClientLevel world() { return Minecraft.getInstance().level; }
	public GameRenderer gameRenderer() { return Minecraft.getInstance().gameRenderer; }
	public ProfilerFiller profiler() { return Minecraft.getInstance().getProfiler(); }
}
