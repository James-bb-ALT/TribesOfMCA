"""Blockbench 4.x editable .bbmodel serializer preserving full semantic hierarchy."""

import base64
from dataclasses import dataclass, field
import json
import math
import uuid
from typing import Any, Dict, List, Optional, Tuple


def _uuid(seed_key: str) -> str:
    return str(uuid.uuid5(uuid.NAMESPACE_DNS, seed_key))


@dataclass
class BoxDef:
    name: str
    origin: Tuple[float, float, float]   # (x, y, z) in CubeListBuilder.addBox space (Y-down relative to group pivot)
    size: Tuple[float, float, float]     # (dx, dy, dz)
    uv: Tuple[int, int]
    inflate: float = 0.0


@dataclass
class PartGroup:
    name: str
    offset: Tuple[float, float, float] = (0.0, 0.0, 0.0)
    rotation: Tuple[float, float, float] = (0.0, 0.0, 0.0)  # radians (xRot, yRot, zRot)
    boxes: List[BoxDef] = field(default_factory=list)
    children: List["PartGroup"] = field(default_factory=list)

    def add_child(self, child: "PartGroup") -> "PartGroup":
        self.children.append(child)
        return child

    def add_box(self, name: str, x: float, y: float, z: float, w: float, h: float, d: float, u: int, v: int, inflate: float = 0.0) -> None:
        self.boxes.append(BoxDef(name=name, origin=(x, y, z), size=(w, h, d), uv=(u, v), inflate=inflate))


def _deg(rad: float) -> float:
    return round(math.degrees(rad), 4)


def _convert_group_to_bbmodel(
    group: PartGroup,
    parent_world_origin: Tuple[float, float, float],
    elements_out: List[Dict[str, Any]],
    counter_prefix: str
) -> Dict[str, Any]:
    """Convert Forge Y-down hierarchical group & boxes into Blockbench Y-up editable .bbmodel format."""
    # Forge group offset is (ox, oy, oz) relative to parent in Y-down space.
    # For root (offset 0,24,0), Blockbench ground origin Y=0 corresponds to Forge Y=24!
    # Therefore world_bb = (px + ox, py - oy, pz + oz) relative to top-level Y=24 anchor.
    gx = parent_world_origin[0] + group.offset[0]
    gy = parent_world_origin[1] - group.offset[1]
    gz = parent_world_origin[2] + group.offset[2]

    outliner_children: List[Any] = []
    for idx, box in enumerate(group.boxes):
        bx, by, bz = box.origin
        bw, bh, bd = box.size
        # In Y-down local coordinates, box covers [by, by + bh], which in Y-up is [gy - (by + bh), gy - by]
        bb_from = [round(gx + bx, 4), round(gy - (by + bh), 4), round(gz + bz, 4)]
        bb_to = [round(bb_from[0] + bw, 4), round(bb_from[1] + bh, 4), round(bb_from[2] + bd, 4)]
        el_uuid = _uuid(f"{counter_prefix}.{group.name}.{idx}.{box.name}")
        elements_out.append({
            "name": box.name,
            "box_uv": True,
            "rescale": False,
            "locked": False,
            "from": bb_from,
            "to": bb_to,
            "autouv": 0,
            "color": 0,
            "inflate": round(box.inflate, 4),
            "origin": [round(gx, 4), round(gy, 4), round(gz, 4)],
            "rotation": [0.0, 0.0, 0.0],
            "uv_offset": [int(box.uv[0]), int(box.uv[1])],
            "type": "cube",
            "uuid": el_uuid,
        })
        outliner_children.append(el_uuid)

    for child_idx, child in enumerate(group.children):
        outliner_children.append(
            _convert_group_to_bbmodel(child, (gx, gy, gz), elements_out, f"{counter_prefix}.{group.name}[{child_idx}]")
        )

    return {
        "name": group.name,
        "origin": [round(gx, 4), round(gy, 4), round(gz, 4)],
        "rotation": [_deg(-group.rotation[0]), _deg(group.rotation[1]), _deg(-group.rotation[2])],
        "color": 0,
        "uuid": _uuid(f"group.{counter_prefix}.{group.name}"),
        "export": True,
        "mirror_uv": False,
        "isOpen": True,
        "locked": False,
        "visibility": True,
        "autouv": 0,
        "children": outliner_children,
    }


def export_bbmodel(
    root_group: PartGroup,
    model_identifier: str,
    texture_png_path: str,
    out_bbmodel_path: str,
    tex_width: int = 128,
    tex_height: int = 128,
    extra_sail_group: Optional[PartGroup] = None
) -> None:
    elements: List[Dict[str, Any]] = []
    # Root Forge offset is (0, 24, 0) -> baseline in Blockbench Y-up is y = 24 - 24 = 0!
    root_outliner = _convert_group_to_bbmodel(root_group, (0.0, 24.0, 0.0), elements, model_identifier)
    outliner = [root_outliner]
    if extra_sail_group is not None:
        outliner.append(_convert_group_to_bbmodel(extra_sail_group, (0.0, 24.0, 0.0), elements, f"{model_identifier}.sail"))

    with open(texture_png_path, "rb") as f:
        b64 = base64.b64encode(f.read()).decode("ascii")

    bbmodel = {
        "meta": {
            "format_version": "4.10",
            "model_format": "modded_entity",
            "box_uv": True,
        },
        "name": model_identifier,
        "model_identifier": model_identifier,
        "visible_box": [1, 1, 0],
        "variable_placeholders": "",
        "variable_placeholder_buttons": [],
        "timeline_setups": [],
        "unhandled_root_fields": {},
        "resolution": {"width": tex_width, "height": tex_height},
        "elements": elements,
        "outliner": outliner,
        "textures": [
            {
                "path": f"../src/main/resources/assets/culturalships/textures/entity/ship/{model_identifier}/oak.png",
                "name": f"{model_identifier}.png",
                "folder": "entity/ship",
                "namespace": "culturalships",
                "id": "0",
                "width": tex_width,
                "height": tex_height,
                "uv_width": tex_width,
                "uv_height": tex_height,
                "particle": True,
                "use_as_default": True,
                "layers_enabled": False,
                "sync_to_project": "",
                "render_mode": "default",
                "render_sides": "auto",
                "frame_time": 1,
                "frame_order_type": "loop",
                "frame_order": "",
                "frame_interpolate": False,
                "visible": True,
                "internal": True,
                "saved": True,
                "uuid": _uuid(f"tex.{model_identifier}"),
                "relative_path": f"../../src/main/resources/assets/culturalships/textures/entity/ship/{model_identifier}/oak.png",
                "source": f"data:image/png;base64,{b64}",
            }
        ],
    }

    with open(out_bbmodel_path, "w", encoding="utf-8") as f:
        json.dump(bbmodel, f, indent=2)
