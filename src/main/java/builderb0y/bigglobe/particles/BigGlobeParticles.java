package builderb0y.bigglobe.particles;


public class BigGlobeParticles {

	public static void init() {
		SporeParticles.init();
	}

	public static void initClient(net.neoforged.bus.api.IEventBus modBus) {
		SporeParticles.initClient(modBus);
	}
}