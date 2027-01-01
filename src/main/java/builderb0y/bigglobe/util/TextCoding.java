package builderb0y.bigglobe.util;

import java.io.IOException;

import com.google.gson.JsonElement;
import com.mojang.serialization.JsonOps;
import io.netty.buffer.ByteBufOutputStream;
import org.jetbrains.annotations.ApiStatus.OverrideOnly;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtEnd;
import net.minecraft.nbt.NbtOps;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.text.Text;

import builderb0y.autocodec.coders.AutoCoder;
import builderb0y.autocodec.coders.AutoCoder.NamedCoder;
import builderb0y.autocodec.data.Data;
import builderb0y.autocodec.data.DataOps;
import builderb0y.autocodec.data.EmptyData;
import builderb0y.autocodec.data.UnknownData;
import builderb0y.autocodec.decoders.DecodeContext;
import builderb0y.autocodec.decoders.DecodeException;
import builderb0y.autocodec.encoders.EncodeContext;
import builderb0y.autocodec.encoders.EncodeException;

	import net.minecraft.nbt.NbtSizeTracker;
	import net.minecraft.text.TextCodecs;

public class TextCoding {

	public static final AutoCoder<Text> CODER = new NamedCoder<>("TextCoding.CODER") {

		@Override
		@OverrideOnly
		public <T_Encoded> @NotNull Data encode(@NotNull EncodeContext<T_Encoded, Text> context) throws EncodeException {
			Text text = context.object;
			if (text == null) return EmptyData.INSTANCE;
				return context.logger().unwrapLazy(
					TextCodecs.CODEC.encodeStart(DataOps.UNCOMPRESSED, text),
					true,
					EncodeException::new
				);
		}

		@Override
		@OverrideOnly
		public <T_Encoded> @Nullable Text decode(@NotNull DecodeContext<T_Encoded> context) throws DecodeException {
			if (context.isEmpty()) return null;
				return context.logger().unwrapLazy(
					TextCodecs.CODEC.parse(DataOps.UNCOMPRESSED, context.data),
					true,
					DecodeException::new
				);
		}
	};

	public static NbtElement toNbt(@Nullable Text text) {
		if (text == null) return null;
			return TextCodecs.CODEC.encodeStart(NbtOps.INSTANCE, text).result().orElse(null);
	}

	public static @Nullable Text fromNbt(NbtElement element) {
		if (element == null || element == NbtEnd.INSTANCE) return null;
			return TextCodecs.CODEC.parse(NbtOps.INSTANCE, element).result().orElse(null);
	}

	public static @Nullable Text read(PacketByteBuf buffer) {
			return fromNbt(buffer.readNbt(NbtSizeTracker.of(16384L)));
	}

	public static void write(PacketByteBuf buffer, @Nullable Text text) {
			buffer.writeNbt(toNbt(text));
	}
}