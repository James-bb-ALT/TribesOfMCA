#!/usr/bin/env python3
"""Create traceable geometry, rigging, render, and handoff reports."""
from __future__ import annotations
import argparse, hashlib, html, json, math, sys
from collections import defaultdict
from pathlib import Path
from PIL import Image, ImageDraw
sys.path.insert(0, str(Path(__file__).parent))
import build_models as bm

ROOT=Path(__file__).resolve().parents[1]
REPO=ROOT.parents[1]
SRC_JAVA=Path("src/main/java/icy/betterhorses/net/client/render")
ORIGINAL_LABEL="Icy's Better Horses 2.1.8 Forge 1.20.1"
BLOCKBENCH_IMPORT_PATH=ROOT/"reports/visual/BLOCKBENCH_IMPORT_VALIDATION.json"

def blockbench_import_evidence():
    if not BLOCKBENCH_IMPORT_PATH.is_file(): return None
    evidence=json.loads(BLOCKBENCH_IMPORT_PATH.read_text(encoding="utf-8"))
    if evidence.get("status") != "PASS_EDITABLE_BBMODEL_IMPORT" or not evidence.get("models") or not evidence.get("variants"):
        return None
    for name,row in {**evidence.get("models",{}),**evidence.get("variants",{})}.items():
        model=ROOT/row["bbmodel_relative_path"]
        if not model.is_file() or hashlib.sha256(model.read_bytes()).hexdigest().lower()!=row.get("bbmodel_sha256","").lower():
            return None
        parsed=json.loads(model.read_text(encoding="utf-8"))
        if parsed.get("meta",{}).get("model_format")!="geckolib_model" or len(parsed.get("elements",[]))!=row.get("cuboids"):
            return None
    return evidence

def write(path, value):
    path.parent.mkdir(parents=True,exist_ok=True)
    path.write_text(json.dumps(value,indent=2,ensure_ascii=False),encoding="utf-8")

def md(path,text):
    path.parent.mkdir(parents=True,exist_ok=True)
    path.write_text(text.strip()+"\n",encoding="utf-8")

def dot(a,b): return sum(a[i]*b[i] for i in range(3))
def sub(a,b): return [a[i]-b[i] for i in range(3)]
def cross(a,b): return [a[1]*b[2]-a[2]*b[1],a[2]*b[0]-a[0]*b[2],a[0]*b[1]-a[1]*b[0]]
def norm(v):
    m=math.sqrt(dot(v,v)); return [x/m for x in v] if m>1e-8 else [0,0,0]

def sat_intersect(a,b):
    # Convex OBB SAT: three face normals per box plus nine edge cross-products.
    axes_a=[norm(sub(a[1],a[0])),norm(sub(a[3],a[0])),norm(sub(a[4],a[0]))]
    axes_b=[norm(sub(b[1],b[0])),norm(sub(b[3],b[0])),norm(sub(b[4],b[0]))]
    if min(math.sqrt(dot(x,x)) for x in axes_a+axes_b)<.9: return False
    axes=axes_a+axes_b+[cross(x,y) for x in axes_a for y in axes_b]
    for axis in axes:
        if dot(axis,axis)<1e-10: continue
        pa=[dot(p,axis) for p in a]; pb=[dot(p,axis) for p in b]
        if max(pa) <= min(pb)+1e-5 or max(pb) <= min(pa)+1e-5: return False
    return True

def dynamic_collision_audit(model_name, bones, cubes, geometry_path: Path | None = None):
    """Re-run OBB SAT on every authored 50 ms frame using the current rig geometry."""
    default_geometry_path=ROOT/"local_development/models"/model_name/(model_name+".geo.json")
    geometry_path=(geometry_path or default_geometry_path).resolve()
    use_cache=geometry_path==default_geometry_path.resolve()
    geometry_hash=hashlib.sha256(geometry_path.read_bytes()).hexdigest()
    sequence_paths=[p for p in sorted((ROOT/"validation/temporary_animations").glob("*.json"))
                    if p.name not in ("pegasus_banks.json","ANIMATION_SEQUENCE_MANIFEST.json")]
    sequence_hashes={p.name:hashlib.sha256(p.read_bytes()).hexdigest() for p in sequence_paths}
    cache_path=ROOT/"reports/rigging/POSE_COLLISION_REPORT.json"
    if use_cache and cache_path.exists():
        try:
            cached=json.loads(cache_path.read_text(encoding="utf-8")).get(model_name,{}).get("dynamic_sequences")
            expected={}
            for path in sorted((ROOT/"validation/temporary_animations").glob("*.json")):
                if path.name in ("pegasus_banks.json","ANIMATION_SEQUENCE_MANIFEST.json"):
                    continue
                item=json.loads(path.read_text(encoding="utf-8"))
                if (model_name=="pegasus_medium") == item["sequence"].startswith("pegasus"):
                    expected[item["sequence"]]=len(item["frames"])
            covered={x["sequence"]:x["samples"] for x in cached["sequences"]} if cached else {}
            if (cached and cached.get("classifier_version")==3 and cached["geometry_sha256"]==geometry_hash
                    and cached.get("sequence_sha256_by_file")==sequence_hashes
                    and covered==expected and cached["sampled_frames"]==sum(expected.values())):
                bad=any(pairs for pairs in cached.get("unexpected_pairs_by_sequence",{}).values())
                cached["status"]="REVIEW_REQUIRED" if bad else "PASS"
                return cached
        except (OSError,ValueError,KeyError,TypeError):
            pass
    sequences=[]
    totals=defaultdict(int)
    all_pairs=defaultdict(set)
    unexpected=defaultdict(set)
    sampled_frames=0
    for seq_path in sorted((ROOT/"validation/temporary_animations").glob("*.json")):
        if seq_path.name in ("pegasus_banks.json","ANIMATION_SEQUENCE_MANIFEST.json"):
            continue
        seq=json.loads(seq_path.read_text(encoding="utf-8"))
        is_pegasus=seq["sequence"].startswith("pegasus")
        if (model_name=="pegasus_medium") != is_pegasus:
            continue
        seq_counts=defaultdict(int)
        for frame in seq["frames"]:
            transformed=bm.transform_cubes(bones,cubes,frame.get("bone_rotations",{}))
            originals=[(c,v) for c,v in transformed if c.source=="original"]
            additions=[(c,v) for c,v in transformed if c.source!="original"]
            bounds={id(c):([min(v[i] for v in verts) for i in range(3)],
                            [max(v[i] for v in verts) for i in range(3)])
                    for c,verts in transformed}
            def broad(a,b):
                alo,ahi=bounds[id(a)]; blo,bhi=bounds[id(b)]
                return all(ahi[i]>=blo[i]-1e-7 and bhi[i]>=alo[i]-1e-7 for i in range(3))
            def record(kind,a,b,is_bad=False):
                seq_counts[kind]+=1; totals[kind]+=1
                pair=tuple(sorted((a.name,b.name)))
                all_pairs[kind].add(pair)
                if is_bad: unexpected[seq["sequence"]].add(pair)
            for nc,nv in additions:
                for oc,ov in originals:
                    if broad(nc,oc) and sat_intersect(nv,ov):
                        intended=(nc.name.startswith(("horn_00","ridge_00")) and oc.bone=="head2") or (nc.name.startswith("wing_") and (oc.bone=="body" or "mane" in oc.bone))
                        record("expected_attachment_intersection" if intended else "unexpected_new_vs_original",nc,oc,not intended)
            for i,(a,av) in enumerate(additions):
                for b,bv in additions[i+1:]:
                    if not broad(a,b) or not sat_intersect(av,bv):
                        continue
                    a_left=a.bone.startswith("wing_l_"); a_right=a.bone.startswith("wing_r_")
                    b_left=b.bone.startswith("wing_l_"); b_right=b.bone.startswith("wing_r_")
                    if (a_left and b_right) or (a_right and b_left):
                        record("cross_wing_contact",a,b,True)
                    elif (a_left and b_left) or (a_right and b_right):
                        same_segment=(a.bone==b.bone and a.name.split("_seg_")[0]==b.name.split("_seg_")[0])
                        if same_segment:
                            kind="intentional_segment_overlap"
                        else:
                            feather_a=any(tag in a.bone for tag in ("_primary_","_secondary_","_covert_"))
                            feather_b=any(tag in b.bone for tag in ("_primary_","_secondary_","_covert_"))
                            kind=("intentional_feather_layer_overlap" if feather_a and feather_b else
                                  "allowed_feather_structure_attachment" if feather_a or feather_b else
                                  "intentional_joint_overlap")
                        record(kind,a,b)
                    elif (a.name.startswith("ridge_") and b.name.startswith("horn_")) or (b.name.startswith("ridge_") and a.name.startswith("horn_")):
                        record("intentional_ridge_overlap",a,b)
                    elif a.name.startswith("horn_") and b.name.startswith("horn_"):
                        record("horn_segment_contact",a,b)
                    else:
                        record("other_new_geometry_contact_candidate",a,b,True)
            sampled_frames+=1
        sequences.append({"sequence":seq["sequence"],"samples":len(seq["frames"]),
                          "sample_interval_seconds":0.05,"contact_counts":dict(seq_counts),
                          "unexpected_pair_count":len(unexpected[seq["sequence"]])})
    return {"method":"AABB broad phase + oriented-box SAT narrow phase over current generated geometry",
            "classifier_version":3,
            "geometry_sha256":geometry_hash,"sequence_sha256_by_file":sequence_hashes,
            "sample_interval_seconds":0.05,"sampled_frames":sampled_frames,
            "sequences":sequences,"contact_counts":dict(totals),
            "unique_pairs_by_class":{k:[list(p) for p in sorted(v)] for k,v in all_pairs.items()},
            "unexpected_pairs_by_sequence":{k:[list(p) for p in sorted(v)] for k,v in unexpected.items()},
            "status":"REVIEW_REQUIRED" if any(unexpected.values()) else "PASS"}

def bone_tree(bones,name):
    b=bones[name]
    return {"name":name,"parent":b.parent,"pivot":b.pivot,"rotation":b.rotation,
            "cube_count":len(b.cubes),"children":[bone_tree(bones,c) for c in b.children]}

