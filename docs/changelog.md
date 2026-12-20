# Changelog

[Back to README](../README.md)

### 1.0.0

Initial release for **Paper 26.3** and **Java 25**.

- **Admin & player shops** — infinite stock or a linked chest/barrel.
- **Item trades & money offers** — item trades, Vault buy/sell offers, and paid console-command services for admin shops.
- **Custom items** — keeps item names, lore, enchantments, and custom model data.
- **In-game editor** — sneak + right-click to manage offers and NPC appearance.
- **Java & Bedrock** — the vanilla villager trade screen for both Java and Bedrock players.
- **FancyHolograms** — optional floating shop labels.
- **Storage** — local `data/shops.yml` with optional MySQL snapshot storage.
- Automatic config/lang updates keep existing settings and add new options with a backup.

Security and reliability fixes included in 1.0.0:

- Commands run through `/execute as <player>` are checked against the real sender, never another player's identity or permissions.
- Shop NPCs can no longer be moved or duplicated with fishing rods or portals, and cancelled interactions are respected.
- The vanilla trade screen is locked to plugin sessions, so recipes or selections can never hand out items or money outside a paid trade.
- Hoppers, droppers and similar blocks can neither pull from nor push into a shop's storage chest.
- Chest lookup handles both halves of double chests of any container type, and shop IDs are no longer disclosed to players who cannot access the chest.
- Failed Vault deposits are logged or refunded instead of silently losing money; economy errors no longer break a transaction.
- Item names and lore cannot inject click/hover/insertion events into chat or other menus, and placeholder values are never expanded twice.
- Transaction log lines have control characters removed, editor callbacks re-check edit permission, and MySQL startup no longer fails on concurrent snapshot inserts.
