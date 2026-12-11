package dev.turbobee.simplewindowtitle;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import dev.turbobee.simplewindowtitle.config.TitleConfigScreen;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

/** Optional integration: Mod Menu displays the Cloth Config button for this mod. */
@Environment(EnvType.CLIENT)
public final class ModMenuIntegration implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return TitleConfigScreen::build;
    }
}
