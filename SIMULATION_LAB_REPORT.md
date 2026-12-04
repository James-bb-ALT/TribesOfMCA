# TRIBES — LIVING WORLD SIMULATION LAB REPORT

Generated: 2026-11-29  
Baseline Reference: [SIMULATION_BASELINE.json](SIMULATION_BASELINE.json)

## 1. Executive Summary
- **All 10 headless Simulation Lab scenarios passed with `0` fatal/error invariant violations** across 120 to 1,000 simulated Minecraft days (2,880,000 to 24,000,000 ticks).
- **Critical Scaling Bottleneck Found & Fixed via Simulation Lab:** On the initial `SIMULATION_BASELINE.json` (365 days, 12 settlements, before Living World hooks) and the first 1,000-day x 25-settlement run, accumulating completed work orders and delivered requests caused `p95` step latency to reach `153.142 ms` (baseline 365d) and stall 1,000-day multi-settlement runs. Adding periodic `workOrders.pruneCompletedOlderThan(nowTick, 48000L)` and `requests.pruneTerminalOlderThan(nowTick, 48000L)` reduced `peaceful_growth` (365d, 12 settlements, with full Living World systems enabled) **`p95` step latency from `153.142 ms` down to `9.893 ms`** (`>15x` speedup) and enabled the full **1,000-day x 25-settlement** `long_term_civilization` scenario to complete in ~22s total (`avgStepMs = 7.81`, `p95StepMs = 14.26`).

## 2. Multi-Scenario Matrix Results

| Scenario | Days | Settlements | Violations (Fatal/Err) | Avg Step (ms) | p95 Step (ms) | Final Pop | Open Bridges | Completed Migrations | Events Dispatched | Deterministic Digest |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---|
| `peaceful_growth` *(post-pruning)* | 365 | 12 | 0 | 5.62 | 9.89 | 1,020 | 2 | 6 | 23,890 | `871d05d5f6130be5` |
| `resource_scarcity` | 150 | 8 | 0 | 18.51 | 33.25 | 71 | 2 | 1 | 6,342 | `44f277e8460af235` |
| `regional_trade` | 200 | 8 | 0 | 21.88 | 33.48 | 612 | 2 | 6 | 8,990 | `02b5e95d77079393` |
| `hostile_frontier` | 180 | 8 | 0 | 19.20 | 30.54 | 108 | 2 | 3 | 7,963 | `404173b365eb32bc` |
| `maritime_world` | 180 | 8 | 0 | 20.87 | 30.14 | 685 | 3 | 7 | 8,185 | `37f2730bef73608d` |
| `mass_migration` | 365 | 8 | 0 | 30.30 | 64.81 | 598 | 2 | 23 | 14,583 | `1e3689c0ff8da521` |
| `collapse_and_recovery` | 365 | 8 | 0 | 34.70 | 87.36 | 52 | 2 | 3 | 14,094 | `6911efed3282b4bd` |
| `optional_dependencies` | 120 | 6 | 0 | 12.05 | 15.47 | 344 | 2 | 8 | 4,114 | `c285ac308b58d74c` |
| `river_bridge_caravan` | 180 | 6 | 0 | 17.29 | 23.54 | 460 | 5 | 20 | 6,065 | `ceb8dc817f15e830` |
| `long_term_civilization` *(post-pruning)* | 1000 | 25 | 0 | 7.81 | 14.26 | 2,226 | 0 | 4 | 134,173 | `926e05a41138190b` |

*(Per-run artifacts including `metrics.csv`, `population.csv`, `economy.csv`, `caravans.csv`, `migrations.csv`, `events.jsonl`, `summary.json`, `replay.json`, `final-state.json`, and self-contained `report.html` SVG charts are stored under `build/simulation-lab/<scenario>_seed<seed>/`.)*

## 3. Dedicated Forge 1.20.1-47.4.28 Server Integration Lab Matrix
- **Profile A (`baseline_no_optional`: TribesOfMCA + MCA 7.7.1 + Architectury):**
  - Clean exit `0`, zero dependency crashes.
  - `TransportCaps[icy=false, astikor=false, smallships=false, caps=2] | settlements=2 | chronicle=6 | bridges=0 | reserves=4`.
- **Profile B (`full_icy_astikor_smallships`: + CulturalShips + Icy's Better Horses 2.1.8 + GeckoLib 4.8.5 + AstikorCarts Redux 1.2.5 + Small Ships 2.0.2):**
  - Clean exit `0`, zero Mixin/classloader conflicts from Tribes/CulturalShips.
  - `TransportCaps[icy=true, astikor=true, smallships=true, caps=8] | settlements=2 | chronicle=6 | bridges=0 | reserves=4`.
