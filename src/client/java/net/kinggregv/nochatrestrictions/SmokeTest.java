package net.kinggregv.nochatrestrictions;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;

import java.lang.reflect.Method;
import java.util.Arrays;

/**
 * Automated in-game check, run with ./gradlew :VERSION:runClient -Psmoketest: opens the settings
 * screen, checks the hooks landed and Multiplayer/Realms are allowed, then prints
 * "[nochatrestrictions smoke test] OK" (or FAILED) and quits.
 */
final class SmokeTest {
	private SmokeTest() {}

	private static int ticks;

	static void register() {
		ClientTickEvents.END_CLIENT_TICK.register(mc -> {
			ticks++;
			if (ticks == 300) {
				NoChatRestrictions.setScreen(mc, new NoChatRestrictionsScreen(NoChatRestrictions.screen(mc)));
			} else if (ticks == 360) {
				String problem;
				try {
					problem = run(mc);
				} catch (Throwable t) {
					t.printStackTrace();
					problem = t.toString();
				}
				System.out.println(problem == null ? "[nochatrestrictions smoke test] OK" : "[nochatrestrictions smoke test] FAILED: " + problem);
				System.out.flush();
				Runtime.getRuntime().halt(problem == null ? 0 : 1);
			}
		});
	}

	private static String run(Minecraft mc) {
		if (!(NoChatRestrictions.screen(mc) instanceof NoChatRestrictionsScreen s)) return "settings screen not open";
		s.onClose();
		Method[] methods = Minecraft.class.getDeclaredMethods();
		for (String name : new String[] {"ncrs$multiplayer", "ncrs$realms", "ncrs$chat"}) {
			if (Arrays.stream(methods).noneMatch(m -> m.getName().contains(name))) return name + " missing";
		}
		// the dev account is offline, whose flags say no to Realms
		if (!mc.allowsMultiplayer()) return "multiplayer still blocked";
		if (!mc.allowsRealms()) return "realms still blocked";
		return null;
	}
}
