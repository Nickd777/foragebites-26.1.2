package wongers432.foragebites;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;

// Minecraft 26.1.x: screens are opened through Minecraft#setScreen.
final class ScreenCompat {
	private ScreenCompat() {}

	static void open(Screen screen) {
		Minecraft.getInstance().setScreen(screen);
	}
}
