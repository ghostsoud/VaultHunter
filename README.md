# VaultHunter

Client-side Minecraft Forge 1.21.11 prototype.

- Right Shift opens the loot-target selector.
- Selectable target items and a dark purple GUI.
- Detects a vanilla Vault under the crosshair.

Important: the selector is informational only. Vanilla Vault loot is determined by the server; this client mod cannot force a selected reward. It does not automate clicks or alter server packets.

## Build
Requires JDK 21. Run `gradle build`; the JAR is written to `build/libs/`.

Target: Forge 1.21.11-61.2.6.
