# SensoryFX

Feel the explosion, not just hear it. SensoryFX is a client-side NeoForge mod that makes Minecraft's biggest moments hit harder, with camera shake, glowing motion trails, and color-splitting screen pulses.

## What is SensoryFX?

In vanilla Minecraft, a Warden's sonic boom and a creeper blast are mostly things you hear. **SensoryFX** adds a visual reaction to them: the camera shakes when something heavy lands nearby, projectiles and flying mobs draw ribbons of color through the air, and the picture briefly splits into red, green, and blue fringes when something powerful goes off.

It only changes what you see. It adds no blocks, items, or mobs, and does not alter damage, movement, or any other game mechanic.

## Features

### Screen Shake

The camera rotates, shifts, and pulses its field of view when certain sounds play. The closer you are to the source, the stronger the shake. 17 sounds trigger it by default:

* **Explosions and impacts:** explosions, dragon fireballs, heavy mace smashes, and anvils being placed or landing
* **World events:** thunder and an End Portal opening
* **Deep Dark:** the Warden's sonic boom, roar, heartbeat, emerging, and digging, plus sculk shriekers
* **Bosses:** the Ender Dragon's growl and death, the Wither spawning, and the Elder Guardian's curse

There is also an optional **fall shake** that builds as you fall faster and farther. It is off by default.

### Entity Trails

Moving entities leave a 3D ribbon behind them. 17 entities have trails by default:

* **Projectiles:** arrows, spectral arrows, tridents, firework rockets, and splash and lingering potions
* **Magic and boss attacks:** ghast and blaze fireballs, dragon fireballs, wither skulls, and player and Breeze wind charges
* **Orbs and flying mobs:** experience orbs, Eyes of Ender, Allays, Vexes, and Phantoms

Some trails match what made them. Tipped arrows and thrown potions use their potion's color, firework rockets cycle through the colors of their stars, and larger experience orbs leave wider trails.

### Chromatic Aberration

A short pulse splits the screen's colors apart, like light through a prism. 12 sounds trigger it by default: explosions, dragon fireballs, thunder, the Warden's sonic boom, roar, and heartbeat, sculk shriekers, the Ender Dragon's growl and death, the Wither spawning, the Elder Guardian's curse, and an End Portal opening.

## How This Affects Your Game

* **Fights carry more weight.** Boss encounters, explosions, and mace hits come with a physical-feeling jolt.
* **Projectiles are easier to follow.** Trails show where an arrow, trident, or fireball came from and where it is heading.
* **The Deep Dark is more tense.** You see and feel the Warden's heartbeat as well as hearing it.
* **It works in multiplayer.** Only your own client needs the mod, and other players are not affected.

**Sensitive to motion or flashing effects?** Screen shake, trails, and chromatic aberration each have their own on/off switch, and the overall strength of shake and chromatic aberration can be lowered in the config.

## Installation

1. Install NeoForge for Minecraft 26.1.2
2. Download SensoryFX and [ShatterLib](https://www.curseforge.com/minecraft/mc-mods/shatterbyte-lib)
3. Place both JAR files in your `mods` folder
4. Launch Minecraft

## Requirements

* Minecraft 26.1.2
* NeoForge 26.1.2.130 or later
* [ShatterLib](https://www.curseforge.com/minecraft/mc-mods/shatterbyte-lib) 0.7.0.2+26.1.2 or later
* Client only; not needed on servers

## Configuration

Open **Mods → SensoryFX → Config** in-game, or edit `config/sensoryfx-client.json5` in your instance folder and restart the game:

| Setting | What it controls |
| --- | --- |
| `enableScreenShake`, `enableEntityTrails`, `enableChromaticAberration` | On/off switch for each effect |
| `screenShakeStrength`, `chromaticAberrationStrength` | Strength of every shake or pulse, from 0 (none) to 2 (double) |
| `fallShake` | Fall shake; set its `strength` above 0 to turn it on |

## Custom Presets

Each shake, trail, and pulse is a small JSON file that a **resource pack** can change, add, or turn off. Press **F3+T** to reload after editing. Trail changes apply to entities that appear after the reload.

| Effect | File in the resource pack |
| --- | --- |
| Screen shake | `assets/<namespace>/sensoryfx/screen_shake/<sound>.json` |
| Chromatic aberration | `assets/<namespace>/sensoryfx/chromatic_aberration/<sound>.json` |
| Entity trails | `assets/<namespace>/sensoryfx/entity_trails/<entity>.json` |

The namespace and file name are the sound or entity ID, so `minecraft:entity.generic.explode` is `assets/minecraft/sensoryfx/screen_shake/entity.generic.explode.json`. Sounds and entities from other mods work the same way, using that mod's namespace.

For example, this gives snowballs a trail when saved as `assets/minecraft/sensoryfx/entity_trails/snowball.json`:

```json
{
  "width": 0.08,
  "segment_count": 8,
  "head_color": "#FFFFFFFF",
  "tail_color": "#44A0D8FF"
}
```

To turn off a default preset, use the same file name with:

```json
{ "enabled": false }
```

A file replaces the whole preset below it, and any field you leave out uses its default:

| Effect | Fields and defaults |
| --- | --- |
| Screen shake | `radius_scale` 1.0; `rotation_strength`, `position_strength`, `fov_strength` 0.1; `rotation_frequency`, `position_frequency`, `fov_frequency` 6.0; `duration_ticks` 12; `fade_in_ticks` 0; `fade_out_ticks` -1 |
| Chromatic aberration | `radius_scale` 1.0; `intensity` 0.03; `duration_ticks` 12; `fade_in_ticks` 0; `fade_out_ticks` -1 |
| Entity trails | `width` 0.09; `segment_count` 6; `speed_threshold` 0.02; `sample_interval` 1; `head_color` `#FFFFFFFF`; `tail_color` `#44FFFFFF`; `offset` [0, 0, 0]; `camera_pullback` 0.0; `velocity_lag` 0.2 |

Colors are `#AARRGGBB`, with opacity first. A `fade_out_ticks` of -1 fades out over the whole duration. The [built-in presets](https://github.com/mcm/SensoryFX/tree/main/src/main/resources/assets/minecraft/sensoryfx) are a good starting point to copy from.

## Development

Building from source requires JDK 25:

```bash
git clone https://github.com/mcm/SensoryFX.git
cd SensoryFX
./gradlew build
```

The mod JAR is written to `build/libs/`.

## License

SensoryFX is available under the [MIT License](https://github.com/mcm/SensoryFX/blob/main/LICENSE).

## Support

Please report bugs and request features on the [GitHub issue tracker](https://github.com/mcm/SensoryFX/issues).
