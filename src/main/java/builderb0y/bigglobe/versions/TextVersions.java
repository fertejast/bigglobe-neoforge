package builderb0y.bigglobe.versions;

import net.minecraft.text.ClickEvent;
import net.minecraft.text.HoverEvent;
import net.minecraft.text.Text;

public class TextVersions {

	public static HoverEvent showText(Text text) {
			return new HoverEvent(HoverEvent.Action.SHOW_TEXT, text);
	}

	public static ClickEvent suggestCommand(String command) {
			return new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, command);
	}
}