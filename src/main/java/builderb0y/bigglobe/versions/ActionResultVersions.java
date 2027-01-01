package builderb0y.bigglobe.versions;

import net.minecraft.world.item.ItemStack;

@SuppressWarnings("UnnecessaryFullyQualifiedName")
public class ActionResultVersions {


		public static final net.minecraft.world.InteractionResult
			SUCCESS = net.minecraft.world.InteractionResult.SUCCESS,
			CONSUME = net.minecraft.world.InteractionResult.CONSUME,
			PASS    = net.minecraft.world.InteractionResult.PASS,
			FAIL    = net.minecraft.world.InteractionResult.FAIL;

		public static final net.minecraft.world.ItemInteractionResult
			ITEM_SUCCESS = net.minecraft.world.ItemInteractionResult.SUCCESS,
			ITEM_CONSUME = net.minecraft.world.ItemInteractionResult.CONSUME,
			ITEM_PASS    = net.minecraft.world.ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION,
			ITEM_FAIL    = net.minecraft.world.ItemInteractionResult.FAIL;

		public static net.minecraft.world.InteractionResultHolder<ItemStack> typedSuccess(ItemStack stack) {
			return net.minecraft.world.InteractionResultHolder.success(stack);
		}

		public static net.minecraft.world.InteractionResultHolder<ItemStack> typedConsume(ItemStack stack) {
			return net.minecraft.world.InteractionResultHolder.consume(stack);
		}

		public static net.minecraft.world.InteractionResultHolder<ItemStack> typePass(ItemStack stack) {
			return net.minecraft.world.InteractionResultHolder.pass(stack);
		}

		public static net.minecraft.world.InteractionResultHolder<ItemStack> typedFail(ItemStack stack) {
			return net.minecraft.world.InteractionResultHolder.fail(stack);
		}

}