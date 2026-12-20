package net.kinggregv.nochatrestrictions;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/** No Chat Restrictions: Minecraft ignores the account flags that switch off multiplayer and chat (see MinecraftMixin). */
public final class NoChatRestrictions implements ClientModInitializer {
	public static final Logger LOG = LoggerFactory.getLogger("no-chat-restrictions");
	private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("no-chat-restrictions.properties");
	private static boolean multiplayer = true;
	private static boolean chat = true;
	private static boolean loaded;

	@Override
	public void onInitializeClient() {
		load();
		if (Boolean.getBoolean("nochatrestrictions.smoketest")) SmokeTest.register();
	}

	public static boolean multiplayer() {
		if (!loaded) load();
		return multiplayer;
	}

	public static boolean chat() {
		if (!loaded) load();
		return chat;
	}

	public static void set(boolean multiplayerValue, boolean chatValue) {
		multiplayer = multiplayerValue;
		chat = chatValue;
		Properties p = new Properties();
		p.setProperty("unlock-multiplayer", Boolean.toString(multiplayer));
		p.setProperty("unlock-chat", Boolean.toString(chat));
		try (var out = Files.newOutputStream(FILE)) {
			p.store(out, "No Chat Restrictions");
		} catch (IOException e) {
			LOG.warn("Couldn't save {}", FILE, e);
		}
	}

	private static synchronized void load() {
		loaded = true;
		if (!Files.exists(FILE)) return;
		Properties p = new Properties();
		try (var in = Files.newInputStream(FILE)) {
			p.load(in);
			multiplayer = !"false".equalsIgnoreCase(p.getProperty("unlock-multiplayer", "true").strip());
			chat = !"false".equalsIgnoreCase(p.getProperty("unlock-chat", "true").strip());
		} catch (Exception e) {
			LOG.warn("Couldn't read {}, everything stays unlocked", FILE, e);
		}
	}

	public static void setScreen(Minecraft mc, Screen screen) {
		//? if >=26.2 {
		mc.gui.setScreen(screen);
		//?} else {
		/*mc.setScreen(screen);
		*///?}
	}

	public static Screen screen(Minecraft mc) {
		//? if >=26.2 {
		return mc.gui.screen();
		//?} else {
		/*return mc.screen;
		*///?}
	}
}
