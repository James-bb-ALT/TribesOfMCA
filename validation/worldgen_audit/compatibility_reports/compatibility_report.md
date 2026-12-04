# Special Architectural & Mod Integration Compatibility Report

Every test explicitly separates `FLAT_CROSS_CHECK` / `NATURAL_MODPACK` verified in live Forge 1.20.1 from `BLOCKED` local mods.

| Integration | Templates | Scope | Status | Live BlockEntities / Functional Notes |
| --- | ---: | --- | --- | --- |
| `waystones` | 6 | `FLAT_CROSS_CHECK + NATURAL_MODPACK` | `PASS_WITH_DEFECTS` | waystones:mossy_waystone (x4+ in maya_seed713_-96_172, guarani_seed713_37_527; flat Haudenosaunee) |
| `bountiful` | 12 | `FLAT_CROSS_CHECK + NATURAL_MODPACK` | `PASS_WITH_DEFECTS` | bountiful:bountyboard (BE present in guarani_seed713_37_527, maya_seed713_-96_172, flat_crosscheck) |
| `farmersdelight_and_chefsdelight` | 12 | `FLAT_CROSS_CHECK + NATURAL_MODPACK` | `PASS_WITH_DEFECTS` | farmersdelight:stove (BE), farmersdelight:skillet (BE over stove), farmersdelight:cooking_pot, wild_onions |
| `friendsandfoes` | 12 | `FLAT_CROSS_CHECK + NATURAL_MODPACK` | `PASS_WITH_DEFECTS` | friendsandfoes:copper_button, friendsandfoes:oxidized_copper_button (guarani_seed713_37_527, maya_seed713_-96_172, flat Nordic workshop); beehives (inferred vanilla hive/nest in catalog_apiary) |
| `vampirism` | 18 | `STATIC_ONLY_AND_ISOLATED_NBT` | `BLOCKED_LIVE_MC_JAR_DISABLED` | BLOCKED in live MC (Vampirism-1.20.1-1.10.17.jar.disabled in local Modrinth profile); verified statically across 18 templates (hunter_residence, territorial_monument, cleansing_sanctuary) |
| `croptopia` | 12 | `STATIC_ONLY_AND_ISOLATED_NBT` | `BLOCKED_LIVE_MC_NO_JAR` | BLOCKED in live MC (no Croptopia JAR installed locally); verified statically across 12 templates (6x catalog_plantation + 6x catalog_orchard) |
| `mca_reborn` | 337 | `NATURAL_GENERATION` | `PASS_WITH_DEFECTS` | Beds observed across all 15 natural settlements (max 15 pieces/settlement); live mca:male_villager spawned in nav probes (0/81 reachable) |

## Live Natural Modpack Functional Blocks Observed (`modpack_full_worldgen_compat seed=713`)

- `farmersdelight:wild_onions`: `16` blocks (BlockEntity instances: `0`)
- `waystones:mossy_waystone`: `8` blocks (BlockEntity instances: `8`)
- `friendsandfoes:oxidized_copper_button`: `5` blocks (BlockEntity instances: `0`)
- `friendsandfoes:jungle_beehive`: `4` blocks (BlockEntity instances: `4`)
- `friendsandfoes:bamboo_beehive`: `4` blocks (BlockEntity instances: `4`)
- `bountiful:bountyboard`: `3` blocks (BlockEntity instances: `3`)
- `farmersdelight:wild_carrots`: `3` blocks (BlockEntity instances: `0`)
- `farmersdelight:stove`: `2` blocks (BlockEntity instances: `2`)
- `farmersdelight:skillet`: `2` blocks (BlockEntity instances: `2`)
- `friendsandfoes:copper_button`: `2` blocks (BlockEntity instances: `0`)
