package builderb0y.bigglobe.util;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.client.multiplayer.ClientLevel;

public class ClientWorldEvents {

	public static final Event WORLD_CHANGED = new Event();

	public static class Event {

		private final List<WorldChanged> listeners = new ArrayList<>();

		public void register(WorldChanged listener) {
			this.listeners.add(listener);
		}

		public WorldChanged invoker() {
			return (ClientLevel oldWorld, ClientLevel newWorld) -> {
				for (WorldChanged listener : this.listeners) {
					listener.worldChanged(oldWorld, newWorld);
				}
			};
		}
	}

	public static interface WorldChanged {

		public abstract void worldChanged(ClientLevel oldWorld, ClientLevel newWorld);
	}
}
