package builderb0y.bigglobe.networking.packets;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import builderb0y.bigglobe.hyperspace.PlayerWaypointManager;
import builderb0y.bigglobe.mixinInterfaces.WaypointTracker;
import builderb0y.bigglobe.networking.base.BigGlobeNetwork;
import builderb0y.bigglobe.networking.base.S2CPlayPacketHandler;

public class WaypointRemoveS2CPacket implements S2CPlayPacketHandler<Integer> {

	public static final WaypointRemoveS2CPacket INSTANCE = new WaypointRemoveS2CPacket();

	public void send(ServerPlayer player, int id) {
		FriendlyByteBuf buffer = this.buffer();
		buffer.writeVarInt(id);
		BigGlobeNetwork.INSTANCE.sendToPlayer(player, buffer);
	}

	@Override
	public Integer decode(FriendlyByteBuf buffer) {
		return buffer.readVarInt();
	}

	@Override
	public void process(Integer data) {
		Client.process(data);
	}

	//separate class, so that the dedicated server's bytecode verifier never sees client classes in the packet handler.
	private static class Client {

		static void process(Integer data) {
			LocalPlayer player = Minecraft.getInstance().player;
			if (player != null) {
				PlayerWaypointManager manager = PlayerWaypointManager.get(player);
				if (manager != null) {
					manager.removeWaypoint(data, true);
				}
			}
		}
	}
}
