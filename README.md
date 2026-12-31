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

**Sensitive to motion or flashing effects?** Screen shake, trails, and chromatic aberration each have their own on/off switch, and every preset's strength can be lowered.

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

Open **Mods → SensoryFX → Config** in-game, or edit the files in your instance's `config` folder and restart the game:

| File | What it controls |
| --- | --- |
| `sensoryfx-client.json5` | On/off switches for screen shake, trails, and chromatic aberration |
| `sensoryfx/screen_shake-client.json5` | Strength, speed, range, duration, and fades for each shake, plus fall shake |
| `sensoryfx/entity_trails-client.json5` | Width, length, colors, and minimum speed for each trail |
| `sensoryfx/chromatic_aberration-client.json5` | Strength, range, duration, and fades for each pulse |

Presets are listed by sound or entity ID (such as `minecraft:entity.generic.explode` or `minecraft:arrow`), so you can remove the ones you don't want or add your own, including sounds and entities from other mods.

To turn on fall shake, set `strength` under `fallShake` in `screen_shake-client.json5` to a value above 0.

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
