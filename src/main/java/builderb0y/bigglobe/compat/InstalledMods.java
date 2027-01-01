package builderb0y.bigglobe.compat;

import net.neoforged.fml.loading.LoadingModList;

public class InstalledMods {

	public static final boolean
		C2ME              = (LoadingModList.get().getModFileById("c2me") != null),
		DISTANT_HORIZONS  = (LoadingModList.get().getModFileById("distanthorizons") != null),
		VOXY              = (LoadingModList.get().getModFileById("voxy") != null);
	//if setup fails for either of these two mods,
	//we will pretend they are not installed for
	//the remainder of the time the game stays open.
	public static boolean
		DIMLIB            = (LoadingModList.get().getModFileById("dimlib") != null),
		IMMERSIVE_PORTALS = (LoadingModList.get().getModFileById("immersive_portals") != null);
}