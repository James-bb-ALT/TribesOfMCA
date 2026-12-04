"""Build the local visual review index from current render manifests."""
import html
import json
from pathlib import Path


ROOT = Path(__file__).resolve().parents[1]
OUT = ROOT / "reports/visual/INDEX.html"


def card(rel_path: str, caption: str) -> str:
    href = "../../" + html.escape(rel_path, quote=True)
    return (
        f'<figure><a href="{href}"><img src="{href}" loading="lazy" '
        f'alt="{html.escape(caption, quote=True)}"></a>'
        f'<figcaption>{html.escape(caption)}</figcaption></figure>'
    )


def section(title: str, cards: list[str]) -> str:
    return f'<section><h2>{html.escape(title)}</h2><main>{"".join(cards)}</main></section>'


def generate_index(root: Path = ROOT) -> Path:
    root = root.resolve()
    sections = []

    sheet_cards = []
    for path in sorted((root / "renders/contact_sheets").glob("[0-9][0-9]_*.png")):
        rel = path.relative_to(root).as_posix()
        sheet_cards.append(card(rel, path.stem.replace("_", " ")))
    sections.append(section("Contact sheets", sheet_cards))

    integration_path = root / "reports/visual/ICY_RENDERER_INTEGRATION.json"
    integration = json.loads(integration_path.read_text(encoding="utf-8")) if integration_path.exists() else {}
    game_cards = []
    for pattern in ("*v14.png", "*v15.png", "ICY_*_v16.png", "ICY_*_v17.png", "ICY_*_v18.png", "ICY_*_v21.png",
                    "ICY_CLEARANCE_*_v22.png", "ICY_CLEARANCE_*_v23.png", "ICY_GECKOLIB_FLAP_*_v24.png",
                    "ICY_GECKOLIB_FLAP_ACTIVE_*_v25.png",
                    "ICY_CLEARANCE_CANDIDATE3_*_v25.png", "ICY_MOUNTED_CLEARANCE_CANDIDATE3_COMPARISON.png",
                    "ICY_GECKOLIB_FLAP_KEYFRAME_*_v26.png",
                    "native_geckolib_mounted_rider_*.png",
                    "ICY_ARABIAN_CUSTOM_HORN_ONLY_*.png", "ICY_ARABIAN_CCHORN_PREFERRED_*.png"):
      for path in sorted((root / "renders/in_game").glob(pattern)):
        rel = path.relative_to(root).as_posix()
        caption = path.stem.replace("mythic_equines_harness_", "In-game harness / ").replace("_", " ")
        game_cards.append(card(rel, caption))
    if integration.get("limitation"):
        game_cards.insert(0, f'<p class="notice">{html.escape(integration["limitation"])}</p>')
    sections.append(section("Current in-game harness captures", game_cards))

    sweep_report = root / "reports/rigging/UPSTROKE_SWEEP_B_RIDER_CLEARANCE_SWEEP.json"
    if sweep_report.is_file():
        sweep = json.loads(sweep_report.read_text(encoding="utf-8"))
        rel = sweep.get("comparison_sheet")
        if rel and (root / rel).is_file():
            sections.append(section("Rider clearance pose tuning", [
                card(rel, "Upstroke sweep B | tuned static candidate versus original colliding pose"),
            ]))

    preview_manifest = root / "reports/visual/ANIMATION_PREVIEW_MANIFEST.json"
    preview_cards = []
    if preview_manifest.exists():
        for row in json.loads(preview_manifest.read_text(encoding="utf-8")).get("previews", []):
            if (root / row["file"]).is_file():
                preview_cards.append(card(row["file"], f'{row["sequence"]} — 50 ms samples — {row["source_frame_count"]} frames'))
    sections.append(section("Looping animation previews", preview_cards))

    individual = []
    for filename, selector, caption_factory in (
        ("RENDER_MANIFEST.json", None, lambda r: f'{r["model"]} — {r["pose"]} — {r["camera"]}'),
        ("ANIMATION_RENDER_MANIFEST.json", "renders", lambda r: f'{r["sequence"]} — {r.get("time_ms", 0)} ms — {r["camera"]}'),
        ("WING_CLOSEUP_RENDER_MANIFEST.json", None, lambda r: f'Pegasus {r["wing"]} wing — {r["pose"]} — {r["camera"]}'),
    ):
        path = root / "reports/visual" / filename
        if not path.exists():
            continue
        rows = json.loads(path.read_text(encoding="utf-8"))
        if selector:
            rows = rows.get(selector, [])
        for row in rows:
            rel = row["path_relative"]
            if (root / rel).is_file():
                individual.append(card(rel, caption_factory(row)))
    sections.append(section("Individual diagnostic renders", individual))

    grouped_manifest = root / "reports/visual/GROUPED_DEBUG_RENDER_MANIFEST.json"
    grouped_cards = []
    if grouped_manifest.is_file():
        for row in json.loads(grouped_manifest.read_text(encoding="utf-8")).get("renders", []):
            rel = row["path_relative"]
            if (root / rel).is_file():
                grouped_cards.append(card(rel, f'{row["model"]} — {row["pose"]} — {row["camera"]} — {row["resolution"][0]}×{row["resolution"][1]}'))
        if grouped_cards:
            grouped_cards.insert(0, '<p class="notice">Material groups use separated diagnostic colors; orange links and pivots appear in rig views. These are inspection renders tied to the source geometry hashes recorded in the manifest.</p>')
    sections.append(section("Grouped geometry and rig diagnostics", grouped_cards))

    trial_cards = []
    trial_report = root / "reports/geometry/HORN_RIDGE_TRIALS.json"
    if trial_report.is_file():
        trial_data = json.loads(trial_report.read_text(encoding="utf-8"))
        for trial in trial_data.get("trials", []):
            rel = trial.get("comparison_render")
            if rel and (root / rel).is_file():
                trial_cards.append(card(rel, f'{trial["id"]} — {trial["result"]}; {trial["visual_review"]}'))
            zoom = trial.get("zoom_render")
            if zoom and (root / zoom).is_file():
                trial_cards.append(card(zoom, f'{trial["id"]} — enlarged detail'))
        if trial_cards:
            trial_cards.insert(0, '<p class="notice">Rejected, non-promoted horn ridge trials. The production geometry remains unchanged.</p>')
    sections.append(section("Horn ridge trial review", trial_cards))

    shoulder_cards = []
    shoulder_report = root / "reports/geometry/SHOULDER_ROOT_TRIALS.json"
    if shoulder_report.is_file():
        shoulder_data = json.loads(shoulder_report.read_text(encoding="utf-8"))
        for field, caption in (("comparison_image", "Scapula cap width | 3 poses × 4 views × 3 variants"),
                               ("zoom_image", "Scapula cap width | enlarged open-pose detail")):
            rel = shoulder_data.get(field)
            if rel and (root / rel).is_file():
                shoulder_cards.append(card(rel, caption))
        if shoulder_cards:
            shoulder_cards.insert(0, '<p class="notice">Rejected, non-promoted shoulder root trials. Production geometry remains unchanged; visual improvement was not demonstrated.</p>')
    sections.append(section("Shoulder root trial review", shoulder_cards))

    mantle_cards = []
    mantle_report = root / "validation/SCAPULAR_MANTLE_TRIAL_BUILD.json"
    mantle_sheet = root / "renders/diagnostics/scapular_mantle_trials/scapular_mantle_comparison.jpg"
    if mantle_report.is_file() and mantle_sheet.is_file():
        mantle_cards.append(card(mantle_sheet.relative_to(root).as_posix(),
                                 "Scapular mantle | 3 poses × 3 views × 2 variants"))
        mantle_zoom = root / "renders/diagnostics/scapular_mantle_trials/scapular_mantle_zoom.jpg"
        if mantle_zoom.is_file():
            mantle_cards.append(card(mantle_zoom.relative_to(root).as_posix(),
                                     "Scapular mantle | enlarged shoulder-root detail"))
        mantle_cards.insert(0, '<p class="notice">Rejected, non-promoted feather mantle trial. It adds a visible shoulder plate without resolving the blocky root; production geometry remains unchanged.</p>')
    sections.append(section("Scapular mantle trial review", mantle_cards))

    source_rows = json.loads((root / "reports/visual/SOURCE_BODY_RENDER_MANIFEST.json").read_text(encoding="utf-8"))
    source_cards = [card(r["path_relative"], f'{r["model"]} — source body — {r["camera"]}')
                    for r in source_rows if (root / r["path_relative"]).is_file()]
    sections.append(section("Icy source body comparison", source_cards))

    doc = """<!doctype html>
<html lang="en"><head><meta charset="utf-8"><meta name="viewport" content="width=device-width,initial-scale=1">
<title>Mythic Equines — visual review</title><style>
body{font:16px system-ui;background:#efeee9;color:#20282c;margin:2rem}h1{margin-bottom:.35rem}
p.lead{max-width:1000px;line-height:1.5}nav{display:flex;flex-wrap:wrap;gap:.8rem;margin:1rem 0 2rem}
nav a{color:#155d67}section{margin:2.2rem 0}h2{border-bottom:1px solid #aab0b4;padding-bottom:.4rem}
main{display:grid;grid-template-columns:repeat(auto-fit,minmax(300px,1fr));gap:1rem}
figure{margin:0;background:white;padding:.6rem;border-radius:.5rem}img{display:block;width:100%;height:auto}
figcaption{padding:.5rem .15rem .1rem;line-height:1.4}.notice{grid-column:1/-1;background:#fff4d6;padding:1rem;border-left:4px solid #c8972b;line-height:1.5}
</style></head><body><h1>Mythic Equines — visual review</h1>
<p class="lead">Local diagnostic renders and isolated Forge/GeckoLib captures. The unicorn turntable covers 24 angles at 15-degree increments. v22 samples six poses from four views with a confirmed mounted rider and real Icy tack; v23 compares two upstroke sweeps; v24 is the historical 17-frame native GeckoLib flap on an earlier geometry hash; v25 compares 32 in-game frames of an unpromoted local-feather clearance candidate; v26 captures the native GeckoLib flap on the current Pegasus geometry at 50 ms intervals. The latest in-game captures pair that temporary native clip with a mounted rider and five vanilla armor finishes, with synchronized OBB evidence. The horn captures compare custom-only rendering with the native C&C item-preferred state on an Icy Arabian wearing copper armor. Diagnostic ModelPart overlays and static projections do not prove production renderer attachment or full 3D equipment clearance. Composite geometry includes Icy body assets and is not redistributable.</p>
<nav><a href="#contact-sheets">Contact sheets</a><a href="#game">In-game harness</a><a href="#previews">GIF previews</a><a href="#individual">Individual renders</a><a href="#grouped-debug">Grouped debug</a><a href="#horn-trials">Horn ridge trials</a><a href="#shoulder-trials">Shoulder root trials</a><a href="#source">Source bodies</a></nav>
""" + "\n".join(
        s.replace("<section>", f'<section id="{anchor}">', 1)
        for s, anchor in zip(sections, ("contact-sheets", "game", "previews", "individual", "grouped-debug", "horn-trials", "shoulder-trials", "source"))
    ) + "\n</body></html>\n"
    OUT.write_text(doc, encoding="utf-8")
    return OUT


if __name__ == "__main__":
    print(generate_index())
