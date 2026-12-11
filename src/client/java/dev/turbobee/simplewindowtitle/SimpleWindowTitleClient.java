package dev.turbobee.simplewindowtitle;

import dev.turbobee.simplewindowtitle.config.TitleConfig;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

/** Client entrypoint for Simple Window Title. */
public final class SimpleWindowTitleClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        TitleConfig.load();

        // Minecraft updates its own title while running (for example, when joining a world).
        // Reapply the configured title at the end of each client tick so it stays consistent.
        ClientTickEvents.END_CLIENT_TICK.register(client ->
                client.getWindow().setTitle(TitleConfig.INSTANCE.title)
        );
    }
}
