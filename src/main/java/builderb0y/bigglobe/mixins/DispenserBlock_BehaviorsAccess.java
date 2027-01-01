package builderb0y.bigglobe.mixins;

import java.util.Map;
import net.minecraft.core.dispenser.DispenseItemBehavior;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.DispenserBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(DispenserBlock.class)
public interface DispenserBlock_BehaviorsAccess {

	@Accessor("DISPENSER_REGISTRY")
	public static Map<Item, DispenseItemBehavior> bigglobe_getBehaviors() {
		throw new Error("Mixin not applied.");
	}
}