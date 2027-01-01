package builderb0y.bigglobe.entities;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import builderb0y.bigglobe.BigGlobeMod;
import com.mojang.blaze3d.vertex.PoseStack;


@Environment(EnvType.CLIENT)
public class TorchArrowRenderer extends ArrowRenderer<TorchArrowEntity > {

	public static final ResourceLocation TEXTURE = BigGlobeMod.modID("textures/entity/projectiles/torch_arrow.png");

	public TorchArrowRenderer(EntityRendererProvider.Context context) {
		super(context);
	}


		@Override
		public void render(
				TorchArrowEntity entity,
				float yaw,
				float partialTicks,
			PoseStack matrixStack,
			MultiBufferSource vertexConsumerProvider,
			int light
		) {
			int skylight = LightTexture.sky(light);
			int blockLight = 15;
			light = LightTexture.pack(blockLight, skylight);
			super.render(
					entity,
					yaw,
					partialTicks,
				matrixStack,
				vertexConsumerProvider,
				light
			);
		}



	@Override
	public ResourceLocation getTexture(
			TorchArrowEntity entity
	) {
		return TEXTURE;
	}
}