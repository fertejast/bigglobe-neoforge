package builderb0y.bigglobe.items;

import java.util.List;
import java.util.function.Consumer;

import org.jetbrains.annotations.Nullable;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import builderb0y.bigglobe.BigGlobeMod;
import builderb0y.bigglobe.entities.BigGlobeEntityTypes;
import builderb0y.bigglobe.entities.StringEntity;
import builderb0y.bigglobe.versions.ItemStackVersions;

	import net.minecraft.item.tooltip.TooltipType;

public class BallOfStringItem extends Item
{

	public static final String MAX_DAMAGE_KEY = "MaxDamage";

	public BallOfStringItem(Settings settings) {
		super(settings);
	}

	@Override
	public ActionResult useOnBlock(ItemUsageContext context) {
		ItemStack stack = context.getStack();
		int damage = ItemStackVersions.getDamage(stack);
		int maxDamage = ItemStackVersions.getMaxDamage(stack);
		if (damage < maxDamage) {
			ItemStackVersions.setDamage(stack, damage + 1);
			Vec3d pos = context.getHitPos();
			StringEntity entity = new StringEntity(BigGlobeEntityTypes.STRING, context.getWorld(), pos.x, pos.y, pos.z);
			entity.setNextEntity(context.getPlayer());
			context.getWorld().spawnEntity(entity);
			return ActionResult.SUCCESS;
		}
		else {
			return ActionResult.PASS;
		}
	}


	@Override
	public boolean isItemBarVisible(ItemStack stack) {
		return true;
	}

	@Override
		public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
			super.appendTooltip(stack, context, tooltip, type);
		int damage = ItemStackVersions.getDamage(stack);
		int maxDamage = ItemStackVersions.getMaxDamage(stack);
		tooltip. add (Text.translatable("tooltip." + BigGlobeMod.MODID + ".ball_of_string.remaining", maxDamage - damage, maxDamage));
	}

	public static void addString(ItemStack stack, int string) {
		int damage = ItemStackVersions.getDamage(stack);
		int maxDamage = ItemStackVersions.getMaxDamage(stack);
		damage -= string;
		if (damage < 0) {
			maxDamage -= damage;
			damage = 0;
		}
		ItemStackVersions.setDamage(stack, damage);
		ItemStackVersions.setMaxDamage(stack, maxDamage);
	}
}