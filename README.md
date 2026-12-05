# Economy

A Paper economy plugin for Minecraft built with Java 21, featuring SQLite persistence via HikariCP, physical item-based ATM transactions, a public `EconomyAPI`, `Vault` integration, and optional Discord logging.

## Features

- **SQLite Persistence & Connection Pooling**: Stores bank accounts, credits, and ATM coordinates in SQLite using `HikariCP` (WAL mode, transactional saves with rollback, and batch inserts).
- **Physical Currency & ATMs**: Players deposit and withdraw a configurable item currency (default: `deepslate_diamond_ore`) when standing near a registered ATM block (`lodestone` by default).
- **Player Transfers & Balances**: Supports `/pay`, `/balance`, and paginated interactive `/atm list` management.
- **Public API & Vault Provider**: Exposes `EconomyAPI` via Bukkit's `ServicesManager` and implements `Vault`'s `Economy` interface (`VaultEconomyProvider`).
- **Discord Integration**: Logs economy events via `JDA` and supports optional `DiscordSRV` account-linked direct messages.
- **Credit System *(Work in Progress)***: Data models, database schema, and initial service methods (`CreditEntry`, `CreditOffer`, `CreditService`) are in place; API endpoints and overdue processing are under active development.

## Architecture

- `api` — `EconomyAPI`, `EconomyAPIImpl`, and `VaultEconomyProvider`
- `model` — domain entities (`EconomyUser`, `ATM`, `CreditEntry`, `CreditOffer`, `TransactionResult`)
- `repositories` — repository interfaces and SQLite implementations (`DatabaseManager`, `SQLiteBankAccountRepository`, `SQLiteATMRepository`)
- `services` — business logic and integrations (`EconomyUserService`, `ATMService`, `CreditService`, `ConfigService`, `DiscordIntegrationService`)
- `commands` — command executors and shared `AtmTransactionCommand` base class
- `listeners` — asynchronous account initialization on player join (`AsyncPlayerJoinListener`)
- `utils` — inventory currency helpers (`InventoryUtils`)

## Requirements

- **Java**: 21 (required to run Gradle 8.8 and compile the plugin)
- **Server**: Paper `1.21.11`
- **Dependencies**: `Vault` (required), `DiscordSRV` (optional)

## Building

```bash
./gradlew build
```

> Make sure `JAVA_HOME` (or IntelliJ IDEA's Gradle JVM) points to **JDK 21**, as Gradle 8.8 does not support newer Java runtimes such as JDK 26.

## Configuration

Main options in `src/main/resources/config.yml`:

- `bot-token` / `channel-id` — Discord bot token and logging channel ID.
- `currency` / `currency-alias` — In-game currency material and display alias.
- `atm-block` / `atm-radius` — Block type used for ATMs and interaction radius in blocks.
- `bank-account-uuid` / `overdue-interest-multiplier` — Configuration for the upcoming credit system.

## Commands & Permissions

| Command | Aliases | Description | Permission | Default |
| --- | --- | --- | --- | --- |
| `/balance [player]` | `/bal` | Check your own or another player's balance | `economy.balance` / `economy.balance.others` | `true` / `op` |
| `/deposit <amount>` | `/dep` | Deposit currency items near an ATM | `economy.deposit` | `true` |
| `/withdraw <amount>` | `/wd` | Withdraw currency items near an ATM | `economy.withdraw` | `true` |
| `/pay <player> <amount> [comment]` | — | Transfer funds to another player | `economy.pay` | `true` |
| `/atm <create\|remove\|list\|help>` | — | Manage ATM locations | `economy.atm` | `op` |
| `/economyreload` | `/ecoreload`, `/ereload`, `/erd` | Reload plugin configuration | `economy.reload` | `op` |

## License

This project is licensed under the [MIT License](LICENSE).
