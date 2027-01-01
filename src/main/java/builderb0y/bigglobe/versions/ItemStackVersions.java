package builderb0y.bigglobe.versions;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtOps;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryOps;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;

import builderb0y.autocodec.util.AutoCodecUtil;
import builderb0y.autocodec.util.DFUVersions;
import builderb0y.bigglobe.items.DynamicMaxDamageItem;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.util.Hand;

import builderb0y.bigglobe.BigGlobeMod;

public class ItemStackVersions {

	public static int getMaxDamage(ItemStack stack) {
			return stack.getOrDefault(DataComponentTypes.MAX_DAMAGE, 0);
	}

	public static int getDamage(ItemStack stack) {
			return stack.getOrDefault(DataComponentTypes.DAMAGE, 0);
	}

	public static void setMaxDamage(ItemStack stack, int maxDamage) {
			stack.set(DataComponentTypes.MAX_DAMAGE, maxDamage);
	}

	public static void setDamage(ItemStack stack, int damage) {
			stack.set(DataComponentTypes.DAMAGE, damage);
	}

	public static Text getCustomName(ItemStack stack) {
			return stack.get(DataComponentTypes.CUSTOM_NAME);
	}

	public static void setCustomName(ItemStack stack, Text name) {
			stack.set(DataComponentTypes.CUSTOM_NAME, name);
	}

	public static void damage(ItemStack stack, PlayerEntity player, Hand hand) {
			stack.damage(1, player, LivingEntity.getSlotForHand(hand));
	}

	public static NbtCompound toNbt(ItemStack stack) {
			return (NbtCompound)(stack.encode(BigGlobeMod.getCurrentServer().getRegistryManager()));
	}

	public static void toNbt(ItemStack stack, NbtCompound nbt) {
			nbt.copyFrom((NbtCompound)(stack.encode(BigGlobeMod.getCurrentServer().getRegistryManager())));
	}

	public static ItemStack fromNbt(NbtCompound nbt) {
			return ItemStack.fromNbtOrEmpty(BigGlobeMod.getCurrentServer().getRegistryManager(), nbt);
	}
}