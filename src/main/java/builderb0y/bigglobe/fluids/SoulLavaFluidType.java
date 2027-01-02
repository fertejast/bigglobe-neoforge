package builderb0y.bigglobe.fluids;

import net.neoforged.neoforge.fluids.FluidType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.Vec3;

/**
soul lava has its own fluid type so that it can have its own textures,
but entities need to move in it the same way they do in vanilla lava.
*/
public class SoulLavaFluidType extends FluidType {

	public SoulLavaFluidType(Properties properties) {
		super(properties);
	}

	/** copy of the lava branch of vanilla's LivingEntity.travel(). */
	@Override
	public boolean move(FluidState state, LivingEntity entity, Vec3 movementVector, double gravity) {
		boolean falling = entity.getDeltaMovement().y <= 0.0D;
		double oldY = entity.getY();
		entity.moveRelative(0.02F, movementVector);
		entity.move(MoverType.SELF, entity.getDeltaMovement());
		if (entity.getFluidTypeHeight(this) <= entity.getFluidJumpThreshold()) {
			entity.setDeltaMovement(entity.getDeltaMovement().multiply(0.5D, 0.8D, 0.5D));
			entity.setDeltaMovement(entity.getFluidFallingAdjustedMovement(gravity, falling, entity.getDeltaMovement()));
		}
		else {
			entity.setDeltaMovement(entity.getDeltaMovement().scale(0.5D));
		}
		if (gravity != 0.0D) {
			entity.setDeltaMovement(entity.getDeltaMovement().add(0.0D, -gravity / 4.0D, 0.0D));
		}
		Vec3 velocity = entity.getDeltaMovement();
		if (entity.horizontalCollision && entity.isFree(velocity.x, velocity.y + 0.6F - entity.getY() + oldY, velocity.z)) {
			entity.setDeltaMovement(velocity.x, 0.3F, velocity.z);
		}
		return true;
	}
}
