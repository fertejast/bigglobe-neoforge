package builderb0y.bigglobe.commands;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.client.Minecraft;
import net.minecraft.server.level.ServerLevel;
import org.jetbrains.annotations.Nullable;
import builderb0y.bigglobe.BigGlobeMod;
import builderb0y.bigglobe.chunkgen.BigGlobeScriptedChunkGenerator;

public class DisplayColumnsClientCommand {

	public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
		dispatcher.register(
			Commands
			.literal(BigGlobeMod.MODID + ":displayColumns")
			.requires((CommandSourceStack source) -> getGenerator(source) != null)
			.executes((CommandContext<CommandSourceStack> context) -> {
				BigGlobeScriptedChunkGenerator generator = getGenerator(context.getSource());
				if (generator != null) {
					generator.setDisplay(null);
					return 1;
				}
				else {
					return 0;
				}
			})
			.then(
				Commands
				.argument("filter", StringArgumentType.greedyString())
				.executes((CommandContext<CommandSourceStack> context) -> {
					BigGlobeScriptedChunkGenerator generator = getGenerator(context.getSource());
					if (generator != null) {
						generator.setDisplay(context.getArgument("filter", String.class));
						return 1;
					}
					else {
						return 0;
					}
				})
			)
		);
	}

	public static @Nullable BigGlobeScriptedChunkGenerator getGenerator(CommandSourceStack source) {
		Minecraft client = Minecraft.getInstance();
		if (client.getSingleplayerServer() == null || client.level == null) return null;
		ServerLevel world = client.getSingleplayerServer().getLevel(client.level.dimension());
		if (world == null) return null;
		return world.getChunkSource().getGenerator() instanceof BigGlobeScriptedChunkGenerator generator ? generator : null;
	}
}