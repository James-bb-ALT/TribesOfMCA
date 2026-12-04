#!/usr/bin/env python3
"""Expand temporary validation keyframes to 0.05 s samples.

Angles are hypotheses for geometry review, not GeckoLib production animations.
"""
from __future__ import annotations
import argparse, json, math
from pathlib import Path
import build_models as bm

ROOT=Path(__file__).resolve().parents[1]

def mirror(v): return [v[0],-v[1],-v[2]]

def interp(a,b,t):
    if isinstance(a,(int,float)) and isinstance(b,(int,float)):
        return float(a)+(float(b)-float(a))*t
    return [interp(x,y,t) for x,y in zip(a,b)]

def value_at(keys,channel,t):
    vals=[(row["t"],row.get(channel,0.0)) for row in keys]
    if t<=vals[0][0]: return vals[0][1]
    for (ta,a),(tb,b) in zip(vals,vals[1:]):
        if t<=tb:
            return interp(a,b,(t-ta)/(tb-ta))
    return vals[-1][1]

def key(t,**channels): return {"t":t,**channels}

def specs():
    return {
      "pegasus_flap":{"duration":1.0,"keys":[
        # Start/end folded to clear rider/armor legs. Keep feathers at their
        # reviewed bind splay while the shoulder/elbow/wrist drive the flap.
        key(0,shoulder=[-5,8,-60],elbow=[0,0,-15],wrist=[5,0,-10]),
        key(.15,shoulder=[-5,6,-52],elbow=[0,0,-12],wrist=[5,0,-8]),
        key(.25,shoulder=[3,0,12],elbow=[-3,5,-5],wrist=[0,5,2]),
        key(.4,shoulder=[10,2,-35],elbow=[-5,10,-14],wrist=[-6,8,12]),
        key(.5,shoulder=[12,3,-48],elbow=[-5,10,-18],wrist=[-8,8,14]),
        key(.65,shoulder=[8,5,-32],elbow=[-2,4,-8],wrist=[-5,5,10]),
        key(.75,shoulder=[-4,8,-50],elbow=[0,0,-12],wrist=[5,0,-8]),
        key(.9,shoulder=[-5,8,-60],elbow=[0,0,-15],wrist=[5,0,-10]),
        key(1,shoulder=[-5,8,-60],elbow=[0,0,-15],wrist=[5,0,-10])]},
      "pegasus_unfold":{"duration":.85,"keys":[
        key(0,shoulder=[-5,8,-65],elbow=[0,0,-15],wrist=[5,0,-10]),
        key(.15,shoulder=[-5,6,-52],elbow=[0,0,-12],wrist=[5,0,-8]),
        key(.30,shoulder=[-3,4,-35],elbow=[0,0,-9],wrist=[0,0,-5]),
        key(.50,shoulder=[-2,2,-18],elbow=[0,0,-5],wrist=[0,0,-2]),
        key(.70,shoulder=[0,1,-8],elbow=[0,0,-3],wrist=[0,0,-2]),
        key(.85,shoulder=[0,0,0],elbow=[0,0,0],wrist=[0,0,0])] },
      "pegasus_fold":{"duration":1.05,"keys":[
        key(0,shoulder=[0,0,0],elbow=[0,0,0],wrist=[0,0,0]),
        key(.2,shoulder=[-2,2,-18],elbow=[0,0,-5],wrist=[0,0,-2]),
        key(.4,shoulder=[-3,4,-35],elbow=[0,0,-9],wrist=[0,0,-5]),
        key(.65,shoulder=[-5,6,-52],elbow=[0,0,-12],wrist=[5,0,-8]),
        key(.85,shoulder=[-5,8,-65],elbow=[0,0,-15],wrist=[5,0,-10]),
        key(1.05,shoulder=[-5,8,-65],elbow=[0,0,-15],wrist=[5,0,-10])]},
      "pegasus_takeoff":{"duration":1.5,"keys":[
        key(0,body_x=0,offset_y=0,shoulder_z=0,elbow_z=0),key(.2,body_x=-4,offset_y=-.75,shoulder_z=22,elbow_z=8),
        key(.4,body_x=12,offset_y=-.25,shoulder_z=58,elbow_z=20),key(.6,body_x=22,offset_y=.5,shoulder_z=35,elbow_z=10),
        key(.8,body_x=18,offset_y=.75,shoulder_z=-45,elbow_z=-18),key(1,body_x=12,offset_y=.25,shoulder_z=-15,elbow_z=-5),
        key(1.25,body_x=6,offset_y=0,shoulder_z=35,elbow_z=15),key(1.5,body_x=0,offset_y=0,shoulder_z=58,elbow_z=20)]},
      "pegasus_glide":{"duration":3.0,"keys":[
        key(0,shoulder=[-3,-8,10],elbow=[0,-3,3],wrist=[2,5,5]),key(.75,shoulder=[-2,7,12],elbow=[0,-2,4],wrist=[3,5,7]),
        key(1.5,shoulder=[-3,8,9],elbow=[0,-3,2],wrist=[1,5,4]),key(2.25,shoulder=[-4,9,11],elbow=[0,-4,3],wrist=[2,5,6]),
        key(3,shoulder=[-3,-8,10],elbow=[0,-3,3],wrist=[2,5,5])]},
      "pegasus_dive":{"duration":.6,"keys":[
        key(0,body_x=0,shoulder=[-3,-8,10],elbow=[0,-3,3],wrist=[2,5,5]),key(.2,body_x=-15,shoulder=[2,-18,5],elbow=[2,-5,0],wrist=[0,-8,5]),
        key(.4,body_x=-35,shoulder=[5,-32,0],elbow=[5,-10,-5],wrist=[0,-12,3]),key(.6,body_x=-45,shoulder=[8,-45,-5],elbow=[5,-15,-8],wrist=[0,-15,2])]},
      "pegasus_land":{"duration":1.6,"keys":[
        key(0,body_x=0,shoulder=[-3,-8,10],elbow=[0,-3,3],wrist=[2,5,5]),
        key(.2,body_x=8,shoulder=[-12,-10,32],elbow=[5,2,8],wrist=[5,3,8]),
        key(.4,body_x=20,shoulder=[-20,-12,45],elbow=[10,5,15],wrist=[15,8,10]),
        key(.6,body_x=15,shoulder=[-12,-5,5],elbow=[5,5,0],wrist=[8,4,0]),
        # Touchdown recovery ends in the already reviewed folded pose. Keep the
        # post-contact sweep within the initial shoulder envelope and prevent a
        # one-wing splay at the last landing sample.
        key(.8,body_x=5,shoulder=[-5,8,-18],elbow=[0,5,-8],wrist=[0,-3,-2]),
        key(1,body_x=0,shoulder=[-5,8,-35],elbow=[0,3,-10],wrist=[2,-2,-4]),
        key(1.3,body_x=0,shoulder=[-5,8,-55],elbow=[0,1,-13],wrist=[4,-1,-7]),
        key(1.6,body_x=0,shoulder=[-5,8,-65],elbow=[0,0,-15],wrist=[5,0,-10])]},
      "pegasus_brake":{"duration":.5,"keys":[key(0,shoulder=[-20,12,45],elbow=[10,5,15],wrist=[15,8,10]),key(.5,shoulder=[-20,12,45],elbow=[10,5,15],wrist=[15,8,10])]},
      "pegasus_bank_left":{"duration":.3,"keys":[key(0,body_x=0),key(.1,body_x=15),key(.2,body_x=30),key(.3,body_x=45)]},
      "pegasus_bank_right":{"duration":.3,"keys":[key(0,body_x=0),key(.1,body_x=-15),key(.2,body_x=-30),key(.3,body_x=-45)]},
      "unicorn_alert":{"duration":1.2,"keys":[key(0,neck_x=0,head_x=0,head_y=0),key(.3,neck_x=8,head_x=-4,head_y=-8),key(.6,neck_x=12,head_x=-6,head_y=8),key(.9,neck_x=6,head_x=-3,head_y=0),key(1.2,neck_x=0,head_x=0,head_y=0)]},
      "unicorn_charge_prepare":{"duration":.8,"keys":[key(0,neck_x=0,head_x=0,body_x=0),key(.2,neck_x=-10,head_x=-5,body_x=-2),key(.4,neck_x=-22,head_x=-12,body_x=-4),key(.6,neck_x=-30,head_x=-18,body_x=-5),key(.8,neck_x=-35,head_x=-22,body_x=-5)]},
      "unicorn_charge_run":{"duration":1.0,"keys":[
        key(0,neck_x=-35,head_x=-22,body_x=-5,front_left_leg_x=-35,front_right_leg_x=10,back_left_leg_x=20,back_right_leg_x=-25,tail2_x=6,offset_y=0),
        key(.125,neck_x=-34,head_x=-21,body_x=-4,front_left_leg_x=-10,front_right_leg_x=-35,back_left_leg_x=10,back_right_leg_x=30,tail2_x=2,offset_y=1.25),
        key(.25,neck_x=-35,head_x=-22,body_x=-5,front_left_leg_x=30,front_right_leg_x=-10,back_left_leg_x=-35,back_right_leg_x=20,tail2_x=-5,offset_y=1.75),
        key(.375,neck_x=-36,head_x=-23,body_x=-6,front_left_leg_x=10,front_right_leg_x=30,back_left_leg_x=20,back_right_leg_x=-35,tail2_x=-2,offset_y=.5),
        key(.5,neck_x=-35,head_x=-22,body_x=-5,front_left_leg_x=-35,front_right_leg_x=10,back_left_leg_x=20,back_right_leg_x=-25,tail2_x=6,offset_y=0),
        key(.625,neck_x=-34,head_x=-21,body_x=-4,front_left_leg_x=-10,front_right_leg_x=-35,back_left_leg_x=10,back_right_leg_x=30,tail2_x=2,offset_y=1.25),
        key(.75,neck_x=-35,head_x=-22,body_x=-5,front_left_leg_x=30,front_right_leg_x=-10,back_left_leg_x=-35,back_right_leg_x=20,tail2_x=-5,offset_y=1.75),
        key(.875,neck_x=-36,head_x=-23,body_x=-6,front_left_leg_x=10,front_right_leg_x=30,back_left_leg_x=20,back_right_leg_x=-35,tail2_x=-2,offset_y=.5),
        key(1.0,neck_x=-35,head_x=-22,body_x=-5,front_left_leg_x=-35,front_right_leg_x=10,back_left_leg_x=20,back_right_leg_x=-25,tail2_x=6,offset_y=0)]},
      "unicorn_charge_recover":{"duration":.65,"keys":[key(0,neck_x=-35,head_x=-22),key(.15,neck_x=-15,head_x=-10),key(.35,neck_x=8,head_x=5),key(.5,neck_x=3,head_x=2),key(.65,neck_x=0,head_x=0)]}
    }

