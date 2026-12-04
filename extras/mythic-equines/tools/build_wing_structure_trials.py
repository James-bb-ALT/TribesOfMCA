#!/usr/bin/env python3
"""Render current vs tapered structural wing cuboids without changing production files."""
from __future__ import annotations
import argparse, json
from pathlib import Path
import build_models as bm

ROOT = Path(__file__).resolve().parents[1]

def mesh(src: Path):
    bones, _ = bm.parse_icy_geometry(src/bm.JAVA_DIR/"MediumHorseGeometry.java")
    bm.add_wings(bones)
    return bones, bm.all_cubes(bones)

def taper_trial(bones, cubes):
    targets = {"upper_arm", "forearm", "wrist_blade"}
    removed = [c for c in cubes if any(c.name.endswith("_"+target) for target in targets)]
    cubes = [c for c in cubes if c not in removed]
    for c in removed:
        side = "l" if c.name.startswith("wing_l_") else "r"
        # Preserve the original span, but step the cross-section down toward
        # the wingtip. Adjacent bands overlap by 1/8 unit to avoid cracks.
        boundaries = [0, c.size[0]*.34, c.size[0]*.68, c.size[0]]
        factors = [(1.0,1.0),(.72,.72),(.48,.50)]
        overlap = .125
        for i,((a,b),(fy,fz)) in enumerate(zip(zip(boundaries,boundaries[1:]),factors),1):
            lo = max(0,a-overlap if i>1 else a)
            hi = min(c.size[0],b+overlap if i<3 else b)
            width = round((hi-lo)*16)/16
            height = round(c.size[1]*fy*16)/16
            depth = round(c.size[2]*fz*16)/16
            origin_x = c.origin[0]+lo if side == "l" else c.origin[0]+c.size[0]-hi
            origin_y = c.origin[1]+(c.size[1]-height)/2
            origin_z = c.origin[2]+(c.size[2]-depth)/2
            cubes.append(bm.add_cube(bones,f"{c.name}_taper_{i}",c.bone,
                [origin_x,origin_y,origin_z],[width,height,depth],c.pivot,source="original_addition"))
    return cubes

def scene(model, side, pose, bones, cubes):
    transformed = bm.transform_cubes(bones,cubes,pose)
    rows=[]
    for c,vertices in transformed:
        if c.bone.startswith(f"wing_{side}_"):
            rows.append({"vertices":[[round(float(v),5) for v in p] for p in vertices],
                         "faces":bm.FACE_INDEXES,"material":"mythic"})
    return {"model":model,"pose":"fully_open","views":["top","side","isometric_front_left"],"cubes":rows}

def main():
    ap=argparse.ArgumentParser()
    ap.add_argument("--icy-source",type=Path,required=True)
    ap.add_argument("--output",type=Path,default=ROOT/"validation"/"wing_structure_trials.json")
    args=ap.parse_args()
    base_bones,base_cubes=mesh(args.icy_source)
    alt_bones,alt_cubes=mesh(args.icy_source)
    alt_cubes=taper_trial(alt_bones,alt_cubes)
    pose={}
    rows=[]
    for variant,bones,cubes in (("current",base_bones,base_cubes),("tapered",alt_bones,alt_cubes)):
        for side in ("l","r"):
            rows.append(scene(f"{variant}_wing_{side}",side,pose,bones,cubes))
    args.output.parent.mkdir(parents=True,exist_ok=True)
    args.output.write_text(json.dumps({"scenes":rows,"save_blend_scenes":False},indent=2),encoding="utf-8")
    print(json.dumps({"scenes":len(rows),"views_per_scene":3,"renders":len(rows)*3,"trial":"tapered structural tips split along the 27-unit span; feather/bone placements unchanged"}))

if __name__=="__main__": main()
