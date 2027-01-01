package builderb0y.bigglobe.networking.base;

import io.netty.buffer.Unpooled;
import net.minecraft.network.FriendlyByteBuf;

public interface PacketHandler {

	public default byte getId() {
		return BigGlobeNetwork.INSTANCE.getId(this);
	}

	public default FriendlyByteBuf buffer() {
		FriendlyByteBuf buffer = new FriendlyByteBuf(Unpooled.buffer());
		buffer.writeByte(this.getId());
		return buffer;
	}
}