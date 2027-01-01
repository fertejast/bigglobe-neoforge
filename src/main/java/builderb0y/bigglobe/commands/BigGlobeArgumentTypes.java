package builderb0y.bigglobe.commands;

import net.minecraft.commands.synchronization.ArgumentTypeInfos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.commands.synchronization.SingletonArgumentInfo;
import builderb0y.bigglobe.BigGlobeMod;
import builderb0y.bigglobe.commands.RespawnCommand.RespawnModeArgumentType;

public class BigGlobeArgumentTypes {

	public static void init() {
		BigGlobeMod.LOGGER.debug("Registering command argument types...");
		SingletonArgumentInfo<RespawnModeArgumentType> info = SingletonArgumentInfo.contextFree(RespawnModeArgumentType::new);
		ArgumentTypeInfos.registerByClass(RespawnModeArgumentType.class, info);
		Registry.register(BuiltInRegistries.COMMAND_ARGUMENT_TYPE, BigGlobeMod.modID("respawn_mode"), info);
		BigGlobeMod.LOGGER.debug("Done registering command argument types.");
	}
}