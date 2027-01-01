import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.jar.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;

/** lists mixin selectors which match nothing in the target classes. */
public class MixinCheck {

	static final List<JarFile> JARS = new ArrayList<>();

	static ClassNode load(String name) throws IOException {
		for (JarFile jar : JARS) {
			JarEntry e = jar.getJarEntry(name + ".class");
			if (e != null) {
				ClassNode node = new ClassNode();
				new ClassReader(jar.getInputStream(e).readAllBytes()).accept(node, 0);
				return node;
			}
		}
		return null;
	}

	static Map<String, Object> values(AnnotationNode a) {
		Map<String, Object> map = new HashMap<>();
		if (a.values != null) for (int i = 0; i < a.values.size(); i += 2) map.put((String)a.values.get(i), a.values.get(i + 1));
		return map;
	}

	static List<Object> list(Object o) {
		if (o == null) return List.of();
		return o instanceof List<?> l ? new ArrayList<>(l) : List.of(o);
	}

	static List<AnnotationNode> annotations(List<AnnotationNode> a, List<AnnotationNode> b) {
		List<AnnotationNode> all = new ArrayList<>();
		if (a != null) all.addAll(a);
		if (b != null) all.addAll(b);
		return all;
	}

	static List<MethodNode> select(ClassNode target, String selector) {
		String s = selector.replace(" ", "");
		if (s.startsWith("L") && s.contains(";")) s = s.substring(s.indexOf(';') + 1);
		int paren = s.indexOf('(');
		String name = paren < 0 ? s : s.substring(0, paren), desc = paren < 0 ? null : s.substring(paren);
		List<MethodNode> out = new ArrayList<>();
		for (MethodNode m : target.methods) {
			if ((name.equals("*") || m.name.equals(name.replace("*", ""))) && (desc == null || m.desc.equals(desc))) out.add(m);
		}
		return out;
	}

	static boolean contains(MethodNode m, String target) {
		String t = target.replace(" ", "");
		String owner = null;
		int semi = t.indexOf(';'), paren = t.indexOf('(');
		if (t.startsWith("L") && semi > 0 && (paren < 0 || semi < paren)) { owner = t.substring(1, semi); t = t.substring(semi + 1); }
		else if (t.contains(".")) { owner = t.substring(0, t.indexOf('.')); t = t.substring(t.indexOf('.') + 1); }
		int colon = t.indexOf(':');
		paren = t.indexOf('(');
		String name = colon >= 0 ? t.substring(0, colon) : paren >= 0 ? t.substring(0, paren) : t;
		String desc = colon >= 0 ? t.substring(colon + 1) : paren >= 0 ? t.substring(paren) : null;
		for (AbstractInsnNode i : m.instructions) {
			String o, n, d;
			if (i instanceof MethodInsnNode x) { o = x.owner; n = x.name; d = x.desc; }
			else if (i instanceof FieldInsnNode x) { o = x.owner; n = x.name; d = x.desc; }
			else continue;
			if (n.equals(name) && (owner == null || o.equals(owner)) && (desc == null || d.equals(desc))) return true;
		}
		return false;
	}

