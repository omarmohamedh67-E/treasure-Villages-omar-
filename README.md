# Treasure Villages (Omar)

Fabric mod prototype for Minecraft 1.21.11.

## Implemented

- Adds a separate plains-village-style jigsaw structure and its own random-spread placement set.
- Uses new-chunk world generation only; already generated terrain is not retroactively modified.
- Adds a custom treasure-cache loot table at `treasure_villages_omar:chests/treasure_cache` with emeralds, iron, gold, bread, and rare bonus loot.

## Important limitation

The structure currently reuses vanilla plains-village pieces as a temporary layout. The custom loot table is prepared but is **not yet attached to a generated chest**, so treasure chests, original buildings, hidden rooms, and underground caches are not implemented yet.

## Build

GitHub Actions builds the mod with Java 21 and Gradle 9.2.0. A successful build confirms compilation and resource packaging; it does not replace in-game testing.

## Next work

- Create original village building templates and connect them to the jigsaw pool.
- Place treasure chests that use the custom loot table.
- Add hidden rooms, underground caches, and additional biome styles.
- Test generation and spacing in Minecraft 1.21.11.
