"""Regenerate named visual review sheets from current manifests and renders."""
import hashlib
import json
from pathlib import Path
from PIL import Image, ImageDraw, ImageFont

ROOT = Path(__file__).resolve().parents[1]
OUT = ROOT / "renders/contact_sheets"
OUT.mkdir(parents=True, exist_ok=True)
FONT = ImageFont.load_default()
BG = (28, 31, 36)

def sheet(name, title, entries, cols=4, cell=(480, 320)):
    gap, header = 12, 42
    rows = (len(entries) + cols - 1) // cols
    canvas = Image.new("RGB", (gap + cols*(cell[0]+gap), header + gap + rows*(cell[1]+34+gap)), BG)
    draw = ImageDraw.Draw(canvas)
    draw.text((gap, 12), title, fill="white", font=FONT)
    for i, (path, label) in enumerate(entries):
        x = gap + (i % cols)*(cell[0]+gap)
        y = header + gap + (i // cols)*(cell[1]+34+gap)
        try:
            im = Image.open(path).convert("RGB")
            im.thumbnail(cell, Image.Resampling.LANCZOS)
            canvas.paste(im, (x+(cell[0]-im.width)//2, y+(cell[1]-im.height)//2))
        except (OSError, ValueError):
            draw.rectangle((x, y, x+cell[0], y+cell[1]), fill=(75, 34, 34))
            label += " [MISSING]"
        draw.text((x, y+cell[1]+5), label, fill=(230, 232, 236), font=FONT)
    canvas.save(OUT / name)

static = json.loads((ROOT/"reports/visual/RENDER_MANIFEST.json").read_text(encoding="utf-8"))
def static_entries(model, pose, views):
    rows = {(r["camera"]): ROOT/r["path_relative"] for r in static if r["model"]==model and r["pose"]==pose}
    return [(rows[v], v) for v in views if v in rows]

angles = ["front", "left", "right", "rear", "top", "bottom", "isometric_front_left", "isometric_front_right", "isometric_rear_left", "isometric_rear_right", "isometric_elevated", "isometric_lower"]
sheet("02_unicorn_all_angles.png", "Unicorn | bind pose | current geometry", static_entries("unicorn_small", "bind", angles))
horn_root = ROOT / "renders/diagnostics/horn_detail_integrated/unicorn_horn_integrated_head/bind"
sheet("03_unicorn_horn_details.png", "Integrated horn and head | close orthographic views | current geometry",
      [(horn_root/"isometric_front_left.png", "Horn root attachment | integrated head, 3/4"),
       (horn_root/"side.png", "Horn profile | left"),
       (horn_root/"right.png", "Horn profile | right"),
       (horn_root/"front.png", "Horn frontal alignment"),
       (horn_root/"top.png", "Horn root and head | top")], cols=3, cell=(480, 320))
sheet("04_pegasus_folded_all_angles.png", "Pegasus | folded pose | current geometry", static_entries("pegasus_medium", "folded", angles))
sheet("05_pegasus_open_all_angles.png", "Pegasus | fully open | current geometry", static_entries("pegasus_medium", "fully_open", angles))
sheet("06_pegasus_wing_anatomy.png", "Pegasus wing anatomy | top, bottom and oblique views", static_entries("pegasus_medium", "fully_open", ["top", "bottom", "left", "right", "isometric_front_left", "isometric_front_right", "isometric_rear_left", "isometric_rear_right"]))

source = json.loads((ROOT/"reports/visual/SOURCE_BODY_RENDER_MANIFEST.json").read_text(encoding="utf-8"))
entries=[]
for model in ("source_arabian", "source_andalusian"):
    for view in ("front", "left", "right", "rear", "top", "isometric_front_left"):
        row=next((x for x in source if x["model"]==model and x["camera"]==view), None)
        if row: entries.append((ROOT/row["path_relative"], f"{model} / {view}"))
sheet("01_original_horses.png", "Source Java body meshes | no horn or wings added", entries)

rig_entries=[]
for pose, views in (("fully_open", ["isometric_front_left", "isometric_front_right", "top", "bottom"]), ("folded", ["isometric_front_left", "isometric_front_right", "top", "bottom"])):
    for view in views:
        rig_entries.append((ROOT/f"renders/diagnostics/rig_overlay/pegasus_medium/{pose}/{view}.png", f"{pose} / {view} / orange = bones"))
sheet("07_pegasus_wing_rigging.png", "Rig pivots and hierarchy overlay | orange bones", rig_entries, cols=4)

animation = json.loads((ROOT/"reports/visual/ANIMATION_RENDER_MANIFEST.json").read_text(encoding="utf-8"))["renders"]
sequences = ["pegasus_unfold", "pegasus_fold", "pegasus_flap", "pegasus_takeoff", "pegasus_glide", "pegasus_brake", "pegasus_dive", "pegasus_bank_left", "pegasus_bank_right", "pegasus_land", "unicorn_alert", "unicorn_charge_prepare", "unicorn_charge_run", "unicorn_charge_recover"]
for n, seq in enumerate(sequences, 8):
    frames={}
    for row in animation:
        if row["sequence"]==seq and row["camera"]=="isometric_front":
            frames[row["time_ms"]]=ROOT/row["path_relative"]
    if not frames:
        continue
    times=sorted(frames)
    picks=sorted(set(times[round(i*(len(times)-1)/min(7,len(times)-1))] for i in range(min(8,len(times))))) if len(times)>1 else times
    sheet(f"{n:02d}_{seq}_sequence.png", f"{seq} | sampled timeline | 50 ms source frames", [(frames[t], f"{t} ms") for t in picks], cols=4, cell=(480, 320))

# Keep the names and sequence order required by the Phase 01 handoff stable.
# Earlier versions numbered these in a different order, which made the required
# 08 flap sheet point at an unfold sequence despite the correct renders existing.
required_sequences = {
    "08_pegasus_flap_sequence.png": ("pegasus_flap", "Pegasus flap"),
    "09_pegasus_unfold_sequence.png": ("pegasus_unfold", "Pegasus unfold"),
    "10_pegasus_takeoff_sequence.png": ("pegasus_takeoff", "Pegasus takeoff"),
    "11_pegasus_glide_sequence.png": ("pegasus_glide", "Pegasus glide"),
    "12_pegasus_dive_sequence.png": ("pegasus_dive", "Pegasus dive"),
    "13_pegasus_landing_sequence.png": ("pegasus_land", "Pegasus landing"),
    "14_unicorn_pose_sequence.png": ("unicorn_alert", "Unicorn alert pose"),
}
for filename, (sequence, title) in required_sequences.items():
    frames = {row["time_ms"]: ROOT/row["path_relative"] for row in animation
              if row["sequence"] == sequence and row["camera"] == "isometric_front"}
    if frames:
        times = sorted(frames)
        picks = sorted(set(times[round(i*(len(times)-1)/min(7, len(times)-1))]
                           for i in range(min(8, len(times))))) if len(times) > 1 else times
        sheet(filename, f"{title} | sampled timeline | 50 ms source frames",
              [(frames[t], f"{t} ms") for t in picks], cols=4, cell=(480, 320))

# In-game harness evidence; all labels preserve the scope of the test.
game=ROOT/"renders/in_game"
sheet("15_equipment_compatibility.png",
      "In-game Icy renderer | real tack and mounted rider; multiple views, clearance partial",
      [(game/"ICY_REAL_TACK_TICK_300_v21.png", "Icy saddle + iron barding | tick 300"),
       (game/"ICY_REAL_TACK_TICK_500_v21.png", "Icy saddle + diamond barding | tick 500"),
       (game/"ICY_MOUNTED_ANDALUSIAN_REAR_TICK_820_v21.png", "Mounted Andalusian | rear | tick 820"),
       (game/"ICY_MOUNTED_ANDALUSIAN_REAR_TICK_840_v21.png", "Mounted Andalusian | rear | tick 840"),
       (game/"ICY_MOUNTED_ANDALUSIAN_SIDE_TICK_860_v21.png", "Mounted Andalusian | side | tick 860"),
       (game/"ICY_MOUNTED_ANDALUSIAN_ELEVATED_TICK_870_v21.png", "Mounted Andalusian | elevated | tick 870"),
       (game/"ICY_MOUNTED_ANDALUSIAN_OPPOSITE_SIDE_TICK_880_v21.png", "Mounted Andalusian | opposite side | tick 880")],
      cols=3, cell=(480, 320))
mounted_clearance_path = ROOT / "reports/rigging/PHASE01_CURRENT_MOUNTED_CLEARANCE_20261204.json"
if mounted_clearance_path.is_file():
    mounted_clearance = json.loads(mounted_clearance_path.read_text(encoding="utf-8"))
    mounted_entries = [(ROOT / row["path_relative"], f"{row['pose']} / {row['angle']} / tick {row['tick']}")
                       for row in mounted_clearance.get("captures", [])]
    if mounted_entries:
        sheet("17_current_mounted_clearance_32_views.png",
              "Current Pegasus wing geometry | Icy mounted rider + diamond armor | 8 poses × 4 angles | Forge 1.20.1",
              mounted_entries, cols=4, cell=(480, 320))
dynamic_flap = ROOT / "renders/in_game/obb_rider_clearance/candidate4_5_flap"
dynamic_frames = [(dynamic_flap / f"pegasus_white__flap__rear__{ms}.png", f"{ms} ms | live Forge rider/wing overlay")
                   for ms in (0, 500, 1000)]
sheet("25_pegasus_flap_rider_clearance.png",
      "Temporary Pegasus flap | actual mounted Icy Andalusian | rider OBB zero-hit rerun",
      dynamic_frames, cols=3, cell=(480, 320))
armor_report_path = ROOT / "reports/rigging/RIDER_DIAMOND_ARMOR_ALL_POSES_CURRENT_GEOMETRY.json"
if armor_report_path.is_file():
    armor_report = json.loads(armor_report_path.read_text(encoding="utf-8"))
    armor_entries = [(Path(row["screenshot"]), f"{row['pose']} / {row['angle']}")
                     for row in armor_report.get("captures", [])]
    active_geometry_hash = hashlib.sha256((ROOT/"local_development/models/pegasus_medium/pegasus_medium.geo.json").read_bytes()).hexdigest()
    armor_geometry_hash = armor_report.get("geometry", {}).get("sha256", "")
    armor_revision = "current" if armor_geometry_hash.lower() == active_geometry_hash.lower() else "historical"
    sheet(f"36_{armor_revision}_geometry_diamond_armor_all_poses.png",
          f"{armor_revision.title()} geometry hash | mounted rider in diamond armor | 8 poses × 4 views",
          armor_entries, cols=4, cell=(480, 320))
for sheet_id, material, report_name, label in (
        (37, "leather", "RIDER_LEATHER_ARMOR_ALL_POSES_CURRENT_GEOMETRY.json", "leather"),
        (38, "iron", "RIDER_IRON_ARMOR_ALL_POSES_CURRENT_GEOMETRY.json", "iron"),
        (39, "golden", "RIDER_GOLD_ARMOR_ALL_POSES_CURRENT_GEOMETRY.json", "gold"),
        (40, "netherite", "RIDER_NETHERITE_ARMOR_ALL_POSES_CURRENT_GEOMETRY.json", "netherite")):
    material_report_path = ROOT / "reports/rigging" / report_name
    if material_report_path.is_file():
        material_report = json.loads(material_report_path.read_text(encoding="utf-8"))
        material_entries = [(Path(row["screenshot"]), f"{row['pose']} / {row['angle']}")
                            for row in material_report.get("captures", [])]
        if material_entries:
            material_geometry_hash = material_report.get("geometry", {}).get("sha256", "")
            material_revision = "current" if material_geometry_hash.lower() == active_geometry_hash.lower() else "historical"
            sheet(f"{sheet_id:02d}_{material_revision}_geometry_{material}_armor_all_poses.png",
                  f"{material_revision.title()} geometry hash | mounted rider in {label} armor | 8 poses × 4 views",
                  material_entries, cols=4, cell=(480, 320))
native_report_path = ROOT / "reports/rigging/NATIVE_GECKOLIB_RIDER_CLEARANCE_NETHERITE_CURRENT_GEOMETRY.json"
if native_report_path.is_file():
    native_report = json.loads(native_report_path.read_text(encoding="utf-8"))
    native_entries = [(ROOT / row["path"], f"Native GeckoLib flap | {row['frame']}/16 | netherite rider")
                      for row in native_report.get("visual_captures", [])]
    if native_entries:
        sheet("41_native_geckolib_mounted_rider_clearance.png",
              "Native GeckoLib wing flap | mounted netherite rider | synchronized Forge captures",
              native_entries, cols=3, cell=(480, 320))
horn_render_root = ROOT / "renders/diagnostics/horn_detail_integrated/unicorn_horn_integrated_head/bind"
horn_spec = json.loads((ROOT/"validation/horn_detail_render_spec.json").read_text(encoding="utf-8"))
horn_source = ROOT / horn_spec["source_geometry"]
horn_renders = []
for camera in ("front", "side", "right", "top", "isometric_front_left"):
    path = horn_render_root / (camera + ".png")
    if not path.is_file():
        continue
    with Image.open(path) as im:
        resolution = f"{im.width}x{im.height}"
    horn_renders.append({"model":"unicorn_small", "pose":"bind", "time_ms":0,
                         "camera":camera, "resolution_px":resolution,
                         "method":"Blender 4.5.4 Workbench orthographic render; integrated head, horn, ears, muzzle, mane and neck subset framed from current generated geometry",
                         "geometry_path_relative":horn_spec["source_geometry"],
                         "geometry_sha256":horn_spec["source_geometry_sha256"],
                         "path_absolute":str(path.resolve()), "path_relative":path.relative_to(ROOT).as_posix(),
                         "sha256":hashlib.sha256(path.read_bytes()).hexdigest()})
(ROOT/"reports/visual/HORN_DETAIL_RENDER_MANIFEST.json").write_text(
    json.dumps({"model":"unicorn_small", "pose":"bind", "status":"PASS" if len(horn_renders)==5 else "PARTIAL",
                "cuboids_included":len(horn_spec["scenes"][0]["cubes"]), "renders":horn_renders,
                "visual_review":"Rendered images were opened and visually inspected. The horn is attached over the head bone; stepped spiral bands remain visibly cuboid and require later art-direction review."}, indent=2, ensure_ascii=False)+"\n", encoding="utf-8")
integration_path = ROOT / "reports/visual/ICY_RENDERER_INTEGRATION.json"
integration = json.loads(integration_path.read_text(encoding="utf-8")) if integration_path.exists() else {}
inputs = []
for filename in ("ICY_REAL_TACK_TICK_300_v21.png", "ICY_REAL_TACK_TICK_500_v21.png",
                 "ICY_MOUNTED_ANDALUSIAN_REAR_TICK_820_v21.png", "ICY_MOUNTED_ANDALUSIAN_REAR_TICK_840_v21.png",
                 "ICY_MOUNTED_ANDALUSIAN_SIDE_TICK_860_v21.png", "ICY_MOUNTED_ANDALUSIAN_ELEVATED_TICK_870_v21.png",
                 "ICY_MOUNTED_ANDALUSIAN_OPPOSITE_SIDE_TICK_880_v21.png"):
    path = ROOT / "renders/in_game" / filename
    if path.is_file():
        inputs.append({"path_relative": path.relative_to(ROOT).as_posix(),
                       "sha256": hashlib.sha256(path.read_bytes()).hexdigest()})
sheets = []
for path in sorted(OUT.glob("[0-9][0-9]_*.png")):
    with Image.open(path) as im:
        sheets.append({"file": path.name, "path_relative": path.relative_to(ROOT).as_posix(),
                       "resolution_px": f"{im.width}x{im.height}", "file_bytes": path.stat().st_size,
                       "sha256": hashlib.sha256(path.read_bytes()).hexdigest()})
manifest = {"generated_by": "tools/build_contact_sheets.py", "required_sheet_count": 16,
            "generated_sheet_count": len(sheets), "sheets": sheets,
            "equipment_context": {"geometry_sha256": integration.get("current_geometry_sha256"),
                                  "source_screenshots": inputs,
                                  "limitation": "v21 applies the corrected folded pose and uses real Icy saddle/armor and confirmed mounted-rider state from rear, side, elevated and opposite-side views. The wings drape along the flank below the rider boot in these static projections; all-pose geometric clearance is not certified."}}
(ROOT / "reports/visual/CONTACT_SHEET_MANIFEST.json").write_text(
    json.dumps(manifest, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")
print(json.dumps({"named_sheets": len(sheets), "animation_sequences": len(sequences),
                  "manifest": str(ROOT / "reports/visual/CONTACT_SHEET_MANIFEST.json"), "output": str(OUT)}))
