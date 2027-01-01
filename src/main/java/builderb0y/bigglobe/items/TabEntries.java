package builderb0y.bigglobe.items;

import net.minecraft.world.item.CreativeModeTab.TabVisibility;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

/** inserts several entries before or after an existing one. */
public record TabEntries(BuildCreativeModeTabContentsEvent event) {

	private static final TabVisibility VISIBILITY = TabVisibility.PARENT_AND_SEARCH_TABS;

	public void addAfter(ItemLike existing, Object... entries) {
		ItemStack previous = new ItemStack(existing);
		for (Object entry : entries) {
			ItemStack stack = stack(entry);
			if (this.event.getParentEntries().contains(stack)) continue;
			if (this.event.getParentEntries().contains(previous)) this.event.insertAfter(previous, stack, VISIBILITY);
			else this.event.accept(stack, VISIBILITY);
			previous = stack;
		}
	}

	public void addBefore(ItemLike existing, Object... entries) {
		ItemStack next = new ItemStack(existing);
		for (Object entry : entries) {
			ItemStack stack = stack(entry);
			if (this.event.getParentEntries().contains(stack)) continue;
			if (this.event.getParentEntries().contains(next)) this.event.insertBefore(next, stack, VISIBILITY);
			else this.event.accept(stack, VISIBILITY);
		}
	}

	public void accept(ItemStack stack) {
		if (!this.event.getParentEntries().contains(stack)) this.event.accept(stack, VISIBILITY);
	}

	private static ItemStack stack(Object entry) {
		return entry instanceof ItemStack stack ? stack : new ItemStack((ItemLike)(entry));
	}
}
