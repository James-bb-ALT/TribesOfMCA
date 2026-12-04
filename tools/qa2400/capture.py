"""Render a top-down capture directly from saved Minecraft region files."""
from __future__ import annotations

import argparse
import io
from pathlib import Path
import zlib

from PIL import Image, ImageDraw
import nbtlib

COLORS = {
    "water": (59, 111, 160), "grass": (103, 151, 72), "foliage": (58, 118, 57),
    "sand": (206, 188, 125), "dirt": (133, 99, 63), "path": (171, 145, 103),
    "wood": (145, 105, 64), "stone": (119, 120, 115), "snow": (225, 230, 231),
    "other": (151, 111, 120), "air": (188, 205, 218),
}


def read_chunk(world: Path, cx: int, cz: int):
    region = world / "region" / f"r.{cx >> 5}.{cz >> 5}.mca"
    if not region.is_file():
        return None
    data = region.read_bytes()
    index = (cz & 31) * 32 + (cx & 31)
    offset = int.from_bytes(data[index * 4:index * 4 + 3], "big") * 4096
    if offset == 0:
        return None
    size = int.from_bytes(data[offset:offset + 4], "big")
    payload = data[offset + 5:offset + 4 + size]
    compression = data[offset + 4]
    raw = zlib.decompress(payload) if compression == 2 else payload
    return nbtlib.File.parse(io.BytesIO(raw))


def category(name: str) -> str:
    path = name.split(":", 1)[-1]
    if "water" in path or "ice" == path:
        return "water"
    if "leaves" in path or "flower" in path or "grass" in path and path != "grass_block":
        return "foliage"
    if path in {"grass_block", "moss_block", "moss_carpet"}:
        return "grass"
    if "sand" in path or "terracotta" in path:
        return "sand"
    if "snow" in path:
        return "snow"
    if "dirt" in path or "mud" in path:
        return "path" if "path" in path else "dirt"
    if any(v in path for v in ("plank", "log", "wood", "bamboo", "stripped")):
        return "wood"
    if any(v in path for v in ("stone", "cobble", "brick", "andesite", "granite", "deepslate")):
        return "stone"
    if path == "air" or path == "cave_air" or path == "void_air":
        return "air"
    return "other"


def render(world: Path, center_x: int, center_z: int, radius: int, out: Path,
           y_min: int | None, y_max: int | None, show_tribes_blocks: bool) -> None:
    size = radius * 2 + 1
    pixels = Image.new("RGB", (size, size), COLORS["air"])
    lookup = {}
    cx0, cx1 = (center_x - radius) >> 4, (center_x + radius) >> 4
    cz0, cz1 = (center_z - radius) >> 4, (center_z + radius) >> 4
    for cz in range(cz0, cz1 + 1):
        for cx in range(cx0, cx1 + 1):
            chunk = read_chunk(world, cx, cz)
            if chunk is None:
                continue
            sections = {}
            for section in chunk.get("sections", []):
                palette = section["block_states"]["palette"]
                ids = [str(block["Name"]) for block in palette]
                blocks = section["block_states"].get("data")
                bits = max(4, (len(palette) - 1).bit_length())
                per_long = 64 // bits
                mask = (1 << bits) - 1
                sections[int(section["Y"])] = (ids, blocks, per_long, mask, bits)
            for z in range(max(center_z - radius, cz * 16), min(center_z + radius + 1, cz * 16 + 16)):
                for x in range(max(center_x - radius, cx * 16), min(center_x + radius + 1, cx * 16 + 16)):
                    lx, lz = x & 15, z & 15
                    color = COLORS["air"]
                    top_found = False
                    structure_found = False
                    for sy in sorted(sections, reverse=True):
                        ids, packed, per_long, mask, bits = sections[sy]
                        for ly in range(15, -1, -1):
                            y = sy * 16 + ly
                            if y_min is not None and y < y_min or y_max is not None and y > y_max:
                                continue
                            index = (ly * 16 + lz) * 16 + lx
                            palette_index = 0 if packed is None else (int(packed[index // per_long]) & ((1 << 64) - 1)) >> ((index % per_long) * bits) & mask
                            block = ids[palette_index]
                            kind = category(block)
                            if show_tribes_blocks and block.startswith("tribesofmca:"):
                                structure_found = True
                            if not top_found and kind != "air":
                                color = COLORS[kind]
                                top_found = True
                        if top_found and (structure_found or not show_tribes_blocks):
                            break
                    if structure_found:
                        color = (229, 79, 54)
                    pixels.putpixel((x - center_x + radius, z - center_z + radius), color)
    scale = max(2, 512 // size)
    canvas = pixels.resize((size * scale, size * scale), Image.Resampling.NEAREST)
    draw = ImageDraw.Draw(canvas)
    draw.rectangle((radius * scale - 3, radius * scale - 3, radius * scale + 3, radius * scale + 3), outline=(255, 30, 30), width=2)
    draw.text((8, 8), f"Seed 713 | center {center_x}, {center_z} | {size}x{size} blocks", fill=(15, 15, 15), stroke_width=2, stroke_fill=(245, 245, 245))
    out.parent.mkdir(parents=True, exist_ok=True)
    canvas.save(out)
    print(f"CAPTURE={out} size={canvas.size} center={center_x},{center_z}")


def main() -> None:
    parser = argparse.ArgumentParser()
    parser.add_argument("world", type=Path)
    parser.add_argument("--x", type=int, default=760)
    parser.add_argument("--z", type=int, default=-488)
    parser.add_argument("--radius", type=int, default=128)
    parser.add_argument("--y-min", type=int)
    parser.add_argument("--y-max", type=int)
    parser.add_argument("--show-tribes-blocks", action="store_true")
    parser.add_argument("--out", type=Path, required=True)
    args = parser.parse_args()
    render(args.world, args.x, args.z, args.radius, args.out,
           args.y_min, args.y_max, args.show_tribes_blocks)


if __name__ == "__main__":
    main()
