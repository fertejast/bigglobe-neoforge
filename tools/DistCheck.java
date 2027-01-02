import java.nio.file.*;
import java.util.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;
import org.objectweb.asm.tree.analysis.*;

/**
reports places where the JVM's verifier would need to load a client-only class
while verifying a class of this mod. such a class can't be loaded on a dedicated server.
argument: directory with compiled classes.
*/
public class DistCheck {

	static boolean isClient(Type type) {
		if (type == null || type.getSort() != Type.OBJECT) return false;
		String name = type.getInternalName();
		return name.startsWith("net/minecraft/client/") || name.startsWith("com/mojang/blaze3d/");
	}

	static class Recorder extends SimpleVerifier {
		final Set<String> found;
		String location;

		Recorder(Set<String> found) {
			super(Opcodes.ASM9, null, null, null, false);
			this.found = found;
		}

		@Override
		protected boolean isSubTypeOf(BasicValue value, BasicValue expected) {
			Type from = value.getType(), to = expected.getType();
			if (isClient(from) && to != null && to.getSort() == Type.OBJECT && !from.equals(to) && !to.getInternalName().equals("java/lang/Object")) {
				this.found.add(this.location + ": " + from.getInternalName() + " used as " + to.getInternalName());
			}
			return true;
		}

		@Override
		protected boolean isInterface(Type type) { return false; }

		@Override
		//must return null for Object, or else merging two types loops forever.
		protected Type getSuperClass(Type type) { return type.getInternalName().equals("java/lang/Object") ? null : Type.getObjectType("java/lang/Object"); }

		@Override
		protected boolean isAssignableFrom(Type to, Type from) { return to.equals(from) || to.equals(Type.getObjectType("java/lang/Object")); }
	}

	public static void main(String[] args) throws Exception {
		Path root = Path.of(args[0]);
		Set<String> found = new TreeSet<>();
		try (var files = Files.walk(root)) {
			for (Path file : files.filter(path -> path.toString().endsWith(".class")).sorted().toList()) {
				String name = root.relativize(file).toString().replace('\\', '/');
				if (name.contains("/mixins/") || name.contains("/rendering/") || name.contains("BigGlobeClient")) continue;
				ClassNode node = new ClassNode();
				new ClassReader(Files.readAllBytes(file)).accept(node, ClassReader.SKIP_FRAMES);
				for (MethodNode method : node.methods) {
					Recorder recorder = new Recorder(found);
					recorder.location = node.name + "." + method.name;
					try {
						new Analyzer<>(recorder).analyze(node.name, method);
					}
					catch (AnalyzerException exception) {
						found.add(recorder.location + ": could not analyze: " + exception.getMessage());
					}
				}
			}
		}
		found.forEach(line -> System.out.println("DIST " + line));
		System.out.println("DIST PROBLEMS: " + found.size());
	}
}
