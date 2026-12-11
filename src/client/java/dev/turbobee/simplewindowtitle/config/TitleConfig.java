package dev.turbobee.simplewindowtitle.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/** Stores the custom window title in config/simple-window-title.json. */
public final class TitleConfig {
    private static final Logger LOGGER = LoggerFactory.getLogger("Simple Window Title");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_FILE = FabricLoader.getInstance()
            .getConfigDir()
            .resolve("simple-window-title.json");

    public static TitleConfig INSTANCE = new TitleConfig();

    public String title = "Minecraft";

    public static void load() {
        if (Files.exists(CONFIG_FILE)) {
            try {
                TitleConfig loaded = GSON.fromJson(Files.readString(CONFIG_FILE), TitleConfig.class);
                if (loaded != null) {
                    INSTANCE = loaded;
                }
            } catch (Exception exception) {
                LOGGER.error("Could not read the window-title config. Using defaults.", exception);
                INSTANCE = new TitleConfig();
            }
        }

        if (INSTANCE.title == null) {
            INSTANCE.title = "Minecraft";
        }

        // Also creates the config file on first launch.
        save();
    }

    public static void save() {
        try {
            Files.createDirectories(CONFIG_FILE.getParent());
            Files.writeString(CONFIG_FILE, GSON.toJson(INSTANCE));
        } catch (IOException exception) {
            LOGGER.error("Could not save the window-title config to {}", CONFIG_FILE, exception);
        }
    }
}
