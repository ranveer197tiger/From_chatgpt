# aim-bot

Fabric client mod for Minecraft Java 1.21.11.

- Press **R** to toggle aim assist.
- Automatically turns toward the nearest-to-crosshair player head within range.
- Range is configurable in `config/aim-bot.properties` (1–256 blocks; default 32).
- Requires Fabric Loader, Fabric API, and Java 21.

## Build

From this directory run:

```sh
gradle build
```

The mod jar is written to `build/libs/aim-bot-1.0.0.jar`.
