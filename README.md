# Treasure Villages (Omar)

Fabric mod prototype for Minecraft 1.21.11.

## Current prototype

- Defines a separate plains-village-style jigsaw structure ID.
- Defines a separate random-spread structure set for newly generated chunks.
- Previously generated chunks are not retroactively modified.
- Includes a draft treasure-cache loot table resource for future custom buildings.

## Not implemented yet

- The structure currently reuses vanilla plains-village pieces; it does not yet contain original buildings.
- The draft treasure-cache loot table is not attached to any generated chest.
- Hidden rooms, underground caches, custom chest placement, and additional biome styles still need to be built.
- In-game generation and spacing have not yet been verified.

## Build

GitHub Actions builds with Java 21 and Gradle 9.2.0. A successful build verifies compilation and resource packaging only; it does not prove the structure works in-game.
