package builderb0y.bigglobe.networking.base;

import net.minecraft.network.FriendlyByteBuf;

public interface S2CPlayPacketHandler<T> extends PacketHandler {

	public abstract T decode(
		FriendlyByteBuf buffer
	);


	public abstract void process(
		T data
	);
}