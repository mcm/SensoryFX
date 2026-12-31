# SensoryFX

A lightweight, client-only visual feedback mod for **Minecraft 26.1.2 (NeoForge)** adding configurable camera screen shake, entity motion trails, and chromatic aberration pulses.

## Features

- **Screen Shake**
  - Distance-attenuated 3D camera rotation, position offset, and FOV pulses with per-channel fade-in/fade-out easing curves.
  - Ships with 17 sound-triggered presets out of the box (explosions, thunder, heavy mace smashes, anvil drops/placements, Warden & Deep Dark audio cues, bosses, and End Portal activation) — customizable by sound registry ID.
  - Optional velocity-based fall shake (disabled by default; enable via config).
- **Entity Ribbon Trails**
  - Speed-gated 3D ribbon trails powered by ShatterLib across 17 configured vanilla entities (projectiles, elemental fireballs, wind charges, experience orbs, eyes of ender, allays, vexes, phantoms) — extensible to any entity ID.
  - Dynamic adapters inherit tipped-arrow colors, splash/lingering potion colors, firework star colors, and XP orb tier scaling.
- **Chromatic Aberration**
  - Sound-triggered RGB-split post-processing pulses across 12 presets (explosions, thunder, Warden attacks, boss events, End Portal).
- **In-Game Configuration**
  - Open **Mods → SensoryFX → Config** directly in-game to toggle modules or tune any preset, or edit the JSON5 config files under `config/sensoryfx/`.

## Requirements

- **Minecraft:** `26.1.2`
- **Mod Loader:** NeoForge `26.1.2.130+`
- **Dependency:** [ShatterLib](https://modrinth.com/mod/shatterlib) `0.7.0.2+26.1.2` or newer
- **Side:** Client-only (not required on servers)

## Building from Source

Requires **JDK 25** and **Gradle 9**:

```bash
gradle build
```

The built mod JAR is output to `build/libs/sensoryfx-neoforge-<version>.jar`.

## License

[MIT](LICENSE)
