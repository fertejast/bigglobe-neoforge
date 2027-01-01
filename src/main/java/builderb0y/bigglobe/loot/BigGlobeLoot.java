package builderb0y.bigglobe.loot;

import net.minecraft.loot.entry.LootPoolEntryType;
import net.minecraft.loot.function.LootFunctionType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

import builderb0y.bigglobe.BigGlobeMod;


public class BigGlobeLoot {

	static { BigGlobeMod.LOGGER.debug("Registering loot pool entry types..."); }

	public static final LootPoolEntryType FUNCTIONAL_GROUP = registerEntry("group", FunctionalGroupEntry.SERIALIZER);
	public static final LootFunctionType CHOOSE_POTION_TYPE = registerFunction("choose_potion", ChoosePotionLootFunction.SERIALIZER);
	public static final LootFunctionType RANDOMIZE_DYE_COLOR = registerFunction("randomize_dye_color", RandomizeDyeColorLootFunction.SERIALIZER);

	static { BigGlobeMod.LOGGER.debug("Done registering loot pool entry types."); }


		public static LootPoolEntryType registerEntry(String id, LootPoolEntryType serializer) {
			return Registry.register(Registries.LOOT_POOL_ENTRY_TYPE, BigGlobeMod.modID(id), serializer);
		}

		public static LootFunctionType registerFunction(String id, LootFunctionType serializer) {
			return Registry.register(Registries.LOOT_FUNCTION_TYPE, BigGlobeMod.modID(id), serializer);
		}


	public static void init() {}
}