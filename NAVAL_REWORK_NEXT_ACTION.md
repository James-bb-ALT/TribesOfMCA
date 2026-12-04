# NAVAL_REWORK_NEXT_ACTION.md — Next Action Pointer

- **Current Stage:** Step 2 — Build automated geometry & clearance validator (`culturalships/tools/geometry_validator.py`) + verify baseline failure detection on existing `.bbmodel` files, then verify exact Small Ships `ShipRenderer` transform & Mojmap `VillagerModel` mapping.
- **Immediate Command/Edit:** Read `ShipRenderer` / `VillagerModel` metadata, implement `geometry_validator.py`, run baseline validation report into `validation/naval_rework/geometry_reports/baseline_report.json`.
