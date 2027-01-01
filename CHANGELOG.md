# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/).
Add changes under an `## [Unreleased]` heading. The mod version comes from the git
tag, so to release, rename that heading to the new version (e.g. `## [1.0.1+26.1.2]`),
merge, then tag that commit with `v` plus the same version (e.g. `v1.0.1+26.1.2`).
The CurseForge publish workflow uses the matching section as the release changelog
and fails if there isn't one.

## [1.0.0+26.1.2]

### Added

- Initial release for Minecraft 26.1.2 (NeoForge): screen shake, entity ribbon trails, and chromatic aberration.
- Resource packs can change, add, or turn off individual shake, trail, and chromatic aberration presets.
- Config options for turning each effect on or off, scaling shake and chromatic aberration strength, and enabling fall shake.
