package wongers432.foragebites;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;

// Minecraft 26.2+: screen management moved from Minecraft to Gui.
final class ScreenCompat {
	private ScreenCompat() {}

	static void open(Screen screen) {
		Minecraft.getInstance().gui.setScreen(screen);
	}
}
