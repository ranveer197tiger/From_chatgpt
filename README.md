# Alive Client

A standalone Fabric client-side project for Minecraft **1.21.11**.

## Build
- Java 21
- Gradle
- Fabric Loom
- Package: `com.alivemc.client`

Run `./gradlew build`. The mod JAR is generated in `build/libs/`.

## Current scope
This repository is separate from the existing `alive_client` repository. It contains client-side quality-of-life, visual, HUD, and performance features. It does not implement combat automation, aim assistance, anti-cheat evasion, or disruptive server manipulation.

## Controls
- Right Shift: open/close ClickGUI

## License
All rights reserved unless a license is added by the project owner.


Build workflow: GitHub Actions runs on every push and uploads the compiled JAR as the `alive-client` artifact when the build succeeds.
