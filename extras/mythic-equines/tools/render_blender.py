"""Render generated diagnostic geometry in Blender's real 3D renderer.

Run: blender -b --python render_blender.py -- <scene-spec.json> <output-root>
"""
import bpy
import json
import math
import sys
from pathlib import Path
from mathutils import Matrix, Vector

argv = sys.argv[sys.argv.index("--") + 1:]
spec_path, output_root = Path(argv[0]).resolve(), Path(argv[1]).resolve()
spec = json.loads(spec_path.read_text(encoding="utf-8"))

views = {
    "iso": Vector((.65, .9, -1.85)),
    "front": Vector((0, .18, -1)), "rear": Vector((0, .18, 1)),
    "left": Vector((1, .18, 0)), "right": Vector((-1, .18, 0)), "side": Vector((1, .18, 0)),
    "top": Vector((0, 1, 0)), "bottom": Vector((0, -1, 0)),
    "isometric_front_left": Vector((.65, .9, -1.85)),
    "isometric_front_right": Vector((-.65, .9, -1.85)),
    "isometric_rear_left": Vector((.65, .9, 1.85)),
    "isometric_rear_right": Vector((-.65, .9, 1.85)),
    "isometric_elevated": Vector((1.2, 2, -1.8)),
    "isometric_lower": Vector((1.2, -1.5, -1.8)),
    "isometric_front": Vector((.65, .9, -1.85)),
    "isometric_rear": Vector((.65, .9, 1.85)),
}
for angle in range(0, 360, 15):
    r = math.radians(angle)
    views[f"turntable_{angle:03d}"] = Vector((math.sin(r), .18, -math.cos(r)))

def material(name, color, roughness=.72):
    m = bpy.data.materials.new(name)
    m.diffuse_color = (*color, 1)
    m.use_nodes = True
    bsdf = m.node_tree.nodes.get("Principled BSDF")
    bsdf.inputs["Base Color"].default_value = (*color, 1)
    bsdf.inputs["Roughness"].default_value = roughness
    return m

def add_area(name, location, power, size):
    data = bpy.data.lights.new(name, "AREA")
    data.energy = power
    data.shape = "DISK"
    data.size = size
    obj = bpy.data.objects.new(name, data)
    scene.collection.objects.link(obj)
    obj.location = location
    obj.rotation_euler = (Vector((0, 18, 0)) - obj.location).to_track_quat("-Z", "Y").to_euler()
    return obj

def make_model(scene_entry, palette):
    verts, faces, mids = [], [], []
    aliases = {"original": "body", "mythic": "addition"}
    material_names = list(palette)
    material_indexes = {name: index for index, name in enumerate(material_names)}
    for cube in scene_entry["cubes"]:
        cv = cube["vertices"]
        start = len(verts)
        verts.extend(cv)
        for face in cube["faces"]:
            faces.append(tuple(start + i for i in face))
        material_name = aliases.get(cube["material"], cube["material"])
        if material_name not in material_indexes:
            material_name = "addition" if "addition" in material_indexes else material_names[-1]
        mids.append(material_indexes[material_name])
    mesh = bpy.data.meshes.new(scene_entry["model"] + " mesh")
    mesh.from_pydata(verts, [], faces)
    for name, color in palette.items():
        mesh.materials.append(material(name, color))
    mesh.update()
    obj = bpy.data.objects.new(scene_entry["model"], mesh)
    scene.collection.objects.link(obj)
    for poly, material_index in zip(mesh.polygons, mids):
        poly.material_index = material_index
    # Flat voxel faces are intentional. Recalculate normals and preserve sharp edges.
    bpy.context.view_layer.objects.active = obj
    obj.select_set(True)
    bpy.ops.object.mode_set(mode="EDIT")
    bpy.ops.mesh.select_all(action="SELECT")
    bpy.ops.mesh.normals_make_consistent(inside=False)
    bpy.ops.object.mode_set(mode="OBJECT")
    obj.select_set(False)
    return obj

def bounds(obj):
    points = [obj.matrix_world @ Vector(corner) for corner in obj.bound_box]
    lo = [min(p[i] for p in points) for i in range(3)]
    hi = [max(p[i] for p in points) for i in range(3)]
    return lo, hi

def add_bone_overlay(lines):
    bone_mat = material("Diagnostic bone links", (1.0, .28, .025), .45)
    pivot_mat = material("Diagnostic bone pivots", (1.0, .55, .04), .4)
    points = []
    for line in lines:
        start, end = Vector(line["from"]), Vector(line["to"])
        points.extend((start, end))
        delta = end - start
        if delta.length > 1e-4:
            bpy.ops.mesh.primitive_cylinder_add(vertices=6, radius=.15, depth=delta.length,
                                                location=(start + end) * .5)
            link = bpy.context.object
            link.name = "Bone link " + line["name"]
            link.rotation_euler = delta.to_track_quat("Z", "Y").to_euler()
            link.data.materials.append(bone_mat)
        bpy.ops.mesh.primitive_uv_sphere_add(segments=8, ring_count=4, radius=.28, location=start)
        pivot = bpy.context.object
        pivot.name = "Bone pivot " + line["name"]
        pivot.data.materials.append(pivot_mat)
    return points

