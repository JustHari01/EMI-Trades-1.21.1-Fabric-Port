# EMI Trades (UNOFFICIAL) — Fabric 1.21.1

A community-maintained Fabric port of [EMI Trades by Prismwork and Flamarine](https://github.com/Prismwork/EMITrades) for Minecraft 1.21.1. It adds villager and wandering trader offers to [EMI](https://modrinth.com/mod/emi).

## Features

- Browse villager and wandering trader offers from EMI's recipe viewer.
- See trade inputs, outputs, villager level requirements, and trade costs.
- Retains the original villager model and trade-card layout.

## Requirements

- Minecraft 1.21.1
- Fabric Loader
- Fabric API for 1.21.1
- EMI for Minecraft 1.21.1
- Java 21 or newer

## Build

Run `./gradlew build` on Linux/macOS or `gradlew.bat build` on Windows. The distributable JAR is written to `build/libs/`.

## Local test

The port was launched in a Minecraft 1.21.1 Fabric singleplayer test world with EMI 1.1.24. The Villager Trades category rendered normally, and EMI baked 3,601 recipes. A full playthrough of every trade variant has not been tested.

## Credits and license

This is an unofficial community port and is not affiliated with or endorsed by Prismwork or Flamarine. Upstream code and the original bundled icon are distributed under the MIT License; see [LICENSE](LICENSE) for the copyright notice and terms. Port changes are also under MIT. The 512x512 project-page icon in assets/project-icon.png is a nearest-neighbor resize of the original 128x128 upstream icon, used under MIT.

This 1.21.1 port was made with AI assistance.
