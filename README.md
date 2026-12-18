# Synth Hitbox

A client-side Fabric mod project for Minecraft Java Edition 26.3.

## Planned features

- Adjustable cyan outlines for other players' hitboxes.
- Search/highlight for selected blocks in chunks already loaded by the client.
- Individual quality-of-life visual toggles.
- Configurable item visual scaling.
- Optional removal of block-break particles.
- Persistent configuration.

## Important limitations

This is a client-side visual mod. Enlarging a displayed hitbox does not enlarge the server's authoritative hitbox or guarantee extra reach/hit registration. Block search only works with block data already available to the client; it does not reveal hidden or unloaded blocks and does not bypass server protections.

## Build

The GitHub Actions workflow builds the mod with Java 25 and Gradle 9.7.1. The resulting JAR is uploaded as a workflow artifact.

**Status:** project scaffold and configuration defaults only. The gameplay/rendering features and in-game settings screen are not implemented yet.

