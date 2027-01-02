package builderb0y.bigglobe.blocks;

import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.Particle;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import builderb0y.bigglobe.ClientState;

/** client-only effects for {@link RiverWaterBlock}. */
class RiverWaterEffects {

	static void animate(RiverWaterBlock block, Level world, BlockPos pos, RandomSource random) {
		ClientState clientState;
		if ((clientState = ClientState.get(world)) != null && clientState.dangerousRapids) {
			if (random.nextInt(64) == 0) {
				world.playSound(Minecraft.getInstance().player, pos, SoundEvents.WATER_AMBIENT, SoundSource.BLOCKS, 4.0F, random.nextFloat() + 0.5F);
			}
			if (world.getBlockState(pos.above()).getBlock() != block) {
				//world.addParticle() has an overload which takes particle velocity,
				//but falling water particles in particular don't use the velocity parameter.
				//so, I have to set the velocity manually.
				Particle particle = Minecraft.getInstance().particleEngine.createParticle(
					ParticleTypes.FALLING_WATER,
					pos.getX() + random.nextDouble(),
					pos.getY() + random.nextDouble(),
					pos.getZ() + random.nextDouble(),
					0.0D,
					0.0D,
					0.0D
				);
				if (particle != null) {
					Vec3 velocity = world.getFluidState(pos).getFlow(world, pos);
					particle.setParticleSpeed(velocity.x * 0.25D, (velocity.y + random.nextDouble()) * 0.25D, velocity.z * 0.25D);
				}
			}
		}
	}
}
