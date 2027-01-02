package builderb0y.bigglobe;

import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;

/** only registered when running the game test server in the development environment. */
@GameTestHolder(BigGlobeMod.MODID)
@PrefixGameTestTemplate(false)
public class SmokeTest {

	@GameTest(template = "empty")
	public static void serverStarts(GameTestHelper helper) {
		helper.succeed();
	}
}