	public static void main(String[] args) throws IOException {
		for (int i = 1; i < args.length; i++) JARS.add(new JarFile(args[i]));
		int problems = 0;
		for (Path path : Files.walk(Path.of(args[0])).filter(p -> p.toString().endsWith(".class")).sorted().toList()) {
			ClassNode mixin = new ClassNode();
			new ClassReader(Files.readAllBytes(path)).accept(mixin, 0);
			for (AnnotationNode a : annotations(mixin.visibleAnnotations, mixin.invisibleAnnotations)) {
				if (!a.desc.equals("Lorg/spongepowered/asm/mixin/Mixin;")) continue;
				List<String> targets = new ArrayList<>();
				for (Object t : list(values(a).get("value"))) targets.add(((Type)t).getInternalName());
				for (Object t : list(values(a).get("targets"))) targets.add(t.toString().replace('.', '/'));
				String simple = mixin.name.substring(mixin.name.lastIndexOf('/') + 1);
				for (String targetName : targets) {
					ClassNode target = load(targetName);
					if (target == null) { System.out.println(simple + ": no class " + targetName); problems++; continue; }
					for (FieldNode f : mixin.fields) {
						for (AnnotationNode an : annotations(f.visibleAnnotations, f.invisibleAnnotations)) {
							if (an.desc.endsWith("/Shadow;") && target.fields.stream().noneMatch(x -> x.name.equals(f.name) && x.desc.equals(f.desc))) {
								System.out.println(simple + ": shadow field " + f.name + " " + f.desc + " not in " + targetName + "; candidates " + target.fields.stream().filter(x -> x.desc.equals(f.desc)).map(x -> x.name).toList()); problems++;
							}
						}
					}
					for (MethodNode m : mixin.methods) {
						for (AnnotationNode an : annotations(m.visibleAnnotations, m.invisibleAnnotations)) {
							String kind = an.desc.substring(an.desc.lastIndexOf('/') + 1, an.desc.length() - 1);
							Map<String, Object> v = values(an);
							if (kind.equals("Shadow") || kind.equals("Overwrite")) {
								if (target.methods.stream().noneMatch(x -> x.name.equals(m.name) && x.desc.equals(m.desc))) {
									System.out.println(simple + ": " + kind + " " + m.name + m.desc + " not in " + targetName + "; same desc " + target.methods.stream().filter(x -> x.desc.equals(m.desc)).map(x -> x.name).limit(8).toList()); problems++;
								}
							}
							else if (kind.equals("Accessor") || kind.equals("Invoker")) {
								String name = (String)v.get("value");
								if (name == null) {
									name = m.name.replaceFirst("^.*?(get|set|is|call|invoke|new|create)(?=[A-Z])", "");
									name = Character.toLowerCase(name.charAt(0)) + name.substring(1);
								}
								String n = name;
								boolean found = kind.equals("Accessor") ? target.fields.stream().anyMatch(x -> x.name.equals(n)) : !select(target, n).isEmpty();
								if (!found) { System.out.println(simple + ": " + kind + " " + m.name + " -> '" + n + "' not in " + targetName); problems++; }
							}
							else if (v.containsKey("method")) {
								for (Object selector : list(v.get("method"))) {
									List<MethodNode> matches = select(target, (String)selector);
									if (matches.isEmpty()) {
										System.out.println(simple + ": method " + selector + " not in " + targetName + "; same name " + target.methods.stream().filter(x -> ((String)selector).startsWith(x.name)).map(x -> x.name + x.desc).limit(5).toList() + "; lambdas " + target.methods.stream().filter(x -> x.name.startsWith("lambda$")).map(x -> x.name + x.desc + " " + calls(x)).toList()); problems++; continue;
									}
									for (Object at : list(v.get("at"))) {
										Object t = values((AnnotationNode)at).get("target");
										Object value = values((AnnotationNode)at).get("value");
										if (t != null && !"NEW".equals(value) && matches.stream().noneMatch(x -> contains(x, (String)t))) {
											System.out.println(simple + ": @At " + t + " not found in " + targetName + "." + selector + "; calls " + matches.get(0).instructions.size() + " insns: " + calls(matches.get(0))); problems++;
										}
									}
								}
							}
						}
					}
				}
			}
		}
		System.out.println("MIXIN PROBLEMS: " + problems);
	}

	static String calls(MethodNode m) {
		Set<String> out = new LinkedHashSet<>();
		for (AbstractInsnNode i : m.instructions) {
			if (i instanceof MethodInsnNode x) out.add(x.owner.substring(x.owner.lastIndexOf('/') + 1) + "." + x.name);
		}
		String s = out.toString();
		return s.length() > 500 ? s.substring(0, 500) : s;
	}
}
