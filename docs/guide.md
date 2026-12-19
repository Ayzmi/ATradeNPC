# ATradeNPC guide

[Back to README](../README.md)

## Commands

| Command | Description |
|---|---|
| `/atrade create admin [type] [name]` | Admin shop (infinite stock) at your location |
| `/atrade create player [type] [name]` | Player shop. Look at the storage chest/barrel |
| `/atrade edit [id]` | Open the editor (or sneak + right-click the NPC) |
| `/atrade remove [id]` | Remove a shop |
| `/atrade rename <id> <name>` | Rename a shop |
| `/atrade movehere <id>` | Move the NPC to you |
| `/atrade center [id]` | Center the NPC on its block |
| `/atrade hologram link <id> <hologram>` | Link an existing FancyHolograms hologram |
| `/atrade hologram unlink <id>` | Unlink and keep the hologram |
| `/atrade hologram info <id>` | Show the linked hologram and availability |
| `/atrade list [player\|admin\|all]` | List shops |
| `/atrade tp <id>` | Teleport to a shop |
| `/atrade open <id> [player]` | Open a shop's trade screen (console / other plugins) |
| `/atrade reload` | Reload config and messages |

Aliases: `/atradenpc`, `/tradenpc`. Without an id, commands use the NPC you are looking at.

## Permissions

| Permission | Default | Description |
|---|---|---|
| `atradenpc.use` | everyone | Trade with shop NPCs |
| `atradenpc.create.player` | everyone | Create player shops |
| `atradenpc.create.admin` | op | Create and edit admin shops |
| `atradenpc.open` | op | `/atrade open` |
| `atradenpc.hologram` | op | Manage hologram links (also requires edit access to the shop) |
| `atradenpc.limit.<n>` | – | Max number of player shops |
| `atradenpc.limit.bypass` | op | No shop limit |
| `atradenpc.admin` | op | Edit/remove every shop, bypass chest protection, reload |

## Java & Bedrock trading

Java and Bedrock players both use the standard Minecraft villager trade screen.
No Bedrock plugin, form menu or extra configuration is needed. Click/select an
offer to trade once; where supported, shift-click buys/trades up to a stack or
sells as many matching items as possible. Stock, Vault balances, owner money,
tax and inventory space are validated by the same transaction service.

Money offers use a virtual ingredient (the configured `economy.money-item`) in
the trade screen. Some Bedrock clients may keep the Trade button disabled even
when the Vault balance is sufficient, so test money offers with your Geyser
setup. Item trades work without Vault.

## FancyHolograms

Install a FancyHolograms **2.x** release compatible with your Paper server (integration built against API **2.9.1**).
FancyHolograms is optional; shops and trades work without it. FancyNpcs is not required.

Create a hologram using FancyHolograms, then link it by name:

```text
/hologram create text toko_pedang
/hologram edit toko_pedang setline 1 <gold>Toko Pedang
/hologram edit toko_pedang addline <gray>Klik kanan untuk belanja
/atrade hologram link 1 toko_pedang
/atrade hologram info 1
```

- Linking places the hologram directly above the NPC (`holograms.link-height`, default 2.5 blocks above its feet). Run the same link command again to recenter an old or misplaced link; unlinking first is not required.
- Continue editing text, colors, background, scale, visibility and position through `/hologram edit <name> ...`.
- `/atrade movehere` and `/atrade center` move the linked hologram with the NPC, preserving its relative position and orientation. Manual hologram position edits become the new offset on the next NPC move.
- Links and offsets are saved in `data/shops.yml`. If FancyHolograms or the named hologram is temporarily unavailable during an NPC move, the pending position is applied when it becomes available again.
- One hologram can be linked to one shop. It must be persistent, in the same world when linking, and not linked to FancyNpcs.
- NPC entities have no vanilla custom name, so no extra label appears when targeting them. Display names above NPCs are managed only by FancyHolograms. Shop names are still stored and used in menus/commands. The old `holograms.hide-npc-name` setting is ignored, including existing `false` values.
- Unlinking or deleting an ATradeNPC shop **keeps** the hologram. Remove it separately with FancyHolograms if desired. To rename a hologram, unlink it and link its new name.
- Alias: `/atrade holo`. Linking requires `atradenpc.hologram` (op by default) or `atradenpc.admin`, plus permission to edit that shop.

FancyHolograms' own `linkwithnpc` command is for FancyNpcs; use `/atrade hologram link` for ATradeNPC.

## Files

- `config.yml`: NPC behaviour, entity types, economy, player shops, sounds
- `lang.yml`: every message and GUI text
- `data/shops.yml`: saved shops (items are stored as full binary item data)
- `data/transactions.log`: one line per transaction

### Updating

Just replace the jar. On startup (and on `/atrade reload`) new options from the updated `config.yml` and `lang.yml`
are added to your existing files with their default values and comments. Your own values are never changed.
Before a file is changed, a copy is saved in `plugins/ATradeNPC/backups/`.

### MySQL storage

Stop the server and back up the plugin folder and worlds first. Create an empty
MySQL database, set `storage.type: mysql`, and configure `storage.mysql.url`,
`username`, and `password`. Start the server.
The first startup imports the complete `data/shops.yml` snapshot only if the
MySQL snapshot is absent. IDs, owners, offers, item metadata and chest/world
references keep their original representation. The local file is retained and a
timestamped backup is made before import. An existing database takes precedence.
Connection or parsing failure prevents startup and saving instead of starting
with empty shops. Storage changes require a restart, not `/atrade reload`.

Use one server per database: this is persistence, not cross-server shop sharing.
Chest contents remain in Minecraft world files; Vault balances stay with your
economy plugin. Transaction logs remain local. Returning to YAML requires exporting
the current database payload to `data/shops.yml` while stopped; the old local file
is only the pre-migration copy. Do not switch back to it after new database trades.
The MySQL changes have not yet been built or integration-tested against a server.

## Building

Run `mvn clean package` with Java 25. The JAR is written to `target/`.
