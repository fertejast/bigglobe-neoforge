package builderb0y.bigglobe.items;

import net.minecraft.sounds.SoundSource;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.event.entity.player.UseItemOnBlockEvent;

import builderb0y.bigglobe.blocks.BigGlobeBlocks.VanillaBlocks;

/**
lets players place vanilla sticks and flint as blocks.
vanilla items can't be replaced with BlockItem's on NeoForge,
because the blocks don't exist yet when the items are created.
*/
public class SurfaceDecorationPlacement {

	public static void onUseItemOnBlock(UseItemOnBlockEvent event) {
		if (event.getUsePhase() != UseItemOnBlockEvent.UsePhase.ITEM_AFTER_BLOCK) return;
		UseOnContext use = event.getUseOnContext();
		ItemStack stack = use.getItemInHand();
		Block block;
		if (stack.is(Items.STICK)) block = VanillaBlocks.STICK;
		else if (stack.is(Items.FLINT)) block = VanillaBlocks.FLINT;
		else return;

		Player player = use.getPlayer();
		if (player != null && !player.mayBuild()) return;
		BlockPlaceContext context = new BlockPlaceContext(use);
		if (!context.canPlace()) return;
		Level world = context.getLevel();
		BlockState state = block.getStateForPlacement(context);
		if (state == null || !state.canSurvive(world, context.getClickedPos()) || !world.setBlock(context.getClickedPos(), state, Block.UPDATE_ALL_IMMEDIATE)) return;

		SoundType sound = state.getSoundType();
		world.playSound(player, context.getClickedPos(), sound.getPlaceSound(), SoundSource.BLOCKS, (sound.getVolume() + 1.0F) / 2.0F, sound.getPitch() * 0.8F);
		stack.consume(1, player);
		event.cancelWithResult(ItemInteractionResult.sidedSuccess(world.isClientSide));
	}
}
