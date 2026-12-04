import json
import argparse
from pathlib import Path


ROOT = Path(__file__).resolve().parents[1]
DEFAULT_GEO = ROOT / "local_development/models/pegasus_medium/pegasus_medium.geo.json"
DEFAULT_OUTPUT = ROOT / "local_development/forge_harness/src/main/java/dev/arandu/mythicequineharness/IcyWingOverlayGeometry.java"

parser = argparse.ArgumentParser(description=__doc__)
parser.add_argument("--geo", type=Path, default=DEFAULT_GEO)
parser.add_argument("--output", type=Path, default=DEFAULT_OUTPUT)
parser.add_argument("--package", default="dev.arandu.mythicequineharness")
parser.add_argument("--class-name", default="IcyWingOverlayGeometry")
args = parser.parse_args()
GEO = args.geo.resolve()
OUTPUT = args.output.resolve()
PACKAGE = args.package
CLASS_NAME = args.class_name


def f(value):
    value = float(value)
    if value == 0:
        return "0.0F"
    return f"{value:.5f}F".replace(".00000F", ".0F")


def java_name(value):
    return "\"" + value.replace("\\", "\\\\").replace('"', '\\"') + "\""


data = json.loads(GEO.read_text(encoding="utf-8"))["minecraft:geometry"][0]
bones = {bone["name"]: bone for bone in data["bones"]}
selected = {name for name in bones if name.startswith("wing_l_") or name.startswith("wing_r_")}
expected = {name for name in selected if bones[name].get("parent") not in selected}
if expected != {"wing_l_anchor", "wing_r_anchor"}:
    raise SystemExit(f"Unexpected top-level wing bones: {sorted(expected)}")

lines = [
    f"package {PACKAGE};",
    "",
    "import net.minecraft.client.model.geom.ModelPart;",
    "import net.minecraft.client.model.geom.PartPose;",
    "import net.minecraft.client.model.geom.builders.CubeDeformation;",
    "import net.minecraft.client.model.geom.builders.CubeListBuilder;",
    "import net.minecraft.client.model.geom.builders.LayerDefinition;",
    "import net.minecraft.client.model.geom.builders.MeshDefinition;",
    "import net.minecraft.client.model.geom.builders.PartDefinition;",
    "",
    "/** Generated from the Pegasus GeckoLib geometry; offsets are converted to Minecraft's Y-down model space. */",
    f"public final class {CLASS_NAME} {{",
    f"    private {CLASS_NAME}() {{}}",
    "",
    "    public static LayerDefinition createLayer() {",
    "        MeshDefinition mesh = new MeshDefinition();",
    "        PartDefinition root = mesh.getRoot();",
]

pending = set(selected)
created = {"body"}
while pending:
    progressed = False
    for name in sorted(pending):
        bone = bones[name]
        parent_name = bone.get("parent")
        if parent_name not in created:
            continue
        parent = "root" if parent_name == "body" else f"p_{parent_name}"
        pivot = bone.get("pivot", [0, 0, 0])
        parent_pivot = bones[parent_name].get("pivot", [0, 0, 0]) if parent_name in bones else [0, 0, 0]
        if parent_name == "body":
            body_pivot = bones["body"].get("pivot", [0, 0, 0])
            parent_pivot = body_pivot
        dx = pivot[0] - parent_pivot[0]
        dy = parent_pivot[1] - pivot[1]
        dz = pivot[2] - parent_pivot[2]
        rotation = bone.get("rotation", [0, 0, 0])
        rx, ry, rz = (-rotation[0], rotation[1], -rotation[2])
        cubes = bone.get("cubes", [])
        lines.append(f"        PartDefinition p_{name} = {parent}.addOrReplaceChild(")
        lines.append(f"                {java_name(name)},")
        if not cubes:
            lines.append("                CubeListBuilder.create(),")
        else:
            lines.append("                CubeListBuilder.create()")
            for cube in cubes:
                origin = cube["origin"]
                size = cube["size"]
                uv = cube["uv"]
                cube_pivot = cube.get("pivot", pivot)
                x = origin[0] - cube_pivot[0]
                y = cube_pivot[1] - origin[1] - size[1]
                z = origin[2] - cube_pivot[2]
                deformation = cube.get("inflate", 0)
                lines.append(
                    f"                        .texOffs({int(uv[0])}, {int(uv[1])})"
                    f".addBox({f(x)}, {f(y)}, {f(z)}, {f(size[0])}, {f(size[1])}, {f(size[2])},"
                    f" new CubeDeformation({f(deformation)}))"
                )
            lines[-1] += ","
        lines.append(
            f"                PartPose.offsetAndRotation({f(dx)}, {f(dy)}, {f(dz)}, "
            f"{f(rx)} * ((float)Math.PI / 180.0F), {f(ry)} * ((float)Math.PI / 180.0F), "
            f"{f(rz)} * ((float)Math.PI / 180.0F)));"
        )
        created.add(name)
        pending.remove(name)
        progressed = True
        break
    if not progressed:
        raise SystemExit(f"Unresolved wing hierarchy: {sorted(pending)}")

lines += [
    "        return LayerDefinition.create(mesh, 256, 256);",
    "    }",
    "",
    "    public static ModelPart bake() {",
    "        return createLayer().bakeRoot();",
    "    }",
    "}",
]

OUTPUT.parent.mkdir(parents=True, exist_ok=True)
OUTPUT.write_text("\n".join(lines) + "\n", encoding="utf-8")
print(f"Generated {OUTPUT}: {len(selected)} bones, {sum(len(bones[name].get('cubes', [])) for name in selected)} cubes")
