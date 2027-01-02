package builderb0y.bigglobe.chunkgen;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Stream;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderSet;
import net.minecraft.core.SectionPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.levelgen.WorldgenRandom;
import net.minecraft.world.level.levelgen.XoroshiroRandomSource;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.structure.BuiltinStructureSets;
import net.minecraft.world.level.levelgen.structure.StructureSet;
import builderb0y.bigglobe.BigGlobeMod;

/**
Big Globe does its own world generation, and does not run the vanilla decoration steps.
other mods add their ores and other features to biomes (usually through biome modifiers),
so those features need to be placed separately.
*/
public class ModFeatures {

	private static final Set<ResourceLocation> FAILED = ConcurrentHashMap.newKeySet();

	public static void generate(ChunkGenerator generator, WorldGenLevel world, ChunkAccess chunk, long seed) {
		Set<Holder<Biome>> biomes = new HashSet<>();
		for (LevelChunkSection section : chunk.getSections()) {
			section.getBiomes().getAll(biomes::add);
		}
		//decoration step -> features, sorted so that generation is deterministic.
		List<SortedMap<ResourceLocation, PlacedFeature>> steps = new ArrayList<>();
		for (Holder<Biome> biome : biomes) {
			List<HolderSet<PlacedFeature>> features = biome.value().getGenerationSettings().features();
			for (int step = 0; step < features.size(); step++) {
				while (steps.size() <= step) steps.add(new TreeMap<>());
				for (Holder<PlacedFeature> feature : features.get(step)) {
					ResourceKey<PlacedFeature> key = feature.unwrapKey().orElse(null);
					if (key == null) continue;
					String namespace = key.location().getNamespace();
					//vanilla's features are replaced by Big Globe's own ones.
					if (namespace.equals("minecraft") || namespace.equals(BigGlobeMod.MODID)) continue;
					steps.get(step).put(key.location(), feature.value());
				}
			}
		}
		WorldgenRandom random = new WorldgenRandom(new XoroshiroRandomSource(seed));
		var origin = SectionPos.of(chunk.getPos(), world.getMinSection()).origin();
		long decorationSeed = random.setDecorationSeed(seed, origin.getX(), origin.getZ());
		for (int step = 0; step < steps.size(); step++) {
			for (Map.Entry<ResourceLocation, PlacedFeature> entry : steps.get(step).entrySet()) {
				random.setFeatureSeed(decorationSeed, entry.getKey().hashCode(), step);
				try {
					entry.getValue().placeWithBiomeCheck(world, generator, random, origin);
				}
				catch (Exception exception) {
					if (FAILED.add(entry.getKey())) {
						BigGlobeMod.LOGGER.error("Could not place feature " + entry.getKey() + " from another mod", exception);
					}
				}
			}
		}
	}

	/**
	Big Globe's biomes are in the vanilla dimension tags so that other mods add their features to them.
	this would also make the following vanilla structures generate,
	which Big Globe replaces with its own versions.
	*/
	public static HolderLookup<StructureSet> withoutReplacedStructureSets(HolderLookup<StructureSet> lookup) {
		Set<ResourceKey<StructureSet>> replaced = Set.of(
			BuiltinStructureSets.STRONGHOLDS,
			BuiltinStructureSets.NETHER_COMPLEXES,
			BuiltinStructureSets.RUINED_PORTALS
		);
		return new HolderLookup<>() {

			@Override
			public Stream<Holder.Reference<StructureSet>> listElements() {
				return lookup.listElements().filter(holder -> !replaced.contains(holder.key()));
			}

			@Override
			public Stream<HolderSet.Named<StructureSet>> listTags() {
				return lookup.listTags();
			}

			@Override
			public Optional<Holder.Reference<StructureSet>> get(ResourceKey<StructureSet> key) {
				return lookup.get(key);
			}

			@Override
			public Optional<HolderSet.Named<StructureSet>> get(TagKey<StructureSet> tag) {
				return lookup.get(tag);
			}
		};
	}
}
