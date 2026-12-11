# Simple Window Title (Fabric 26.4)

A small **client-side** Fabric mod that replaces the Minecraft window title with the exact text you choose.

## Features

- One customizable text field using Cloth Config.
- A config button in Mod Menu when Mod Menu is installed.
- Saves the setting to `config/simple-window-title.json`.
- Reapplies the title during client ticks so Minecraft's normal title updates do not overwrite it.

## Requirements

- Minecraft **26.4**
- Fabric Loader **0.20.1 or newer**
- Fabric API **0.169.3+26.4**
- Cloth Config **26.4.162+fabric** (required)
- Mod Menu **22.0.0-rc.1** (optional beta; recommended for the in-game config button)
- Java **25** to build/run this Minecraft version

The Gradle dependency for Cloth Config uses the standard `implementation` configuration:

```gradle
implementation("me.shedaniel.cloth:cloth-config-fabric:26.4.162") {
    exclude group: "net.fabricmc.fabric-api"
}
```

Minecraft 26.1 and newer is unobfuscated and uses Fabric Loom's non-remapping plugin, so old configurations such as `modImplementation` and `modCompileOnly` are not available. The repository is `https://maven.shedaniel.me/`.

## Configure in game

1. Install the mod, Fabric API, and Cloth Config in your 26.4 Fabric instance.
2. Install Mod Menu if you want to open settings from the Mods screen.
3. Open **Mods → Simple Window Title → Config**.
4. Change **Window title** and press **Done**.

The setting is also stored in `config/simple-window-title.json`, so you can edit it manually if Mod Menu is not installed.

## Build

Use JDK 25 and Gradle 9.8.2 or newer compatible with the configured Fabric Loom version:

```bash
gradle build
```

The built mod jar will be in `build/libs/`.

A GitHub Actions workflow is included. Pushing this project to GitHub will build the jar and attach it as a workflow artifact.
