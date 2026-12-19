<p align="center">
  <img src="docs/assets/banner.png" alt="ATradeNPC — Your village. Your shops." width="100%">
</p>

<p align="center">
  NPC shops for Paper. Trade items, buy and sell with Vault, or offer paid commands.
</p>

<p align="center">
  <a href="https://github.com/Ayzmi/ATradeNPC/releases/latest">Download</a> ·
  <a href="docs/guide.md">Guide</a> ·
  <a href="docs/changelog.md">Changelog</a> ·
  <a href="https://github.com/Ayzmi/ATradeNPC/issues">Report a bug</a>
</p>

## Features

- **Admin & player shops** — infinite stock or a linked chest/barrel.
- **Items & money** — item trades, Vault buy/sell offers, and paid console commands.
- **Custom items** — keeps item names, lore, enchantments, and custom model data.
- **In-game editor** — sneak + right-click to manage offers and NPC appearance.
- **Java & Bedrock** — the vanilla villager trade screen for everyone.
- **FancyHolograms** — optional floating shop labels.

## Getting started

Requires **Paper 26.3** and **Java 25**. Money offers also need **Vault** and an economy plugin.

1. Download the JAR from [Releases](https://github.com/Ayzmi/ATradeNPC/releases/latest).
2. Put it in your server’s `plugins` folder and restart.
3. Create a shop:

```text
/atrade create admin
```

For a player shop, look at a chest or barrel and run `/atrade create player`.
Sneak + right-click the NPC to edit it; right-click to trade.

## Useful commands

| Command | Use |
| --- | --- |
| `/atrade edit [id]` | Open the shop editor |
| `/atrade list` | List shops |
| `/atrade movehere <id>` | Move a shop to you |
| `/atrade remove [id]` | Delete a shop |
| `/atrade reload` | Reload config and messages |

Players can trade and create player shops by default. Admin tools require OP or
`atradenpc.admin`. See the [guide](docs/guide.md) for all commands and permissions.

## Storage

Shops save locally in `data/shops.yml`. Config updates keep your existing settings.
Optional MySQL storage is included; read the [migration notes](docs/guide.md#mysql-storage) before switching.
