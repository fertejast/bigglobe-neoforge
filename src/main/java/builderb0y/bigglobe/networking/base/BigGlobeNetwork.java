package builderb0y.bigglobe.networking.base;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.network.handling.IPayloadHandler;
import net.minecraft.network.protocol.PacketFlow;
import java.util.ArrayList;
import java.util.List;

import it.unimi.dsi.fastutil.objects.Object2ByteMap;
import it.unimi.dsi.fastutil.objects.Object2ByteOpenHashMap;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import builderb0y.bigglobe.BigGlobeMod;
import builderb0y.bigglobe.networking.packets.*;
import builderb0y.bigglobe.versions.EntityVersions;


		public class BigGlobeNetwork implements IPayloadHandler<BigGlobePayload> {

	public static final ResourceLocation NETWORK_ID = BigGlobeMod.modID("network");
	public static final Logger LOGGER = LoggerFactory.getLogger(BigGlobeMod.MODNAME + "/Network");
	public static final BigGlobeNetwork INSTANCE = new BigGlobeNetwork();

	public final List<PacketHandler> idToHandler = new ArrayList<>(16);
	public final Object2ByteMap<PacketHandler> handlerToId = new Object2ByteOpenHashMap<>(2);

	public BigGlobeNetwork() {
		this.handlerToId.defaultReturnValue((byte)(-1));
		this.register(SettingsSyncS2CPacketHandler.INSTANCE);
		this.register(TimeSpeedS2CPacketHandler.INSTANCE);
		this.register(DangerousRapidsPacket.INSTANCE);
		this.register(WaypointListS2CPacket.INSTANCE);
		this.register(WaypointAddS2CPacket.INSTANCE);
		this.register(WaypointRemoveS2CPacket.INSTANCE);
		this.register(UseWaypointPacket.INSTANCE);
		this.register(WaypointRenameC2SPacket.INSTANCE);
		this.register(WaypointRemoveC2SPacket.INSTANCE);
	}

	public byte nextId() {
		int id = this.idToHandler.size();
		if (id < 255) return (byte)(id);
		else throw new IllegalStateException("Too many packet handlers registered on " + this);
	}

	public void register(PacketHandler handler) {
		byte id = this.nextId();
		this.idToHandler.add(handler);
		this.handlerToId.put(handler, id);
	}

	public byte getId(PacketHandler handler) {
		byte id = this.handlerToId.getByte(handler);
		if (id != -1) return id;
		else throw new IllegalStateException(handler + " not registered on " + this);
	}

	public @Nullable PacketHandler getHandler(byte id) {
		int unsignedId = Byte.toUnsignedInt(id);
		if (unsignedId < this.idToHandler.size()) return this.idToHandler.get(unsignedId);
		else return null;
	}


		@Override
	public void handle(BigGlobePayload payload, IPayloadContext context) {
		byte id = payload.buffer().readByte();
		PacketHandler handler = this.getHandler(id);
		if (context.flow() == PacketFlow.CLIENTBOUND) {
			if (handler instanceof S2CPlayPacketHandler<?> packetHandler) {
				this.doReceive(payload.buffer(), packetHandler);
				return;
			}
		}
		else if (handler instanceof C2SPlayPacketHandler<?> packetHandler) {
			this.doReceive((ServerPlayer)(context.player()), payload.buffer(), packetHandler);
			return;
		}
		LOGGER.warn("No play packet handler registered for ID " + Byte.toUnsignedInt(id) + " (" + context.flow() + ')');
	}

	public <T> void doReceive(FriendlyByteBuf buffer, S2CPlayPacketHandler<T> handler) {
		handler.process(handler.decode(buffer));
	}

	public <T> void doReceive(ServerPlayer player, FriendlyByteBuf buffer, C2SPlayPacketHandler<T> handler) {
		handler.process(player, handler.decode(player, buffer));
	}

	public void sendToPlayer(ServerPlayer player, FriendlyByteBuf buffer) {
		PacketDistributor.sendToPlayer(player, new BigGlobePayload(buffer));
	}

	public void sendToServer(FriendlyByteBuf buffer) {
		PacketDistributor.sendToServer(new BigGlobePayload(buffer));
	}

	public static void init(IEventBus modBus) {
		modBus.addListener((RegisterPayloadHandlersEvent event) -> {
			event.registrar("1").playBidirectional(BigGlobePayload.ID, BigGlobePayload.CODEC, INSTANCE);
		});
	}
}
