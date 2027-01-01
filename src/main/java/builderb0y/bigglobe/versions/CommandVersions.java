package builderb0y.bigglobe.versions;

import java.util.function.Predicate;

import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;

public class CommandVersions {

	public static Predicate<ServerCommandSource> levelPredicate(int level) {
			return (ServerCommandSource source) -> source.hasPermissionLevel(level);
	}
}