package builderb0y.bigglobe.versions;

import net.minecraft.util.Identifier;

public class IdentifierVersions {

	public static Identifier create(String namespace, String path) {
			return Identifier.of(namespace, path);
	}

	public static Identifier create(String combined) {
			return Identifier.of(combined);
	}

	public static Identifier vanilla(String path) {
			return Identifier.ofVanilla(path);
	}
}