package dev.turbobee.simplewindowtitle.config;

import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/** Builds the Cloth Config screen shown by Mod Menu. */
public final class TitleConfigScreen {
    private TitleConfigScreen() {
    }

    public static Screen build(Screen parent) {
        ConfigBuilder builder = ConfigBuilder.create()
                .setParentScreen(parent)
                .setTitle(Component.translatable("screen.simplewindowtitle.config"))
                .setSavingRunnable(TitleConfig::save);

        ConfigEntryBuilder entries = builder.entryBuilder();
        ConfigCategory general = builder.getOrCreateCategory(
                Component.translatable("category.simplewindowtitle.general")
        );

        general.addEntry(entries.startStrField(
                        Component.translatable("option.simplewindowtitle.title"),
                        TitleConfig.INSTANCE.title
                )
                .setDefaultValue("Minecraft")
                .setTooltip(Component.translatable("option.simplewindowtitle.title.tooltip"))
                .setSaveConsumer(value -> TitleConfig.INSTANCE.title = value)
                .build());

        return builder.build();
    }
}
