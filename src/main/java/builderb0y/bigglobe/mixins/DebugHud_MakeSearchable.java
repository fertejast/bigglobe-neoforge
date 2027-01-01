package builderb0y.bigglobe.mixins;

import java.util.List;
import java.util.regex.Pattern;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.components.DebugScreenOverlay;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import builderb0y.bigglobe.mixinInterfaces.SearchableDebugHud;

@Mixin(value = DebugScreenOverlay.class, priority = 2000)
public class DebugHud_MakeSearchable implements SearchableDebugHud {

	private Pattern bigglobe_pattern;

	@Override
	public Pattern bigglobe_getPattern() {
		return this.bigglobe_pattern;
	}

	@Override
	public void bigglobe_setPattern(Pattern pattern) {
		this.bigglobe_pattern = pattern;
	}


		@Inject(method = "getGameInformation", at = @At("RETURN"))
		private void bigglobe_searchLeftText(CallbackInfoReturnable<List<String>> callback) {
			Pattern pattern = this.bigglobe_pattern;
			if (pattern != null) {
				callback.getReturnValue().replaceAll((String text) -> pattern.matcher(text).find() ? ChatFormatting.GREEN + text : text);
			}
		}

		@Inject(method = "getSystemInformation", at = @At("RETURN"))
		private void bigglobe_searchRightText(CallbackInfoReturnable<List<String>> callback) {
			Pattern pattern = this.bigglobe_pattern;
			if (pattern != null) {
				callback.getReturnValue().replaceAll((String text) -> pattern.matcher(text).find() ? ChatFormatting.GREEN + text : text);
			}
		}

}