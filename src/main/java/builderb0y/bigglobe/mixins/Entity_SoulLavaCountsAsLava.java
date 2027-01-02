package builderb0y.bigglobe.mixins;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import builderb0y.bigglobe.fluids.BigGlobeFluids;

/** NeoForge only considers entities to be in lava when they are in vanilla's lava fluid type. */
@Mixin(Entity.class)
public abstract class Entity_SoulLavaCountsAsLava {

	@Shadow
	protected boolean firstTick;

	@ModifyReturnValue(method = "isInLava", at = @At("RETURN"))
	private boolean bigglobe_checkSoulLava(boolean original) {
		return original || (!this.firstTick && ((Entity)(Object)(this)).getFluidTypeHeight(BigGlobeFluids.SOUL_LAVA_TYPE) > 0.0D);
	}
}
