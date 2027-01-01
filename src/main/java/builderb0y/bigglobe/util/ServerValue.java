package builderb0y.bigglobe.util;

import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStoppedEvent;
import java.util.function.Supplier;


import net.minecraft.server.MinecraftServer;

public class ServerValue<T> implements Supplier<T> {

	public final Supplier<T> supplier;
	public T value;

	public ServerValue(Supplier<T> supplier) {
		this.supplier = supplier;
		NeoForge.EVENT_BUS.addListener((ServerStoppedEvent event) -> this.onServerStopped(event.getServer()));
	}

	@Override
	public T get() {
		T value = this.value;
		if (value == null) {
			value = this.value = this.supplier.get();
		}
		return value;
	}

	
	public void onServerStopped(MinecraftServer server) {
		this.value = null;
	}
}