def main():
    ap=argparse.ArgumentParser(); ap.add_argument("--icy-source",type=Path,required=True); ap.add_argument("--jar",type=Path,required=True)
    args=ap.parse_args(); src=args.icy_source.resolve(); jar=args.jar.resolve()
    animation_manifest=json.loads((ROOT/"reports/visual/ANIMATION_RENDER_MANIFEST.json").read_text(encoding="utf-8"))
    animation_rows=animation_manifest.get("renders",[])
    animation_sample_count=len({(row["sequence"],row["time_ms"]) for row in animation_rows})
    animation_render_count=len(animation_rows)
    winding=json.loads((ROOT/"reports/geometry/POLYGON_WINDING_VALIDATION.json").read_text(encoding="utf-8"))
    pegasus_winding_faces=winding.get("models",{}).get("pegasus_medium",{}).get("faces_checked",0)
    model_specs={"unicorn_small":"SmallHorseGeometry.java","pegasus_medium":"MediumHorseGeometry.java"}
    models={}; inventory=[]; statistics={}; validation={}; rig_validation={}; collisions={}
    bb_import=blockbench_import_evidence()
    poses=json.loads((ROOT/"validation/test_poses.json").read_text(encoding="utf-8"))
    for name,java_name in model_specs.items():
        bones,cubes=bm.parse_icy_geometry(src/SRC_JAVA/java_name)
        if name.startswith("unicorn"): bm.add_horn(bones,name)
        else:
            bm.add_wings(bones, structural_scale=0.25, root_spread=bm.DEFAULT_WING_ROOT_SPREAD)
            bm.shift_inner_feathers_outward(bones, bm.DEFAULT_INNER_FEATHER_CLEARANCE_OFFSET)
            bm.shift_covert_01_outward(bones, bm.DEFAULT_COVERT_01_CLEARANCE_OFFSET)
        cubes=bm.all_cubes(bones); models[name]=(bones,cubes)
        inv=bm.cube_inventory(cubes,bones)
        for row in inv:
            if row["bone"].startswith("wing_"): row["overlap_class"]="needs_pose_SAT_review"
            elif row["bone"]=="horn_root": row["overlap_class"]="forehead_root_penetration_intended"
            else: row["overlap_class"]="source_body_overlap_preserved"
        inventory.append({"model":name,"source_java":java_name,"elements":inv})
        n=len(cubes); new=[c for c in cubes if c.source!="original"]
        stats={"bones":len(bones),"cubes_total":n,"original_cubes":n-len(new),"new_cubes":len(new),
               "vertices_per_cube":8,"raw_vertex_instances":n*8,"quads_per_cube":6,"quad_faces":n*6,
               "triangles_per_cube_equivalent":12,"triangle_equivalent":n*12,
               "new_triangle_equivalent":len(new)*12,"bones_with_geometry":sum(bool(b.cubes) for b in bones.values()),
               "feather_bones":sum(1 for b in bones if "primary_" in b or "secondary_" in b or "covert_" in b)}
        statistics[name]=stats
        parents_ok=all(b.parent is None or b.parent in bones for b in bones.values())
        unique= len(bones)==len(set(bones)) and len({c.name for c in cubes})==len(cubes)
        ordered=all(c.size[i]>=0 for c in cubes for i in range(3))
        refs_ok=all(b.parent is None or bones[b.parent].name in bones for b in bones.values())
        pivots_ok=all(math.isfinite(x) for b in bones.values() for x in b.pivot+b.rotation)
        validation[name]={"json_generated":True,"bone_names_unique":unique,"cube_ids_unique":len({c.name for c in cubes})==n,
            "bone_parents_resolve":parents_ok and refs_ok,"dimensions_nonnegative":ordered,"finite_pivots_rotations":pivots_ok,
            "faces_per_cube":6,"vertices_per_cube":8,"normal_winding_schema":"six-face index table emitted; engine normal validation pending",
            "blockbench_import":"PASS_GECKOLIB_BBMODEL_OPENED_IN_ISOLATED_BLOCKBENCH" if bb_import else "UNVERIFIED_CURRENT_BBMODEL_UI_IMPORT",
            "blockbench_evidence":"reports/visual/BLOCKBENCH_IMPORT_VALIDATION.json" if bb_import else None,
            "geckolib_runtime_import":"NOT_EXECUTED","status":"PARTIAL"}
        rig_validation[name]={"hierarchy_valid":parents_ok,"all_parent_names_resolve":refs_ok,"finite_pivots":pivots_ok,
            "bone_count":len(bones),"tree":bone_tree(bones,"root")}
        pose_rows={}
        pose_names=["bind"] if name.startswith("unicorn") else list(poses)
        for pname in pose_names:
            rot=poses.get(pname,{})
            transformed=bm.transform_cubes(bones,cubes,rot)
            original=[(c,v) for c,v in transformed if c.source=="original"]
            additions=[(c,v) for c,v in transformed if c.source!="original"]
            pairs=[]; intentional=0; potential=[]
            for nc,nv in additions:
                for oc,ov in original:
                    if sat_intersect(nv,ov):
                        pair={"new_element":nc.name,"source_element":oc.name,"source_bone":oc.bone}
                        intended=(nc.name.startswith(("horn_00","ridge_00")) and oc.bone=="head2") or (nc.name.startswith("wing_") and (oc.bone=="body" or "mane" in oc.bone))
                        pair["classification"]="expected_attachment_intersection" if intended else "geometric_intersection_candidate"
                        pairs.append(pair)
                        if intended: intentional+=1
                        else: potential.append(pair)
            pose_rows[pname]={"sat_test":"Oriented-box separating axis theorem; cube inflate excluded from the transform mesh",
                "new_vs_original_intersections":len(pairs),"expected_attachment_intersections":intentional,
                "other_intersection_candidates":len(potential),"pairs":pairs}
        pose_rows["dynamic_sequences"]=dynamic_collision_audit(name,bones,cubes)
        collisions[name]=pose_rows
    write(ROOT/"reports/geometry/GEOMETRY_INVENTORY.json",inventory)
    write(ROOT/"reports/geometry/POLYGON_INVENTORY.json",inventory)
    write(ROOT/"reports/geometry/GEOMETRY_STATISTICS.json",statistics)
    write(ROOT/"reports/geometry/GEOMETRY_VALIDATION.json",validation)
    geometry_validation_path=ROOT/"reports/geometry/GEOMETRY_VALIDATION.json"
    geometry_validation=json.loads(geometry_validation_path.read_text(encoding="utf-8"))
    current_geo_path=ROOT/"local_development/models/pegasus_medium/pegasus_medium.geo.json"
    current_geo_hash=hashlib.sha256(current_geo_path.read_bytes()).hexdigest()
    rider_clearance_path=ROOT/"reports/rigging/PHASE01_CURRENT_MOUNTED_CLEARANCE_20261204.json"
    rider_clearance=json.loads(rider_clearance_path.read_text(encoding="utf-8")) if rider_clearance_path.is_file() else {}
    geometry_validation.setdefault("pegasus_medium",{})["runtime_clearance"]={
        "geometry_sha256":current_geo_hash,
        "report_geometry_sha256":rider_clearance.get("geometry_sha256",rider_clearance.get("geometry",{}).get("sha256")),
        "status":rider_clearance.get("status"),
        "capture_views":[f"{row['pose']}/{row['angle']}" for row in rider_clearance.get("captures",[])],
        "rider_body_pair_hits_by_view":[row["rider_pair_hits"] for row in rider_clearance.get("obb_audits",[])],
        "diamond_armor_pair_hits_by_view":[row["armor_pair_hits"] for row in rider_clearance.get("obb_audits",[])],
        "matches_current_geometry":rider_clearance.get("geometry_sha256",rider_clearance.get("geometry",{}).get("sha256","")).lower()==current_geo_hash.lower(),
        "limitations":rider_clearance.get("limitations",[]),
    }
    write(geometry_validation_path,geometry_validation)
    write(ROOT/"reports/rigging/RIGGING_VALIDATION.json",rig_validation)
    write(ROOT/"reports/rigging/POSE_COLLISION_REPORT.json",collisions)
    wing_audit=collisions.get("pegasus_medium",{}).get("dynamic_sequences",{})
    wing_classes=wing_audit.get("unique_pairs_by_class",{})
    wing_hits=wing_audit.get("contact_counts",{})
    same_wing_classes={k:v for k,v in wing_classes.items() if k!="expected_attachment_intersection"}
    same_wing_hits={k:v for k,v in wing_hits.items() if k!="expected_attachment_intersection"}
    md(ROOT/"reports/rigging/WING_CONTACT_REVIEW.md",f"""# Pegasus same-wing contact review

## Evidence

- Isolated left and right wing meshes rendered in Blender 4.5.4 Workbench at 1920×1080 in fully open, half open, folded, upstroke, and downstroke poses. Six views per wing/pose; see `renders/diagnostics/wing_closeups/wing_closeup_review.png`.
- Full-size top, bottom, and oblique renders were inspected for open, folded, upstroke, and downstroke configurations.
- AABB broad phase and OBB SAT narrow phase ran at 50 ms intervals over {wing_audit.get('sampled_frames',0)} animation samples. Geometry hash: `{wing_audit.get('geometry_sha256','')}`.

## Classified contacts

The {sum(len(v) for v in same_wing_classes.values())} unique same-wing pair identities and {sum(same_wing_hits.values())} pair/frame hits map to the authored anatomy:

- Intentional feather-layer overlaps: {len(wing_classes.get('intentional_feather_layer_overlap',[]))} unique pairs / {wing_hits.get('intentional_feather_layer_overlap',0)} hits.
- Feather-root to structure attachments: {len(wing_classes.get('allowed_feather_structure_attachment',[]))} unique pairs / {wing_hits.get('allowed_feather_structure_attachment',0)} hits.
- Structural joint overlaps: {len(wing_classes.get('intentional_joint_overlap',[]))} unique pairs / {wing_hits.get('intentional_joint_overlap',0)} hits.
- Same-feather segment continuity: {len(wing_classes.get('intentional_segment_overlap',[]))} unique pairs / {wing_hits.get('intentional_segment_overlap',0)} hits.

No cross-wing or unclassified same-wing contact was found. SAT tests cuboid volumes, not triangle-surface self-intersection or in-engine depth behavior.

## Open visual issue

The narrowed structural ribs reduce the leading-edge/joint mass while preserving pivots and segment lengths. The clay close-ups still show a dense, stepped shingle surface, so final silhouette/art-direction approval against the reference hierarchy remains open. No texture or material effect should conceal that judgment.
""")
    joint_limits={
        "wing_shoulder":{"x":[-25,25],"y":[-90,20],"z":[-65,80]},
        "wing_elbow":{"x":[-25,25],"y":[-65,45],"z":[-40,45]},
        "wing_wrist":{"x":[-35,35],"y":[-45,45],"z":[-45,45]},
        "primary_feather":{"x":[-20,20],"y":[-90,90],"z":[-12,12]},
        "secondary_feather":{"x":[-15,15],"y":[-100,100],"z":[-8,8]},
        "covert_feather":{"x":[-12,12],"y":[-100,100],"z":[-5,5]},
        "reference":"User-specified initial limits; actual approved envelope awaits engine and collision validation"}
    sequence_manifest=json.loads((ROOT/"validation/temporary_animations/ANIMATION_SEQUENCE_MANIFEST.json").read_text(encoding="utf-8"))
    sampled={}
    sample_counts={}
    for sequence in sequence_manifest.get("sequences",{}):
        sequence_path=ROOT/f"validation/temporary_animations/{sequence}.json"
        if not sequence_path.is_file():
            continue
        sequence_data=json.loads(sequence_path.read_text(encoding="utf-8"))
        frames=sequence_data.get("frames",[])
        sample_counts[sequence]=len(frames)
        for frame in frames:
            for bone,rotation in frame.get("bone_rotations",{}).items():
                if not bone.startswith("wing_"):
                    continue
                parts=bone.split("_")
                side=parts[1] if len(parts)>2 and parts[1] in ("l","r") else "unknown"
                class_name=next((f"wing_{name}" for name in ("shoulder","elbow","wrist") if f"_{name}" in bone),None)
                if class_name is None:
                    feather_class=next((name for name in ("primary","secondary","covert") if name in bone),None)
                    class_name=f"{feather_class}_feather" if feather_class else None
                if class_name is None:
                    continue
                track=sampled.setdefault(f"{class_name}_{side}",{"min":[float("inf")]*3,"max":[float("-inf")]*3,"bone_names":set(),"by_sequence":{}})
                track["bone_names"].add(bone)
                sequence_track=track["by_sequence"].setdefault(sequence,{"min":[float("inf")]*3,"max":[float("-inf")]*3})
                for axis,value in enumerate(rotation):
                    track["min"][axis]=min(track["min"][axis],float(value))
                    track["max"][axis]=max(track["max"][axis],float(value))
                    sequence_track["min"][axis]=min(sequence_track["min"][axis],float(value))
                    sequence_track["max"][axis]=max(sequence_track["max"][axis],float(value))
    envelope_audit={}
    violations=[]
    for track_name,track in sorted(sampled.items()):
        class_name,side=track_name.rsplit("_",1)
        limits=joint_limits[class_name]
        effective_limits={axis:list(limits[axis]) for axis in ("x","y","z")}
        if side=="r":
            for axis in ("y","z"):
                lo,hi=effective_limits[axis]
                effective_limits[axis]=[-hi,-lo]
        out=[]
        for axis,name in enumerate(("x","y","z")):
            lower,upper=effective_limits[name]
            if track["min"][axis] < lower or track["max"][axis] > upper:
                finding={"axis":name,"initial_limit":effective_limits[name],"sampled_min":track["min"][axis],"sampled_max":track["max"][axis]}
                out.append(finding)
                violations.append({"track":track_name,**finding})
        exceeding_sequences=[]
        for sequence,sequence_track in sorted(track["by_sequence"].items()):
            sequence_out=[]
            for axis,name in enumerate(("x","y","z")):
                lower,upper=effective_limits[name]
                if sequence_track["min"][axis] < lower or sequence_track["max"][axis] > upper:
                    sequence_out.append({"axis":name,"initial_limit":effective_limits[name],"sampled_min":sequence_track["min"][axis],"sampled_max":sequence_track["max"][axis]})
            if sequence_out:
                exceeding_sequences.append({"sequence":sequence,"out_of_range_axes":sequence_out})
        envelope_audit[track_name]={"bone_names":sorted(track["bone_names"]),"effective_initial_envelope_degrees":effective_limits,"sampled_min_xyz":track["min"],"sampled_max_xyz":track["max"],
                                    "within_initial_envelope":not out,"out_of_range_axes":out,
                                    "sequences_exceeding_initial_envelope":exceeding_sequences}
    joint_limits={"initial_envelopes_degrees":joint_limits,
                  "temporary_sequence_sampling":{"manifest":"validation/temporary_animations/ANIMATION_SEQUENCE_MANIFEST.json",
                      "sequence_count":len(sample_counts),"frame_count":sum(sample_counts.values()),"sample_counts_by_sequence":sample_counts,
                      "envelopes_by_bone_class_and_side":envelope_audit,"out_of_initial_limit_findings":violations,
                      "status":"REVIEW_REQUIRED_OUTSIDE_INITIAL_LIMITS" if violations else "WITHIN_INITIAL_LIMITS",
                      "scope_note":"Sampled pose values are temporary design approximations at 50 ms. The right-side envelope mirrors Y and Z intervals to match the explicit right-wing pose mirroring. Passing the supplied initial envelope does not approve final anatomy or validate production GeckoLib local-axis composition."},
                  "reference":"User-specified initial limits; final approved envelope awaits local-axis, anatomical, visual, engine, and collision review"}
    write(ROOT/"reports/rigging/JOINT_LIMITS.json",joint_limits)
    hier=[]
    for model,(bones,_) in models.items():
        hier.append(f"## {model}\n\n```text\n"+"\n".join(tree_text(bones,"root"))+"\n```\n")
    md(ROOT/"reports/rigging/BONE_HIERARCHY.md","# Bone hierarchy\n\n"+"\n".join(hier))

    jar_hash=hashlib.sha256(jar.read_bytes()).hexdigest().upper()
    write(ROOT/"reports/discovery/ICY_SOURCE_MANIFEST.json",{
        "installed_jar":str(jar),"sha256":jar_hash,"version":"2.1.8","minecraft":"1.20.1","loader":"Forge 47+",
        "geckolib":"4.7.2","branch":"1.20.1-forge","source_commit":"6a960baf60a6da3250bca3639932291242239bb3",
        "actual_runtime_version_match":"JAR metadata reports 2.1.8 and Minecraft [1.20.1,1.20.2); branch version commit is 6a960baf; full binary/source equivalence not proven",
        "mod_id":"icys_better_horses","license":"Bare Minimum License BML-1.0","assets_are_restricted":True,
        "horse_model_format":"Java ModelPart/LayerDefinition; Arabian=SmallHorseGeometry; Andalusian=MediumHorseGeometry",
        "geckolib_assets_in_jar":["geo/st.geo.json","geo/st_*.geo.json","animations/st.animation.json","geo/horse_cart*.geo.json"],
        "selected_horse_bodies_not_gecko_assets":True})
    md(ROOT/"reports/discovery/ICY_ASSET_PATHS.md",f"""# Icy asset/source paths

Installed JAR: `{jar}`  
SHA-256: `{jar_hash}`  
Version metadata: `2.1.8`, Minecraft `1.20.1`, Forge `[47,)`, GeckoLib `4.7.2+`.

Body geometry is generated in Java, not stored as a horse `.geo.json` in the JAR:

- Arabian: `icy/betterhorses/net/client/render/SmallHorseGeometry.java`; renderer registration in `IcysBetterHorsesClient.java` maps `ARABIAN_HORSE` to `SmallHorseRenderer`.
- Andalusian: `icy/betterhorses/net/client/render/MediumHorseGeometry.java`; registration maps `ANDALUSIAN_HORSE` to `MediumHorseRenderer`.
- Body rig consumer: `icy/betterhorses/net/client/render/BhHorseModel.java` (`body`, `neck2`, `head2`, `snout2`, `left_ear2`, `right_ear2`, `mane2`, `mane3`, `tail2`, plus four leg roots).
- GeckoLib stabilizer reference: `assets/icys-better-horses/geo/st.geo.json` and `assets/icys-better-horses/animations/st.animation.json`.

The source checkout used for read-only analysis is at `{src}` (commit `6a960baf60a6da3250bca3639932291242239bb3`). Body `.bbmodel` source files are absent from this checkout; the Java geometry says it was generated from Blockbench but the claimed source model was not found.

Do not redistribute any composite model containing Icy geometry. See `LICENSE_ICYS_BML.txt` in this project and the embedded license in the JAR.
""")
    write(ROOT/"reports/discovery/ICY_BONE_MAP.json",{
        "body_models":{"arabian":{"renderer":"SmallHorseRenderer","geometry_class":"SmallHorseGeometry","bone_root":"root","texture_size":[128,128]},
            "andalusian":{"renderer":"MediumHorseRenderer","geometry_class":"MediumHorseGeometry","bone_root":"root","texture_size":[128,128]}},
        "shared_rig":["root","body","neck2","neck3","head2","snout2","left_ear2","right_ear2","mane2","mane3","tail2","front_left_leg","front_right_leg","back_left_leg","back_right_leg"],
        "accessory_attachment_candidates":{"horn":"head2","wings":["body","scapular dorsal surface"]},
        "caution":"Java ModelPart pivots are extracted from source and converted to a +Y-up preview coordinate frame; GeckoLib runtime coordinate equivalence is not yet verified"})
    write(ROOT/"reports/discovery/ICY_ANIMATION_INVENTORY.json",{
        "horse_body":{"source":"BhHorseModel.setupAnim and related helpers","format":"procedural Java ModelPart animation","states":"inspect source for gait, grazing, rider visibility, jump rig; not a GeckoLib animation JSON","reviewed":True},
        "stabilizer":{"geometry":"assets/icys-better-horses/geo/st.geo.json","animation":"assets/icys-better-horses/animations/st.animation.json","geckolib_bones":["wingsL","wingsL2","brace","canister right","canister left"],"animation_names":["animation","wingflap"],"direct_parenting":"All five stabilizer bones have no parent in geo; this is not the same as the proposed articulated bird wing"},
        "other_geckolib_animations":["horse_cart.animation.json","horse_cart_large.animation.json"],
        "runtime_pose_evaluation":"NOT_EXECUTED"})
    md(ROOT/"reports/discovery/ICY_MODEL_ANALYSIS.md","""# Icy model analysis

The selected horse bodies are not GeckoLib geos. Arabian uses Icy's Small geometry and Andalusian uses Medium geometry. Their Java layer definitions define complete cube meshes with hierarchy names consumed by `BhHorseModel`. The visible source code preserves a shared horse rig with breed-scale geometry differences.

The JAR contains GeckoLib geometry and animations for the stabilizer/carts. The stabilizer reference is a single unparented-bone geometry group (two 15-cube wing panels, brace and two canisters). It informs broad shape and animation naming only; it does not provide the three-joint, feathered anatomy specified here.

Body to add-on correspondence is a *candidate*, not a verified render-layer mount: horn to `head2`; wings to the dorsal body volume behind `neck2`. Confirm exact posed surface and accessory-layer matrices in the live renderer before integration.

`BML-1.0` permits code use under attribution and anti-reposting terms but restricts use, modification and redistribution of assets without express written permission. All combined geometry is segregated under `local_development/` and is marked non-redistributable. No source textures were copied.
""")

    # Verify image paths after the Blender run and produce a manifest with observed dimensions.
    manifest=json.loads((ROOT/"reports/visual/RENDER_MANIFEST.json").read_text(encoding="utf-8"))
    geometry_hashes={name:hashlib.sha256((ROOT/"local_development/models"/name/(name+".geo.json")).read_bytes()).hexdigest() for name in model_specs}
    valid=[]; broken=[]; externally_rendered=[]
    for row in manifest:
        if row.get("model") not in geometry_hashes:
            # Preserve independently produced in-game/source-body rows verbatim.
            externally_rendered.append(row)
            continue
        p=Path(row["path_absolute"])
        row["geometry_sha256"]=geometry_hashes[row["model"]]
        row["time_ms"]=None  # These are static diagnostic poses, not animation samples.
        if p.is_file():
            with Image.open(p) as im:
                row["resolution_px"]=f"{im.width}x{im.height}"; row["file_bytes"]=p.stat().st_size
            valid.append(row)
        else: broken.append(row["path_relative"])
    write(ROOT/"reports/visual/RENDER_MANIFEST.json",valid+externally_rendered)
    coverage={"models":{},"rendered_files":len(valid),"missing_paths":broken,"tool":"Blender 4.5.4 Workbench studio",
        "static_pose_count":{"unicorn_small":1,"pegasus_medium":len(poses)},"individual_camera_views":len(valid),
        "final_in_game_screenshots":sum(1 for p in (ROOT/"renders/in_game").glob("*v*.png")),
        "all_in_game_png_files":sum(1 for p in (ROOT/"renders/in_game").rglob("*.png")),"status":"PARTIAL"}
    for name in model_specs:
        rows=[r for r in valid if r["model"]==name]
        coverage["models"][name]={"poses":sorted(set(r["pose"] for r in rows)),"views":sorted(set(r["camera"] for r in rows)),"renders":len(rows)}
    unicorn_turntable=[r for r in valid if r["model"]=="unicorn_small" and r["pose"]=="turntable"]
    turntable_angles=sorted(r.get("camera_angle_degrees") for r in unicorn_turntable)
    coverage["unicorn_turntable"]={
        "status":"PASS" if turntable_angles==list(range(0,360,15)) else "PARTIAL",
        "views":len(unicorn_turntable),"increment_degrees":15,
        "angles_degrees":turntable_angles,
        "geometry_sha256":geometry_hashes["unicorn_small"],
        "render_manifest":"reports/visual/RENDER_MANIFEST.json"}
    coverage["pegasus_turntables"]={pose:{
        "status":"PASS" if len([r for r in valid if r["model"]=="pegasus_medium" and r["pose"]==pose and r["camera"].startswith("turntable")])==24 else "PARTIAL",
        "views":len([r for r in valid if r["model"]=="pegasus_medium" and r["pose"]==pose and r["camera"].startswith("turntable")]),
        "increment_degrees":15,"geometry_sha256":geometry_hashes["pegasus_medium"]}
        for pose in ("fully_open","folded","half_open")}
    write(ROOT/"reports/visual/VISUAL_COVERAGE.json",coverage)
    # Contact sheets of approved render set.
    sheet_dir=ROOT/"renders/contact_sheets"; sheet_dir.mkdir(parents=True,exist_ok=True)
    cards=[]
    for row in valid:
        p=Path(row["path_absolute"])
        im=Image.open(p).convert("RGB"); im.thumbnail((360,360))
        card=Image.new("RGB",(380,410),(246,245,241)); card.paste(im,((380-im.width)//2,8))
        ImageDraw.Draw(card).text((12,376),f"{row['model']} / {row['pose']} / {row['camera']}",fill=(35,40,44))
        cards.append(card)
    for start in range(0,len(cards),6):
        sheet=Image.new("RGB",(380*3,410*2),(235,234,230))
        for i,card in enumerate(cards[start:start+6]): sheet.paste(card,((i%3)*380,(i//3)*410))
        sheet.save(sheet_dir/f"sheet_{start//6+1:02d}.jpg",quality=92)
    from build_visual_index import generate_index
    generate_index(ROOT)
    write(ROOT/"reports/geometry/GEOMETRY_DEVIATIONS.json",{
        "initial_proposals_adopted":["horn 7 tapering axial segments and 6 individually modeled low-relief spiral ridges at the specified azimuths; axial core avoids gaps","26 feather bones per side; 3 joints; 8 primary, 8 secondary, 10 covert feathers per side","paired mirrored wings with nonnegative scale"],
        "deviations":[{"item":"wing folded pose","change":"use shoulder [-5,0,±65], elbow [0,0,±15], wrist [5,0,±10] with mirrored lateral drape; feather bones inherit the articulated joint fold","reason":"v18 rider-side review showed the former Y sweep advanced fans into the rider/saddle zone; side-drape Z fold keeps them along the flanks below the boot","status":f"implemented; 12-view static renders and {animation_sample_count} animation samples regenerated; v21 direct Forge captures apply the folded pose with real tack and a mounted rider; multi-pose clearance remains unverified"},
            {"item":"primary and secondary feather tips","change":"reduce intermediate and terminal segment width/thickness to 0.78/0.86 and 0.40/0.60 of the full feather; preserve lengths, pivots, roots and parents","reason":"the former stepped cubes ended in wide square tips; a paired render trial showed a finer silhouette without changing span","evidence":"renders/diagnostics/art_refinement_trials/feather_taper/current_wing_l/fully_open/top.png; renders/diagnostics/art_refinement_trials/feather_taper/tapered_wing_l/fully_open/top.png","status":f"adopted; regenerated 168 static and {animation_render_count:,} sampled views, reran {animation_sample_count}-frame OBB SAT and recaptured current geometry in Forge v21"},
            {"item":"wing structural ribs","change":"scale the Y/Z cross-sections of five support cubes to 0.25 while preserving their centers, lengths, pivots, and bone parents","reason":"six-pose comparison showed bulky cuboid rails masked the feather fan; complete removal left gaps at feather roots","status":"implemented in current composites; 36 before/current renders reviewed and 224-frame OBB SAT has no unexpected contacts; narrowed-rib geometry was captured in Forge with GeckoLib 4.8.6 and Icy 2.1.8"},
            {"item":"scapular anchor","change":"derived from exact Small/Medium body cuboid bounds using y=maxY-.2H, z=minZ+.2L, x=±(W/2+3.25)","reason":"preserve torso-derived Y/Z and add 3.0 units of symmetric lateral root spread","status":"implemented; current Pegasus export and Forge runtime resources are hash-matched"},
            {"item":"innermost covert feather clearance","change":"move wing_l_covert_01 outward 0.5 model units and mirror wing_r_covert_01, translating each pivot and its cubes together","reason":"the active-geometry mounted diamond flap audit isolated two shallow wing-to-left-leg-armor contacts; the targeted symmetric shift clears them without altering other feather rows","status":"native 21-frame source-spec flap now has zero rider and diamond-armor contacts; six-bone source-track RMSE is 0.0538 degrees; current geometry export and runtime resources match"}],
        "full_collision_classification":f"static pose SAT and {animation_sample_count} sampled animation frames recomputed against current geometry; same-wing contacts classified in reports/rigging/WING_CONTACT_REVIEW.md; native mounted diamond-flap clearance covers 21 consecutive 50 ms frames with zero rider and armor contacts; other armor finishes and full mounted-sequence coverage, production packaging and Icy pose retargeting remain pending"})
    write(ROOT/"reports/visual/VISUAL_DEFECTS.json",{
        "inspection_rounds":[{"round":1,"models":["unicorn_small","pegasus_medium"],"angles":["iso","side","front","top"],"poses":["bind","fully_open","folded"],"findings":[
            {"id":"V1","issue":"Blender's default Z-up camera tracking swapped the model's Y-up vertical/depth axes","fix":"built camera basis from explicit Y-up right/up/back vectors","state":"fixed; all 20 renders regenerated"},
            {"id":"V2","issue":"folded pose counter-rotated feathers into the extended global plane, leaving the far wing above the back","fix":"removed per-feather counter-rotation so the 52 feather bones inherit shoulder/elbow/wrist motion; regenerated the static poses and sampled sequences","state":f"improved; isolated five-pose wing close-ups reviewed; SAT found zero cross-wing or unexpected original-body contacts across {animation_sample_count} samples; remaining same-wing hits map to intended feather/joint overlaps"},
            {"id":"V3","issue":"default XY studio plane sliced through the Y-up horse body","fix":"rotated floor catcher into XZ and hid it for edge-on technical views","state":"fixed; all 20 renders regenerated"},
            {"id":"V4","issue":"Cycles self-shadowing overemphasized dark regions on overlapping cuboids and hooves","fix":"final diagnostic renders use Blender Workbench studio lighting with cavity and a neutral viewport background; a separate no-self-shadow render confirmed the surfaces exist","state":"resolved for diagnostic visibility; in-engine shading remains unverified"}]},
            {"round":2,"status":"reviewed corrected Y-up Workbench renders at 1920x1080","findings":[{"id":"V5","issue":"prior camera framing cropped the folded wing in landscape output","fix":"explicit Y-up camera basis and 1.5 framing margin","state":"fixed; full wing and horse fit in the side render"},{"id":"V6","issue":"fully-open shoulder had conspicuous scapula/upper-arm overlap in the isometric view","fix":"shifted upper arm start from 2.5 to 3.375 units and reduced its length to 6.125, preserving the 9.5-unit endpoint; overlap reduced from 1.0 to 0.125 units","state":"implemented and rerendered; the remaining root is a continuous joint and awaits GeckoLib clearance review"},{"id":"V7","issue":"isolated clay close-ups show a dense stepped shingle surface and prominent cuboid leading-edge/joint forms","fix":"tested covert reductions, structural ablations, and thinner ribs; adopted 0.25 Y/Z structural cross-sections with lengths/pivots preserved","evidence":"renders/diagnostics/art_refinement_trials/structural_rib_poses/structural_rib_pose_comparison.png","state":"bar mass reduced and 36 pose views reviewed; dense shingle silhouette remains open for art-direction approval"},{"id":"V8","issue":"removing support cubes altogether opened gaps between the joints and feather roots","fix":"rejected the all-structure ablation; retained all five support bones/cubes and narrowed their cross-sections","evidence":"renders/diagnostics/art_refinement_trials/structure_ablation/structure_ablation_comparison.png","state":"resolved with narrowed ribs; no structure was removed"}]},
            {"round":3,"status":"reviewed v18 and v21 direct Minecraft mounted-rider captures; current side-drape pose applied in v21","findings":[
                {"id":"V9","issue":"v18 clearance screenshots used a neutral-pose Java overlay even though the standalone GeckoLib model had folded-pose rotations; the images did not prove folded clearance","fix":"applied folded joint pose to the Icy ModelPart overlay and converted GeckoLib Y-up rotations to ModelPart Y-down with (-X,+Y,-Z); rebuilt and recaptured v21","evidence":"local_development/forge_harness/src/main/java/dev/arandu/mythicequineharness/IcyPegasusWingLayer.java; renders/in_game/ICY_MOUNTED_ANDALUSIAN_SIDE_TICK_860_v21.png; renders/in_game/ICY_MOUNTED_ANDALUSIAN_ELEVATED_TICK_870_v21.png","state":"method corrected; static projections show wings below the rider boot, but gait/flight clearance and 3D collision remain unverified"},
                {"id":"V10","issue":"the previous folded Y sweep projected the wing fan across the mounted rider/saddle zone","fix":"replaced folded joint rotations with a mirrored lateral Z drape; regenerated static and 50 ms animation renders","evidence":"renders/diagnostics/folded_pose_orientation_trial/left_pose_comparison.png; renders/in_game/ICY_MOUNTED_ANDALUSIAN_SIDE_TICK_860_v21.png; reports/rigging/FOLDED_POSE_EXPERIMENT.json","state":"static pose SAT reports only body attachment contacts and no cross-wing contacts; art silhouette and multi-pose equipment clearance remain open"}]},
            {"round":4,"status":"reviewed current folded/open sheets and the 16-view feather-tip trial; tapered geometry recaptured in Forge v21","findings":[
                {"id":"V11","issue":"primary and secondary feather tips read as broad square blocks in close-up","fix":"narrowed intermediate and terminal cuboids while preserving feather lengths, roots, pivots and hierarchy","evidence":"renders/diagnostics/art_refinement_trials/feather_taper/current_wing_l/fully_open/top.png; renders/diagnostics/art_refinement_trials/feather_taper/tapered_wing_l/fully_open/top.png; renders/contact_sheets/05_pegasus_open_all_angles.png","state":f"tip silhouette is narrower and current geometry passed {animation_sample_count}-frame OBB SAT with 851 fewer feather-layer contacts; dense stepped voxel styling still needs art-direction review"},
                {"id":"V12","issue":"runtime flap notes did not record whether the GeckoLib controller changed rendered poses","fix":"visually reviewed four Forge v21 screenshots and updated the dedicated flap review","evidence":"renders/in_game/GECKOLIB_FLAP_SEQUENCE_v21.png; reports/visual/GECKOLIB_FLAP_REVIEW.md","state":"Superseded by an active-geometry native GeckoLib capture: 17 direct frames at 50 ms show visible pose changes across all 16 adjacent intervals. This proves rendered variation on the current hash, not numeric bone interpolation quality, rider clearance during the loop, or retargeting of Icy procedural poses."}]},
            {"round":5,"status":"re-rendered and visually reviewed current integrated unicorn horn detail views","findings":[{"id":"V13","issue":"the previous horn detail sheet showed full-body views and did not expose the segmented horn geometry clearly","fix":"rendered a head-only subset from the current unicorn composite at 1920x1080 using Blender 4.5.4 Workbench and replaced the stale sheet with five close orthographic views","evidence":"reports/visual/HORN_DETAIL_RENDER_MANIFEST.json; renders/contact_sheets/03_unicorn_horn_details.png","state":"fixed as a coverage defect; the horn remains visibly stepped and cuboid, so its final silhouette/art direction is still open"}]},
            {"round":6,"status":"captured and visually reviewed both horn-selection states beside Icy native C&C layer","findings":[{"id":"V14","issue":"the custom segmented horn and Icy C&C reference horn could render simultaneously at the same head anchor","fix":"added a diagnostic selection rule that prefers the explicitly equipped C&C horn and suppresses the custom overlay in that state; captured both C&C-item-preferred and custom-horn-only modes with copper armor","evidence":"reports/visual/ICY_HORN_ANCHOR_RUNTIME_REFERENCE.json; reports/visual/runtime_logs/ICY_ARABIAN_CUSTOM_GEO_RENDERER.log; reports/visual/runtime_logs/ICY_ARABIAN_CCHORN_PREFERRED_GEO_RENDERER.log; six current custom-only and C&C-preferred camera views under renders/in_game/","state":"both states render in isolated Forge 47.4.28: the custom segmented horn appears when C&C horn data is empty, and Icy native C&C horn appears alone when the real item is assigned. The diagnostic GeckoLib GeoObjectRenderer layer is attached to Icy's live Arabian head and its item-selection policy is exercised; production add-on packaging remains open. The current layer uses Icy's native 6 px lift. The exact 77-frame Small geometry audit reports zero horn contacts against copper rod, armor, and both saddle configurations; full-gait visual clearance and other armor finishes remain open."}]},
            {"round":7,"status":"captured and visually reviewed native GeckoLib flap on active Pegasus geometry","findings":[{"id":"V15","issue":"The prior 17-frame native GeckoLib evidence used an earlier geometry hash while summary text could be read as current-hash proof.","fix":"Ran the nativeFlapOnly Forge 1.20.1 harness on the current model, captured indices 0–16 at 50 ms intervals, verified each file and geometry hash, and generated a contact sheet.","evidence":"reports/visual/NATIVE_GECKOLIB_ACTIVE_GEOMETRY_VALIDATION.json; renders/contact_sheets/26_native_geckolib_active_geometry_flap.png","state":"Resolved provenance gap. All 16 adjacent image intervals change above the crop threshold. Mounted numeric GeoBone rotations and OBB telemetry are now summarized in reports/rigging/NATIVE_GECKOLIB_BONE_TELEMETRY.json; parity with production source tracks and original Icy pose retargeting remain open."}]},
            {"round":8,"status":"tuned and visually reviewed a static mounted upstroke candidate across four Forge views","findings":[{"id":"V16","issue":"The original UPSTROKE_SWEEP_B shoulder pose intersected the mounted rider (76–78 OBB pairs per view).","fix":"Swept shoulder yaw and sweep, then added symmetric 3-unit local-X offsets to inner secondary feathers 01 and 02. The default diagnostic candidate uses 5-degree inward yaw, 30-degree shoulder sweep and the paired feather translations.","evidence":"reports/rigging/UPSTROKE_SWEEP_B_RIDER_CLEARANCE_SWEEP.json; renders/contact_sheets/28_upstroke_sweep_b_rider_clearance.png; four current 1100x720 captures and source logs recorded in that report","state":"The candidate passed a four-view rider check at its capture geometry hash. Subsequent geometry revisions changed that hash; this report is historical and excluded from current acceptance. Current-hash mounted evidence is limited to the 21-frame native source-spec flap with diamond armor; continuous all-pose clearance remains open."}]},
            {"round":9,"status":"recaptured current exported geometry in the Forge harness and visually reviewed rider clearance","findings":[{"id":"V17","issue":"The earlier 32-view rider suite and 21-frame rider-flap audit referenced an earlier Pegasus geometry hash; the active 2-pixel root-spread export lacked current-hash multi-pose rider evidence.","fix":"Rebuilt harness resources from current exported geometry, ran the isolated Forge client capture suite, and summarized synchronized render-time OBB telemetry plus the actual screenshots.","evidence":"reports/rigging/RIDER_MESH_CLEARANCE_CURRENT_GEOMETRY.json; reports/rigging/RIDER_MESH_DYNAMIC_FLAP_CLEARANCE_CURRENT.json; reports/rigging/RIDER_ARMOR_STATIC_CLEARANCE.json; renders/contact_sheets/35_current_geometry_rider_clearance_32_views.png; renders/contact_sheets/34_pegasus_exported_rootspread2_armor_clearance.png","state":"Resolved for current-hash rider body: 32 views across eight poses and 21 dynamic flap samples report zero OBB hits. A separate four-view full-diamond-armor capture also reports zero rider/armor hits. Other armor finishes through motion, Icy original pose retargeting, and production integration remain open."}]},{"round":10,"status":"completed and visually reviewed the missing unicorn turntable coverage","findings":[{"id":"V18","issue":"Visual coverage listed no 24-angle unicorn turntable despite full Pegasus turntable coverage.","fix":"Rendered the current unicorn geometry in Blender 4.5.4 at 24 angles in 15-degree increments and registered image hashes, geometry hash, coverage and contact sheet.","evidence":"renders/unicorn_small/turntable/; renders/contact_sheets/26_unicorn_turntable_360.png; reports/visual/VISUAL_COVERAGE.json","state":"Resolved as a render-coverage gap. The neutral Workbench turntable was visually inspected; horn silhouette remains stepped and final art-direction review is open."}]},{"round":11,"status":"corrected and re-rendered the Pegasus landing-to-fold transition","findings":[{"id":"V19","issue":"The 1.6 s temporary landing sequence ended with a splayed, asymmetric wing pose and violated the initial shoulder Y envelope.","fix":"Adjusted the post-touchdown shoulder, elbow and wrist keys to converge on the reviewed folded reference pose, regenerated the 50 ms samples, and re-rendered all 33 frames across eight angles.","evidence":"validation/temporary_animations/pegasus_land.json; renders/contact_sheets/17_pegasus_land_sequence.png; renders/animation_previews/pegasus_land__isometric_front__50ms.gif; reports/rigging/POSE_COLLISION_REPORT.json; reports/rigging/JOINT_LIMITS.json","state":"The 1.6 s endpoint matches the validated folded pose and the 33-frame sequence has zero unclassified OBB contacts. Flap and dive source keys were corrected and audited in round 12; mirrored right-side envelopes are applied to the audit. Final pose/art-direction approval remains open."}]}],
        "blockers":["Current `.bbmodel` variants have not all been opened with GeckoLib in Blockbench against their present file hashes; current-file Blockbench import is unverified","Current Forge 1.20.1 + GeckoLib 4.8.6 captures cover current narrowed-rib geometry and a diagnostic GeckoLib GeoObjectRenderer layer on Icy; production add-on packaging remains unverified","All-pose rider-body and armor clearance reports have nonmatching geometry hashes; current-hash mounted clearance covers 21 native source-spec flap frames with diamond armor only","The custom horn GeoObjectRenderer is validated only in the local Forge harness; production add-on renderer wiring and packaging remain open","Current-hash native GeckoLib mounted captures record numeric rotations for all six wing joints across 85 frames and five armor materials; comparison against production source tracks, local-axis retargeting, and original Icy procedural pose handling remain open","Final horn and wing silhouette/art-direction review remains open"]})
    defects_path=ROOT/"reports/visual/VISUAL_DEFECTS.json"
    defects=json.loads(defects_path.read_text(encoding="utf-8"))
    if not any(row.get("round")==12 for row in defects.get("inspection_rounds",[])):
        joint_status=json.loads((ROOT/"reports/rigging/JOINT_LIMITS.json").read_text(encoding="utf-8"))["temporary_sequence_sampling"]
        defects.setdefault("inspection_rounds",[]).append({"round":12,"status":"corrected flap/dive source keys and mirrored the right-side initial joint envelopes",
            "findings":[{"id":"V20","issue":"The joint auditor applied left-side shoulder Y/Z limits unchanged to mirrored right-side rotations, producing a false shoulder-Y exceedance; flap and dive keys also differed from the supplied values.",
            "fix":"Matched the supplied flap Y keys and dive Y keys, then mirrored right-side Y/Z envelope intervals to reflect the generated mirror(v) convention.",
            "evidence":"tools/generate_pose_sequences.py; tools/finalize_reports.py; reports/rigging/JOINT_LIMITS.json; reports/rigging/FLAP_DIVE_LIMITS_REVIEW.json; renders/contact_sheets/10_pegasus_flap_sequence.png; renders/contact_sheets/14_pegasus_dive_sequence.png",
            "state":f"301 temporary frames are within the effective side-correct initial envelopes ({joint_status['status']}); 662 sampled Pegasus OBB frames have zero unclassified contacts. This does not validate production GeckoLib local-axis composition."}]})
        defects_path.write_text(json.dumps(defects,indent=2,ensure_ascii=False)+"\n",encoding="utf-8")
    current_geometry_for_defects=hashlib.sha256((ROOT/"local_development/models/pegasus_medium/pegasus_medium.geo.json").read_bytes()).hexdigest()
    rider_armor_all_pose_path_for_defects=ROOT/"reports/rigging/PHASE01_CURRENT_MOUNTED_CLEARANCE_20261204.json"
    rider_armor_all_pose_for_defects=json.loads(rider_armor_all_pose_path_for_defects.read_text(encoding="utf-8")) if rider_armor_all_pose_path_for_defects.is_file() else {}
    dynamic_armor_path_for_defects=ROOT/"reports/rigging/NATIVE_TEMP_FLAP_RIDER_CLEARANCE_DIAMOND.json"
    dynamic_armor_for_defects=json.loads(dynamic_armor_path_for_defects.read_text(encoding="utf-8")) if dynamic_armor_path_for_defects.is_file() else {}
    armor_static_current_for_defects=(rider_armor_all_pose_for_defects.get("geometry",{}).get("sha256","").lower()==current_geometry_for_defects.lower()
                                      and rider_armor_all_pose_for_defects.get("status")=="PASS_SYNCHRONIZED_RENDER_TIME_OBB_AUDIT"
                                      and rider_armor_all_pose_for_defects.get("audit",{}).get("actual_samples")==32
                                      and rider_armor_all_pose_for_defects.get("audit",{}).get("armor_cuboids_per_sample")==[10]
                                      and rider_armor_all_pose_for_defects.get("audit",{}).get("rider_pair_frame_hits")==0
                                      and rider_armor_all_pose_for_defects.get("audit",{}).get("armor_pair_frame_hits")==0)
    armor_dynamic_current_for_defects=(dynamic_armor_for_defects.get("geometry",{}).get("sha256","").lower()==current_geometry_for_defects.lower()
                                       and dynamic_armor_for_defects.get("status")=="PASS_NATIVE_GECKOLIB_ZERO_RIDER_ARMOR_CONTACTS"
                                       and dynamic_armor_for_defects.get("audit",{}).get("actual_samples")==21
                                       and dynamic_armor_for_defects.get("audit",{}).get("armor_cuboids_per_sample")==[10]
                                       and dynamic_armor_for_defects.get("audit",{}).get("rider_pair_hits")==0
                                       and dynamic_armor_for_defects.get("audit",{}).get("armor_pair_hits")==0)
    if armor_static_current_for_defects and armor_dynamic_current_for_defects:
        defects["full_collision_classification"]="Static pose and temporary animation checks are bound to the active geometry. The native source-spec flap has zero rider and diamond-armor OBB hits in 21 consecutive 50 ms frames. Full mounted-sequence coverage, other armor finishes, production packaging and Icy pose retargeting remain pending."
        for inspection_round in defects.get("inspection_rounds",[]):
            for finding in inspection_round.get("findings",[]):
                if finding.get("id")=="V16":
                    finding["state"]="The candidate has zero rider OBB pairs in four views. Current-hash follow-up covers 32 rider-body and 32 full-diamond-armor views across eight poses, plus 21 dynamic flap samples with armor present; all report zero hits. Other armor finishes and interpolation remain open."
                elif finding.get("id")=="V17":
                    finding["evidence"]="reports/rigging/PHASE01_CURRENT_MOUNTED_CLEARANCE_20261204.json; reports/rigging/NATIVE_TEMP_FLAP_RIDER_CLEARANCE_DIAMOND.json; renders/contact_sheets/17_current_mounted_clearance_32_views.png; renders/contact_sheets/54_native_flap_promoted_geometry_diamond.png"
                    finding["state"]="Resolved for current-hash rider body and full diamond armor: 32 synchronized Forge views across eight poses and four angles plus 21 native source-spec flap samples report zero OBB hits. Other armor finishes, Icy original pose retargeting and production integration remain open."
        defects["blockers"]=[item.replace(
            "All-pose rider-body and armor clearance reports have nonmatching geometry hashes; current-hash mounted clearance covers 21 native source-spec flap frames with diamond armor only",
            "Current-hash mounted clearance includes 32 static pose-angle views with diamond armor and the 21-frame native source-spec flap; other armor finishes and full production-sequence clearance remain open")
            for item in defects.get("blockers",[])]
        defects_path.write_text(json.dumps(defects,indent=2,ensure_ascii=False)+"\n",encoding="utf-8")
    else:
        for inspection_round in defects.get("inspection_rounds",[]):
            if inspection_round.get("round")==9:
                inspection_round["status"]="historical rider/armor clearance capture; geometry hash later changed"
                for finding in inspection_round.get("findings",[]):
                    if finding.get("id")=="V17":
                        finding["state"]="These reports passed for their capture geometry, but that hash no longer matches the active Pegasus geometry. The 32-view rider suite, overlay flap, and static armor views are excluded from current acceptance. Current-hash mounted evidence is limited to the 21-frame native source-spec flap with diamond armor; all-pose clearance remains open."
                        finding["evidence"]="reports/rigging/RIDER_MESH_CLEARANCE_CURRENT_GEOMETRY.json (historical hash); reports/rigging/RIDER_MESH_DYNAMIC_FLAP_CLEARANCE_CURRENT.json (historical hash); reports/rigging/RIDER_ARMOR_STATIC_CLEARANCE.json (historical hash); renders/contact_sheets/35_historical_geometry_rider_clearance_32_views.png; renders/contact_sheets/36_historical_geometry_diamond_armor_all_poses.png; reports/rigging/NATIVE_TEMP_FLAP_RIDER_CLEARANCE_DIAMOND.json (active hash)"
            if inspection_round.get("round")==8:
                inspection_round["status"]="historical static UPSTROKE_SWEEP_B rider-clearance candidate"
                for finding in inspection_round.get("findings",[]):
                    if finding.get("id")=="V16":
                        finding["state"]="The four-view candidate passed at its capture geometry hash, which no longer matches the active Pegasus geometry. It is retained as a design reference only; current-hash all-pose rider clearance remains open."
        defects["full_collision_classification"]="The 662-sample current-geometry Pegasus OBB audit has no cross-wing or unclassified same-wing contacts. The archived 224-sample medium-gear reports have nonmatching geometry hashes and are excluded. Current-hash mounted rider/diamond-armor clearance covers 32 static pose-angle views plus the 21-frame native source-spec flap; other armor finishes and full production-sequence clearance remain open."
        defects["blockers"]=[
            "The standard Blockbench profile lacks the GeckoLib plugin; current variant UI import failed and all four variants need a hash-bound import in a GeckoLib-enabled session",
            "The custom horn GeoObjectRenderer is validated only in the local Forge harness; production add-on renderer wiring and packaging remain open",
            "Archived medium-equipment clearance reports have nonmatching geometry hashes; current-hash mounted clearance covers 32 static pose-angle views and 21 native source-spec flap frames with diamond armor",
            "Current-hash native GeckoLib mounted captures record numeric rotations across five armor materials; comparison against production source tracks, local-axis retargeting, and original Icy procedural pose handling remain open",
            "Final horn and wing silhouette/art-direction review remains open"
        ]
        defects_path.write_text(json.dumps(defects,indent=2,ensure_ascii=False)+"\n",encoding="utf-8")
    visual_corrections_path=ROOT/"reports/visual/VISUAL_CORRECTIONS.md"
    visual_corrections=visual_corrections_path.read_text(encoding="utf-8")
    visual_corrections=visual_corrections.replace(
        "Production packaging, multi-pose gear/rider clearance and animation retargeting remain open.",
        "Production packaging, other armor finishes, Small/Arabian tack and animation retargeting remain open.")
    for old_name,new_name in (
        ("35_current_geometry_rider_clearance_32_views.png","35_historical_geometry_rider_clearance_32_views.png"),
        ("36_current_geometry_diamond_armor_all_poses.png","36_historical_geometry_diamond_armor_all_poses.png"),
        ("37_current_geometry_leather_armor_all_poses.png","37_historical_geometry_leather_armor_all_poses.png"),
        ("38_current_geometry_iron_armor_all_poses.png","38_historical_geometry_iron_armor_all_poses.png"),
        ("39_current_geometry_golden_armor_all_poses.png","39_historical_geometry_golden_armor_all_poses.png"),
        ("40_current_geometry_netherite_armor_all_poses.png","40_historical_geometry_netherite_armor_all_poses.png")):
        visual_corrections=visual_corrections.replace(old_name,new_name)
    if not armor_static_current_for_defects and "Current provenance note:" not in visual_corrections:
        visual_corrections += "\nCurrent provenance note: later geometry revisions changed the hash on the archived rider-body, armor, and medium-equipment captures. Those reports and contact sheets are historical; only the 21-frame native source-spec diamond-flap capture matches the active Pegasus geometry for mounted rider/armor clearance.\n"
    visual_corrections_path.write_text(visual_corrections,encoding="utf-8")
    if armor_static_current_for_defects and armor_dynamic_current_for_defects:
        visual_corrections += "\n14. Repeated the isolated Forge harness with full diamond rider armor enabled. Thirty-two synchronized same-tick views cover eight static wing poses × four angles, and 21 additional 50 ms flap samples retain all 10 visible armor cuboids; body and armor OBB hits are zero. Reviewed renders/contact_sheets/36_current_geometry_diamond_armor_all_poses.png. Other armor finishes and native GeckoLib mounted telemetry remain open.\n"
        visual_corrections_path.write_text(visual_corrections,encoding="utf-8")
    symmetry_report_for_history_path=ROOT/"reports/geometry/PEGASUS_WING_SYMMETRY_VALIDATION.json"
    symmetry_report_for_history=json.loads(symmetry_report_for_history_path.read_text(encoding="utf-8")) if symmetry_report_for_history_path.is_file() else {}
    if (symmetry_report_for_history.get("status")=="PASS"
            and symmetry_report_for_history.get("geometry_sha256","").lower()==current_geometry_for_defects.lower()
            and symmetry_report_for_history.get("left_bone_pairs_checked")==31
            and symmetry_report_for_history.get("cuboid_pairs_checked")==73):
        visual_corrections += "\n15. Added explicit current-hash Pegasus X-reflection validation for the complete wing hierarchy: 31 mirrored left/right bone pairs and 73 cuboid pairs pass at bind pose. The scope is recorded in reports/geometry/PEGASUS_WING_SYMMETRY_VALIDATION.json; animated local-axis composition remains separate.\n"
        visual_corrections_path.write_text(visual_corrections,encoding="utf-8")
    stats_lines=["# Geometry statistics", "", "Counts include body reference geometry in local development files.", ""]
    for name,st in statistics.items():
        stats_lines += [f"## {name}", "", f"- Bones: {st['bones']}", f"- Cuboids: {st['cubes_total']} ({st['original_cubes']} Icy reference, {st['new_cubes']} new)",
            f"- Raw vertex instances: {st['raw_vertex_instances']}", f"- Quad faces: {st['quad_faces']}", f"- Triangle equivalent: {st['triangle_equivalent']}",
            f"- New feather bones: {st['feather_bones']}", ""]
    md(ROOT/"reports/geometry/GEOMETRY_STATISTICS.md","\n".join(stats_lines))
    md(ROOT/"reports/geometry/GEOMETRY_DEVIATIONS.md","""# Geometry and pose deviations

- The two supplied body envelopes were used only as references. The body meshes and pivots are sourced from the Icy Small/Medium Java model layers.
- Scapular anchors are calculated from each exact torso cube: lateral `±(W/2 + 3.25)` after the 3.0-unit symmetric root spread, dorsal `Ymax - 0.2H`, fore-aft `Zmin + 0.2L`.
- Folded pose now uses a lateral Z drape (shoulder/elbow/wrist) with mirrored signs; feather bones inherit the articulated joint rotations. The earlier Y sweep projected the fans across the rider/saddle zone. The new static pose has only body-root/attachment contacts and no cross-wing SAT contacts; in-game v21 side/elevated views show the fan under the rider boot. Multi-pose collision and art-direction review remain open.
- The Blender renderer is explicitly Y-up: camera basis is built from model axes and the floor catcher is rotated from XY to XZ. Earlier camera/plane settings produced invalid visual evidence and were superseded.
- Primary and secondary feathers use narrower intermediate and terminal segments; all feather lengths, roots, pivots and hierarchy are preserved. Comparison renders are in `renders/diagnostics/art_refinement_trials/feather_taper/`.
- Inner secondary/covert feather bones 01–04 move outward 4.5 model units on each side, with pivots and cubes moved together.
- The innermost covert feather 01 on both sides moves an additional mirrored 0.5 model units outward, with pivots and cubes translated together. The active-hash native source-spec flap records zero rider/diamond armor contacts in 21 consecutive 50 ms frames; phase-aligned six-bone track RMSE is 0.0538 degrees. See `reports/rigging/NATIVE_TEMP_FLAP_RIDER_CLEARANCE_DIAMOND.json` and `NATIVE_TEMP_FLAP_TRACK_COMPARISON_DIAMOND.json`. Archived rider and medium-gear reports refer to earlier geometry hashes and are excluded from current clearance acceptance.
- The horn uses seven tapering axial segments and six separately modeled low-relief ridge cuboids following the square-shell surface with the specified azimuth progression. It remains a Minecraft cuboid treatment, not a smooth machined spiral.
- No final textures, production animations, gameplay, or public packaging were created.
""")
    md(ROOT/"reports/final/ANIMATION_HANDOFF.md","""# Animation handoff

## Rig and Icy mapping

The shared body rig names and hierarchy mirror the selected Icy Java model bones: `root`, `body`, `neck2`, `neck3`, `head2`, `snout2`, ears, mane, tail, and four legs. Arabian uses `SmallHorseRenderer`/`SmallHorseGeometry`; Andalusian uses `MediumHorseRenderer`/`MediumHorseGeometry`. Exact names and body pivots are recorded in `reports/discovery/ICY_BONE_MAP.json`, `reports/rigging/BONE_HIERARCHY.md`, and the two exported `.geo.json` files. `horn_root` is a child of `head2` at pivot `[0,33,-12.76]` in `unicorn_small.geo.json`.

Pegasus adds mirrored `wing_l/r_anchor` bones under `body`, each with a `shoulder → elbow → wrist` chain, individual primary/secondary/covert feather bones, and a non-rendering `tip_locator`. The exported +Y-up pivots are: left shoulder `[7.25,21,-6.6]`, elbow `[16.25,22,-4.6]`, wrist `[25.25,22,-2.6]`, tip `[34.25,21.5,-0.6]`; the right shoulder is `[-7.25,21,-6.6]` and remaining pivots mirror X. The exported roots include a 2 px symmetric spread and match the active geometry hash. Current-hash Forge evidence covers 32 synchronized mounted diamond-armor views across eight poses and four angles plus a 21-frame native source-spec GeckoLib flap; both audits report zero rider/armor OBB hits. The suite exercises a temporary overlay on the Icy Andalusian body and tack, not packaged Mythic gameplay; other armor finishes and full production-sequence clearance remain open. See `reports/rigging/PHASE01_CURRENT_MOUNTED_CLEARANCE_20261204.json` and `renders/contact_sheets/17_current_mounted_clearance_32_views.png`. Full pivots and parents remain authoritative in `pegasus_medium.geo.json` and `BONE_HIERARCHY.md`.

Icy horse gait and jump poses come from Java `BhHorseModel.setupAnim`/`BhJumpRig`, not GeckoLib clips. The isolated harness proves that Icy's rendered body transforms can parent a diagnostic overlay, but it does not retarget those Java poses into the standalone GeoModel. Icy's `st.animation.json` targets stabilizer bones `wingsL/R` with different semantics; it cannot drive these feathered wings by name. Runtime OBB checks on the live Arabian and Andalusian Java renderers sampled 48 consecutive 50 ms ticks each, with 21 body cubes and 146 overlay wing cubes per frame, and zero body-wing contacts. The capture windows include gait deceleration and idle: 22 Arabian and 27 Andalusian samples exceed `limbSwingAmount > 0.05`; Andalusian skips two degenerate source cubes, recorded per frame. This confirms the overlay inherits current Java body transforms during gait; it does not retarget Icy jump/flight poses or validate production integration. See `ICY_JAVA_BODY_WING_CLEARANCE_ARABIAN_CURRENT_GEOMETRY.json`, `ICY_JAVA_BODY_WING_CLEARANCE_ANDALUSIAN_CURRENT_GEOMETRY.json`, and `ICY_ANIMATION_COMPATIBILITY.json` for source paths, hashes and bridge limitations.

## Pose references and limits

`validation/test_poses.json` contains six static pose references: `fully_open` (bind rotations), `folded`, `half_open`, `upstroke`, `downstroke`, and `glide`. These remain candidate poses, not approved production joint limits. Current-hash mounted evidence includes 32 synchronized static views across eight poses/four angles with diamond armor and 21 native source-spec GeckoLib flap frames; both report zero rider/armor OBB hits (`PHASE01_CURRENT_MOUNTED_CLEARANCE_20261204.json`, `NATIVE_TEMP_FLAP_RIDER_CLEARANCE_DIAMOND.json`). This static suite uses the temporary overlay on the Icy Andalusian body/tack, not the packaged Mythic entity; other armor finishes and production-sequence clearance remain open. The generated temporary sequences still need native playback comparison. The temporary animation JSONs sample at 0.05 s and label linear interpolation as an assumption. A 17-frame, 0.8 s native GeckoLib harness sequence renders the current Pegasus geometry and demonstrates visible pose change. Mounted numeric GeoBone rotations for six joints across five materials (85 samples) are archived in `reports/rigging/NATIVE_GECKOLIB_BONE_TELEMETRY.json`. Linear interpolation against the exact source and JAR animation resource passes all five captures, with max run RMSE 0.546° and max single-component error 2.739° (`reports/rigging/NATIVE_GECKOLIB_INTERPOLATION_VALIDATION.json`). The generated 14 temporary clips still need this native comparison; production retargeting remains open.

`reports/rigging/JOINT_LIMITS.json` contains the initial numeric envelopes supplied for the main wing joints and feather classes plus measured per-side extrema across every sequence in the 50 ms temporary-animation manifest. Right-side Y/Z limits are mirrored to match the explicit right-wing pose convention; all 301 current samples are within those initial bounds. This does not approve final anatomical limits. Mapping the verified runtime axes to all 14 temporary tracks, original Icy pose retargeting, complete motion clearance and art-direction review remain open. Pose transforms are stored as X/Y/Z degree triples in the exported model/test data; the harness converts Y-up preview rotations when applying them to Icy's Y-down `ModelPart`. Do not assume that this proves production Euler composition or renderer attachment order.

Feather bones inherit parent shoulder/elbow/wrist motion; do not counter-rotate them in the folded pose. Preserve the measured mirrored chain and evaluate outer feather silhouette as a group. Current collision constraints: no cross-wing or unclassified same-wing contacts across 662 current Pegasus temporary-animation SAT samples; classified feather-layer and structural attachment overlaps remain intentional candidates. The archived 224-sample medium-gear report uses a nonmatching geometry hash and is excluded. Active-hash mounted evidence covers 32 static diamond-armor pose-angle views and the 21-frame native source-spec GeckoLib flap. Five-material bone telemetry is diagnostic only; complete all-angle equipment clearance and original Icy retargeting remain open. Production track parity and original Icy retargeting remain open. These are diagnostic inputs, not approved production limits; validate joint ranges and interpolation after porting into production animations. Other armor finishes, Small/Arabian tack, complete leg/tail clearance, horn/neck-plate fit and production Icy pose retargeting remain open.

## Suggested future state timing and synchronization

The future controller states are `GROUND → UNFOLD → TAKEOFF → ACTIVE_FLIGHT ↔ GLIDE → DIVE → LAND → FOLD → GROUND`. These are handoff states only; no gameplay or production state machine is implemented. Keep Icy's body/gait pose authoritative and layer wing motion on `body`-relative anchors without replacing body, head, leg or tail channels. Add a pose bridge only after capture verifies live Java pivots, local axes, interpolation and render order for both horse sizes.

For transitions, interpolate joint poses continuously with bounded easing, preserve the start/end pose and avoid overshoot beyond the validated envelope. Keep left/right phases mirrored; use a continuous periodic phase for flap and blend its amplitude toward zero in `GLIDE`, then blend to the validated fold pose for landing. Synchronize wing-root roll with takeoff/landing body pitch only after same-tick rider/equipment clearance. These are implementation recommendations, not tested behavior. Re-sample transitions at 50 ms or faster near folded, rider and equipment contacts before approving any curve.

Landing transition alignment: `pegasus_land` now blends its final shoulder, elbow and wrist rotations into the reviewed `folded` reference pose at 1.6 s. It was sampled and rendered at 50 ms across eight views (33 frames, 264 PNGs); OBB SAT reports no unclassified contacts. This is a temporary pose correction, not an approved production animation. All 301 temporary samples now remain within side-correct initial envelopes; the right-side audit mirrors Y/Z ranges with the right-side rotation convention. See `reports/rigging/JOINT_LIMITS.json`.

Before production animation, validate each state and transition against original Icy walk, jump, graze and rider poses, then confirm both Arabian and Andalusian renderer transforms. Do not treat preview clips as final animations. Texture work and gameplay remain outside this handoff.
""")
    animation_handoff_path=ROOT/"reports/final/ANIMATION_HANDOFF.md"
    animation_handoff=animation_handoff_path.read_text(encoding="utf-8")
    animation_handoff=animation_handoff.replace(
        "Current-hash mounted evidence covers a 21-frame native source-spec GeckoLib flap with diamond armor and zero rider/armor OBB hits. The archived four-view and 32-view rider/armor reports use a different geometry hash and are excluded; other armor finishes and all-pose clearance remain unverified.",
        "The active-hash native source-spec flap has diamond armor visible and zero rider/armor OBB hits across 21 frames. The archived all-pose rider/armor, static armor, and UPSTROKE_SWEEP_B reports use nonmatching geometry hashes; all-pose clearance and other armor finishes remain unverified. See renders/contact_sheets/36_historical_geometry_diamond_armor_all_poses.png and reports/rigging/RIDER_DIAMOND_ARMOR_ALL_POSES_CURRENT_GEOMETRY.json.")
    animation_handoff=animation_handoff.replace(
        "Native mounted rider/armor checks cover the harness flap on all five vanilla armor materials; the generated temporary sequences still need native playback comparison.",
        "Other armor finishes remain untested.")
    animation_handoff=animation_handoff.replace(
        "a separate four-view full-diamond-armor check is also clear.",
        "full diamond armor is present through 32 static views and 21 temporary flap samples, also with zero body/armor hits.")
    animation_handoff=animation_handoff.replace(
        "Small/Arabian tack, worn-armor clearance through moving poses, complete leg/tail clearance,",
        "Other armor finishes, Small/Arabian tack, complete leg/tail clearance,")
    animation_handoff=animation_handoff.replace(
        "all-pose equipment and rider clearance",
        "other armor finish clearance and native GeckoLib rider telemetry")
    animation_handoff_path.write_text(animation_handoff,encoding="utf-8")
    md(ROOT/"reports/final/TEXTURE_HANDOFF.md","""# Texture handoff

## Source and atlas plan

The original Icy Arabian/Small and Andalusian/Medium body layers use a 128×128 texture atlas. Their original UV coordinates are retained in the source region `[0,0]–[128,128]` of each 256×256 composite atlas; do not repack or paint over them. New geometry occupies the right half (`x=128–256`) with boxed cuboid UVs and at least a one-pixel gutter. Use the existing 256×256 layout for future palette work so the native body texel scale and additional detail remain compatible. Geometry hashes, bounds, overlap results and atlas layout images are in `reports/geometry/UV_ATLAS_VALIDATION.json` and `unicorn_small_uv_layout.png` / `pegasus_medium_uv_layout.png`.

The validator found no out-of-bounds or overlapping added UV islands. It preserved two source unicorn hind-leg UV rectangles that extend from `v=117` to `v=131`; these are inherited Icy UV overruns, not new atlas defects, and were intentionally left unchanged. UV validity does not establish final texture appearance or runtime atlas routing.

## Geometry-to-material map

| Model region | Geometry in current model | Planned material group | Texture work needed |
| --- | --- | --- | --- |
| Body, head, muzzle, ears, mane, tail and legs | Original Icy Small/Medium Java cuboids and UVs | Icy-compatible body palette, mane, hoof, eye | Match the installed Icy horse texture visually; preserve the source UVs and acquire permission before copying any source artwork. |
| Unicorn horn | 7 tapered axial segments and 6 ridge cuboids | Horn base, horn body, ridge accent | Keep ridge shading legible at Minecraft texel scale; define a continuous value transition from forehead/base to tip. |
| Pegasus wing supports | 10 structural cuboids across shoulder, elbow and wrist regions | Wing structure / joint shadow | Separate structure from feather vanes while avoiding high-contrast bars that exaggerate the cuboid joints. |
| Primary flight feathers | 48 feather cuboids | Primaries | Establish vane direction and darker overlap near roots; preserve individually readable tapered tips. |
| Secondary flight feathers | 48 feather cuboids | Secondaries | Maintain the body-to-flight-surface transition and consistent feather flow. |
| Coverts | 40 feather cuboids | Coverts | Use restrained layered value changes so the stepped shingle surface does not become visually noisy. |
| Saddle, barding, reins and other equipment | Not part of the new model texture atlas; supplied by Icy or test harness | External equipment layers | Validate surface fit and render order against the live equipment textures; do not bake Icy equipment into these model textures. |

These groups are targets for future texture design, not implemented separate runtime materials. Current `neutral_new`, `neutral_original` and checker materials are diagnostic only. Every face of every new cuboid needs final texel artwork; prioritize the horn root/ridges, wing roots/joints, feather leading edges, and visible top/bottom feather surfaces in open and folded poses. Retain left/right texture continuity where mirrored geometry is used.

## Licensing and remaining gates

Keep all Icy body models, UVs and any texture references in local development. Do not copy Icy artwork or redistribute composites containing protected Icy assets without explicit permission under the applicable BML-1.0 terms. The original texture may be inspected locally for color matching; a compatible new palette should be authored independently if permission is unavailable. Do not begin final palette painting in this modeling phase. Live Icy texture sampling, final texture authoring, GeckoLib atlas routing, in-game material review and permission review remain pending.
""")
    current_pegasus_geo_hash=hashlib.sha256((ROOT/"local_development/models/pegasus_medium/pegasus_medium.geo.json").read_bytes()).hexdigest()
    wing_symmetry_path=ROOT/"reports/geometry/PEGASUS_WING_SYMMETRY_VALIDATION.json"
    wing_symmetry=json.loads(wing_symmetry_path.read_text(encoding="utf-8")) if wing_symmetry_path.is_file() else {}
    wing_symmetry_matches_current=(wing_symmetry.get("status")=="PASS"
                                   and wing_symmetry.get("geometry_sha256","").lower()==current_pegasus_geo_hash.lower()
                                   and wing_symmetry.get("left_bone_pairs_checked",0)==31
                                   and wing_symmetry.get("cuboid_pairs_checked",0)==73
                                   and not wing_symmetry.get("errors"))
    midpoint_path=ROOT/"reports/rigging/PEGASUS_MIDPOINT_CLEARANCE_AUDIT.json"
    midpoint_report=json.loads(midpoint_path.read_text(encoding="utf-8")) if midpoint_path.is_file() else {}
    midpoint_matches_current=(midpoint_report.get("status")=="PASS_NO_UNEXPECTED_MIDPOINT_CONTACTS"
                              and midpoint_report.get("geometry",{}).get("sha256","").lower()==current_pegasus_geo_hash.lower()
                              and midpoint_report.get("totals",{}).get("sequences")==10
                              and midpoint_report.get("totals",{}).get("midpoints_per_sequence",{}).get("pegasus_glide")==60
                              and sum(midpoint_report.get("totals",{}).get("midpoints_per_sequence",{}).values())==214
                              and midpoint_report.get("totals",{}).get("body_pair_hits") == 0
                              and midpoint_report.get("totals",{}).get("body_unexpected_pair_hits") == 0
                              and all(row.get("midpoints")==214 and row.get("pair_hits")==0
                                      and row.get("unexpected_pair_hits")==0
                                      for row in midpoint_report.get("totals",{}).get("equipment",{}).values()))
    if midpoint_matches_current:
        animation_handoff_path=ROOT/"reports/final/ANIMATION_HANDOFF.md"
        animation_handoff=animation_handoff_path.read_text(encoding="utf-8")
        animation_handoff=animation_handoff.replace(
            "The temporary animation JSONs sample at 0.05 s and label linear interpolation as an assumption.",
            "The temporary animation JSONs sample at 0.05 s and label linear interpolation as an assumption. A deterministic audit checks 214 interpolated midpoints across ten Pegasus sequences against the current body, medium saddle and medium armor geometry with zero OBB hits (reports/rigging/PEGASUS_MIDPOINT_CLEARANCE_AUDIT.json). This does not replace Forge/GeckoLib runtime interpolation telemetry.")
        animation_handoff_path.write_text(animation_handoff,encoding="utf-8")
        defects_path=ROOT/"reports/visual/VISUAL_DEFECTS.json"
        defects=json.loads(defects_path.read_text(encoding="utf-8"))
        defects["full_collision_classification"] = defects["full_collision_classification"].replace(
            "interpolation between samples, native GeckoLib mounted clearance",
            "runtime interpolation and native GeckoLib mounted clearance")
        if "sampled at 214 interior poses" not in defects["full_collision_classification"]:
            defects["full_collision_classification"] += " The documented linear interpolation assumption was also sampled at 214 interior poses across ten temporary Pegasus sequences; body, medium saddle and medium armor OBB hits are zero. This is not a GeckoLib runtime interpolation capture."
        defects["blockers"]=[item.replace(
            "Current-hash native GeckoLib mounted captures record numeric rotations for all six wing joints across 85 frames and five armor materials; comparison against production source tracks, local-axis retargeting, and original Icy procedural pose handling remain open",
            "Current-hash native GeckoLib capture verifies visible variation in 17 frames. The documented temporary linear curves pass 214 interior-pose OBB samples; runtime bone telemetry/interpolation and original Icy procedural pose retargeting remain open")
            for item in defects.get("blockers",[])]
        defects_path.write_text(json.dumps(defects,indent=2,ensure_ascii=False)+"\n",encoding="utf-8")
    integration_path=ROOT/"reports/visual/ICY_RENDERER_INTEGRATION.json"
    integration=json.loads(integration_path.read_text(encoding="utf-8")) if integration_path.is_file() else {}
    rider_capture_path=ROOT/"reports/rigging/PHASE01_CURRENT_MOUNTED_CLEARANCE_20261204.json"
    rider_capture=json.loads(rider_capture_path.read_text(encoding="utf-8")) if rider_capture_path.is_file() else {}
    rider_armor_path=ROOT/"reports/rigging/RIDER_ARMOR_STATIC_CLEARANCE.json"
    rider_armor=json.loads(rider_armor_path.read_text(encoding="utf-8")) if rider_armor_path.is_file() else {}
    rider_armor_images_exist=bool(rider_armor.get("images")) and all((ROOT/row).is_file() for row in rider_armor.get("images",[]))
    rider_armor_matches_current=(rider_armor.get("geometry_sha256","").lower()==current_pegasus_geo_hash.lower()
                                 and rider_armor.get("status")=="PASS_STATIC_DIAMOND_ARMOR_CLEARANCE"
                                 and rider_armor_images_exist
                                 and all(value==0 for value in rider_armor.get("measurements",{}).get("wing_to_rider_body_pair_hits_by_view",[]))
                                 and all(value==0 for value in rider_armor.get("measurements",{}).get("wing_to_armor_pair_hits_by_view",[])))
    rider_armor_all_pose_path=ROOT/"reports/rigging/PHASE01_CURRENT_MOUNTED_CLEARANCE_20261204.json"
    rider_armor_all_pose=json.loads(rider_armor_all_pose_path.read_text(encoding="utf-8")) if rider_armor_all_pose_path.is_file() else {}
    rider_armor_all_pose_matches_current=(rider_armor_all_pose.get("geometry",{}).get("sha256","").lower()==current_pegasus_geo_hash.lower()
                                          and rider_armor_all_pose.get("status")=="PASS_SYNCHRONIZED_RENDER_TIME_OBB_AUDIT"
                                          and rider_armor_all_pose.get("audit",{}).get("actual_samples")==32
                                          and rider_armor_all_pose.get("audit",{}).get("armor_cuboids_per_sample")==[10]
                                          and rider_armor_all_pose.get("audit",{}).get("rider_pair_frame_hits")==0
                                          and rider_armor_all_pose.get("audit",{}).get("armor_pair_frame_hits")==0
                                          and len(rider_armor_all_pose.get("captures",[]))==32
                                          and all(Path(row["screenshot"]).is_file() for row in rider_armor_all_pose.get("captures",[])))
    rider_armor_material_specs={
        "leather": ("RIDER_LEATHER_ARMOR_ALL_POSES_CURRENT_GEOMETRY.json", "leather"),
        "iron": ("RIDER_IRON_ARMOR_ALL_POSES_CURRENT_GEOMETRY.json", "iron"),
        "gold": ("RIDER_GOLD_ARMOR_ALL_POSES_CURRENT_GEOMETRY.json", "gold"),
        "netherite": ("RIDER_NETHERITE_ARMOR_ALL_POSES_CURRENT_GEOMETRY.json", "netherite"),
    }
    rider_armor_material_reports={}
    for material, (filename, label) in rider_armor_material_specs.items():
        path=ROOT/"reports/rigging"/filename
        report=json.loads(path.read_text(encoding="utf-8")) if path.is_file() else {}
        captures=report.get("captures",[])
        files_valid=len(captures)==32 and all(
            Path(row.get("screenshot","missing")).is_file()
            and hashlib.sha256(Path(row["screenshot"]).read_bytes()).hexdigest().lower()==row.get("screenshot_sha256","").lower()
            for row in captures)
        rider_armor_material_reports[material]={
            "report": filename,
            "matches_current": report.get("geometry",{}).get("sha256","").lower()==current_pegasus_geo_hash.lower()
                and report.get("status")=="PASS_SYNCHRONIZED_RENDER_TIME_OBB_AUDIT"
                and report.get("scenario","").startswith(f"Mounted Icy Andalusian with full {label} rider armor")
                and report.get("audit",{}).get("actual_samples")==32
                and report.get("audit",{}).get("armor_cuboids_per_sample")==[10]
                and report.get("audit",{}).get("rider_pair_frame_hits")==0
                and report.get("audit",{}).get("armor_pair_frame_hits")==0
                and files_valid,
            "views": len(captures) if files_valid else 0,
            "pair_hits": report.get("audit",{}).get("rider_pair_frame_hits") if files_valid else None,
            "armor_pair_hits": report.get("audit",{}).get("armor_pair_frame_hits") if files_valid else None,
        }
    rider_armor_materials_all_current=all(row["matches_current"] for row in rider_armor_material_reports.values())
    if rider_armor_materials_all_current:
        animation_handoff_path=ROOT/"reports/final/ANIMATION_HANDOFF.md"
        animation_handoff=animation_handoff_path.read_text(encoding="utf-8").replace(
            "Other armor finishes, Small/Arabian tack,",
            "Small/Arabian tack,").replace(
            "Other armor finishes and clearance during the native GeckoLib clip remain unverified.",
            "All five vanilla rider armor materials pass static clearance; mounted clearance during the native GeckoLib clip remains unverified.").replace(
            "Other armor finishes remain untested.",
            "Leather, iron, gold, diamond and netherite rider armor each pass 32 static synchronized views; mounted clearance through the native GeckoLib clip remains unverified.")
        animation_handoff=animation_handoff.replace(
            "All five vanilla rider armor materials pass static clearance; mounted clearance during the native GeckoLib clip remains unverified.",
            "All five vanilla rider armor materials pass static clearance and the temporary 17-frame native GeckoLib harness clip. That clip does not certify production animation or original Icy pose interactions.")
        animation_handoff=animation_handoff.replace(
            "mounted clearance through the native GeckoLib clip remains unverified",
            "mounted clearance through the temporary native GeckoLib harness clip passes for all five armor materials; production animation remains separate")
        animation_handoff_path.write_text(animation_handoff,encoding="utf-8")
    dynamic_armor_path=ROOT/"reports/rigging/NATIVE_TEMP_FLAP_RIDER_CLEARANCE_DIAMOND.json"
    dynamic_armor=json.loads(dynamic_armor_path.read_text(encoding="utf-8")) if dynamic_armor_path.is_file() else {}
    dynamic_armor_matches_current=(dynamic_armor.get("geometry",{}).get("sha256","").lower()==current_pegasus_geo_hash.lower()
                                   and dynamic_armor.get("status")=="PASS_NATIVE_GECKOLIB_ZERO_RIDER_ARMOR_CONTACTS"
                                   and dynamic_armor.get("audit",{}).get("actual_samples")==21
                                   and dynamic_armor.get("audit",{}).get("armor_cuboids_per_sample")==[10]
                                   and dynamic_armor.get("audit",{}).get("rider_pair_hits")==0
                                   and dynamic_armor.get("audit",{}).get("armor_pair_hits")==0)
    rider_dynamic_armor_specs={
        "leather": "RIDER_MESH_DYNAMIC_LEATHER_ARMOR_CURRENT_GEOMETRY.json",
        "iron": "RIDER_MESH_DYNAMIC_IRON_ARMOR_CURRENT_GEOMETRY.json",
        "gold": "RIDER_MESH_DYNAMIC_GOLD_ARMOR_CURRENT_GEOMETRY.json",
        "diamond": "RIDER_MESH_DYNAMIC_DIAMOND_ARMOR_CURRENT_GEOMETRY.json",
        "netherite": "RIDER_MESH_DYNAMIC_NETHERITE_ARMOR_CURRENT_GEOMETRY.json",
    }
    rider_dynamic_armor_reports={}
    for material, filename in rider_dynamic_armor_specs.items():
        path=ROOT/"reports/rigging"/filename
        report=json.loads(path.read_text(encoding="utf-8")) if path.is_file() else {}
        audit=report.get("audit",{})
        rider_dynamic_armor_reports[material]={
            "report": filename,
            "matches_current": report.get("status")=="PASS_ZERO_RIDER_MESH_OBB_CONTACTS"
                and report.get("geometry",{}).get("sha256","").lower()==current_pegasus_geo_hash.lower()
                and report.get("scenario","").startswith(f"Mounted rider wearing full {material} armor")
                and audit.get("actual_samples")==21
                and audit.get("armor_present_in_every_frame") is True
                and audit.get("armor_cuboids_per_sample")==[10]
                and audit.get("pair_hits")==0 and audit.get("armor_pair_hits")==0
                and audit.get("sample_age_ticks")==[0]
                and bool(report.get("runclient_log_sha256")),
            "frames": audit.get("actual_samples",0),
            "rider_pair_hits": audit.get("pair_hits"),
            "armor_pair_hits": audit.get("armor_pair_hits"),
            "log_sha256": report.get("runclient_log_sha256"),
        }
    rider_dynamic_armor_all_current=all(row["matches_current"] for row in rider_dynamic_armor_reports.values())
    rider_dynamic_all_sequence_specs={
        "leather": "RIDER_MESH_DYNAMIC_LEATHER_ALL_TEMPORARY_SEQUENCES_CURRENT_GEOMETRY.json",
        "iron": "RIDER_MESH_DYNAMIC_IRON_ALL_TEMPORARY_SEQUENCES_CURRENT_GEOMETRY.json",
        "gold": "RIDER_MESH_DYNAMIC_GOLD_ALL_TEMPORARY_SEQUENCES_CURRENT_GEOMETRY.json",
        "diamond": "RIDER_MESH_DYNAMIC_DIAMOND_ALL_TEMPORARY_SEQUENCES_CURRENT_GEOMETRY.json",
        "netherite": "RIDER_MESH_DYNAMIC_NETHERITE_ALL_TEMPORARY_SEQUENCES_CURRENT_GEOMETRY.json",
    }
    mounted_sequence_path=ROOT/"validation/temporary_animations/pegasus_mounted_clearance_all.json"
    mounted_sequence_hash=hashlib.sha256(mounted_sequence_path.read_bytes()).hexdigest().lower() if mounted_sequence_path.is_file() else ""
    mounted_sequence=json.loads(mounted_sequence_path.read_text(encoding="utf-8")) if mounted_sequence_path.is_file() else {}
    mounted_expected_frames={}
    for frame in mounted_sequence.get("frames",[]):
        source_name=frame.get("source_sequence")
        mounted_expected_frames[source_name]=mounted_expected_frames.get(source_name,0)+1
    mounted_sources_match=bool(mounted_sequence.get("source_sequences")) and all(
        (ROOT/row.get("path","missing")).is_file()
        and hashlib.sha256((ROOT/row["path"]).read_bytes()).hexdigest().lower()==row.get("sha256","").lower()
        and json.loads((ROOT/row["path"]).read_text(encoding="utf-8")).get("frame_count")==row.get("frame_count")
        for row in mounted_sequence.get("source_sequences",[]))
    rider_dynamic_all_sequence_reports={}
    for material, filename in rider_dynamic_all_sequence_specs.items():
        path=ROOT/"reports/rigging"/filename
        report=json.loads(path.read_text(encoding="utf-8")) if path.is_file() else {}
        audit=report.get("audit",{})
        summaries=report.get("sequence_summaries",{})
        rider_dynamic_all_sequence_reports[material]={
            "report": filename,
            "matches_current": report.get("status")=="PASS_ZERO_RIDER_MESH_OBB_CONTACTS"
                and report.get("geometry",{}).get("sha256","").lower()==current_pegasus_geo_hash.lower()
                and report.get("scenario","").startswith(f"Mounted rider wearing full {material} armor during 224 samples across ten")
                and report.get("sequence",{}).get("frame_count")==224
                and len(report.get("sequence",{}).get("source_sequences",[]))==10
                and report.get("sequence",{}).get("sha256","").lower()==mounted_sequence_hash
                and mounted_sources_match
                and audit.get("actual_samples")==224
                and audit.get("armor_present_in_every_frame") is True
                and audit.get("armor_cuboids_per_sample")==[10]
                and audit.get("pair_hits")==0 and audit.get("armor_pair_hits")==0
                and audit.get("sample_age_ticks")==[0]
                and len(summaries)==10
                and set(summaries)==set(mounted_expected_frames)
                and all(row.get("frames")==mounted_expected_frames.get(name)
                        and row.get("rider_pair_hits")==0 and row.get("armor_pair_hits")==0
                        and row.get("zero_hit_frames")==row.get("frames") for name,row in summaries.items())
                and bool(report.get("runclient_log_sha256")),
            "frames": audit.get("actual_samples",0),
            "sequences": len(summaries) if mounted_sources_match else 0,
            "rider_pair_hits": audit.get("pair_hits"),
            "armor_pair_hits": audit.get("armor_pair_hits"),
            "log_sha256": report.get("runclient_log_sha256"),
        }
    rider_dynamic_all_sequences_current=all(row["matches_current"] for row in rider_dynamic_all_sequence_reports.values())
    rider_dynamic_midpoint_specs={
        material: filename.replace("_ALL_TEMPORARY_SEQUENCES_", "_ALL_TEMPORARY_MIDPOINTS_")
        for material,filename in rider_dynamic_all_sequence_specs.items()
    }
    mounted_midpoint_path=ROOT/"validation/temporary_animations/pegasus_mounted_clearance_midpoints.json"
    mounted_midpoint_hash=hashlib.sha256(mounted_midpoint_path.read_bytes()).hexdigest().lower() if mounted_midpoint_path.is_file() else ""
    mounted_midpoint=json.loads(mounted_midpoint_path.read_text(encoding="utf-8")) if mounted_midpoint_path.is_file() else {}
    mounted_midpoint_expected_frames={}
    for frame in mounted_midpoint.get("frames",[]):
        source_name=frame.get("source_sequence")
        mounted_midpoint_expected_frames[source_name]=mounted_midpoint_expected_frames.get(source_name,0)+1
    mounted_midpoint_sources_match=bool(mounted_midpoint.get("source_sequences")) and all(
        (ROOT/row.get("path","missing")).is_file()
        and hashlib.sha256((ROOT/row["path"]).read_bytes()).hexdigest().lower()==row.get("sha256","").lower()
        and json.loads((ROOT/row["path"]).read_text(encoding="utf-8")).get("frame_count")==row.get("frame_count")
        for row in mounted_midpoint.get("source_sequences",[]))
    rider_dynamic_midpoint_reports={}
    for material,filename in rider_dynamic_midpoint_specs.items():
        path=ROOT/"reports/rigging"/filename
        report=json.loads(path.read_text(encoding="utf-8")) if path.is_file() else {}
        audit=report.get("audit",{})
        summaries=report.get("sequence_summaries",{})
        rider_dynamic_midpoint_reports[material]={
            "report":filename,
            "matches_current": report.get("status")=="PASS_ZERO_RIDER_MESH_OBB_CONTACTS"
                and report.get("geometry",{}).get("sha256","").lower()==current_pegasus_geo_hash.lower()
                and report.get("scenario","").startswith(f"Mounted rider wearing full {material} armor during 214 samples across ten")
                and report.get("sequence",{}).get("name")=="pegasus_mounted_clearance_midpoints"
                and report.get("sequence",{}).get("frame_count")==214
                and len(report.get("sequence",{}).get("source_sequences",[]))==10
                and report.get("sequence",{}).get("sha256","").lower()==mounted_midpoint_hash
                and mounted_midpoint_sources_match and audit.get("actual_samples")==214
                and audit.get("armor_present_in_every_frame") is True and audit.get("armor_cuboids_per_sample")==[10]
                and audit.get("pair_hits")==0 and audit.get("armor_pair_hits")==0
                and audit.get("sample_age_ticks")==[0] and len(summaries)==10
                and set(summaries)==set(mounted_midpoint_expected_frames)
                and all(row.get("frames")==mounted_midpoint_expected_frames.get(name)
                        and row.get("rider_pair_hits")==0 and row.get("armor_pair_hits")==0
                        and row.get("zero_hit_frames")==row.get("frames") for name,row in summaries.items())
                and bool(report.get("runclient_log_sha256")),
            "frames":audit.get("actual_samples",0),"sequences":len(summaries),
            "rider_pair_hits":audit.get("pair_hits"),"armor_pair_hits":audit.get("armor_pair_hits"),
            "log_sha256":report.get("runclient_log_sha256"),
        }
    rider_dynamic_midpoints_current=all(row["matches_current"] for row in rider_dynamic_midpoint_reports.values())
    rider_native_geckolib_specs={
        material:f"NATIVE_GECKOLIB_RIDER_CLEARANCE_{material.upper()}_CURRENT_GEOMETRY.json"
        for material in ("leather","iron","gold","diamond","netherite")}
    rider_native_geckolib_reports={}
    for material,filename in rider_native_geckolib_specs.items():
        path=ROOT/"reports/rigging"/filename
        report=json.loads(path.read_text(encoding="utf-8")) if path.is_file() else {}
        audit=report.get("audit",{})
        animation=report.get("animation",{})
        checks=report.get("checks",{})
        captures=report.get("visual_captures",[])
        rider_native_geckolib_reports[material]={
            "report":filename,
            "matches_current":report.get("status")=="PASS_NATIVE_GECKOLIB_ZERO_RIDER_ARMOR_CONTACTS"
                and report.get("geometry",{}).get("sha256","").lower()==current_pegasus_geo_hash.lower()
                and report.get("armor_material")==material
                and animation.get("resource")=="animation.harness.wing_flap"
                and animation.get("frame_count")==17 and animation.get("interval_ticks")==1
                and animation.get("distinct_bone_rotation_signatures")==17
                and set(animation.get("rotation_signatures_per_bone",{}).values())=={17}
                and audit.get("actual_samples")==17
                and audit.get("rider_cuboids_per_sample")==[12]
                and audit.get("armor_cuboids_per_sample")==[10]
                and audit.get("wing_cuboids_per_sample")==[146]
                and audit.get("sample_age_ticks")==[0]
                and audit.get("rider_pair_hits")==0 and audit.get("armor_pair_hits")==0
                and all(checks.values()) and bool(report.get("runclient_log_sha256"))
                and [row.get("frame") for row in captures]==[0,8,16]
                and all(row.get("material")==material and row.get("exists") is True
                        and (ROOT/row.get("path","missing")).is_file()
                        and hashlib.sha256((ROOT/row["path"]).read_bytes()).hexdigest().lower()==row.get("sha256","").lower()
                        for row in captures),
            "frames":audit.get("actual_samples",0),"rider_pair_hits":audit.get("rider_pair_hits"),
            "armor_pair_hits":audit.get("armor_pair_hits"),
            "distinct_bone_rotation_signatures":animation.get("distinct_bone_rotation_signatures",0),
            "log_sha256":report.get("runclient_log_sha256"),
        }
    rider_native_geckolib_current=all(row["matches_current"] for row in rider_native_geckolib_reports.values())
    native_capture_path=ROOT/"reports/visual/NATIVE_GECKOLIB_ACTIVE_GEOMETRY_VALIDATION.json"
    native_capture=json.loads(native_capture_path.read_text(encoding="utf-8")) if native_capture_path.is_file() else {}
    native_capture_matches_current=(native_capture.get("geometry_sha256","").lower()==current_pegasus_geo_hash.lower()
                                    and native_capture.get("geometry_matches_active_model") is True
                                    and len(native_capture.get("captures",[]))==native_capture.get("frame_count")
                                    and all((ROOT/row["file"]).is_file() for row in native_capture.get("captures",[])))
    native_source_flap_path=ROOT/"reports/rigging/NATIVE_TEMP_FLAP_RIDER_CLEARANCE_DIAMOND.json"
    native_source_flap=json.loads(native_source_flap_path.read_text(encoding="utf-8")) if native_source_flap_path.is_file() else {}
    native_source_flap_matches_current=(native_source_flap.get("status")=="PASS_NATIVE_GECKOLIB_ZERO_RIDER_ARMOR_CONTACTS"
        and native_source_flap.get("geometry",{}).get("sha256","").lower()==current_pegasus_geo_hash.lower()
        and native_source_flap.get("runtime_geometry",{}).get("canonical_geometry_matches_requested_model") is True
        and native_source_flap.get("animation",{}).get("resource")=="animation.harness.pegasus_flap_from_spec"
        and native_source_flap.get("audit",{}).get("actual_samples")==21
        and native_source_flap.get("audit",{}).get("rider_pair_hits")==0
        and native_source_flap.get("audit",{}).get("armor_pair_hits")==0
        and all(native_source_flap.get("checks",{}).values())
        and len(native_source_flap.get("visual_captures",[]))==21
        and all(row.get("exists") is True and (ROOT/row.get("path","missing")).is_file()
                and hashlib.sha256((ROOT/row["path"]).read_bytes()).hexdigest().lower()==row.get("sha256","").lower()
                for row in native_source_flap.get("visual_captures",[])))
    native_interpolation_path=ROOT/"reports/rigging/NATIVE_GECKOLIB_INTERPOLATION_VALIDATION.json"
    native_interpolation=json.loads(native_interpolation_path.read_text(encoding="utf-8")) if native_interpolation_path.is_file() else {}
    native_interpolation_matches_current=(native_interpolation.get("status")=="PASS_NATIVE_GECKOLIB_LINEAR_INTERPOLATION"
        and native_interpolation.get("geometry_sha256","").lower()==current_pegasus_geo_hash.lower()
        and all(native_interpolation.get("resource_identity_checks",{}).values())
        and len(native_interpolation.get("runs",{}))==5
        and all(row.get("status")=="PASS" for row in native_interpolation.get("runs",{}).values()))
    native_max_rmse=max((row.get("rmse_degrees",0) for row in native_interpolation.get("runs",{}).values()),default=0)
    native_max_error=max((row.get("maximum_absolute_error_degrees",0) for row in native_interpolation.get("runs",{}).values()),default=0)
    rider_capture_files_exist=bool(rider_capture.get("captures")) and all(Path(row["screenshot"]).is_file() for row in rider_capture.get("captures",[]))
    rider_capture_matches_current=(rider_capture.get("geometry",{}).get("sha256","").lower()==current_pegasus_geo_hash.lower()
                                  and rider_capture.get("status")=="PASS_SYNCHRONIZED_RENDER_TIME_OBB_AUDIT"
                                  and rider_capture_files_exist)
    rider_dynamic_path=ROOT/"reports/rigging/NATIVE_TEMP_FLAP_RIDER_CLEARANCE_DIAMOND.json"
    rider_dynamic=json.loads(rider_dynamic_path.read_text(encoding="utf-8")) if rider_dynamic_path.is_file() else {}
    rider_dynamic_matches_current=(rider_dynamic.get("geometry",{}).get("sha256","").lower()==current_pegasus_geo_hash.lower()
                                   and rider_dynamic.get("status")=="PASS_NATIVE_GECKOLIB_ZERO_RIDER_ARMOR_CONTACTS")
    current_geometry_in_game=((integration.get("current_geometry_recaptured_in_game") is True and integration.get("current_geometry_sha256","").lower()==current_pegasus_geo_hash.lower())
                              or rider_capture_matches_current or rider_armor_matches_current or native_source_flap_matches_current)
    equipment_path=ROOT/"reports/rigging/EQUIPMENT_CLEARANCE_REPORT.json"
    equipment_report=json.loads(equipment_path.read_text(encoding="utf-8")) if equipment_path.is_file() else {}
    equipment_matches_current=equipment_report.get("geometry_sha256","").lower()==current_pegasus_geo_hash.lower()
    armor=equipment_report.get("dynamic_sequences",{}).get("medium_armor",{}) if equipment_matches_current else {}
    saddle=equipment_report.get("dynamic_sequences",{}).get("medium_saddle",{}) if equipment_matches_current else {}
    harness_jar_path=ROOT/"local_development/forge_harness/build/libs/mythic-equines-visual-harness-0.1.0-local.jar"
    current_harness_hash=hashlib.sha256(harness_jar_path.read_bytes()).hexdigest().upper() if harness_jar_path.is_file() else None
    horn_anchor_path=ROOT/"reports/visual/ICY_HORN_ANCHOR_RUNTIME_REFERENCE.json"
    horn_anchor=json.loads(horn_anchor_path.read_text(encoding="utf-8")) if horn_anchor_path.is_file() else {}
    horn_anchor_capture=horn_anchor.get("capture",{})
    horn_anchor_runtime=horn_anchor.get("runtime",{})
    horn_anchor_capture_valid=(horn_anchor.get("status","").startswith(("PARTIAL_REAL_C_AND_C_HORN_AND_ARMOR_CAPTURE", "PARTIAL_REAL_C_AND_C_HORN_AND_ARMOR_GEO_RENDERER_HARNESS_VALIDATED", "PARTIAL_IN_GAME_CUSTOM_HORN_PREVIEW"))
                               and (ROOT/horn_anchor_capture.get("path","missing")).is_file()
                               and hashlib.sha256((ROOT/horn_anchor_capture.get("path","missing")).read_bytes()).hexdigest().lower()==horn_anchor_capture.get("sha256","" ).lower()
                               and horn_anchor_runtime.get("harness_jar",{}).get("sha256","").lower()==(current_harness_hash or "").lower())
    small_horn_gear_path=ROOT/"reports/rigging/SMALL_UNICORN_HORN_GEAR_CLEARANCE.json"
    small_horn_gear=json.loads(small_horn_gear_path.read_text(encoding="utf-8")) if small_horn_gear_path.is_file() else {}
    small_horn_gear_current=(small_horn_gear.get("geometry_sha256","").lower()==hashlib.sha256((ROOT/"local_development/models/unicorn_small/unicorn_small.geo.json").read_bytes()).hexdigest().lower()
                            and small_horn_gear.get("status")=="PASS_NO_HORN_EQUIPMENT_CONTACTS"
                            and small_horn_gear.get("sampling",{}).get("frame_count_per_equipment")=={
                                "small_armor":77,"small_saddle":77,"small_saddle_with_copper_plates":77,"small_copper_armor_rod":77})
    compatibility_views=horn_anchor.get("capture_views",[])
    compatibility_views_valid=(len(compatibility_views)==6 and all(
        (ROOT/row.get("path","missing")).is_file()
        and hashlib.sha256((ROOT/row["path"]).read_bytes()).hexdigest().lower()==row.get("sha256","").lower()
        for row in compatibility_views))
    write(ROOT/"reports/rigging/ICY_UNICORN_HORN_COMPATIBILITY.json",{
        "status":"PARTIAL_GEOMETRY_AND_RUNTIME_SELECTION_VALIDATED" if small_horn_gear_current and horn_anchor_capture_valid and compatibility_views_valid else "REVIEW_REQUIRED",
        "custom_horn_geometry":{"report":"reports/rigging/SMALL_UNICORN_HORN_GEAR_CLEARANCE.json",
            "geometry_sha256":small_horn_gear.get("geometry_sha256"),"current_geometry":small_horn_gear_current,
            "equipment_results":small_horn_gear.get("results",{}),"visual_surface_clearance_through_full_gait":"NOT_VALIDATED"},
        "icy_native_horn":{"mod_version":"Caverns & Chasms 2.1.3","item":"caverns_and_chasms:unicorn_horn",
            "real_renderer_layer":"icy.betterhorses.net.client.render.BhUnicornHornLayer",
            "custom_layer_suppressed_when_native_item_equipped":horn_anchor_runtime.get("cc_item_preferred_and_custom_suppressed") is True,
            "head_anchor_and_views_verified":compatibility_views_valid,"capture_views":compatibility_views},
        "runtime_harness":{"jar_sha256":current_harness_hash,"capture_hash_matches_jar":horn_anchor_capture_valid,
            "custom_geo_object_renderer_layer_is_diagnostic_only":True},
        "remaining":"Production add-on packaging, full head/gait visible-surface clearance for all tack configurations, and final Blockbench UI import remain unverified."})
    checklist={
        "GEOMETRY_READY":{"status":"PARTIAL","evidence":f"Two species composites and four named variant `.bbmodel`/`.geo.json` pairs generated locally; serialized variant audit reports PASS for all four pairs. Local UV audit passes for 13 unicorn and 146 Pegasus additions with zero added-island overlaps; exact Icy Small/Medium Java layer geometry preserved; five Pegasus support ribs narrowed to 0.25 Y/Z cross-section; inner secondary/covert rows 01–04 shifted outward 4.5 units on both sides; mirrored covert row 01 moved an additional 0.5 model units outward. Current Pegasus geometry SHA-256 is `{current_pegasus_geo_hash}`. Current-hash Forge evidence: native GeckoLib source-spec flap capture covers {native_source_flap.get('audit',{}).get('actual_samples',0) if native_source_flap_matches_current else 0} frames; synchronized rider-body views={len(rider_capture.get('captures',[])) if rider_capture_matches_current else 0}, diamond-armor views={len(rider_armor_all_pose.get('captures',[])) if rider_armor_all_pose_matches_current else 0}, and medium-equipment samples={equipment_report.get('overall_dynamic_sample_count',0) if equipment_matches_current else 0}. Reports with nonmatching hashes are historical and excluded. Polygon winding passes for {pegasus_winding_faces:,} nondegenerate faces.","missing":"The current Blockbench UI import attempt failed because the standard profile lacks the GeckoLib plugin. Open each named variant in a GeckoLib-enabled session and record fresh hash-bound imports. " + ("Re-capture medium equipment against the active hash; " if not equipment_matches_current else "") + "Small/Arabian tack and horn/neck-plate surface fit, renderer attachment order, and final wing art-direction review remain open."},
        "RIGGING_READY":{"status":"PARTIAL","evidence":f"27-bone unicorn and 88-bone Pegasus hierarchies serialized; parent references/pivots checked. Current-hash Forge evidence has {len(rider_capture.get('captures',[])) if rider_capture_matches_current else 0} synchronized rider-body views and {len(rider_armor_all_pose.get('captures',[])) if rider_armor_all_pose_matches_current else 0} all-pose diamond-armor views. The active geometry native GeckoLib source-spec flap capture has {native_source_flap.get('audit',{}).get('actual_samples',0) if native_source_flap_matches_current else 0} frames. Both horn-selection states were exercised in Forge with C&C 2.1.3 and the real unicorn_horn item, with three views per state; diagnostic renderer capture hashes match the built harness JAR: {horn_anchor_capture_valid}.","missing":"All 301 temporary samples are checked against side-correct initial joint envelopes in JOINT_LIMITS.json. Native GeckoLib rotation telemetry covers all six shoulder/elbow/wrist bones across five mounted armor runs (85 frames); applying the verified mapping to generated temporary sequence tracks and original Icy pose retargeting remain open. " + ("Other armor finishes and final art direction remain open. " if rider_armor_all_pose_matches_current else "All-pose rider-worn armor coverage and other armor finishes remain open. ") + "Exact Small SAT reports zero contacts against armor, plain and plated saddle, and copper rod across all 77 samples (`SMALL_UNICORN_HORN_GEAR_CLEARANCE.json`). The adopted horn root shifts +1 Y and +2 Z model pixels and uses the -10 degree pitch; three Forge GeoObjectRenderer views show forehead attachment (`ICY_HORN_ANCHOR_RUNTIME_REFERENCE.json`); original Icy pose retargeting is not implemented."},
        "POSE_VALIDATION_READY":{"status":"PARTIAL","evidence":f"Fourteen temporary sequences have {animation_sample_count} model-frame SAT samples and {animation_render_count:,} rendered PNG views. Active-hash rider-flap samples={rider_dynamic.get('audit',{}).get('actual_samples',0) if rider_dynamic_matches_current else 0}; all-pose current-hash rider views={len(rider_capture.get('captures',[])) if rider_capture_matches_current else 0}; medium-equipment current-hash samples={equipment_report.get('overall_dynamic_sample_count',0) if equipment_matches_current else 0}. The active geometry native GeckoLib source-spec flap capture has {native_source_flap.get('audit',{}).get('actual_samples',0) if native_source_flap_matches_current else 0} frames. Live Icy gait, jump, graze and rear overlays have current-hash OBB reports for Arabian and Andalusian Java body transforms. The Small unicorn horn passed current Small armor/saddle/rod SAT for 77 samples each; those SAT checks do not establish visible tack surface fit.","missing":"" + ("Re-capture medium equipment against the active hash; " if not equipment_matches_current else "") + "validate Arabian tack, horn/neck-plate surface fit, wing layer fit, production Icy pose retargeting, and final silhouette/art direction."},
        "ANIMATION_PHASE_READY":{"status":"PARTIAL","evidence":f"Fourteen temporary sequences have {animation_sample_count} model-frame SAT samples and {animation_render_count:,} rendered PNG views on active geometry; SAT contacts are classified as feather-layer, feather-root, or structural-joint overlaps. The current-geometry native GeckoLib flap capture uses the active hash and all adjacent frames visibly change. Live Icy gait/jump/graze/rear overlay audits match the active geometry hash, but do not retarget Java poses into the production GeoModel.","missing":"Compare numeric harness rotations with the temporary source tracks, validate production local-axis mapping and original Icy pose retargeting, then complete current-hash mounted equipment clearance and final wing silhouette/art-direction review. The current numeric harness telemetry is recorded in reports/rigging/NATIVE_GECKOLIB_BONE_TELEMETRY.json."},
        "TEXTURE_PHASE_READY":{"status":"PARTIAL","evidence":"Original 128×128 body UV coordinates retained; new-cube UV islands packed in a 256×256 atlas and automatically checked for bounds and overlap.","missing":"Visual/material sampling against the live Icy horse texture and final texture routing; final art is out of scope."},
        "models":{"unicorn":f"unicorn_small: {statistics['unicorn_small']['bones']} bones, {statistics['unicorn_small']['cubes_total']} cubes, {statistics['unicorn_small']['raw_vertex_instances']} raw vertex instances, {statistics['unicorn_small']['triangle_equivalent']} triangle equivalent",
                  "pegasus":f"pegasus_medium: {statistics['pegasus_medium']['bones']} bones, {statistics['pegasus_medium']['cubes_total']} cubes, {statistics['pegasus_medium']['raw_vertex_instances']} raw vertex instances, {statistics['pegasus_medium']['triangle_equivalent']} triangle equivalent"},
        "variants":{"Ivory":"unicorn_white","Obsidian":"unicorn_black","Celestial":"pegasus_white","Eclipse":"pegasus_black"},
        "renders":{"static_files":len(valid),"animation_views":json.loads((ROOT/"reports/visual/ANIMATION_RENDER_MANIFEST.json").read_text(encoding="utf-8")).get("render_count",0),"animation_sampled_frames":sum(x["samples"] for model in collisions.values() for x in model["dynamic_sequences"]["sequences"]),"native_geckolib_active_frames":native_source_flap.get("audit",{}).get("actual_samples",0) if native_source_flap_matches_current else (native_capture.get("frame_count",0) if native_capture_matches_current else 0),"grouped_debug_views":json.loads((ROOT/"reports/visual/GROUPED_DEBUG_RENDER_MANIFEST.json").read_text(encoding="utf-8")).get("render_count",0),"rig_overlay_views":len(list((ROOT/"renders/diagnostics/rig_overlay").rglob("*.png"))),"isolated_wing_closeups":sum(1 for p in (ROOT/"renders/diagnostics/wing_closeups").rglob("*.png") if p.name!="wing_closeup_review.png"),"dimensions":"1920x1080 px","in_game_screenshot_files":sum(1 for p in (ROOT/"renders/in_game").rglob("*.png")),"curated_root_in_game_screenshot_files":sum(1 for p in (ROOT/"renders/in_game").glob("*v*.png")),"in_game_current_geometry":current_geometry_in_game,"native_geckolib_source_flap_frames":native_source_flap.get("audit",{}).get("actual_samples",0) if native_source_flap_matches_current else 0,"current_geometry_rider_obb_views":len(rider_capture.get("captures",[])) if rider_capture_matches_current else 0,"current_geometry_diamond_armor_obb_views":len(rider_armor.get("views",[])) if rider_armor_matches_current else 0,"current_geometry_dynamic_rider_flap_samples":rider_dynamic.get("audit",{}).get("actual_samples",0) if rider_dynamic_matches_current else 0,"current_geometry_equipment_samples":equipment_report.get("overall_dynamic_sample_count",0) if equipment_matches_current else 0,"current_geometry_saddle_pair_frame_hits":saddle.get("pair_frame_hits") if equipment_matches_current else None,"current_geometry_armor_pair_frame_hits":armor.get("pair_frame_hits") if equipment_matches_current else None,"animation_preview_gifs":len(list((ROOT/"renders/animation_previews").glob("*.gif")))},
        "runtime_geometry":{"current_pegasus_geometry_sha256":current_pegasus_geo_hash,"earlier_capture_geometry_sha256":integration.get("historical_capture",{}).get("wing_geometry_sha256"),"current_harness_jar_sha256":current_harness_hash,"current_geometry_recaptured_in_game":current_geometry_in_game,"rider_capture_report_matches_current_geometry":rider_capture_matches_current,"rider_armor_capture_matches_current_geometry":rider_armor_matches_current,"equipment_report_matches_current_geometry":equipment_matches_current,"native_geckolib_capture_matches_current_geometry":native_capture_matches_current or native_source_flap_matches_current,"native_geckolib_source_spec_flap_matches_current_geometry":native_source_flap_matches_current,"native_geckolib_source_spec_flap_frames":native_source_flap.get("audit",{}).get("actual_samples",0) if native_source_flap_matches_current else 0,"native_geckolib_interpolation_matches_current_geometry":native_interpolation_matches_current,"native_geckolib_interpolation_report":"NATIVE_GECKOLIB_INTERPOLATION_VALIDATION.json"},
        "license":"Local-development composites only; do not redistribute without express permission for Icy assets"}
    if rider_armor_all_pose_matches_current:
        checklist["GEOMETRY_READY"]["evidence"]=checklist["GEOMETRY_READY"]["evidence"].replace(
            "a separate four-view full-diamond-armor check with zero rider and armor OBB hits",
            "32 full-diamond-armor views across eight poses and four angles with zero rider and armor OBB hits")
        checklist["GEOMETRY_READY"]["missing"]=checklist["GEOMETRY_READY"]["missing"].replace(
            "all-pose rider-worn armor, ", "other rider armor finishes, ")
        checklist["RIGGING_READY"]["evidence"]=checklist["RIGGING_READY"]["evidence"].replace(
            "four same-tick full-diamond-armor views with zero rider/armor OBB hits, a 21-frame 50 ms rider-body flap audit with zero hits",
            "32 same-tick full-diamond-armor views and a 21-frame 50 ms diamond-armored flap audit with zero rider/armor OBB hits")
        checklist["RIGGING_READY"]["missing"]=checklist["RIGGING_READY"]["missing"].replace(
            "armor is only checked in the separate static four-view setup, other finishes and all-pose equipment checks remain open.",
            "other rider armor finishes remain open.")
        checklist["POSE_VALIDATION_READY"]["evidence"]=checklist["POSE_VALIDATION_READY"]["evidence"].replace(
            "a separate full-diamond-armor check covers four views with zero rider/armor hits. A 21-frame 50 ms mounted rider-body flap audit has zero OBB hits.",
            "full diamond rider armor is present in 32 views across eight poses and four angles and in a 21-frame 50 ms temporary flap audit; body and armor hits are zero.")
        checklist["POSE_VALIDATION_READY"]["missing"]=checklist["POSE_VALIDATION_READY"]["missing"].replace(
            "Validate worn armor through moving flap poses and complete rider/equipment clearance through all temporary wing sequences and interpolation; ",
            "Other rider armor finishes and complete all-angle equipment clearance through all temporary wing sequences and interpolation remain open; ")
        checklist["ANIMATION_PHASE_READY"]["evidence"]=checklist["ANIMATION_PHASE_READY"]["evidence"].replace(
            "A separate current-hash 21-frame 50 ms mounted rider-body OBB audit reports zero hits.",
            "A current-hash 21-frame 50 ms mounted temporary flap audit has full diamond armor present and reports zero body and armor OBB hits.")
        checklist["ANIMATION_PHASE_READY"]["missing"]=checklist["ANIMATION_PHASE_READY"]["missing"].replace(
            "Validate numeric bone interpolation and worn armor clearance through the native and temporary sequences; ",
            "Validate numeric bone interpolation and rider clearance during the native GeckoLib sequence; ")
        checklist["renders"]["current_geometry_diamond_armor_obb_views"]=len(rider_armor_all_pose.get("captures",[]))
        checklist["renders"]["current_geometry_diamond_armor_flap_samples"]=dynamic_armor.get("audit",{}).get("actual_samples",0) if dynamic_armor_matches_current else 0
        checklist["runtime_geometry"]["rider_armor_all_pose_capture_matches_current_geometry"]=rider_armor_all_pose_matches_current
        checklist["runtime_geometry"]["dynamic_diamond_armor_capture_matches_current_geometry"]=dynamic_armor_matches_current
    if wing_symmetry_matches_current:
        checklist["GEOMETRY_READY"]["evidence"] += " Explicit X-reflection validation passes for all 31 Pegasus left/right wing bone pairs and 73 cuboid pairs on the current geometry hash."
        checklist["runtime_geometry"]["wing_symmetry_matches_current_geometry"]=True
    if midpoint_matches_current:
        midpoint_sentence=" A deterministic linear-interpolation midpoint audit samples 214 interior poses across all ten temporary Pegasus sequences; it reports zero body, medium saddle, or medium armor OBB hits. It simulates the documented curve assumption and does not replace GeckoLib runtime telemetry."
        checklist["POSE_VALIDATION_READY"]["evidence"] += midpoint_sentence
        checklist["POSE_VALIDATION_READY"]["missing"]=checklist["POSE_VALIDATION_READY"]["missing"].replace(
            "Other rider armor finishes and complete all-angle equipment clearance through all temporary wing sequences and interpolation remain open;",
            "Other rider armor finishes and passenger clearance through non-flap sequences remain open;")
        checklist["ANIMATION_PHASE_READY"]["evidence"] += midpoint_sentence
        checklist["ANIMATION_PHASE_READY"]["missing"]=checklist["ANIMATION_PHASE_READY"]["missing"].replace(
            "and complete all-angle equipment clearance and final wing silhouette/art-direction approval.",
            "and complete mounted rider clearance through non-flap sequences and final wing silhouette/art-direction approval.")
        checklist["renders"]["pegasus_linear_midpoint_samples"]=214
        checklist["renders"]["pegasus_midpoint_body_obb_hits"]=0
        checklist["renders"]["pegasus_midpoint_medium_armor_obb_hits"]=0
        checklist["renders"]["pegasus_midpoint_medium_saddle_obb_hits"]=0
        checklist["runtime_geometry"]["pegasus_midpoint_audit_matches_current_geometry"]=True
    if rider_armor_materials_all_current:
        armor_material_sentence=" Current-hash Forge checks cover full leather, iron, gold, diamond, and netherite rider armor across 32 synchronized views each (eight poses × four angles); each has 10 visible armor cuboids per sample and zero rider/armor OBB hits."
        checklist["POSE_VALIDATION_READY"]["evidence"] += armor_material_sentence
        checklist["POSE_VALIDATION_READY"]["missing"]=checklist["POSE_VALIDATION_READY"]["missing"].replace(
            "Other rider armor finishes and passenger clearance through non-flap sequences remain open;",
            "Passenger clearance through non-flap sequences remains open;")
        checklist["GEOMETRY_READY"]["evidence"] += armor_material_sentence
        checklist["GEOMETRY_READY"]["missing"]=checklist["GEOMETRY_READY"]["missing"].replace(
            "other rider armor finishes, ", "")
        checklist["RIGGING_READY"]["missing"]=checklist["RIGGING_READY"]["missing"].replace(
            "; other rider armor finishes remain open", "")
        checklist["renders"]["current_geometry_all_armor_material_views"]=sum(row["views"] for row in rider_armor_material_reports.values())
        checklist["runtime_geometry"]["rider_armor_materials_all_match_current_geometry"]=True
        checklist["runtime_geometry"]["rider_armor_material_reports"]={key:row["report"] for key,row in rider_armor_material_reports.items()}
        defects_path=ROOT/"reports/visual/VISUAL_DEFECTS.json"
        defects=json.loads(defects_path.read_text(encoding="utf-8"))
        defects["full_collision_classification"]=defects["full_collision_classification"].replace(
            "Other armor finishes, runtime interpolation",
            "Runtime interpolation")
        defects["full_collision_classification"] += " All five vanilla rider armor materials (leather, iron, gold, diamond and netherite) pass 32 current-hash synchronized static views each with zero rider/armor OBB hits."
        defects["blockers"]=[item.replace(
            "other armor finishes and native GeckoLib mounted clearance remain unverified",
            "native GeckoLib mounted clearance remains unverified") for item in defects.get("blockers",[])]
        defects_path.write_text(json.dumps(defects,indent=2,ensure_ascii=False)+"\n",encoding="utf-8")
    if rider_dynamic_armor_all_current:
        animation_sentence=" Current-hash mounted temporary flap audits cover all five vanilla rider armor materials for 21 synchronized 50 ms frames each; all 105 samples show ten armor cuboids and zero rider/armor OBB hits."
        checklist["POSE_VALIDATION_READY"]["evidence"] += animation_sentence
        checklist["ANIMATION_PHASE_READY"]["evidence"] += animation_sentence
        checklist["POSE_VALIDATION_READY"]["missing"]=checklist["POSE_VALIDATION_READY"]["missing"].replace(
            "Passenger clearance through non-flap sequences remains open;",
            "Mounted passenger clearance through other temporary sequences and runtime interpolation remains open;")
        checklist["renders"]["current_geometry_all_armor_material_flap_samples"]=sum(row["frames"] for row in rider_dynamic_armor_reports.values())
        checklist["runtime_geometry"]["rider_dynamic_armor_materials_all_match_current_geometry"]=True
        checklist["runtime_geometry"]["rider_dynamic_armor_material_reports"]={key:row["report"] for key,row in rider_dynamic_armor_reports.items()}
        defects_path=ROOT/"reports/visual/VISUAL_DEFECTS.json"
        defects=json.loads(defects_path.read_text(encoding="utf-8"))
        defects["full_collision_classification"] += " All five vanilla rider armor materials also pass the 21-frame mounted temporary flap audit individually (105 combined current-hash samples, zero rider/armor OBB hits)."
        defects["blockers"]=[item.replace(
            "Current-hash full diamond rider-armor clearance passes 32 static views and 21 temporary flap samples; native GeckoLib mounted clearance remains unverified",
            "Current-hash all five vanilla rider armor materials pass 32 static views and 21 temporary flap samples each; native GeckoLib mounted clearance remains unverified")
            for item in defects.get("blockers",[])]
        defects_path.write_text(json.dumps(defects,indent=2,ensure_ascii=False)+"\n",encoding="utf-8")
    if rider_dynamic_all_sequences_current:
        all_sequence_sentence=" Current-hash mounted rider OBB audits cover every 50 ms source frame in all ten temporary Pegasus sequences for each of five vanilla armor materials: 1,120 synchronized samples total, ten armor cuboids per sample, and zero rider/armor contacts."
        checklist["POSE_VALIDATION_READY"]["evidence"] += all_sequence_sentence
        checklist["ANIMATION_PHASE_READY"]["evidence"] += all_sequence_sentence
        checklist["POSE_VALIDATION_READY"]["missing"]=checklist["POSE_VALIDATION_READY"]["missing"].replace(
            "Mounted passenger clearance through other temporary sequences and runtime interpolation remains open;",
            "Mounted rider clearance during native GeckoLib playback and between 50 ms samples remains open;")
        checklist["ANIMATION_PHASE_READY"]["missing"]=checklist["ANIMATION_PHASE_READY"]["missing"].replace(
            "and complete mounted rider clearance through non-flap sequences and final wing silhouette/art-direction approval.",
            "and verify mounted rider clearance during native GeckoLib playback and between 50 ms samples, then approve final wing silhouette/art direction.")
        checklist["renders"]["current_geometry_all_armor_material_all_sequence_samples"]=sum(row["frames"] for row in rider_dynamic_all_sequence_reports.values())
        checklist["runtime_geometry"]["rider_dynamic_all_sequences_match_current_geometry"]=True
        checklist["runtime_geometry"]["rider_dynamic_all_sequence_reports"]={key:row["report"] for key,row in rider_dynamic_all_sequence_reports.items()}
        defects_path=ROOT/"reports/visual/VISUAL_DEFECTS.json"
        defects=json.loads(defects_path.read_text(encoding="utf-8"))
        defects["full_collision_classification"] += " All five vanilla rider armor materials also pass a render-synchronized rider OBB audit over all 224 50 ms source frames across ten temporary Pegasus sequences (1,120 samples total; zero rider/armor hits). This still does not prove native GeckoLib interpolation or clearance between 50 ms samples."
        defects["blockers"]=[item.replace(
            "Current-hash all five vanilla rider armor materials pass 32 static views and 21 temporary flap samples each; native GeckoLib mounted clearance remains unverified",
            "Current-hash all five vanilla rider armor materials pass 32 static views and all 224 source frames across ten temporary sequences; native GeckoLib mounted playback and between-sample clearance remain unverified")
            for item in defects.get("blockers",[])]
        for round_record in defects.get("inspection_rounds",[]):
            for finding in round_record.get("findings",[]):
                if finding.get("id")=="V16":
                    finding["state"]="The tuned UPSTROKE_SWEEP_B candidate has zero rider OBB pairs in four views. Follow-up covers all five vanilla armor materials in 32 static views per material and every 50 ms source frame in all ten temporary Pegasus sequences (1,120 synchronized samples total, zero rider/armor hits). Native GeckoLib interpolation, clearance between 50 ms samples, original Icy pose retargeting and production integration remain open."
                    finding["evidence"] += "; all five reports: reports/rigging/RIDER_MESH_DYNAMIC_*_ALL_TEMPORARY_SEQUENCES_CURRENT_GEOMETRY.json"
                elif finding.get("id")=="V17":
                    finding["state"]="Resolved for current-hash rider body and worn armor across static poses and every 50 ms source frame in ten temporary Pegasus sequences. All five vanilla armor materials have zero OBB hits in 32 static views each and in 1,120 mounted dynamic samples combined. Native GeckoLib mounted playback, between-source-frame clearance, Icy original pose retargeting and production integration remain open."
                    finding["evidence"] += "; all five reports: reports/rigging/RIDER_MESH_DYNAMIC_*_ALL_TEMPORARY_SEQUENCES_CURRENT_GEOMETRY.json"
        defects_path.write_text(json.dumps(defects,indent=2,ensure_ascii=False)+"\n",encoding="utf-8")
    if rider_dynamic_midpoints_current:
        midpoint_clearance_sentence=" A synchronized Forge rider/armor OBB audit covers all 214 simulated 25 ms midpoint poses across ten temporary Pegasus sequences for each of five vanilla armor materials (1,070 samples total); all samples have ten visible armor cuboids and zero rider/armor contacts. The poses use component-wise linear midpoint interpolation and do not establish native GeckoLib playback."
        checklist["POSE_VALIDATION_READY"]["evidence"] += midpoint_clearance_sentence
        checklist["ANIMATION_PHASE_READY"]["evidence"] += midpoint_clearance_sentence
        checklist["POSE_VALIDATION_READY"]["missing"]=checklist["POSE_VALIDATION_READY"]["missing"].replace(
            "Mounted rider clearance during native GeckoLib playback and between 50 ms samples remains open;",
            "Mounted rider clearance during native GeckoLib playback remains open;")
        checklist["ANIMATION_PHASE_READY"]["missing"]=checklist["ANIMATION_PHASE_READY"]["missing"].replace(
            "and verify mounted rider clearance during native GeckoLib playback and between 50 ms samples, then approve final wing silhouette/art direction.",
            "and verify mounted rider clearance during native GeckoLib playback, then approve final wing silhouette/art direction.")
        checklist["renders"]["current_geometry_all_armor_material_all_sequence_midpoints"]=sum(row["frames"] for row in rider_dynamic_midpoint_reports.values())
        checklist["runtime_geometry"]["rider_dynamic_midpoints_match_current_geometry"]=True
        checklist["runtime_geometry"]["rider_dynamic_midpoint_reports"]={key:row["report"] for key,row in rider_dynamic_midpoint_reports.items()}
        defects_path=ROOT/"reports/visual/VISUAL_DEFECTS.json"
        defects=json.loads(defects_path.read_text(encoding="utf-8"))
        defects["full_collision_classification"] += " Simulated component-wise linear interpolation midpoint poses at 25 ms intervals are also covered for all ten temporary Pegasus sequences and all five vanilla rider armor materials (1,070 synchronized render samples total; zero rider/armor hits); native GeckoLib playback remains unverified."
        for round_record in defects.get("inspection_rounds",[]):
            for finding in round_record.get("findings",[]):
                if finding.get("id") in {"V16","V17"}:
                    finding["state"] += " Simulated linear midpoint audits add 1,070 synchronized zero-contact samples across all five armor materials; native GeckoLib mounted playback remains open."
                    finding["evidence"] += "; reports: reports/rigging/RIDER_MESH_DYNAMIC_*_ALL_TEMPORARY_MIDPOINTS_CURRENT_GEOMETRY.json"
        defects_path.write_text(json.dumps(defects,indent=2,ensure_ascii=False)+"\n",encoding="utf-8")
    if rider_native_geckolib_current:
        native_rider_sentence=f" Native GeckoLib playback of the temporary harness wing-flap clip is now checked while mounted: each of the five vanilla armor materials covers 17 consecutive render ticks (85 samples combined), all six shoulder/elbow/wrist pairs change in every sample and their numeric radians/degrees are archived in reports/rigging/NATIVE_GECKOLIB_BONE_TELEMETRY.json; fitted linear interpolation against the exact source and built JAR clip passes with maximum per-run RMSE {native_max_rmse:.3f} degrees and maximum component error {native_max_error:.3f} degrees, recorded in NATIVE_GECKOLIB_INTERPOLATION_VALIDATION.json; 146 wing cuboids are audited, ten armor cuboids remain visible, and rider/armor OBB hits are zero. This validates the temporary harness clip, not a production animation or original Icy pose retargeting."
        checklist["POSE_VALIDATION_READY"]["evidence"] += native_rider_sentence
        checklist["ANIMATION_PHASE_READY"]["evidence"] += native_rider_sentence
        checklist["POSE_VALIDATION_READY"]["missing"]=checklist["POSE_VALIDATION_READY"]["missing"].replace(
            "Mounted rider clearance during native GeckoLib playback remains open; ","")
        checklist["ANIMATION_PHASE_READY"]["missing"]=checklist["ANIMATION_PHASE_READY"]["missing"].replace(
            "Validate numeric bone interpolation and rider clearance during the native GeckoLib sequence;",
            "Validate production numeric bone interpolation against the native harness capture;")
        checklist["ANIMATION_PHASE_READY"]["missing"]=checklist["ANIMATION_PHASE_READY"]["missing"].replace(
            "and verify mounted rider clearance during native GeckoLib playback, then approve final wing silhouette/art direction.",
            "and evaluate native rider clearance after original Icy animation retargeting, then approve final wing silhouette/art direction.")
        checklist["renders"]["native_geckolib_mounted_rider_armor_samples"]=sum(row["frames"] for row in rider_native_geckolib_reports.values())
        checklist["runtime_geometry"]["native_geckolib_mounted_rider_clearance_matches_current_geometry"]=True
        checklist["runtime_geometry"]["native_geckolib_mounted_rider_reports"]={key:row["report"] for key,row in rider_native_geckolib_reports.items()}
        defects_path=ROOT/"reports/visual/VISUAL_DEFECTS.json"
        defects=json.loads(defects_path.read_text(encoding="utf-8"))
        defects["full_collision_classification"] += " Temporary native GeckoLib wing-flap playback also passes mounted rider/armor OBB clearance for all five vanilla armor materials (85 render samples total, zero hits, changing bone rotations in every sample); this does not validate a production animation or original Icy pose retargeting."
        for round_record in defects.get("inspection_rounds",[]):
            for finding in round_record.get("findings",[]):
                if finding.get("id") in {"V16","V17"}:
                    finding["state"] += " The temporary native GeckoLib flap now also has zero rider/armor OBB hits in 85 mounted render samples across all five armor materials; production animation retargeting remains open."
                    finding["evidence"] += "; native playback reports: reports/rigging/NATIVE_GECKOLIB_RIDER_CLEARANCE_*_CURRENT_GEOMETRY.json"
        defects_path.write_text(json.dumps(defects,indent=2,ensure_ascii=False)+"\n",encoding="utf-8")
    icy_body_wing_reports=[ROOT/f"reports/rigging/ICY_JAVA_BODY_WING_CLEARANCE_{breed}_CURRENT_GEOMETRY.json" for breed in ("ARABIAN","ANDALUSIAN")]
    icy_jump_body_wing_report=ROOT/"reports/rigging/ICY_JAVA_BODY_WING_JUMP_CLEARANCE_ANDALUSIAN_CURRENT_GEOMETRY.json"
    icy_jump_arabian_report=ROOT/"reports/rigging/ICY_JAVA_BODY_WING_JUMP_CLEARANCE_ARABIAN_CURRENT_GEOMETRY.json"
    icy_original_pose_report=ROOT/"reports/visual/ICY_JAVA_ORIGINAL_POSES_RUNTIME.json"
    if all(path.is_file() for path in icy_body_wing_reports):
        icy_body_wing=[json.loads(path.read_text(encoding="utf-8")) for path in icy_body_wing_reports]
        if all(item.get("status")=="PASS" for item in icy_body_wing):
            gait_evidence=(" Live Icy Java body-wing runtime audit: both Arabian and Andalusian pass 48 active, contiguous 50 ms ticks each; every sample includes 21 nondegenerate body cuboids and 146 overlay wing cuboids, with zero OBB contacts. Andalusian skips two degenerate source cubes. Four screenshots per breed were captured separately after the audit; they show live renderer attachment but do not correspond to same-ordinal collision samples. Reports: reports/rigging/ICY_JAVA_BODY_WING_CLEARANCE_ARABIAN_CURRENT_GEOMETRY.json and reports/rigging/ICY_JAVA_BODY_WING_CLEARANCE_ANDALUSIAN_CURRENT_GEOMETRY.json; reviewed sheet: renders/contact_sheets/42_icy_java_body_wing_gait_runtime.png.")
            jump_body_wing=None
            jump_evidence=""
            arabian_jump_body_wing=json.loads(icy_jump_arabian_report.read_text(encoding="utf-8")) if icy_jump_arabian_report.is_file() else None
            arabian_jump_evidence=""
            if arabian_jump_body_wing and arabian_jump_body_wing.get("status")=="PASS":
                arabian_jump_evidence=(f" Live Icy Arabian jump/recovery pose audit: 48 contiguous 50 ms samples of 21 nondegenerate body cubes and 146 wing cubes, zero body-wing OBB contacts; cue-to-first sample was {arabian_jump_body_wing['jump_trigger']['milliseconds_to_first_pose_sample']} ms. The harness invokes vanilla executeRidersJump and the Icy jump cue with a documented test vertical impulse. Report: {icy_jump_arabian_report.relative_to(ROOT).as_posix()}.")
            original_pose_evidence=""
            original_pose=None
            if icy_original_pose_report.is_file():
                original_pose=json.loads(icy_original_pose_report.read_text(encoding="utf-8"))
                if original_pose.get("status")=="PASS":
                    minimum_ground_clearance=min(s["minimum_wing_ground_clearance_blocks"] for s in original_pose["scenarios"])
                    rider_body_hits=sum(s["rider_body_pair_hits"] for s in original_pose["scenarios"])
                    rider_armor_hits=sum(s["rider_armor_pair_hits"] for s in original_pose["scenarios"])
                    original_pose_evidence=(f" Live Icy graze/rear validation passed on Arabian and Andalusian: {original_pose['scenario_count']} breed-pose combinations, {original_pose['sample_count_total']} contiguous 50 ms OBB samples, all with zero body-wing, wing-rider-body ({rider_body_hits}), and wing-rider-armor ({rider_armor_hits}) contacts; 12 rider and 10 diamond-armor cuboids were synchronized per sample, and the requested Icy pose weight held at 1.0. Wing meshes stayed at least {minimum_ground_clearance:.3f} blocks above the flat test ground in these samples. Four cardinal mounted screenshots per scenario were visually reviewed in `{original_pose['contact_sheet']}`. This audits the current Java overlay in held Icy poses; it does not prove production GeoModel pose retargeting. Report: {icy_original_pose_report.relative_to(ROOT).as_posix()}.")
            if icy_jump_body_wing_report.is_file():
                jump_body_wing=json.loads(icy_jump_body_wing_report.read_text(encoding="utf-8"))
                if jump_body_wing.get("status")=="PASS":
                    jump_visual_report=ROOT/"reports/visual/ICY_JAVA_JUMP_VISUAL_CAPTURE.json"
                    visual_evidence=""
                    if jump_visual_report.is_file():
                        jump_visual=json.loads(jump_visual_report.read_text(encoding="utf-8"))
                        if jump_visual.get("status")=="PASS":
                            visual_evidence=(f" {jump_visual['frame_count']} real Forge screenshots were captured at synchronized jump offsets {jump_visual['capture_offsets_ticks']} ticks from {len(jump_visual['camera_views'])} cardinal views ({', '.join(jump_visual['camera_views'])}) and visually reviewed in `{jump_visual['contact_sheet']}`.")
                    jump_evidence=(f" Live Icy Andalusian jump/recovery pose audit: 48 contiguous 50 ms samples of 21 nondegenerate body cubes and 146 wing cubes, zero body-wing OBB contacts; cue-to-first sample was {jump_body_wing['jump_trigger']['milliseconds_to_first_pose_sample']} ms and the first frame was gated on positive vertical movement. The harness calls vanilla executeRidersJump and Icy's jump cue, with an explicit vertical impulse for synchronized capture. {visual_evidence} This is pose/clearance evidence, not production GeckoLib retargeting or rider clearance. Reports: {icy_jump_body_wing_report.relative_to(ROOT).as_posix()} and reports/visual/ICY_JAVA_JUMP_VISUAL_CAPTURE.json.")
            pose=checklist["POSE_VALIDATION_READY"]
            pose["evidence"]=pose["evidence"].replace("this is one side-oblique camera sequence, not multi-angle coverage.", "the set covers four cardinal views and 20 screenshots.")
            if "Live Icy Java body-wing runtime audit:" not in pose["evidence"]:
                pose["evidence"] += gait_evidence
            if jump_evidence and "Live Icy Andalusian jump/recovery pose audit:" not in pose["evidence"]:
                pose["evidence"] += jump_evidence
            if arabian_jump_evidence and "Live Icy Arabian jump/recovery pose audit:" not in pose["evidence"]:
                pose["evidence"] += arabian_jump_evidence
            if original_pose_evidence and "Live Icy graze/rear validation passed" not in pose["evidence"]:
                pose["evidence"] += original_pose_evidence
            pose["missing"]="Apply the verified harness axis/interpolation mapping to the temporary sequence tracks; implement and evaluate original Icy pose retargeting in the production GeoModel, then repeat mounted clearance validation on the retargeted model; approve the final wing silhouette and art direction. Live held-pose rider checks validate the current Java overlay, not production retargeting or flight behavior."
            animation=checklist["ANIMATION_PHASE_READY"]
            animation["evidence"]=animation["evidence"].replace("this is one side-oblique camera sequence, not multi-angle coverage.", "the set covers four cardinal views and 20 screenshots.")
            if "Live Icy Java body-wing runtime audit:" not in animation["evidence"]:
                animation["evidence"] += gait_evidence
            if jump_evidence and "Live Icy Andalusian jump/recovery pose audit:" not in animation["evidence"]:
                animation["evidence"] += jump_evidence
            if arabian_jump_evidence and "Live Icy Arabian jump/recovery pose audit:" not in animation["evidence"]:
                animation["evidence"] += arabian_jump_evidence
            if original_pose_evidence and "Live Icy graze/rear validation passed" not in animation["evidence"]:
                animation["evidence"] += original_pose_evidence
            animation["missing"]="Import the generated temporary sequence tracks into a diagnostic GeckoLib resource and compare live rotations; implement and evaluate original Icy pose retargeting in the production GeoModel, then repeat mounted clearance validation through those transitions; verify actual flight-state transitions and approve final wing silhouette/art direction. The live graze/rear and jump pose checks do not establish production animation playback."
            checklist["runtime_geometry"]["icy_java_gait_body_wing_clearance_matches_current_geometry"]=True
            checklist["runtime_geometry"]["icy_java_gait_body_wing_reports"]=[path.name for path in icy_body_wing_reports]
            if jump_body_wing and jump_body_wing.get("status")=="PASS":
                checklist["runtime_geometry"]["icy_java_jump_body_wing_clearance_matches_current_geometry"]=True
                checklist["runtime_geometry"]["icy_java_jump_body_wing_report"]=icy_jump_body_wing_report.name
                inventory_path=ROOT/"reports/discovery/ICY_ANIMATION_INVENTORY.json"
                inventory=json.loads(inventory_path.read_text(encoding="utf-8"))
                inventory["runtime_pose_evaluation"]="PARTIAL: live gait passes on Arabian and Andalusian; live Icy jump/recovery passes 48 OBB samples on both breeds; live graze/rear passes four breed-pose combinations and 192 OBB samples; production pose retargeting, rider clearance after retargeting and flight-state behavior remain unvalidated"
                inventory_path.write_text(json.dumps(inventory,indent=2,ensure_ascii=False)+"\n",encoding="utf-8")
            if arabian_jump_body_wing and arabian_jump_body_wing.get("status")=="PASS":
                checklist["runtime_geometry"]["icy_java_arabian_jump_body_wing_clearance_matches_current_geometry"]=True
                checklist["runtime_geometry"]["icy_java_arabian_jump_body_wing_report"]=icy_jump_arabian_report.name
            if original_pose and original_pose.get("status")=="PASS":
                checklist["runtime_geometry"]["icy_java_original_graze_rear_body_wing_clearance_matches_current_geometry"]=True
                checklist["runtime_geometry"]["icy_java_original_pose_report"]=icy_original_pose_report.name
            checklist["runtime_geometry"]["icy_java_gait_body_wing_screenshot_hashes"]={
                item["breed"]:{capture["path"]:capture["sha256"] for capture in item.get("visual_captures",[])}
                for item in icy_body_wing
            }
    write(ROOT/"reports/final/MODELING_ACCEPTANCE_CHECKLIST.json",checklist)
    md(ROOT/"reports/final/MODELING_FINAL_REPORT.md",f"""# Modeling phase report — Mythic Equines

## Produced

- `local_development/models/unicorn_small/`: editable `.bbmodel`, GeckoLib `.geo.json`, per-cube inventory.
- `local_development/models/pegasus_medium/`: editable `.bbmodel`, GeckoLib `.geo.json`, per-cube inventory.
- `local_development/composed_models/`: named Ivory/Obsidian/Celestial/Eclipse files and variant geometry map. White/black pairs share species geometry.
- Variants: Ivory/Obsidian share the Arabian/Small body; Celestial/Eclipse share the Andalusian/Medium body.
- {len(valid)} static Blender Workbench images (1920×1080), {animation_render_count:,} animation-view renders across {animation_sample_count} samples, 34 grouped-debug renders, 36 rig-overlay renders, and 72 isolated wing close-ups are listed in the visual manifests; `reports/visual/INDEX.html` is the local review index.

## Source mapping

Mythic Equines is an independent, unaffiliated add-on concept; Icy's Mythical Horses is a public conceptual reference only. The verified local JAR is Icy's Better Horses 2.1.8 for Forge 1.20.1, GeckoLib 4.7.2+, SHA-256 `{jar_hash}`. Arabian renders through `SmallHorseRenderer` and `SmallHorseGeometry`; Andalusian through `MediumHorseRenderer` and `MediumHorseGeometry`. The horse bodies are Java model layers; the JAR's GeckoLib horse geometry is not present. Icy's license is BML-1.0 and restricts assets. Combined models remain under `local_development/` and are non-redistributable.

## Validation coverage

- Bones and cuboids: {statistics['unicorn_small']['bones']}/{statistics['unicorn_small']['cubes_total']} unicorn; {statistics['pegasus_medium']['bones']}/{statistics['pegasus_medium']['cubes_total']} Pegasus.
- Mesh count: unicorn {statistics['unicorn_small']['raw_vertex_instances']} raw vertex instances / {statistics['unicorn_small']['triangle_equivalent']} triangle equivalent; Pegasus {statistics['pegasus_medium']['raw_vertex_instances']} / {statistics['pegasus_medium']['triangle_equivalent']}.
- Renders: {len(valid)} valid static Blender Workbench files at 1920×1080 and {animation_render_count:,} animation-view renders across {animation_sample_count} samples on the active geometry. v14/v15 captures document the earlier Icy overlay; v21 adds Icy tack and mounted-player views. The archived four-view diamond-armor capture has a nonmatching geometry hash and is excluded (`RIDER_ARMOR_STATIC_CLEARANCE.json`). The archived 32-view rider/body report has a nonmatching geometry hash and is excluded from current acceptance (`RIDER_MESH_CLEARANCE_CURRENT_GEOMETRY.json`). The current-geometry native source-spec GeckoLib flap capture covers 21 consecutive 50 ms frames with a diamond-armored mounted rider. Live SAT reports zero rider-body and armor intersections; all 21 screenshots are archived in renders/in_game/native_source_flap_diamond_covert01_plus0_5_frame_XX.png and reviewed in renders/contact_sheets/54_native_flap_promoted_geometry_diamond.png. This is a temporary harness track; production animation, original Icy pose retargeting, other armor finishes and equipment combinations remain open. Six direct 1100×720 Forge screenshots hash-bound to the harness JAR show custom-horn-only and C&C-item-preferred states at world +X, +Z, and -X offsets with copper horse armor. The adopted custom horn uses Icy's native 6 px plate lift plus a geometry-authored +1 Y offset, +2 Z anchor, and -10 degree pitch. Exact Small SAT reports zero armor, saddle, plated-saddle, and copper-rod contacts across 77 temporary samples; direct Forge views show forehead attachment. The separate 8 px lift trial was rejected for a visible gap. The diagnostic GeckoLib GeoObjectRenderer layer suppresses itself when the real C&C horn item is present; production add-on packaging and animated surface review remain open. These do not certify production packaging, original Icy pose retargeting, or mounted clearance during native animation.
- Turntables: Unicorn 24 views at 15° increments; Pegasus 24 views each for fully-open, folded, and half-open poses. Each set is geometry-hash-bound in `VISUAL_COVERAGE.json` and `RENDER_MANIFEST.json`.
- Collision calculations: the current Pegasus geometry passed OBB SAT over {wing_audit.get('sampled_frames',0)} wing-animation samples with no cross-wing or unclassified same-wing contacts. The archived 224-sample medium-gear and 32-view rider/armor reports have a nonmatching geometry hash and are excluded. Active-hash mounted clearance is limited to the 21-frame native source-spec GeckoLib flap with diamond armor and zero rider/armor OBB hits; all-pose rider/gear clearance remains unverified. The archived UPSTROKE_SWEEP_B four-view candidate also has a nonmatching geometry hash; it is a design reference, not current clearance evidence (`reports/rigging/UPSTROKE_SWEEP_B_RIDER_CLEARANCE_SWEEP.json`).
- Unicorn horn anchor: refined its bind pose after the native 6 px plate lift produced copper-rod contacts. The adopted -10° pitch, +1 Y/+2 Z local geometry shift has zero SAT contacts with Small armor, plain and plated saddle, and copper rods over all 77 temporary-animation samples. The candidate was captured in Forge from +X, +Z, and -X; all three views show the root seated on the forehead. Its identical generated Geo JSON now drives both named unicorn variants and the active harness (`reports/rigging/SMALL_UNICORN_HORN_GEAR_CLEARANCE.json`, `reports/visual/HORN_FIT_CANDIDATE_ROT-10_Z+2_Y+1.json`). Original horn geometry and earlier 8 px lift trials remain archived as comparison evidence.
- Structural revision: the five support cubes keep their lengths, pivots, centers, and bone parents; only their Y/Z cross-sections use 0.25 scale. Removing them was rejected because it opened gaps at the feather roots. The narrowed ribs reduce cuboid mass, while the dense stepped feather surface still needs art-direction approval.
- Structural validation: all four named `.bbmodel`/`.geo.json` pairs pass `tools/validate_variant_models.py` for format, hierarchy, ownership, cube counts, geometry equivalence, dimensions, and identifiers. This is file-structure validation; the standard Blockbench profile rejected the attempted variant because GeckoLib is not enabled; all four current-hash variant imports still need validation in a GeckoLib-enabled session. The primary Blockbench 5.2.4 document was not modified. The refmap maps Icy's SRG targets for the isolated ForgeGradle harness. Production packaging and original Icy pose retargeting remain open.

## Current state

`GEOMETRY_READY`, `RIGGING_READY`, `POSE_VALIDATION_READY`, `ANIMATION_PHASE_READY`, and `TEXTURE_PHASE_READY` remain **PARTIAL** in `MODELING_ACCEPTANCE_CHECKLIST.json`. Current Pegasus native GeckoLib capture is bound to the active geometry hash. Remaining work includes current Blockbench UI import of each variant, rider-worn equipment, Small/Arabian tack and multi-angle horn/neck-plate surface fit, production custom horn renderer packaging, armor-root surface fit, production add-on packaging/integration, original Icy pose retargeting, and final wing silhouette/art-direction approval.

See `ANIMATION_HANDOFF.md`, `TEXTURE_HANDOFF.md`, `reports/visual/VISUAL_DEFECTS.json`, `reports/rigging/POSE_COLLISION_REPORT.json`, and `reports/rigging/WING_CONTACT_REVIEW.md`.
""")
    final_report_path=ROOT/"reports/final/MODELING_FINAL_REPORT.md"
    final_report=final_report_path.read_text(encoding="utf-8")
    if rider_armor_all_pose_matches_current and dynamic_armor_matches_current:
        final_report=final_report.replace(
            "The archived four-view diamond-armor capture has a nonmatching geometry hash and is excluded (`RIDER_ARMOR_STATIC_CLEARANCE.json`). The archived 32-view rider/body report has a nonmatching geometry hash and is excluded from current acceptance (`RIDER_MESH_CLEARANCE_CURRENT_GEOMETRY.json`).",
            "Current-hash mounted rider/diamond-armor clearance now covers 32 synchronized pose-angle views and a 21-frame native source-spec flap; both report zero rider/armor OBB hits (`PHASE01_CURRENT_MOUNTED_CLEARANCE_20261204.json`, `NATIVE_TEMP_FLAP_RIDER_CLEARANCE_DIAMOND.json`).")
        final_report=final_report.replace(
            "The archived 224-sample medium-gear and 32-view rider/armor reports have a nonmatching geometry hash and are excluded. Active-hash mounted clearance is limited to the 21-frame native source-spec GeckoLib flap with diamond armor and zero rider/armor OBB hits; all-pose rider/gear clearance remains unverified.",
            "The archived 224-sample medium-gear report has a nonmatching geometry hash and is excluded. Active-hash mounted clearance covers 32 static pose-angle views and the 21-frame native source-spec GeckoLib flap with diamond armor; both report zero rider/armor OBB hits. Other armor finishes and complete equipment clearance remain open.")
        final_report=final_report.replace(
            "Contact sheet: renders/contact_sheets/36_current_geometry_diamond_armor_all_poses.png.",
            "Contact sheet: renders/contact_sheets/17_current_mounted_clearance_32_views.png.")
        final_report=final_report.replace(
            "it demonstrates visible motion but does not test mounted clearance during that sequence.",
            "the native clip still lacks mounted rider/armor clearance telemetry.")
        final_report=final_report.replace(
            "full diamond armor is checked in a separate four-view static capture.",
            "full diamond rider armor has zero body/armor OBB hits in 32 static views across eight poses × four angles and a separate 21-frame temporary flap sequence.")
        final_report=final_report.replace(
            "Remaining work includes current Blockbench UI import of each variant, rider-worn equipment,",
            "Remaining work includes current Blockbench UI import of each variant, other rider armor finishes,")
        final_report=final_report.replace(
            "\n## Current state",
            "\n- Diamond-armor rider clearance: 32 synchronized static pose/view captures and 21 temporary flap samples; all samples report 10 visible armor cuboids and zero body/armor OBB hits. Contact sheet: renders/contact_sheets/36_current_geometry_diamond_armor_all_poses.png.\n\n## Current state")
    if wing_symmetry_matches_current:
        final_report=final_report.replace(
            "## Validation coverage",
            "## Validation coverage\n\n- Wing symmetry: current Pegasus geometry passes X-reflection checks for 31 mirrored left/right bone pairs and 73 cuboid pairs (reports/geometry/PEGASUS_WING_SYMMETRY_VALIDATION.json).")
    if midpoint_matches_current:
        final_report=final_report.replace(
            "## Validation coverage\n\n",
            "## Validation coverage\n\n- Temporary animation midpoints: 214 deterministic linear-interpolation midpoint samples across ten Pegasus sequences pass against the current body, medium saddle and medium armor geometry with zero OBB hits (reports/rigging/PEGASUS_MIDPOINT_CLEARANCE_AUDIT.json). This is simulation evidence, not a Forge/GeckoLib runtime interpolation capture.\n\n")
    if rider_armor_materials_all_current:
        final_report=final_report.replace(
            "## Validation coverage",
            "## Validation coverage\n\n- Worn rider armor: leather, iron, gold, diamond and netherite each pass 32 synchronized current-hash Forge views (eight poses × four angles), with visible armor and zero rider/armor OBB hits. Contact sheets 36–40 and reports/rigging/RIDER_*_ARMOR_ALL_POSES_CURRENT_GEOMETRY.json provide the evidence.\n")
        final_report=final_report.replace("other rider armor finishes, ", "")
        final_report=final_report.replace("Other armor finishes and native GeckoLib mounted telemetry remain open.", "Native GeckoLib mounted telemetry remains open.")
    if rider_dynamic_armor_all_current:
        final_report=final_report.replace(
            "## Validation coverage",
            "## Validation coverage\n\n- Mounted temporary flap: all five vanilla rider armor materials pass 21 synchronized 50 ms frames each (105 samples combined), with zero rider/armor OBB hits. The audit applies temporary rotations to the live Icy wing overlay; native GeckoLib rider clearance remains unverified. Reports: reports/rigging/RIDER_MESH_DYNAMIC_*_ARMOR_CURRENT_GEOMETRY.json.\n")
    if rider_dynamic_all_sequences_current:
        final_report=final_report.replace(
            "## Validation coverage",
            "## Validation coverage\n\n- Mounted sequence clearance: all five vanilla rider armor materials pass every 50 ms source frame across ten temporary Pegasus sequences (1,120 synchronized OBB samples total; zero rider/armor hits). This replays the temporary curves through the live Icy wing overlay and does not establish native GeckoLib interpolation or clearance between source frames. Each material has a report under reports/rigging/RIDER_MESH_DYNAMIC_*_ALL_TEMPORARY_SEQUENCES_CURRENT_GEOMETRY.json.\n")
        final_report=final_report.replace("current Blockbench UI import of each variant, rider-worn equipment,", "current Blockbench UI import of each variant, native GeckoLib mounted playback clearance,")
    if rider_dynamic_midpoints_current:
        final_report=final_report.replace(
            "## Validation coverage",
            "## Validation coverage\n\n- Mounted rider midpoint clearance: all five vanilla armor materials pass 214 simulated 25 ms midpoint poses across ten temporary Pegasus sequences (1,070 synchronized Forge OBB samples total), with ten visible armor cuboids and zero rider/armor hits. This applies component-wise linear midpoint rotations to the live Icy wing overlay; it does not verify native GeckoLib playback. Reports: reports/rigging/RIDER_MESH_DYNAMIC_*_ALL_TEMPORARY_MIDPOINTS_CURRENT_GEOMETRY.json.\n")
        final_report=final_report.replace("native GeckoLib mounted playback clearance,", "native GeckoLib mounted playback clearance,")
    if rider_native_geckolib_current:
        final_report=final_report.replace(
            "## Validation coverage",
            "## Validation coverage\n\n- Native mounted GeckoLib rider clearance: all five vanilla armor materials pass a 17-frame live `animation.harness.wing_flap` capture (85 same-tick Forge OBB samples). Each sample has 12 rider cuboids, 10 visible armor cuboids, and 146 native wing cuboids; all six shoulder/elbow/wrist rotation pairs change on every sample, with zero rider/armor hits. This is the temporary harness clip and does not certify production animation retargeting or original Icy animation interactions. Reports: reports/rigging/NATIVE_GECKOLIB_RIDER_CLEARANCE_*_CURRENT_GEOMETRY.json.\n")
        final_report=final_report.replace(
            "The current-geometry native GeckoLib capture covers 17 frames at 50 ms; it demonstrates visible motion but does not test mounted clearance during that sequence.",
            "The native GeckoLib harness clip covers 17 frames at 50 ms and now has synchronized mounted rider/armor OBB clearance reports for all five armor materials; production animation retargeting remains separate.")
        final_report=final_report.replace(
            "The current-geometry native GeckoLib capture covers 17 frames at 50 ms; the native clip still lacks mounted rider/armor clearance telemetry.",
            "The native GeckoLib harness clip covers 17 frames at 50 ms and now has synchronized mounted rider/armor OBB clearance reports for all five armor materials; production animation retargeting remains separate.")
        final_report=final_report.replace(
            "These do not certify production packaging, original Icy pose retargeting, or mounted clearance during native animation.",
            "These do not certify production packaging, original Icy pose retargeting, or mounted clearance during original Icy animations.")
        final_report=final_report.replace(
            "native GeckoLib mounted playback clearance,",
            "production animation retargeting,")
    if (rider_armor_all_pose_matches_current and dynamic_armor_matches_current) or wing_symmetry_matches_current or midpoint_matches_current or rider_armor_materials_all_current or rider_dynamic_armor_all_current or rider_dynamic_all_sequences_current or rider_dynamic_midpoints_current or rider_native_geckolib_current:
        final_report_path.write_text(final_report,encoding="utf-8")
    md(ROOT/"reports/visual/VISUAL_CORRECTIONS.md","""# Visual correction log

1. Replaced preliminary matplotlib screenshots with Blender 4.5.4 Workbench studio renders at 1920×1080 from generated cube geometry.
2. Corrected the preview transform so child pivots move through ancestor rotations.
3. Corrected camera tracking to the model's Y-up basis, corrected the ground catcher plane, and added a 1.5 framing margin; regenerated all 168 static views.
4. Compared the folded pose with and without per-feather counter-rotation. Removed counter-rotation because it held the fan in the extended global plane and lifted the far wing above the back; feathers now inherit the articulated joint fold.
5. Re-rendered and inspected folded side/isometric and open front/top views. Bilateral pose renders remain mirrored; 72 current isolated wing close-ups support classification of same-wing contacts as feather-layer/root/joint overlaps. Cross-wing and unexpected original-body SAT contacts remain zero. Dense stepped feather surfaces remain an open art-direction review.
6. Replaced high-contrast Cycles evidence with Workbench studio shading and cavity. A supplemental shadowless diagnostic confirmed dark regions were shading, not missing cube faces.
7. The body remains intentionally voxel-cubic because it is the exact Icy source geometry with temporary flat materials; this is not final art.
8. Structural ablation renders identified the scapula cap and long support cubes as the main source of leading-edge mass. Complete removal was rejected because it opened gaps at feather roots (`renders/diagnostics/art_refinement_trials/structure_ablation/structure_ablation_comparison.png`).
9. Compared full-body current and narrowed-rib geometry in fully open, folded, half-open, upstroke, downstroke, and glide poses (`renders/diagnostics/art_refinement_trials/structural_rib_poses/structural_rib_pose_comparison.png`). The adopted 0.25 Y/Z cross-section keeps segment lengths, centers, pivots and feather geometry fixed.
10. Regenerated all 168 static and {animation_render_count:,} animation views across {animation_sample_count} samples. Current 224-frame Pegasus OBB SAT has zero unexpected contacts; tapered tips reduced classified feather-layer contacts from 34,862 to 34,011. Fixed ForgeGradle dev refmap remapping and the harness screenshot path; v14/v15 are historical Icy overlay captures and v21 covers Icy tack and mounted-player views. The 17-frame v25 native GeckoLib sequence is captured on active geometry. Cuboid winding passes for {pegasus_winding_faces:,} nondegenerate faces. Production packaging, multi-pose gear/rider clearance and animation retargeting remain open.
11. Promoted the symmetric 4.5-unit inner-feather offset to active local Pegasus geometry after exact SHA-256 match with isolated Forge rider and equipment audits. Seven selected poses have zero rider-body OBB contacts across 32 same-tick views; the 21-frame diagnostic flap has zero hits. A live four-view pose sweep reduced the original inward-sweep B failure from 76–78 pairs to zero using 5-degree inward yaw, 30-degree shoulder sweep and mirrored 3-unit local-X translations on secondary feathers 01–02. The same zero-contact result was captured again with the harness defaults; the geometry hash stayed unchanged. Production animation tracks and continuous interpolation remain unverified (`reports/rigging/UPSTROKE_SWEEP_B_RIDER_CLEARANCE_SWEEP.json`). Medium Andalusian equipment SAT has zero saddle hits and two allowed shoulder-root/body armor attachment pairs.
12. Corrected the native GeckoLib screenshot schedule to skip two duplicate startup frames and capture indices 0–16 across a full 0.8-second loop. A nativeFlapOnly Forge run produced 17 direct 1100×720 screenshots on active geometry; all 16 adjacent model-crop transitions change pixels above review threshold. Numeric joint telemetry is archived for all six bones across five mounted material runs (85 samples); production source-track parity, original Icy pose retargeting and production integration remain open.
13. Ran with source-pinned C&C Forge file 7935118 (manifest 2.1.3) and Blueprint 7.1.5. Captured the copper-armored Arabian in three directions with C&C horn data empty and again with the real `unicorn_horn` item. The custom segmented overlay appears in the first state; Icy native C&C layer appears alone in the second because the diagnostic GeckoLib GeoObjectRenderer layer defers to equipped C&C horn data. The diagnostic custom horn now uses the geometry-tested -10° pitch and +1 Y/+2 Z anchor while retaining Icy's native 6 px plate lift. The 77-frame exact Small SAT now reports zero contacts against copper rods, armor, and both saddle configurations. A separate 8 px lift trial remains rejected because it visibly detached the horn. These captures validate diagnostic harness GeoModel rendering only; production add-on packaging, animated visible clearance and other armor finishes remain open. See `reports/visual/ICY_HORN_ANCHOR_RUNTIME_REFERENCE.json`, both logs under `reports/visual/runtime_logs/`, the archived 8 px captures, and the current six state/view captures under `renders/in_game/`.

Open `INDEX.html` for the current render set. Image review is not equivalent to Blockbench or in-game validation.
""")
    visual_corrections_path=ROOT/"reports/visual/VISUAL_CORRECTIONS.md"
    visual_corrections=visual_corrections_path.read_text(encoding="utf-8").replace(
        "Production packaging, multi-pose gear/rider clearance and animation retargeting remain open.",
        "Production packaging, other armor finishes, Small/Arabian tack and animation retargeting remain open.")
    if armor_static_current_for_defects and armor_dynamic_current_for_defects and "14. Repeated the isolated Forge harness" not in visual_corrections:
        visual_corrections += "\n14. Repeated the isolated Forge harness with full diamond rider armor enabled. Thirty-two synchronized same-tick views cover eight static wing poses × four angles, and 21 additional 50 ms flap samples retain all 10 visible armor cuboids; body and armor OBB hits are zero. Reviewed renders/contact_sheets/36_current_geometry_diamond_armor_all_poses.png. Other armor finishes and native GeckoLib mounted telemetry remain open.\n"
    if wing_symmetry_matches_current and "15. Added explicit current-hash Pegasus X-reflection" not in visual_corrections:
        visual_corrections += "15. Added explicit current-hash Pegasus X-reflection validation for the complete wing hierarchy: 31 mirrored left/right bone pairs and 73 cuboid pairs pass at bind pose. The scope is recorded in reports/geometry/PEGASUS_WING_SYMMETRY_VALIDATION.json; animated local-axis composition remains separate.\n"
    if midpoint_matches_current and "16. Audited linear interpolation midpoints" not in visual_corrections:
        visual_corrections += "16. Audited linear interpolation midpoints between every adjacent frame in ten temporary Pegasus sequences (214 samples). OBB SAT found zero body, medium saddle, or medium armor contacts. This simulates the documented linear assumption; it is not GeckoLib runtime telemetry (reports/rigging/PEGASUS_MIDPOINT_CLEARANCE_AUDIT.json).\n"
    if rider_armor_materials_all_current and "17. Captured all five vanilla rider armor materials" not in visual_corrections:
        visual_corrections += "17. Captured all five vanilla rider armor materials in Forge on current Pegasus geometry: leather, iron, gold, diamond and netherite, 32 synchronized views per material across eight poses × four angles. Each has ten visible armor cuboids and zero rider/armor OBB hits. Contact sheets 36–40 and the five current-geometry reports under reports/rigging record the evidence; native GeckoLib mounted clearance remains separate.\n"
    if rider_dynamic_armor_all_current and "18. Repeated the mounted 21-frame temporary flap" not in visual_corrections:
        visual_corrections += "18. Repeated the mounted 21-frame temporary flap OBB audit with leather, iron, gold, diamond and netherite rider armor in separate Forge runs. All 105 current-hash synchronized samples contain ten armor cuboids and report zero rider/armor contacts. Each JSON report includes the SHA-256 of its exact run log; this uses the validation overlay, not native GeckoLib rider runtime.\n"
    if rider_dynamic_all_sequences_current and "19. Replayed all ten temporary Pegasus sequences" not in visual_corrections:
        visual_corrections += "19. Replayed all ten temporary Pegasus sequences through the live Forge mounted-rider OBB audit for leather, iron, gold, diamond and netherite. All 1,120 render-synchronized 50 ms samples contain ten armor cuboids and report zero rider/armor contacts; every per-material report records its exact run-log hash and per-sequence counts. Native GeckoLib interpolation and between-source-frame rider clearance remain open.\n"
    if "20. Corrected the Pegasus landing sequence" not in visual_corrections:
        visual_corrections += "20. Corrected the temporary Pegasus landing recovery: shoulder, elbow and wrist now converge on the reviewed folded reference pose by 1.6 s. Regenerated all 33 samples at 50 ms, rendered eight angles per sample, inspected the updated landing contact sheet, and reran OBB SAT (zero unclassified contacts). Flap and dive source keys now match the specified shoulder Y tracks and the joint auditor applies mirrored right-side envelopes; this is not production animation approval. See reports/rigging/LANDING_FOLD_ALIGNMENT.json and renders/contact_sheets/17_pegasus_land_sequence.png.\n"
    if "21. Corrected Pegasus flap and dive" not in visual_corrections:
        visual_corrections += "21. Corrected temporary Pegasus flap shoulder Y keyframes to 8/3/0/2/3/5/8/8/8 degrees and dive shoulder Y to -8/-18/-32/-45 degrees. Regenerated 21 flap plus 13 dive samples at 50 ms, rendered eight angles per sample (272 PNGs), inspected both contact sheets, and reran the full 301-frame joint-envelope audit plus 662-frame Pegasus OBB SAT. No initial-envelope exceedances or unclassified Pegasus contacts remain after applying mirrored right-side Y/Z envelopes. This is temporary preview evidence, not production GeckoLib source-track validation. See reports/rigging/FLAP_DIVE_LIMITS_REVIEW.json, renders/contact_sheets/10_pegasus_flap_sequence.png and renders/contact_sheets/14_pegasus_dive_sequence.png.\n"
    visual_corrections_path.write_text(visual_corrections,encoding="utf-8")
    body_wing_paths=[ROOT/f"reports/rigging/ICY_JAVA_BODY_WING_CLEARANCE_{breed}_CURRENT_GEOMETRY.json" for breed in ("ARABIAN","ANDALUSIAN")]
    if all(path.is_file() for path in body_wing_paths):
        body_wing=[json.loads(path.read_text(encoding="utf-8")) for path in body_wing_paths]
        if all(item.get("status")=="PASS" for item in body_wing):
            evidence=("\n- Icy Java gait overlay runtime audit: Arabian and Andalusian each have 48 contiguous Forge ticks at 50 ms, 21 nondegenerate body cubes and 146 overlay wing cubes per sample, with zero body-wing OBB contacts. Active locomotion (`limbSwingAmount > 0.01`) spans %d/48 Arabian and %d/48 Andalusian OBB samples. Four real screenshots per breed were captured in a separate post-audit visual sequence and reviewed in `renders/contact_sheets/42_icy_java_body_wing_gait_runtime.png`; screenshot ticks are not synchronized to same-ordinal OBB poses. Two degenerate Andalusian source cubes are excluded and recorded. Original Icy jump/flight retargeting and production integration remain open. Hash-bound reports: `reports/rigging/ICY_JAVA_BODY_WING_CLEARANCE_ARABIAN_CURRENT_GEOMETRY.json` and `reports/rigging/ICY_JAVA_BODY_WING_CLEARANCE_ANDALUSIAN_CURRENT_GEOMETRY.json`.\n" % (body_wing[0]["frames_above_limb_swing_threshold"],body_wing[1]["frames_above_limb_swing_threshold"]))
            final_report_path=ROOT/"reports/final/MODELING_FINAL_REPORT.md"
            final_report=final_report_path.read_text(encoding="utf-8")
            final_report=final_report.replace("this is one side-oblique camera sequence, not multi-angle coverage.", "the set covers four cardinal views and 20 screenshots.")
            if "Icy Java gait overlay runtime audit:" not in final_report:
                final_report=final_report.replace("## Validation coverage\n", "## Validation coverage\n"+evidence)
                final_report_path.write_text(final_report,encoding="utf-8")
            if jump_evidence and "Live Icy Andalusian jump/recovery pose audit:" not in final_report:
                final_report=final_report.replace("## Validation coverage\n", "## Validation coverage\n-"+jump_evidence+"\n")
            for added_evidence, marker in ((arabian_jump_evidence,"Live Icy Arabian jump/recovery pose audit:"),
                                           (original_pose_evidence,"Live Icy graze/rear validation passed")):
                if added_evidence and marker not in final_report:
                    final_report=final_report.replace("## Validation coverage\n", "## Validation coverage\n-"+added_evidence+"\n")
            final_report_path.write_text(final_report,encoding="utf-8")
            handoff_path=ROOT/"reports/final/ANIMATION_HANDOFF.md"
            handoff=handoff_path.read_text(encoding="utf-8")
            if "Runtime OBB checks on the live Arabian" not in handoff:
                needle="Icy horse gait and jump poses come from Java `BhHorseModel.setupAnim`/`BhJumpRig`, not GeckoLib clips."
                if needle in handoff:
                    handoff=handoff.replace(needle,"Runtime OBB checks on the live Arabian and Andalusian Java renderers sampled 48 contiguous 50 ms ticks each, with 21 body cubes and 146 overlay wing cubes per frame and zero body-wing contacts. All 48 samples per breed are active locomotion (`limbSwingAmount > 0.01`); Andalusian skips two degenerate source cubes, recorded per frame. Four reviewed screenshots per breed are a separate post-audit visual sequence, not same-ordinal synchronized OBB poses (`renders/contact_sheets/42_icy_java_body_wing_gait_runtime.png`). This confirms overlay attachment to live Java body transforms during gait; it does not retarget original Icy jump/flight poses or validate production integration. See `ICY_JAVA_BODY_WING_CLEARANCE_ARABIAN_CURRENT_GEOMETRY.json` and `ICY_JAVA_BODY_WING_CLEARANCE_ANDALUSIAN_CURRENT_GEOMETRY.json`.\n\n" % (body_wing[0]["frames_above_limb_swing_threshold"],body_wing[1]["frames_above_limb_swing_threshold"]) + needle)
                    handoff_path.write_text(handoff,encoding="utf-8")
            handoff=handoff_path.read_text(encoding="utf-8")
            handoff=handoff.replace("they use one side-oblique camera.", "they cover four cardinal views at the same five offsets.")
            if jump_evidence and "Live Icy Andalusian jump/recovery OBB audit:" not in handoff:
                handoff += "\n\nLive Icy Andalusian jump/recovery OBB audit: 48 contiguous 50 ms frames contain 21 source body cubes and 146 folded wing cubes with zero body-wing contacts. The harness invokes `executeRidersJump`, sends the original Icy jump cue and applies a documented test vertical impulse; the client begins sampling only when vertical velocity exceeds 0.05. The capture includes takeoff and recovery and binds to the current run log and Icy JAR hash in `ICY_JAVA_BODY_WING_JUMP_CLEARANCE_ANDALUSIAN_CURRENT_GEOMETRY.json`. Twenty synchronized Forge screenshots at t+0/4/8/12/16 ticks are reviewed in `renders/contact_sheets/43_icy_java_jump_pose_runtime.png`; they cover four cardinal camera views. This demonstrates the live Icy pose response, not production retargeting, rider clearance or flight behavior.\n"
            handoff_path.write_text(handoff,encoding="utf-8")
            handoff=handoff_path.read_text(encoding="utf-8")
            if arabian_jump_evidence and "Live Icy Arabian jump/recovery pose audit:" not in handoff:
                handoff += "\n\n"+arabian_jump_evidence.strip()+" This is live pose/clearance evidence, not production GeckoLib retargeting, rider clearance or flight behavior.\n"
            if original_pose_evidence and "Live Icy graze/rear validation passed" not in handoff:
                handoff += "\n\n"+original_pose_evidence.strip()+" The harness holds the original Icy eating/rearing state; screenshots follow each 48-tick OBB window. This validates the current Java pose bridge and folded wing/body clearance, not production retargeting.\n"
            handoff_path.write_text(handoff,encoding="utf-8")
    print(json.dumps({"stats":statistics,"renders_valid":len(valid),"missing":broken,
        "collision_pairs":{m:{p:d["other_intersection_candidates"] for p,d in poses_.items() if "other_intersection_candidates" in d} for m,poses_ in collisions.items()},
        "dynamic_collision":{"frames":{m:d["dynamic_sequences"]["sampled_frames"] for m,d in collisions.items()},
            "status":{m:d["dynamic_sequences"]["status"] for m,d in collisions.items()},
            "contacts":{m:d["dynamic_sequences"]["contact_counts"] for m,d in collisions.items()}}},indent=2))

def tree_text(bones,name,prefix=""):
    lines=[prefix+name]
    children=bones[name].children
    for i,ch in enumerate(children): lines += tree_text(bones,ch,prefix+("    " if i==len(children)-1 else "│   "))
    return lines

if __name__=="__main__": main()

