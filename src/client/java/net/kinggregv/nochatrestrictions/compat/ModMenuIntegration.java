package net.kinggregv.nochatrestrictions.compat;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import net.kinggregv.nochatrestrictions.NoChatRestrictionsScreen;

/** The settings button for No Chat Restrictions in Mod Menu's mod list. Only loaded when Mod Menu is installed. */
public final class ModMenuIntegration implements ModMenuApi {
	@Override
	public ConfigScreenFactory<?> getModConfigScreenFactory() {
		return NoChatRestrictionsScreen::new;
	}
}
