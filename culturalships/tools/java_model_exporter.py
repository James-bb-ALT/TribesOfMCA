"""Forge 1.20.1 Mojmap Java HierarchicalModel & SailModel code generator."""

from typing import List

from bbmodel_exporter import PartGroup
from ship_specs import VesselSpec


def _f(v: float) -> str:
    return f"{v:.4f}F"


def _emit_part_recursive(lines: List[str], group: PartGroup, parent_var: str, var_name: str, is_root_node: bool = False) -> None:
    cube_var = f"{var_name}Cubes"
    if not group.boxes:
        cube_expr = "CubeListBuilder.create()"
    else:
        cube_lines = ["CubeListBuilder.create()"]
        for box in group.boxes:
            u, v = int(box.uv[0]), int(box.uv[1])
            x, y, z = box.origin
            w, h, d = box.size
            if box.inflate != 0.0:
                cube_lines.append(f"            .texOffs({u}, {v}).addBox({_f(x)}, {_f(y)}, {_f(z)}, {_f(w)}, {_f(h)}, {_f(d)}, new CubeDeformation({_f(box.inflate)}))")
            else:
                cube_lines.append(f"            .texOffs({u}, {v}).addBox({_f(x)}, {_f(y)}, {_f(z)}, {_f(w)}, {_f(h)}, {_f(d)})")
        cube_expr = "\n".join(cube_lines)

    ox, oy, oz = group.offset
    rx, ry, rz = group.rotation
    if abs(rx) > 1e-5 or abs(ry) > 1e-5 or abs(rz) > 1e-5:
        pose_expr = f"PartPose.offsetAndRotation({_f(ox)}, {_f(oy)}, {_f(oz)}, {_f(rx)}, {_f(ry)}, {_f(rz)})"
    else:
        pose_expr = f"PartPose.offset({_f(ox)}, {_f(oy)}, {_f(oz)})"

    lines.append(f"        PartDefinition {var_name} = {parent_var}.addOrReplaceChild(\"{group.name}\", {cube_expr}, {pose_expr});")

    for idx, child in enumerate(group.children):
        child_var = f"{var_name}_{idx}_{child.name.replace('-', '_')}"
        _emit_part_recursive(lines, child, var_name, child_var)


def export_hull_java_model(spec: VesselSpec, root_group: PartGroup, out_java_path: str) -> str:
    cls = f"{spec.class_name}Model"
    lines: List[str] = [
        "package dev.arandu.culturalships.client.model.generated;",
        "",
        "import dev.arandu.culturalships.client.model.CulturalShipModelBase;",
        "import dev.arandu.culturalships.registry.CulturalShipCatalog;",
        "import net.minecraft.client.model.geom.ModelLayerLocation;",
        "import net.minecraft.client.model.geom.ModelPart;",
        "import net.minecraft.client.model.geom.PartPose;",
        "import net.minecraft.client.model.geom.builders.CubeDeformation;",
        "import net.minecraft.client.model.geom.builders.CubeListBuilder;",
        "import net.minecraft.client.model.geom.builders.LayerDefinition;",
        "import net.minecraft.client.model.geom.builders.MeshDefinition;",
        "import net.minecraft.client.model.geom.builders.PartDefinition;",
        "import net.minecraft.resources.ResourceLocation;",
        "",
        f"public final class {cls} extends CulturalShipModelBase {{",
        f"    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(CulturalShipCatalog.MOD_ID, \"{spec.ship_id}\"), \"main\");",
        "",
        f"    public {cls}(ModelPart rootNode) {{",
        f"        super(rootNode, \"{root_group.name}\");",
        "    }",
        "",
        "    public static LayerDefinition createBodyLayer() {",
        "        MeshDefinition mesh = new MeshDefinition();",
        "        PartDefinition rootDef = mesh.getRoot();",
    ]
    _emit_part_recursive(lines, root_group, "rootDef", "rootPart", is_root_node=True)
    lines.extend([
        "        return LayerDefinition.create(mesh, 128, 128);",
        "    }",
        "}",
        "",
    ])
    with open(out_java_path, "w", encoding="utf-8") as f:
        f.write("\n".join(lines))
    return cls