def main():
    ap=argparse.ArgumentParser(); ap.add_argument("--icy-source",type=Path,required=True); args=ap.parse_args()
    src=args.icy_source
    models={}
    for name,file in (("unicorn_small","SmallHorseGeometry.java"),("pegasus_medium","MediumHorseGeometry.java")):
        bones,cubes=bm.parse_icy_geometry(src/bm.JAVA_DIR/file)
        if name=="unicorn_small": bm.add_horn(bones,name)
        else:
            bm.add_wings(bones, structural_scale=0.25, root_spread=3.0)
            bm.shift_inner_feathers_outward(bones, 4.5)
        models[name]=bones
    all_specs=specs(); out_dir=ROOT/"validation"/"temporary_animations"; out_dir.mkdir(parents=True,exist_ok=True)
    manifest={"sample_interval_seconds":.05,"status":"TEMPORARY_GEOMETRY_VALIDATION_ONLY","sequences":{}}
    peg=models["pegasus_medium"]; uni=models["unicorn_small"]
    fold=json.loads((ROOT/"validation/test_poses.json").read_text(encoding="utf-8"))["folded"]
    for name,sp in all_specs.items():
        is_peg=name.startswith("pegasus_"); bones=peg if is_peg else uni
        duration=sp["duration"]; keys=sp["keys"]; count=round(duration/.05)
        frames=[]
        for i in range(count+1):
            t=round(i*.05,5); channels={c:value_at(keys,c,t) for c in {k for row in keys for k in row if k!="t"}}
            rots={bn:list(b.rotation) for bn,b in bones.items()}
            if is_peg:
                shoulder=channels.get("shoulder")
                elbow=channels.get("elbow"); wrist=channels.get("wrist")
                if shoulder is None: shoulder=[0,0,channels.get("shoulder_z",0)]
                if elbow is None: elbow=[0,0,channels.get("elbow_z",0)]
                if wrist is None: wrist=[0,0,0]
                rots.update({"wing_l_shoulder":shoulder,"wing_l_elbow":elbow,"wing_l_wrist":wrist,
                    "wing_r_shoulder":mirror(shoulder),"wing_r_elbow":mirror(elbow),"wing_r_wrist":mirror(wrist)})
                body_x=channels.get("body_x",0); rots["body"]=[body_x,0,0]
                if name in ("pegasus_bank_left","pegasus_bank_right"):
                    rots["wing_l_shoulder"]=[-body_x*.2,0,0]
                    rots["wing_r_shoulder"]=[body_x*.2,0,0]
                    rots["head2"]=[-body_x*.3,0,0]
                # Angular feather flex and progressive primary amplitude.
                for bn,b in bones.items():
                    if "primary_" in bn:
                        idx=int(bn.rsplit("_",1)[-1]); amp=.45+.55*(idx-1)/7
                        rots[bn]=[b.rotation[0]+channels.get("primary_x",0)*amp,b.rotation[1],b.rotation[2]]
                    elif "secondary_" in bn:
                        rots[bn]=[b.rotation[0]+channels.get("secondary_x",0),b.rotation[1],b.rotation[2]]
                    elif "covert_" in bn:
                        rots[bn]=[b.rotation[0]+channels.get("covert_x",0),b.rotation[1],b.rotation[2]]
                if name in ("pegasus_unfold","pegasus_fold","pegasus_land"):
                    # Sequence feather order follows the specified staged opening.
                    opening=name=="pegasus_unfold"
                    ranges={"covert_":(.10,.55),"secondary_":(.20,.70),"primary_":(.30,.85)} if opening else {"primary_":(0,.55),"secondary_":(.15,.65),"covert_":(.30,.85)}
                    for bn,b in bones.items():
                        tag=next((s for s in ranges if s in bn),None)
                        if tag:
                            start,end=ranges[tag]
                            sample_t=t if name!="pegasus_land" else max(0,t-.6)
                            u=max(0,min(1,(sample_t-start)/(end-start)))
                            start_rot=fold.get(bn,b.rotation)
                            rots[bn]=interp(start_rot,b.rotation,u) if opening else interp(b.rotation,start_rot,u)
                visual_y=channels.get("offset_y",0)
            else:
                rots["body"]=[channels.get("body_x",0),0,0]
                rots["neck2"]=[channels.get("neck_x",0),0,0]
                rots["head2"]=[channels.get("head_x",0),channels.get("head_y",0),0]
                for bone, channel in (("front_left_leg","front_left_leg_x"),
                                      ("front_right_leg","front_right_leg_x"),
                                      ("back_left_leg","back_left_leg_x"),
                                      ("back_right_leg","back_right_leg_x"),
                                      ("tail2","tail2_x"), ("mane2","mane2_x"),
                                      ("mane3","mane3_x")):
                    if channel in channels:
                        rots[bone]=[channels[channel],0,0]
                visual_y=channels.get("offset_y",0)
            frames.append({"time_seconds":t,"time_ms":round(t*1000),"bone_rotations":rots,"visual_offset_y":visual_y})
        row={"sequence":name,"duration_seconds":duration,"sample_interval_seconds":.05,"frame_count":len(frames),
            "views_required":["front","left","right","rear","top","bottom","isometric_front","isometric_rear"],
            "status":"TEMPORARY_APPROXIMATION_NOT_ENGINE_VALIDATED","assumptions":"Linear interpolation; mirror side rotations; body visual Y is a render-only channel; verify local Euler composition in GeckoLib.","frames":frames}
        (out_dir/(name+".json")).write_text(json.dumps(row,indent=2),encoding="utf-8")
        manifest["sequences"][name]={"duration_seconds":duration,"frame_count":len(frames),"keyframe_count":len(keys),"views_required":8,"status":row["status"]}
    # Seven discrete bank poses, independently usable as static validation frames.
    banks=[]
    for degrees in (-45,-30,-15,0,15,30,45):
        rotations={bn:list(b.rotation) for bn,b in peg.items()}
        rotations["body"]=[degrees,0,0]; rotations["head2"]=[-degrees*.3,0,0]
        rotations["wing_l_shoulder"]=[-degrees*.2,0,0]; rotations["wing_r_shoulder"]=[degrees*.2,0,0]
        banks.append({"bank_degrees":degrees,"bone_rotations":rotations,"status":"TEMPORARY_APPROXIMATION_NOT_ENGINE_VALIDATED"})
    (out_dir/"pegasus_banks.json").write_text(json.dumps({"poses":banks},indent=2),encoding="utf-8")
    manifest["bank_pose_count"]=len(banks); manifest["total_sampled_frames"]=sum(v["frame_count"] for v in manifest["sequences"].values())+len(banks)
    (out_dir/"ANIMATION_SEQUENCE_MANIFEST.json").write_text(json.dumps(manifest,indent=2),encoding="utf-8")
    print(json.dumps(manifest["total_sampled_frames"]))

if __name__=="__main__": main()
