#!/usr/bin/env python3
"""Compare slimmer structural wing rails without changing production geometry."""
from __future__ import annotations
import argparse,json
from pathlib import Path
import build_models as bm

ROOT=Path(__file__).resolve().parents[1]
STRUCTURAL=("scapula_cap","upper_arm","elbow_cover","forearm","wrist_blade")

def build(src:Path,label:str,scale:float):
    bones,_=bm.parse_icy_geometry(src/bm.JAVA_DIR/"MediumHorseGeometry.java")
    bm.add_wings(bones)
    if scale != 1:
        for bone in bones.values():
            for c in bone.cubes:
                if not any(c.name.endswith("_"+token) for token in STRUCTURAL):
                    continue
                for axis in (1,2):
                    old=c.size[axis]
                    c.size[axis]=round(old*scale*16)/16
                    c.origin[axis]+=(old-c.size[axis])/2
    return bones,bm.all_cubes(bones)

def make_scene(label:str,side:str,bones,cubes):
    transformed=bm.transform_cubes(bones,cubes,{})
    rows=[]
    for c,vs in transformed:
        if c.bone.startswith(f"wing_{side}_"):
            rows.append({"vertices":[[round(float(v),5) for v in p] for p in vs],
                         "faces":bm.FACE_INDEXES,"material":"mythic"})
    return {"model":f"{label}_wing_{side}","pose":"fully_open",
            "views":["top","side","isometric_front_left"],"cubes":rows}

def main():
    ap=argparse.ArgumentParser(); ap.add_argument("--icy-source",type=Path,required=True)
    ap.add_argument("--output",type=Path,default=ROOT/"validation"/"wing_structure_light_trials.json")
    args=ap.parse_args(); scenes=[]
    for label,scale in (("current",1),("slim",.68),("slimmer",.52)):
        bones,cubes=build(args.icy_source,label,scale)
        scenes.extend(make_scene(label,side,bones,cubes) for side in ("l","r"))
    args.output.parent.mkdir(parents=True,exist_ok=True)
    args.output.write_text(json.dumps({"save_blend_scenes":False,"scenes":scenes},separators=(",",":")),encoding="utf-8")
    print(json.dumps({"scenes":len(scenes),"renders":len(scenes)*3,"structural_yz_scales":[1,.68,.52],"changed":"diagnostic meshes only"}))

if __name__=="__main__": main()
