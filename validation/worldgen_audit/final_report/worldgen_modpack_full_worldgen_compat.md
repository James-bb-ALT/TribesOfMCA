# Worldgen Provider Audit Report: `modpack_full_worldgen_compat`

| Seed | Wall Clock (s) | Located Settlements | Pirates Census Share | Nav Reachable |
| ---: | ---: | ---: | --- | --- |
| 713 | 663.81 | 2 | 273/441 (61.9%) | 0/4 |
| 2024 | 693.38 | 3 | 225/441 (51.0%) | 0/9 |

## Deep `.mca` Settlements Audited (`seed=713`)

- `maya_seed713_-96_172` (`maya`): biome=`minecraft:bamboo_jungle`, pieces=15, cut=0, maxFound=0, compatBlocks=13
- `guarani_seed713_37_527` (`guarani`): biome=`minecraft:plains`, pieces=14, cut=0, maxFound=1, compatBlocks=36

## Observed Biomes & Cave Anomalies in 441-Region Census

- **Seed 713 cave biomes selecting surface cultures:** `{'haudenosaunee': ['terralith:cave/andesite_caves', 'terralith:cave/fungal_caves'], 'hausa': ['terralith:cave/mantle_caves', 'yungscavebiomes:lost_caves']}`
- **Seed 2024 cave biomes selecting surface cultures:** `{'guarani': ['minecraft:lush_caves'], 'haudenosaunee': ['terralith:cave/deep_caves', 'terralith:cave/infested_caves'], 'hausa': ['terralith:cave/mantle_caves', 'yungscavebiomes:lost_caves'], 'maya': ['terralith:cave/andesite_caves']}`
