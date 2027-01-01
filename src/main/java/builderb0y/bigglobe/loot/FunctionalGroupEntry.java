package builderb0y.bigglobe.loot;

import java.util.function.BiFunction;
import java.util.function.Consumer;

import net.minecraft.item.ItemStack;
import net.minecraft.loot.LootChoice;
import net.minecraft.loot.LootTableReporter;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.entry.LootPoolEntry;
import net.minecraft.loot.entry.LootPoolEntryType;
import net.minecraft.loot.function.LootFunction;
import net.minecraft.loot.function.LootFunctionTypes;

import builderb0y.autocodec.annotations.AddPseudoField;
import builderb0y.autocodec.annotations.DefaultEmpty;

	import java.util.Arrays;
	import builderb0y.bigglobe.codecs.BigGlobeAutoCodec;

@AddPseudoField("conditions")
public class FunctionalGroupEntry extends LootPoolEntry {

		public static final LootPoolEntryType SERIALIZER = new LootPoolEntryType(BigGlobeAutoCodec.AUTO_CODEC.createDFUMapCodec(FunctionalGroupEntry.class));

	public final LootPoolEntry[] children;
	public final LootFunction @DefaultEmpty [] functions;
	public final transient BiFunction<ItemStack, LootContext, ItemStack> compiledFunctions;

	public FunctionalGroupEntry(LootPoolEntry[] children, LootCondition[] conditions, LootFunction[] functions) {
			super(Arrays.asList(conditions));
			this.compiledFunctions = LootFunctionTypes.join(Arrays.asList(functions));
		this.children = children;
		this.functions = functions;
	}

	public LootCondition @DefaultEmpty [] conditions() {
			return this.conditions.toArray(new LootCondition[this.conditions.size()]);
	}

	@Override
	public LootPoolEntryType getType() {
		return BigGlobeLoot.FUNCTIONAL_GROUP;
	}

	@Override
	@SuppressWarnings("NonShortCircuitBooleanExpression")
	public boolean expand(LootContext context, Consumer<LootChoice> choiceConsumer) {
		boolean success = false;
		for (LootPoolEntry child : this.children) {
			success |= child.expand(context, (LootChoice choice) -> {
				choiceConsumer.accept(new LootChoice() {

					@Override
					public int getWeight(float luck) {
						return choice.getWeight(luck);
					}

					@Override
					public void generateLoot(Consumer<ItemStack> lootConsumer, LootContext context) {
						choice.generateLoot(LootFunction.apply(FunctionalGroupEntry.this.compiledFunctions, lootConsumer, context), context);
					}
				});
			});
		}
		return success;
	}

	@Override
	public void validate(LootTableReporter reporter) {
		super.validate(reporter);
		LootFunction[] functions = this.functions;
		for (int index = 0, length = functions.length; index < length; index++) {
			final int index_ = index; //lambdas -_-
			functions[index].validate(reporter.makeChild( ".functions[" + index_ + ']'));
		}
	}

}