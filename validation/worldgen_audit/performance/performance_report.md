# Performance & Worldgen Stall Diagnostic Report

## 1. Critical Server Freeze Finding: `hausa_village` `/locate` & `findNearestMapStructure`
- Root cause: `hausa_village.json` sets `#tribesofmca:has_cultural_village` (`#minecraft:is_overworld`), disabling biome pruning in `ChunkGenerator.findNearestMapStructure`, while `HausaSettlement.findLotPlacement` tests up to 1,089 noise height/column queries per rejected candidate.

| Config | Seed | Anchor | Locate Ms | Found | Note |
| --- | ---: | --- | ---: | --- | --- |
| `vanilla_baseline_r16` | 713 | `(0,0)` | 485,823.8 | False | Archived pre-budget-cap run (findNearestMapStructure radius=16, 8.1 min server freeze) |
| `vanilla` | 713 | `(-512,3584)` | 209,451.9 | False | Live radius=3 single-locate stall |
| `vanilla` | 2024 | `(-512,-512)` | 19,707.3 | False | Live radius=3 single-locate stall |
| `vanilla` | 2024 | `(512,-512)` | 28,865.6 | False | Live radius=3 single-locate stall |
| `terralith` | 713 | `(512,-1536)` | 85,577.3 | False | Live radius=3 single-locate stall |
| `terralith` | 2024 | `(-512,-512)` | 100,602.1 | False | Live radius=3 single-locate stall |
| `tectonic` | 713 | `(512,4608)` | 39,953.9 | False | Live radius=3 single-locate stall |
| `tectonic` | 2024 | `(-512,-1536)` | 534,062.9 | False | Live radius=3 single-locate stall |
| `regions_unexplored` | 713 | `(-1536,3584)` | 92,558.9 | False | Live radius=3 single-locate stall |
| `regions_unexplored` | 2024 | `(512,-1536)` | 43,171.8 | False | Live radius=3 single-locate stall |
| `continents` | 713 | `(512,4608)` | 12,293.1 | False | Live radius=3 single-locate stall |
| `continents` | 713 | `(-2560,4608)` | 30,051.9 | False | Live radius=3 single-locate stall |
| `continents` | 2024 | `(-512,-512)` | 25,357.8 | False | Live radius=3 single-locate stall |
| `continents` | 2024 | `(-2560,-1536)` | 48,944.5 | False | Live radius=3 single-locate stall |
| `modpack_full_worldgen_compat` | 713 | `(2560,4608)` | 208,010.4 | False | Live radius=3 single-locate stall |
| `modpack_full_worldgen_compat` | 2024 | `(-512,-1536)` | 20,637.5 | False | Live radius=3 single-locate stall |

## 2. All 12 Natural Matrix Runs (Measured Wall Clock & Locate Timing)

| Run ID | Wall Clock (s) | Found | Attempts | Budget Capped | Max Locate (ms) | Slowest Culture | Hausa Max (ms) |
| --- | ---: | ---: | ---: | ---: | ---: | --- | ---: |
| `vanilla_seed713` | 394.66 | 5 | 31 | 2 | 209,451.9 | `hausa` | 209,451.9 |
| `vanilla_seed2024` | 317.56 | 5 | 29 | 2 | 63,579.1 | `pirates` | 28,865.6 |
| `terralith_seed713` | 291.64 | 2 | 30 | 2 | 85,577.3 | `hausa` | 85,577.3 |
| `terralith_seed2024` | 725.92 | 5 | 22 | 2 | 100,602.1 | `hausa` | 100,602.1 |
| `tectonic_seed713` | 611.59 | 5 | 10 | 6 | 159,630.6 | `pirates` | 39,953.9 |
| `tectonic_seed2024` | 986.81 | 2 | 12 | 6 | 534,062.9 | `hausa` | 534,062.9 |
| `regions_unexplored_seed713` | 234.70 | 3 | 32 | 2 | 92,558.9 | `hausa` | 92,558.9 |
| `regions_unexplored_seed2024` | 191.17 | 3 | 31 | 2 | 48,945.4 | `pirates` | 43,171.8 |
| `continents_seed713` | 151.42 | 2 | 30 | 2 | 32,737.4 | `pirates` | 30,051.9 |
| `continents_seed2024` | 260.11 | 3 | 36 | 2 | 48,944.5 | `hausa` | 48,944.5 |
| `modpack_full_worldgen_compat_seed713` | 663.81 | 2 | 12 | 6 | 208,010.4 | `hausa` | 208,010.4 |
| `modpack_full_worldgen_compat_seed2024` | 693.38 | 3 | 14 | 6 | 183,665.3 | `pirates` | 20,637.5 |

## 3. Simulation Benchmarks
- **Mass Procedural Simulation (Real Java Classes):** `720` settlements evaluated in `3907 ms` (`deterministic=True`).
- **Headless SimLab 60-Day Scenario (`peaceful_growth`, seed=202607):** `elapsedMs=2300.152`, `avgStepMs=21.513`, `p95StepMs=33.0517`, `totalViolations=0`, `finalPopulation=653`, `finalStructures=532`.
- **Natural Settlement Chunk-Gen (`N=15` on `seed=713`):** min `6,515.9 ms`, avg `17,245.2 ms`, max `40,255.4 ms`.
