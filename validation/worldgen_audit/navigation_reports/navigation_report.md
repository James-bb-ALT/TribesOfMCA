# Live Entity & Horse Navigation Report (Minecraft Forge 1.20.1)

- **Total measured routes (`NATURAL_GENERATION`):** `98` across 12 matrix runs (`6` configs x `2` seeds).
- **Reachable routes:** `0/98` (`0.0%`).
- **Entities tested:** `mca:male_villager` (`0/81`) and `minecraft:horse` (`0/17`).

## Breakdown by Route Type

| Route Type | Reachable | Total | Rate |
| --- | ---: | ---: | ---: |
| `bed_to_plaza` | 0 | 36 | 0.0% |
| `horse_plaza_to_gate` | 0 | 17 | 0.0% |
| `plaza_to_gate` | 0 | 17 | 0.0% |
| `plaza_to_port` | 0 | 1 | 0.0% |
| `plaza_to_workshop` | 0 | 27 | 0.0% |

## Breakdown by Civilization

| Civilization | Reachable | Total | Rate |
| --- | ---: | ---: | ---: |
| `guarani` | 0 | 6 | 0.0% |
| `haudenosaunee` | 0 | 13 | 0.0% |
| `maya` | 0 | 29 | 0.0% |
| `nordic` | 0 | 47 | 0.0% |
| `pirates` | 0 | 3 | 0.0% |

## Technical Causes Confirmed in Hybrid Audit
1. `HaudenosauneePathPiece:71`, `HausaPathPiece:71`, `MayaPathPiece:82`, `NordicPathPiece:74` pass `h.minY() + 2` as stair floor when `minY` sits 8-16 blocks below street surface, digging a 2-block-deep staircase trench in front of gates/doors.
2. Vertical cobble/stone plinths on sloped/terraced placements (`guarani_seed713_37_527`, `nordic_seed713_96_434`, `pirates_seed713_106_-120`) drop 4-6 blocks vertically without continuous steps or ramps.
3. `TreeConflictResolver` is skipped on settlements without it (leaving dense birch/jungle trees blocking streets) and leaves bamboo/river channels bisecting settlements (`nordic_seed713_96_434`).
