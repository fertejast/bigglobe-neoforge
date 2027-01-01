package builderb0y.bigglobe.util;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.client.multiplayer.ClientLevel;

public class ClientWorldEvents {

	public static final Event<WorldChanged> WORLD_CHANGED = EventFactory.createArrayBacked(WorldChanged.class, (WorldChanged[] events) -> {
		return (ClientLevel woldWorld, ClientLevel newWorld) -> {
			for (WorldChanged event : events) {
				event.worldChanged(woldWorld, newWorld);
			}
		};
	});

	public static interface WorldChanged {

		public abstract void worldChanged(ClientLevel oldWorld, ClientLevel newWorld);
	}
}