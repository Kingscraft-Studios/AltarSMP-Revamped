# Changelog

## v2.0-Pre-Release

> **Important Info:** Due to a DMCA takedown, AltarSMP is being remade from scratch. Updates will be released frequently until the plugin is fully finished.

This first pre-release focuses on rebuilding the plugin foundation, the shared ability framework, and the first fully migrated mythic.

### Added

- Premium Season 1 + Season 2 AltarSMP foundation.
- Centralized config wrapper and persistent YAML kill storage.
- Kill trackers for Knightfall, Bloodlust, and AncientBlade.
- `/setkills` command with validation and tab completion.
- Rewritten ability framework:
  - Ability registry
  - Ability dispatcher
  - Cooldown manager
  - Input handling
  - Ability-owned listener registration
  - Success-only bossbars
- Knightfall as the first fully migrated mythic:
  - Grappling Hook active ability
  - Hammer Throw active ability
  - Cloak passive
  - Speed II passive
  - Damage cap and mace cooldown
  - Kill credit for melee and hammer true-damage kills
  - Wind Burst I, Density V, and Breach IV progression
  - Per-mace path storage and path-change cooldown
  - Kill-based model and lore refresh
- `/knightfall path` command with a two-button dialog.
- Reusable Paper dialog helper.
- Centralized true-damage handling.
- Custom item registry with persistent item IDs for current mythic stacks and materials.
- bStats metrics.

### Changed

- Config reads routed through `AltarSMP.getInstance().getConfigManager()`.
- Bossbar system rewritten around a dedicated manager and per-ability hooks.
- Ability cooldowns now use `System.nanoTime()` with periodic pruning.
- Knightfall display and lore now update from the player's current kill count.
- Knightfall path data moved to the individual mace instead of the player.
- Binding swap is cancelled for registered ability items even when activation fails.
- Kill-storage warnings now only appear on actual file or directory failures.

### Fixed

- Knightfall not changing model or lore after `/setkills`.
- Hammer true-damage kills not consistently crediting the killer.
- Bossbars stacking or showing after failed activations.
- Duplicate listener registration through identity-based dedupe.
- Expired cooldown entries accumulating indefinitely.

### In Development

- Remaining mythic abilities and passives.
- Additional Season 1 and Season 2 systems.
- Altars, events, and ritual mechanics.
- Optional WorldGuard and LuckPerms integration.
- Recipe system polish.

### Planned

- Resource pack delivery for the community.
- Full mythic roster parity.
- Additional commands and quality-of-life features.
- Continued balancing and polish updates until the plugin is fully finished.
