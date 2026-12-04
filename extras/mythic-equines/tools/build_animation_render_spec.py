"""Build per-sample Blender geometry scenes for temporary animation review."""
import json, sys, hashlib
from pathlib import Path
import build_models as bm
ROOT=Path(__file__).resolve().parents[1]
src=Path(sys.argv[1]); views=["front","left","right","rear","top","bottom","isometric_front","isometric_rear"]
scenes=[]; renders=[]
sequence_manifest=json.loads((ROOT/"validation/temporary_animations/ANIMATION_SEQUENCE_MANIFEST.json").read_text(encoding="utf-8"))
declared_sequences=set(sequence_manifest.get("sequences",{}))
for seqfile in sorted((ROOT/"validation/temporary_animations").glob("*.json")):
    if seqfile.stem not in declared_sequences:
        continue
    seq=json.loads(seqfile.read_text(encoding="utf-8")); model="pegasus_medium" if seq["sequence"].startswith("pegasus") else "unicorn_small"
    source="MediumHorseGeometry.java" if model=="pegasus_medium" else "SmallHorseGeometry.java"
    bones,cubes=bm.parse_icy_geometry(src/bm.JAVA_DIR/source)
    if model=="pegasus_medium":
        # Keep the animation renders aligned with the active exported geometry:
        # the 2 px mirrored root spread is the reviewed mounted-armor clearance.
        bm.add_wings(bones, structural_scale=0.25, root_spread=2.0)
        bm.shift_inner_feathers_outward(bones, 4.5)
    else: bm.add_horn(bones,model)
    cubes=bm.all_cubes(bones)
    for frame in seq["frames"]:
        transformed=bm.transform_cubes(bones,cubes,frame["bone_rotations"])
        dy=frame.get("visual_offset_y",0)
        cube_rows=[]
        for c,verts in transformed:
            cube_rows.append({"name":c.name,"bone":c.bone,"vertices":[[round(v[0],5),round(v[1]+dy,5),round(v[2],5)] for v in verts],"faces":[list(x) for x in bm.FACE_INDEXES],"material":"original" if c.source=="original" else "mythic"})
        pose=f"{seq['sequence']}__{frame['time_ms']:05d}ms"
        scenes.append({"model":seq["sequence"],"pose":pose,"views":views,"cubes":cube_rows})
        for view in views: renders.append({"sequence":seq['sequence'],"time_seconds":frame['time_seconds'],"time_ms":frame['time_ms'],"camera":view,"path_relative":f"renders/{seq['sequence']}/{pose}/{view}.png"})
for row in renders:
    model="pegasus_medium" if row["sequence"].startswith("pegasus") else "unicorn_small"
    row["resolution_px"]="1920x1080"
    row["geometry_sha256"]=hashlib.sha256((ROOT/"local_development/models"/model/(model+".geo.json")).read_bytes()).hexdigest()
    row["path_absolute"]=str((ROOT/row["path_relative"]).resolve())
out={"save_blend_scenes":False,"scenes":scenes}
(ROOT/"validation/animation_render_spec.json").write_text(json.dumps(out,separators=(",",":")),encoding="utf-8")
(ROOT/"reports/visual/ANIMATION_RENDER_MANIFEST.json").write_text(json.dumps({"render_count":len(renders),"sample_interval_seconds":.05,"method":"Blender 4.5.4 Workbench studio orthographic render","renders":renders},indent=2),encoding="utf-8")
print(json.dumps({"scenes":len(scenes),"renders":len(renders),"spec_bytes":(ROOT/"validation/animation_render_spec.json").stat().st_size}))