def export_sail_java_model(spec: VesselSpec, sail_group: PartGroup, out_java_path: str) -> str:
    cls = f"{spec.class_name}SailModel"
    lines: List[str] = [
        "package dev.arandu.culturalships.client.model.generated;",
        "",
        "import dev.arandu.culturalships.client.model.CulturalSailModelBase;",
        "import net.minecraft.client.model.geom.ModelPart;",
        "import net.minecraft.client.model.geom.PartPose;",
        "import net.minecraft.client.model.geom.builders.CubeDeformation;",
        "import net.minecraft.client.model.geom.builders.CubeListBuilder;",
        "import net.minecraft.client.model.geom.builders.LayerDefinition;",
        "import net.minecraft.client.model.geom.builders.MeshDefinition;",
        "import net.minecraft.client.model.geom.builders.PartDefinition;",
        "",
        f"public final class {cls} extends CulturalSailModelBase {{",
        f"    public {cls}() {{",
        f"        super(createBodyLayer().bakeRoot(), \"{sail_group.name}\");",
        "    }",
        "",
        "    public static LayerDefinition createBodyLayer() {",
        "        MeshDefinition mesh = new MeshDefinition();",
        "        PartDefinition rootDef = mesh.getRoot();",
    ]
    _emit_part_recursive(lines, sail_group, "rootDef", "sailRootPart", is_root_node=True)
    lines.extend([
        "        return LayerDefinition.create(mesh, 128, 64);",
        "    }",
        "}",
        "",
    ])
    with open(out_java_path, "w", encoding="utf-8") as f:
        f.write("\n".join(lines))
    return cls


def export_model_registry_java(generated_specs: List[VesselSpec], out_java_path: str) -> None:
    lines: List[str] = [
        "package dev.arandu.culturalships.client.model.generated;",
        "",
        "import com.talhanation.smallships.api.client.ShipRenderRegistry;",
        "import dev.arandu.culturalships.client.renderer.CulturalShipRenderer;",
        "import dev.arandu.culturalships.entity.CulturalShipEntities;",
        "import dev.arandu.culturalships.registry.CulturalShipRegistry;",
        "import net.minecraftforge.client.event.EntityRenderersEvent;",
        "",
        "/** Auto-generated registration bridge for generated Cultural Ships models and sails. */",
        "public final class GeneratedCulturalShipModels {",
        "    private GeneratedCulturalShipModels() {",
        "    }",
        "",
        "    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {",
    ]
    for spec in generated_specs:
        cls = f"{spec.class_name}Model"
        lines.append(f"        event.registerLayerDefinition({cls}.LAYER_LOCATION, {cls}::createBodyLayer);")
    lines.extend([
        "    }",
        "",
        "    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {",
    ])
    for spec in generated_specs:
        cls = f"{spec.class_name}Model"
        lines.append(
            f"        event.registerEntityRenderer(CulturalShipRegistry.entityType(\"{spec.ship_id}\"), "
            f"ctx -> new CulturalShipRenderer(ctx, \"{spec.ship_id}\", {cls}.LAYER_LOCATION, {cls}::new));"
        )
    lines.extend([
        "    }",
        "",
        "    public static void registerSails() {",
    ])
    for spec in generated_specs:
        if spec.has_sails:
            lines.append(
                f"        ShipRenderRegistry.registerSail(CulturalShipEntities.classFor(\"{spec.ship_id}\"), new {spec.class_name}SailModel());"
            )
    lines.extend([
        "    }",
        "}",
        "",
    ])
    with open(out_java_path, "w", encoding="utf-8") as f:
        f.write("\n".join(lines))
