# Treasure Villages (Omar)

Fabric mod prototype for Minecraft 1.21.11.

## Current implementation

- Registers a separate structure ID: `treasure_villages_omar:treasure_village`.
- Uses Minecraft's plains-village jigsaw start pool as a temporary placeholder.
- Places the structure through a random-spread structure set, separately from vanilla village placement.
- Existing generated chunks are not retroactively changed; the structure can only appear during new chunk generation.

## Build status

The initial Gradle build completed successfully on GitHub Actions and produced a JAR artifact. The latest workflow run is also checking the updated Gradle setup.

## Still planned

- Original village buildings and layouts.
- Hidden rooms and underground caches.
- Custom treasure chests and loot tables connected to those buildings.
- More village styles and biome support.
- In-game testing of structure placement and spacing.

This is an early technical prototype, not yet the finished treasure-village experience.
