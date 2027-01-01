package builderb0y.bigglobe.gamerules;

import java.util.function.BiConsumer;

import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.context.CommandContext;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.GameRules;

public class DoubleRule extends GameRules.Value<DoubleRule> {

	private final double minimum;
	private double value;

	public DoubleRule(GameRules.Type<DoubleRule> type, double value, double minimum) {
		super(type);
		this.value = value;
		this.minimum = minimum;
	}

	public static GameRules.Type<DoubleRule> create(double value, double minimum, BiConsumer<MinecraftServer, DoubleRule> callback) {
		return new GameRules.Type<>(
			() -> DoubleArgumentType.doubleArg(minimum),
			(GameRules.Type<DoubleRule> type) -> new DoubleRule(type, value, minimum),
			callback,
			(visitor, key, type) -> {}
		);
	}

	public double get() {
		return this.value;
	}

	@Override
	protected void updateFromArgument(CommandContext<CommandSourceStack> context, String name) {
		this.value = DoubleArgumentType.getDouble(context, name);
	}

	@Override
	protected void deserialize(String string) {
		try {
			this.value = Math.max(Double.parseDouble(string), this.minimum);
		}
		catch (NumberFormatException ignored) {}
	}

	@Override
	public String serialize() {
		return Double.toString(this.value);
	}

	@Override
	public int getCommandResult() {
		return (int)(this.value);
	}

	@Override
	protected DoubleRule getSelf() {
		return this;
	}

	@Override
	protected DoubleRule copy() {
		return new DoubleRule(this.type, this.value, this.minimum);
	}

	@Override
	public void setFrom(DoubleRule rule, MinecraftServer server) {
		this.value = rule.value;
		this.onChanged(server);
	}
}
