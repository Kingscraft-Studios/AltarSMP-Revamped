# AltarSMP: Full Experience

> **Season 1 + Season 2. One plugin. One installation. One complete experience.**

A **premium Season 1 + Season 2 AltarSMP plugin** built to combine the full AltarSMP experience into a single installable package — custom mythics, abilities, equipment, altars, events, and external resource pack integration, all designed around one configuration.

**Current version:** `2.0-Pre-Release`  
**Status:** Active development. The plugin foundation and ability infrastructure are complete; mythic content is being implemented one weapon at a time.

---

## Features

- Premium Season 1 + Season 2 content in one plugin.
- Rewritten ability framework with registry, dispatcher, cooldowns, bossbars, and input handling.
- Ability-owned listeners that register automatically through the ability system.
- Persistent kill tracking and shared combat utilities.
- Mythic item registry for the wider AltarSMP weapon roster.
- Reusable dialog helper for Paper dialogs.
- Config-driven values with a typed config wrapper.
- bStats metrics.

---

## Resource Pack

AltarSMP is built around custom textures, 3D models, and sounds for its mythics and content.

> **Resource packs are not available for the community yet.**

Pack delivery is planned for a future release. Custom assets are created by **[Doomwen](https://modrinth.com/user/Doomwen)** and remain the property of their respective creator.

---

## Progress

Legend: ✅ Done · 🚧 In Dev · ⏳ Left

| Area | Status | Notes |
|------|:------:|-------|
| Plugin foundation | ✅ | Lifecycle, config wrapper, storage, commands, metrics |
| Ability framework | ✅ | Registry, dispatcher, cooldowns, bossbars, input handling |
| Mythic item registry | ✅ | Custom stacks and PDC IDs for the wider mythic roster |
| First mythic migrated | ✅ | Knightfall actives, passives, progression, and paths |
| Remaining mythics | 🚧 | Other mythic abilities and passives are being implemented |
| Advanced systems | ⏳ | Altars, events, optional hooks, resource pack delivery |

**Important:** Only the **Knightfall** mythic's abilities are complete right now. Knightfall is one of the wider mythic roster, not the entire plugin. The rest of the mythics are in development.

---

## Commands

| Command | Permission | Description |
|---------|-----------|-------------|
| `/setkills <knightfall \| ancientblade \| bloodlust> <Player> <amount>` | `altarsmp.setkills` | Set a player's kill count for a tracker. |
| `/knightfall path` | `altarsmp.knightfall` | Choose Density V or Breach IV for the held Knightfall mace. |

---

## Requirements

| Component | Version |
|-----------|---------|
| Server | Paper 26.3+ or compatible fork |
| Java | 25 required to build |
| Maven | 3.9+ |

`WorldEdit` and `WorldGuard` are optional and not required for the currently implemented systems.

---

## Installation

1. Build the plugin or download a released jar.
2. Place `AltarSMP-2.0-Pre-Release.jar` in the server's `plugins/` directory.
3. Restart the server.
4. Adjust generated values in `plugins/AltarSMP/config.yml` as needed.

---

## Building from source

```bash
mvn clean package
```

The shaded jar is produced at:

```text
target/AltarSMP-2.0-Pre-Release.jar
```

---

## Notes

- This is a **Season 1 + Season 2 AltarSMP remake**.
- Knightfall is currently the only mythic with completed abilities; the remaining mythics are in development.
- `config.yml` contains many values for future systems. Some of those values are currently no-ops until their systems are implemented.
- Custom textures, models, and audio assets remain the property of their respective creators.

Community releases are available on:

- [Modrinth](https://modrinth.com/plugin/altarsmp-full-experience)
- [CurseForge](https://www.curseforge.com/minecraft/bukkit-plugins/altarsmp-full)
