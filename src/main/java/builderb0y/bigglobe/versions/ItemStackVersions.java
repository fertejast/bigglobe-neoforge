package builderb0y.bigglobe.versions;

import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import builderb0y.autocodec.util.AutoCodecUtil;
import builderb0y.autocodec.util.DFUVersions;
import builderb0y.bigglobe.items.DynamicMaxDamageItem;
import builderb0y.bigglobe.BigGlobeMod;

public class ItemStackVersions {

	public static int getMaxDamage(ItemStack stack) {
			return stack.getOrDefault(DataComponents.MAX_DAMAGE, 0);
	}

	public static int getDamage(ItemStack stack) {
			return stack.getOrDefault(DataComponents.DAMAGE, 0);
	}

	public static void setMaxDamage(ItemStack stack, int maxDamage) {
			stack.set(DataComponents.MAX_DAMAGE, maxDamage);
	}

	public static void setDamage(ItemStack stack, int damage) {
			stack.set(DataComponents.DAMAGE, damage);
	}

	public static Component getCustomName(ItemStack stack) {
			return stack.get(DataComponents.CUSTOM_NAME);
	}

	public static void setCustomName(ItemStack stack, Component name) {
			stack.set(DataComponents.CUSTOM_NAME, name);
	}

	public static void damage(ItemStack stack, Player player, InteractionHand hand) {
			stack.hurtAndBreak(1, player, LivingEntity.getSlotForHand(hand));
	}

	public static CompoundTag toNbt(ItemStack stack) {
			return (CompoundTag)(stack.save(BigGlobeMod.getCurrentServer().registryAccess()));
	}

	public static void toNbt(ItemStack stack, CompoundTag nbt) {
			nbt.merge((CompoundTag)(stack.save(BigGlobeMod.getCurrentServer().registryAccess())));
	}

	public static ItemStack fromNbt(CompoundTag nbt) {
			return ItemStack.parseOptional(BigGlobeMod.getCurrentServer().registryAccess(), nbt);
	}
}