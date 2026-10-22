## 1.3.0-port.2 — Minecraft 1.21.1 Fabric

- Marked generated villager and wandering trader offers as synthetic EMI recipes so EMI 1.1.24 registers them correctly.
- Re-tested the mod in a clean Minecraft 1.21.1 singleplayer world.

## 1.3.0-port.1 — Minecraft 1.21.1 Fabric

- Ported the Fabric build to Minecraft 1.21.1 and Java 21.
- Preserved villager and wandering trader recipes, costs, level labels, tooltips, and the 3D villager model.
- Removed the upstream multi-loader publishing configuration from this port.

## Upstream 1.20.4 changes

* Updated to 1.20.4
* Dropped Forge support, added (specific) NeoForge support
* Some changes to the tipped arrow & enchanted thingy trades
  * Now the output slot shows the possible items as if it is a `ListEmiIngredient` instead of showing simply "random effects" or annoyingly listing the possible enchantments in text