for entry in spec["scenes"]:
    bpy.ops.wm.read_factory_settings(use_empty=True)
    scene = bpy.context.scene
    scene.render.engine = "BLENDER_WORKBENCH"
    scene.display.render_aa = "8"
    scene.display.shading.light = "STUDIO"
    scene.display.shading.color_type = "MATERIAL"
    if entry.get("bone_lines"):
        # Bone links sit inside the wing assembly; x-ray keeps the hierarchy
        # readable through feathers instead of showing disconnected orange slivers.
        scene.display.shading.show_xray = True
        scene.display.shading.xray_alpha = .48
    scene.display.shading.show_shadows = True
    scene.display.shading.show_cavity = True
    scene.display.shading.cavity_type = "WORLD"
    scene.display.shading.background_type = "VIEWPORT"
    scene.display.shading.background_color = (.72,.74,.77)
    scene.render.resolution_x = 1920
    scene.render.resolution_y = 1080
    scene.render.resolution_percentage = 100
    scene.render.image_settings.file_format = "PNG"
    scene.render.film_transparent = False
    scene.world = bpy.data.worlds.new("Neutral studio world")
    scene.world.use_nodes = True
    scene.world.node_tree.nodes.get("Background").inputs["Color"].default_value = (.72,.74,.77,1)
    scene.world.node_tree.nodes.get("Background").inputs["Strength"].default_value = .70
    scene.view_settings.view_transform = "AgX"
    scene.render.image_settings.color_mode = "RGBA"
    palette = entry.get("material_palette", {
        "body": (.43,.50,.55), "addition": (.78,.74,.64), "equipment": (.30,.62,.40)
    })
    ground_mat = material("Warm studio floor", (.86,.87,.88))
    add_area("Key softbox", (32, 50, -38), 6200, 30)
    add_area("Fill softbox", (-34, 34, -28), 6400, 32)
    add_area("Rim softbox", (8, 39, 42), 3800, 22)
    # Blender's primitive plane starts in XY, while these model coordinates use
    # Y-up. Rotate it into XZ so the ground catcher sits below the hooves instead
    # of slicing through the body at Z=0.
    bpy.ops.mesh.primitive_plane_add(size=2048, location=(0, -.03, 0),
                                     rotation=(math.radians(90), 0, 0))
    floor = bpy.context.object
    floor.name = "Studio floor"
    floor.data.materials.append(ground_mat)
    floor.hide_render = False
    camera_data = bpy.data.cameras.new("Diagnostic camera")
    camera = bpy.data.objects.new("Diagnostic camera", camera_data)
    scene.collection.objects.link(camera)
    scene.camera = camera
    camera_data.type = "ORTHO"
    obj = make_model(entry, palette)
    camera_points = [obj.matrix_world @ Vector(corner) for corner in obj.bound_box]
    if entry.get("bone_lines"):
        camera_points.extend(add_bone_overlay(entry["bone_lines"]))
    lo = [min(p[i] for p in camera_points) for i in range(3)]
    hi = [max(p[i] for p in camera_points) for i in range(3)]
    center = Vector(tuple((lo[i]+hi[i])/2 for i in range(3)))
    span = max(hi[i]-lo[i] for i in range(3))
    for view, direction in views.items():
        if view not in entry["views"]:
            continue
        # Side cameras see a horizontal floor catcher edge-on as a distracting
        # line through the horse; omit it for technical silhouette views.
        floor.hide_render = view in {"left", "right", "side", "bottom", "isometric_lower"}
        d = direction.normalized()  # camera-back vector: target to camera
        camera.location = center + d * span * 2.7
        # Build camera axes explicitly in the model's Y-up convention. Blender's
        # default tracking helper silently yielded Z-up framing and swapped the
        # horse's vertical and depth axes in every technical view.
        world_up = Vector((0,1,0))
        right = world_up.cross(d)
        if right.length < .01:
            right = Vector((1,0,0))
        right.normalize()
        up = d.cross(right).normalized()
        camera.rotation_euler = Matrix((right, up, d)).transposed().to_euler()
        projected_w = max(p.dot(right) for p in camera_points) - min(p.dot(right) for p in camera_points)
        projected_h = max(p.dot(up) for p in camera_points) - min(p.dot(up) for p in camera_points)
        camera_data.ortho_scale = max(projected_w, projected_h * (scene.render.resolution_x / scene.render.resolution_y)) * 1.5
        scene.render.filepath = str(output_root / entry["model"] / entry["pose"] / (view + ".png"))
        Path(scene.render.filepath).parent.mkdir(parents=True, exist_ok=True)
        bpy.ops.render.render(write_still=True)
    # Retain a reviewable native Blender scene for the pose in the render set.
    if spec.get("save_blend_scenes", True):
        blend_path = output_root / "scenes" / (entry["model"] + "_" + entry["pose"] + ".blend")
        blend_path.parent.mkdir(parents=True, exist_ok=True)
        bpy.ops.wm.save_as_mainfile(filepath=str(blend_path))

