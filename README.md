# Soul Reaper — Forge 1.20.1

Features
- Soul Reaper sword/scythe item (12 attack damage total: 8 base + Netherite tier bonus 4)
- Right-click dash: up to 8 blocks, blocked by solid walls
- 20-tick (1 second) item cooldown
- 150 maximum player health and a purple custom HUD bar
- Soul/portal dash particles

## Build
1. Install Java 17.
2. Install a JDK and Gradle 8.x, or open this folder in IntelliJ IDEA with the Gradle plugin.
3. Run `gradle genIntellijRuns` (optional), then `gradle build`.
4. Copy `build/libs/soulreaper-1.0.0.jar` into `.minecraft/mods`.
5. Launch Minecraft 1.20.1 with Forge 47.2.0 or a compatible 47.x build.

## Controls
Hold the Soul Reaper and right-click to dash in the direction you are facing.

The 150 HP value is the player's maximum health (not extra absorption hearts). Existing health is preserved on join where possible.

## 3D scythe model integration
The item model JSON now uses Forge's `forge:obj` loader and points to the converted OBJ/MTL pair.
The mesh is uniformly scaled and centered for Minecraft item display. The original MTL material assignments are preserved.
No external texture maps were supplied; the MTL diffuse colours are retained as material metadata. Rendering appearance depends on Forge OBJ material support and should be checked in-game.
