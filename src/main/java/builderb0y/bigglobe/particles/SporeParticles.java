package builderb0y.bigglobe.particles;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import org.jetbrains.annotations.Nullable;

import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleFactory;
import net.minecraft.client.particle.SpriteProvider;
import net.minecraft.client.particle.WaterSuspendParticle;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

import builderb0y.bigglobe.BigGlobeMod;
import builderb0y.bigglobe.codecs.BigGlobeAutoCodec;
import builderb0y.bigglobe.versions.RegistryVersions;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.util.math.random.Random;

public class SporeParticles {

	public static void init() {
		Registry.register(Registries.PARTICLE_TYPE, BigGlobeMod.modID("spore"), Type.INSTANCE);
	}

	@Environment(EnvType.CLIENT)
	public static void initClient() {
		ParticleFactoryRegistry.getInstance().register(Type.INSTANCE, ClientFactory::new);
	}

	public static class Effect implements ParticleEffect {

		public static final MapCodec<Effect> CODEC = BigGlobeAutoCodec.AUTO_CODEC.createDFUMapCodec(Effect.class);

		public final int red, green, blue;

		public Effect(int red, int green, int blue) {
			this.red = red;
			this.green = green;
			this.blue = blue;
		}

		@Override
		public ParticleType<?> getType() {
			return Type.INSTANCE;
		}

		public void write(PacketByteBuf buffer) {
			buffer.writeByte(this.red);
			buffer.writeByte(this.green);
			buffer.writeByte(this.blue);
		}

		public static Effect read(PacketByteBuf buffer) {
			return new Effect(buffer.readUnsignedByte(), buffer.readUnsignedByte(), buffer.readUnsignedByte());
		}

		@Override
		public String  toString () {
			return "SporeParticles$Effect: { red: " + this.red + ", green: " + this.green + ", blue: " + this.blue + " }";
		}
	}

	public static class Type extends ParticleType<Effect> {

		public static final Type INSTANCE = new Type();

		public Type() {
			super(false );
		}


			@Override
			public MapCodec<Effect> getCodec() {
				return Effect.CODEC;
			}

			@Override
			public PacketCodec<? super RegistryByteBuf, Effect> getPacketCodec() {
				return PacketCodec.of(Effect::write, Effect::read);
			}
	}

	@Environment(EnvType.CLIENT)
	public static class ClientFactory implements ParticleFactory<Effect> {

		public SpriteProvider spriteProvider;

		public ClientFactory(SpriteProvider spriteProvider) {
			this.spriteProvider = spriteProvider;
		}


			@Override
			public @Nullable Particle createParticle(Effect parameters, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ) {
				WaterSuspendParticle particle = new WaterSuspendParticle(world, this.spriteProvider, x, y, z, velocityX, velocityY, velocityZ);
				particle.setColor(parameters.red / 255.0F, parameters.green / 255.0F, parameters.blue / 255.0F);
				return particle;
			}

	}

}