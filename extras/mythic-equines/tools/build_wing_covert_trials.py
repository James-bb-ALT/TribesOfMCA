#!/usr/bin/env python3
"""Create diagnostic wing meshes with lighter covert coverage; production untouched."""
from __future__ import annotations
import argparse, json
from pathlib import Path
import build_models as bm

ROOT = Path(__file__).resolve().parents[1]

def build(src: Path, label: str, width: float, length: float, thickness: float):
    original = list(bm.COVERTS)
    bm.COVERTS = [(x,y,z,round(w*width*16)/16,round(t*thickness*16)/16,
                   round(d*length*16)/16,angle)
                  for x,y,z,w,t,d,angle in original]
    try:
        bones,_ = bm.parse_icy_geometry(src/bm.JAVA_DIR/"MediumHorseGeometry.java")
        bm.add_wings(bones)
        cubes = bm.all_cubes(bones)
    finally:
        bm.COVERTS = original
    return label,bones,cubes

def scene(label: str, side: str, bones, cubes):
    transformed = bm.transform_cubes(bones,cubes,{})
    rows=[]
    for c,vertices in transformed:
        if c.bone.startswith(f"wing_{side}_"):
            rows.append({"vertices":[[round(float(v),5) for v in p] for p in vertices],
                         "faces":bm.FACE_INDEXES,"material":"mythic"})
    return {"model":f"{label}_wing_{side}","pose":"fully_open",
            "views":["top","bottom","side","isometric_front_left"],"cubes":rows}

def main():
    ap=argparse.ArgumentParser()
    ap.add_argument("--icy-source",type=Path,required=True)
    ap.add_argument("--output",type=Path,default=ROOT/"validation"/"wing_covert_trials.json")
    args=ap.parse_args()
    variants=[("current",1,1,1),("moderate",.82,.75,.78),("reduced",.70,.62,.68)]
    scenes=[]
    for label,w,l,t in variants:
        _,bones,cubes=build(args.icy_source,label,w,l,t)
        scenes.extend(scene(label,side,bones,cubes) for side in ("l","r"))
    args.output.parent.mkdir(parents=True,exist_ok=True)
    args.output.write_text(json.dumps({"save_blend_scenes":False,"scenes":scenes},separators=(",",":")),encoding="utf-8")
    print(json.dumps({"variants":[{"name":n,"covert_width_factor":w,"length_factor":l,"thickness_factor":t} for n,w,l,t in variants],"scenes":len(scenes),"renders":len(scenes)*4}))

if __name__=="__main__": main()
