package builderb0y.bigglobe.versions;

import java.util.stream.Stream;

import com.mojang.datafixers.util.Pair;

import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.TagKey;

import builderb0y.bigglobe.dynamicRegistries.BetterRegistry;

public class RegistryVersions {

	@SuppressWarnings("unchecked")
	public static <T> RegistryKey<Registry<T>> getRegistryKey(Registry<T> registry) {
		return (RegistryKey<Registry<T>>)(registry.getKey());
	}

	public static <T> RegistryKey<Registry<T>> getRegistryKey(RegistryKey<T> key) {
			return key.getRegistryRef();
	}

	@SuppressWarnings("unchecked")
	public static <T> RegistryKey<Registry<T>> getRegistryKey(TagKey<T> key) {
			return (RegistryKey<Registry<T>>)(key.registry());
	}

	@SuppressWarnings("unchecked")
	public static <T> RegistryKey<Registry<T>> getRegistryKey(RegistryWrapper.Impl<T> registry) {
			return (RegistryKey<Registry<T>>)(registry.getRegistryKey());
	}

	public static <T> T getObject(DynamicRegistryManager manager, RegistryKey<T> key) {
			return manager.get(getRegistryKey(key)).get(key);
	}

	public static <T> RegistryEntry<T> getEntry(DynamicRegistryManager manager, RegistryKey<T> key) {
			return manager.get(getRegistryKey(key)).entryOf(key);
	}

	public static <T> RegistryEntry<T> getEntry(Registry<T> registry, RegistryKey<T> key) {
			return registry.entryOf(key);
	}

	public static <T> RegistryEntry<T> getEntry(Registry<T> registry, T object) {
		return registry.getEntry(object);
	}

	public static <T> Registry<T> getRegistry(DynamicRegistryManager manager, RegistryKey<Registry<T>> key) {
			return manager.get(key);
	}

	public static <T> RegistryEntryList<T> getTagNullable(Registry<T> registry, TagKey<T> key) {
			return registry.getEntryList(key).orElse(null);
	}

	public static <T> RegistryEntryList<T> getTagNullable(DynamicRegistryManager manager, TagKey<T> key) {
			return manager.get(key.registry()).getEntryList(key).orElse(null);
	}

	public static <T> Stream<RegistryEntryList<T>> streamTags(Registry<T> registry) {
			return registry.streamTagsAndEntries().map(Pair::getSecond);
	}
}