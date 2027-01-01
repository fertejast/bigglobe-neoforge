package builderb0y.bigglobe.brewing;

import net.minecraft.entity.attribute.EntityAttributeModifier.Operation;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Items;
import net.minecraft.potion.Potion;
import net.minecraft.potion.Potions;
import net.minecraft.recipe.BrewingRecipeRegistry;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;

import builderb0y.bigglobe.BigGlobeMod;
import builderb0y.bigglobe.items.BigGlobeItems;

import net.fabricmc.fabric.api.registry.FabricBrewingRecipeRegistryBuilder;

public class BigGlobeBrewing {

	static { BigGlobeMod.LOGGER.debug("Registering potions..."); }

	public static final RegistryEntry<StatusEffect>
		SOUL_SIPHON = registerEffect(
			"soul_siphon",
			new StatusEffect(StatusEffectCategory.HARMFUL, 0x00FFFF) {}
			.addAttributeModifier(
					EntityAttributes.GENERIC_MAX_HEALTH,

					BigGlobeMod.modID("effect.soul_siphon"),

				-4.0D,

					Operation.ADD_VALUE
			)
		);

	public static final  RegistryEntry<Potion> 
		WITHER        = register("wither",        new Potion("wither",        new StatusEffectInstance(StatusEffects.WITHER,  600, 0))),
		LONG_WITHER   = register("long_wither",   new Potion("long_wither",   new StatusEffectInstance(StatusEffects.WITHER, 1200, 0))),
		STRONG_WITHER = register("strong_wither", new Potion("strong_wither", new StatusEffectInstance(StatusEffects.WITHER,  300, 1)));

	static { BigGlobeMod.LOGGER.debug("Done registering potions."); }

	public static void init() {
			FabricBrewingRecipeRegistryBuilder.BUILD.register((BrewingRecipeRegistry.Builder builder) -> {
				BigGlobeMod.LOGGER.debug("Registering potion recipes...");
				builder.registerPotionRecipe(Potions.AWKWARD, BigGlobeItems.ASH, WITHER);
				builder.registerPotionRecipe(WITHER, Items.REDSTONE, LONG_WITHER);
				builder.registerPotionRecipe(WITHER, Items.GLOWSTONE_DUST, STRONG_WITHER);
				builder.registerPotionRecipe(Potions.WATER, BigGlobeItems.CHORUS_SPORE, Potions.AWKWARD);
				BigGlobeMod.LOGGER.debug("Done registering potion recipes.");
			});
	}

	public static RegistryEntry<StatusEffect> registerEffect(String name, StatusEffect effect) {
		return Registry.registerReference(Registries.STATUS_EFFECT, BigGlobeMod.modID(name), effect);
	}

	public static  RegistryEntry<Potion>  register(String name, Potion potion) {
		return Registry.  registerReference  (Registries.POTION, BigGlobeMod.modID(name), potion);
	}
}