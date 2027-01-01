package builderb0y.bigglobe.blocks;

import com.mojang.serialization.MapCodec;

import net.minecraft.block.BlockSetType;
import net.minecraft.block.PressurePlateBlock;

import builderb0y.autocodec.annotations.AddPseudoField;
import builderb0y.bigglobe.codecs.BigGlobeAutoCodec;

@AddPseudoField("type")
public class CharredPressurePlateBlock extends PressurePlateBlock {

		public static final MapCodec<CharredPressurePlateBlock> CODEC = BigGlobeAutoCodec.AUTO_CODEC.createDFUMapCodec(CharredPressurePlateBlock.class);

		@Override
		@SuppressWarnings({ "unchecked", "rawtypes" })
		public MapCodec getCodec() {
			return CODEC;
		}

		public CharredPressurePlateBlock(BlockSetType type, Settings settings) {
			super(type, settings);
		}

		public BlockSetType type() {
			return this.blockSetType;
		}

	@Override
	public int getTickRate() {
		return 10;
	}
}