package builderb0y.bigglobe.versions;

import net.minecraft.item.ItemStack;

@SuppressWarnings("UnnecessaryFullyQualifiedName")
public class ActionResultVersions {


		public static final net.minecraft.util.ActionResult
			SUCCESS = net.minecraft.util.ActionResult.SUCCESS,
			CONSUME = net.minecraft.util.ActionResult.CONSUME,
			PASS    = net.minecraft.util.ActionResult.PASS,
			FAIL    = net.minecraft.util.ActionResult.FAIL;

		public static final net.minecraft.util.ItemActionResult
			ITEM_SUCCESS = net.minecraft.util.ItemActionResult.SUCCESS,
			ITEM_CONSUME = net.minecraft.util.ItemActionResult.CONSUME,
			ITEM_PASS    = net.minecraft.util.ItemActionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION,
			ITEM_FAIL    = net.minecraft.util.ItemActionResult.FAIL;

		public static net.minecraft.util.TypedActionResult<ItemStack> typedSuccess(ItemStack stack) {
			return net.minecraft.util.TypedActionResult.success(stack);
		}

		public static net.minecraft.util.TypedActionResult<ItemStack> typedConsume(ItemStack stack) {
			return net.minecraft.util.TypedActionResult.consume(stack);
		}

		public static net.minecraft.util.TypedActionResult<ItemStack> typePass(ItemStack stack) {
			return net.minecraft.util.TypedActionResult.pass(stack);
		}

		public static net.minecraft.util.TypedActionResult<ItemStack> typedFail(ItemStack stack) {
			return net.minecraft.util.TypedActionResult.fail(stack);
		}

}