#!/usr/bin/env python3
"""Compare the specified feather taper with a more pronounced voxel tip taper."""
from __future__ import annotations
import argparse,json
from pathlib import Path
import build_models as bm

ROOT=Path(__file__).resolve().parents[1]

def make(src:Path, taper:bool):
    bones,_=bm.parse_icy_geometry(src/bm.JAVA_DIR/"MediumHorseGeometry.java")
    bm.add_wings(bones)
    cubes=bm.all_cubes(bones)
    if taper:
        for c in cubes:
            if not c.bone.startswith(("wing_l_primary_","wing_r_primary_","wing_l_secondary_","wing_r_secondary_")):
                continue
            if c.name.endswith("_seg_2"):
                old_w,old_t=c.size[0],c.size[1]
                c.size[0]=old_w*(0.78/0.84)
                c.origin[0]+=(old_w-c.size[0])/2
                c.size[1]=old_t*(0.86/0.90)
                c.origin[1]+=(old_t-c.size[1])/2
            elif c.name.endswith("_seg_3"):
                old_w,old_t=c.size[0],c.size[1]
                c.size[0]=old_w*(0.40/0.52)
                c.origin[0]+=(old_w-c.size[0])/2
                c.size[1]=old_t*(0.60/0.70)
                c.origin[1]+=(old_t-c.size[1])/2
    return bones,cubes

def build_scene(label,side,bones,cubes):
    pose={}
    transformed=bm.transform_cubes(bones,cubes,pose)
    rows=[]
    for c,vs in transformed:
        if c.bone.startswith(f"wing_{side}_"):
            rows.append({"vertices":[[round(float(v),5) for v in p] for p in vs],"faces":bm.FACE_INDEXES,"material":"mythic"})
    return {"model":f"{label}_wing_{side}","pose":"fully_open","views":["top","bottom","isometric_front_left","side"],"cubes":rows}

def main():
    p=argparse.ArgumentParser(); p.add_argument("--icy-source",type=Path,required=True); p.add_argument("--output",type=Path,default=ROOT/"validation"/"wing_feather_trials.json"); a=p.parse_args()
    base=make(a.icy_source,False); taper=make(a.icy_source,True)
    scenes=[]
    for label,(bones,cubes) in (("current",base),("tapered",taper)):
        for side in ("l","r"): scenes.append(build_scene(label,side,bones,cubes))
    a.output.parent.mkdir(parents=True,exist_ok=True); a.output.write_text(json.dumps({"scenes":scenes,"save_blend_scenes":False},indent=2),encoding="utf-8")
    print(json.dumps({"scenes":len(scenes),"renders":len(scenes)*4,"tip_variant":{"segment_2_width":0.78,"segment_3_width":0.40,"segment_3_thickness":0.60,"lengths":"unchanged"}}))

if __name__=="__main__": main()
