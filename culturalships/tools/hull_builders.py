"""Parametric hull, deck, seating, oar, mast, sail, canopy, and cargo builders.

Reworked for surgical watertight geometry:
- Station-to-station lofted rotated side strakes, bilge chines, and pitched sheer gunwales
  with mitered axial overlaps (eliminating horizontal/diagonal hull cracks and gaps).
- Integrated tapered bow/stern stems (double-ended hulls converge to z=0 inside the stempost;
  river pirogues & ocean ships seal cleanly with overlapping transom & counter planking).
- Distinct architectural profiles for all 6 civilizations and vessel classes.
- Aerodynamic cambered multi-band square sails, diagonal rotated gaff sails & jibs,
  non-overlapping Viking shields between oarlocks, and generous canopy headroom.
"""

import math
from typing import List, Tuple

from bbmodel_exporter import PartGroup
from ship_specs import MastSpec, VesselSpec

# UV swatch anchors on 128x128 procedural texture atlas
UV_HULL_OUTER = (0, 0)      # 64x36
UV_DECK = (64, 0)           # 64x36
UV_TRIM = (0, 36)           # 48x28 (gunwales, keel, charred hollow)
UV_SPAR = (48, 36)          # 48x28 (oars, rudder, masts, yards)
UV_RIGGING = (96, 36)       # 32x28 (ropes, iron fittings, ocean gunports)
UV_CANOPY = (0, 64)         # 64x32 (palm thatch / linen awning)
UV_CARGO = (64, 64)         # 64x32 (crates, barrels, ceramic jars, baskets)
UV_CARVING = (0, 96)        # 64x32 (cultural patterns, shields, dragonhead, brass trim)
UV_CLINKER_DARK = (64, 96)  # 64x32 (darker lower clinker strake)

# UV anchors on 128x64 Small Ships sail texture sheet
UV_SAIL_CLOTH = (64, 0)     # 64x64 solid dyeable cloth
UV_SAIL_ROPE = (6, 18)      # 24x12 rope texture


def _add_z_split_boxes(
    group: PartGroup,
    prefix: str,
    x: float,
    y: float,
    z_center: float,
    w: float,
    h: float,
    total_d: float,
    uv: Tuple[int, int],
    max_d: float = 12.0,
) -> None:
    """Emit boxes split along Z so box UV rects always stay strictly within atlas swatches."""
    if total_d <= 0.15:
        return
    chunks = max(1, int(math.ceil(total_d / max_d)))
    step = total_d / chunks
    z0 = z_center - total_d * 0.5
    for c in range(chunks):
        group.add_box(f"{prefix}_{c}", x, y, z0 + c * step, w, h, step + 0.15, *uv)


def _half_beam_at(spec: VesselSpec, t_norm: float) -> float:
    """Half-width in model px at normalized longitudinal station t_norm in [-1 (bow), +1 (stern)]."""
    t = max(-1.0, min(1.0, t_norm))
    abs_t = abs(t)
    hb_max = spec.width_px * 0.5

    if spec.hull_family in ("dugout", "bark_canoe", "maya_canoe"):
        # Smooth organic converge to stempost (0.35 px at |t|=1.0 so port+stbd meet inside stem)
        core = max(0.0, 1.0 - (abs_t ** spec.taper_power))
        return 0.35 + (hb_max - 0.35) * core
    elif spec.hull_family == "river_pirogue":
        # Swimmhead narrow prow at bow (t=-1), broad cargo-friendly transom at stern (t=+1)
        if t < 0:
            core = max(0.0, 1.0 - ((-t) ** spec.taper_power))
            return 1.2 + (hb_max - 1.2) * core
        core = max(0.0, 1.0 - 0.62 * (t ** spec.taper_power))
        return max(2.2, hb_max * core)
    elif spec.hull_family == "clinker":
        # Classic Norwegian double-ender: sharp fine entry bow & stern converging to stempost
        core = max(0.0, 1.0 - (abs_t ** spec.taper_power))
        return 0.35 + (hb_max - 0.35) * core
    else:
        # Ocean sailing ship: razor bow entry into cutwater (-1), fuller square transom aft (+1)
        if t < 0:
            core = max(0.0, 1.0 - ((-t) ** spec.taper_power))
            return 0.40 + (hb_max - 0.40) * core
        core = max(0.0, 1.0 - 0.66 * (t ** spec.taper_power))
        return max(min(hb_max * 0.42, 6.2), hb_max * core)


def _sheer_at(spec: VesselSpec, t_norm: float) -> float:
    """Upward (-Y magnitude) gunwale sheer in model px at station t_norm in [-1, 1]."""
    t = max(-1.0, min(1.0, t_norm))
    if t < 0:
        return spec.bow_sheer_px * ((-t) ** 2.0)
    return spec.stern_sheer_px * (t ** 2.0)


def _keel_rocker_at(spec: VesselSpec, t_norm: float) -> float:
    """Upward rocker lift of keel bottom toward bow/stern (in px, subtracted from bottom Y)."""
    t = max(-1.0, min(1.0, t_norm))
    lift_cap = spec.hull_depth_px * (0.72 if spec.hull_family != "dugout" else 0.65)
    return min(lift_cap, (abs(t) ** 2.15) * max(1.5, spec.bow_sheer_px * 0.42))


def _flare_at(spec: VesselSpec, t_norm: float, s_idx: int, strake_layers: int) -> float:
    """Radial outward bevel flare for strake layer s_idx (0 = top strake, last = bottom chine)."""
    layer_from_bot = (strake_layers - 1) - s_idx
    if spec.hull_family in ("bark_canoe", "clinker", "dugout"):
        step = 0.50
    elif spec.hull_family == "ocean_ship":
        # Subtle outward bottom flare + slight tumblehome on upper bulwarks on larger warships
        step = 0.25 if spec.freeboard_px < 10.0 else (-0.15 if s_idx == 0 else 0.35)
    else:
        step = 0.38
    # Taper flare proportionally near narrow ends so port/stbd still kiss inside bow/stern stem
    end_damp = max(0.15, 1.0 - 0.85 * (abs(t_norm) ** 2.2))
    clinker_lip = (layer_from_bot * 0.12 * end_damp) if spec.hull_family == "clinker" else 0.0
    return layer_from_bot * step * end_damp + clinker_lip


def _uv_for_hull_family(spec: VesselSpec, s_idx: int, strake_layers: int) -> Tuple[int, int]:
    if spec.hull_family == "clinker" and s_idx == strake_layers - 1:
        return UV_CLINKER_DARK
    if spec.hull_family == "ocean_ship" and spec.freeboard_px >= 10.0 and s_idx == 0:
        return UV_CLINKER_DARK  # darkened contrasting sheer bulwark band
    return UV_HULL_OUTER


def build_hull_group(spec: VesselSpec) -> PartGroup:
    """Build lofted, watertight 3D hull: keel, bottom, port_side, starboard_side, bow, stern, ribs, gunwale."""
    hull = PartGroup("hull")
    keel = hull.add_child(PartGroup("keel"))
    bottom = hull.add_child(PartGroup("bottom"))
    port_side = hull.add_child(PartGroup("port_side"))
    starboard_side = hull.add_child(PartGroup("starboard_side"))
    bow = hull.add_child(PartGroup("bow"))
    stern = hull.add_child(PartGroup("stern"))
    ribs = hull.add_child(PartGroup("ribs"))
    gunwale = hull.add_child(PartGroup("gunwale"))

    half_len = spec.length_px * 0.5
    stations = max(10, min(20, int(round(spec.length_px / 5.2))))
    if spec.bow_sheer_px >= 16.0:
        stations = min(34, stations + 14)
    elif spec.bow_sheer_px >= 11.5:
        stations = min(26, stations + 6)
    elif spec.bow_sheer_px >= 9.0:
        stations = min(22, stations + 2)
    if stations % 2 == 1:
        stations += 1

    wall_t = 1.65 if spec.hull_family == "dugout" else (1.15 if spec.hull_family == "bark_canoe" else 1.45)
    keel_y = round(spec.hull_depth_px * 0.55, 2)
    strake_layers = 2 if spec.freeboard_px < 9.5 else 3
    floor_thick = 1.5 if spec.hull_family == "dugout" else 1.25

    t_edges = [-1.0 + 2.0 * (i / stations) for i in range(stations + 1)]

    # Precompute cross-section edges at every station boundary i = 0..stations
    sec_x = [t * half_len for t in t_edges]
    sec_hb = [_half_beam_at(spec, t) for t in t_edges]
    sec_bot_y = [keel_y - _keel_rocker_at(spec, t) for t in t_edges]
    sec_top_y = [-spec.freeboard_px * 0.55 - _sheer_at(spec, t) for t in t_edges]

    for i in range(stations):
        t0, t1 = t_edges[i], t_edges[i + 1]
        tm = 0.5 * (t0 + t1)
        x0, x1 = sec_x[i], sec_x[i + 1]
        xm = 0.5 * (x0 + x1)
        dx = x1 - x0

        bot0, bot1 = sec_bot_y[i], sec_bot_y[i + 1]
        top0, top1 = sec_top_y[i], sec_top_y[i + 1]
        hb0, hb1 = sec_hb[i], sec_hb[i + 1]
        min_hb = min(hb0, hb1)
        max_hb = max(hb0, hb1)

        # 1. Lofted Pitched Keel Spine
        bot_m = 0.5 * (bot0 + bot1)
        keel_rz = math.atan2(bot1 - bot0, dx)
        keel_len = math.hypot(dx, bot1 - bot0)
        keel_h = 2.0 if spec.hull_family in ("ocean_ship", "clinker") else 1.35
        keel_w = max(1.2, min(2.8, 0.5 * (hb0 + hb1) * 0.36))
        keel_grp = keel.add_child(PartGroup(f"keel_grp_{i}", offset=(xm, bot_m, 0.0), rotation=(0.0, 0.0, keel_rz)))
        keel_grp.add_box(f"keel_{i}", -keel_len * 0.5 - 0.5, -0.3, -keel_w * 0.5, keel_len + 1.0, keel_h, keel_w, *UV_TRIM)

        # 2. Inner Hull Floor Planks + Curved Watertight Bilge Chines
        floor_span = max(0.8, (min_hb - wall_t * 0.35) * 2.0)
        floor_grp = bottom.add_child(PartGroup(f"bottom_grp_{i}", offset=(xm, bot_m, 0.0), rotation=(0.0, 0.0, keel_rz)))
        _add_z_split_boxes(
            floor_grp,
            f"bottom_{i}",
            -keel_len * 0.5 - 0.55,
            -floor_thick + 0.1,
            0.0,
            keel_len + 1.1,
            floor_thick + 0.30,
            floor_span,
            UV_DECK,
            max_d=12.0,
        )

        # Curved rotated bilge chines seal floor edge flush against tapered lowest strake
        chine_dz = hb1 - hb0
        chine_hb = 0.5 * (hb0 + hb1)
        chine_len = math.hypot(dx, chine_dz)
        chine_ry = math.atan2(-chine_dz, dx)
        chine_rz = math.atan2(bot1 - bot0, chine_len)
        chine_w = min(max(0.8, 0.5 * chine_hb + 0.5), wall_t + 1.1)
        for sign_lbl, sign_z, ry_c in (("p", -1.0, -chine_ry), ("s", 1.0, chine_ry)):
            cg = bottom.add_child(PartGroup(f"chine_{sign_lbl}_{i}", offset=(xm, bot_m, sign_z * (chine_hb - 0.25)), rotation=(0.0, ry_c, 0.0)))
            cp = cg.add_child(PartGroup(f"chine_{sign_lbl}p_{i}", offset=(0.0, 0.0, 0.0), rotation=(0.0, 0.0, chine_rz)))
            z_off = 0.0 if sign_z < 0 else -chine_w
            cp.add_box(f"bilge_{sign_lbl}_{i}", -chine_len * 0.5 - 0.5, -floor_thick - 0.1, z_off, chine_len + 1.0, floor_thick + 0.35, chine_w, *UV_DECK)

        # 3. Lofted Watertight Side Strakes (Port & Starboard)
        for s_idx in range(strake_layers):
            f_hi = 1.0 - (s_idx / strake_layers)
            f_lo = 1.0 - ((s_idx + 1) / strake_layers)

            y0_hi = (bot0 - 0.15) + f_hi * ((top0) - (bot0 - 0.15))
            y0_lo = (bot0 - 0.15) + f_lo * ((top0) - (bot0 - 0.15))
            y1_hi = (bot1 - 0.15) + f_hi * ((top1) - (bot1 - 0.15))
            y1_lo = (bot1 - 0.15) + f_lo * ((top1) - (bot1 - 0.15))

            z0_out = hb0 + _flare_at(spec, t0, s_idx, strake_layers)
            z1_out = hb1 + _flare_at(spec, t1, s_idx, strake_layers)
            dz = z1_out - z0_out
            zm_out = 0.5 * (z0_out + z1_out)

            h0 = max(1.2, abs(y0_lo - y0_hi))
            h1 = max(1.2, abs(y1_lo - y1_hi))
            box_h = 0.5 * (h0 + h1) + 0.45

            horiz_len = math.hypot(dx, dz)
            ry_stbd = math.atan2(-dz, dx)
            ry_port = -ry_stbd
            # Pitched along mid-height sheer/rocker gradient cleanly; tuck top strake 0.35px under gunwale cap!
            rz_slope = math.atan2(0.5 * ((y1_hi + y1_lo) - (y0_hi + y0_lo)), horiz_len)
            ym_anchor = 0.5 * (0.5 * (y0_hi + y1_hi) + 0.5 * (y0_lo + y1_lo)) + (0.35 if s_idx == 0 else 0.0)
            box_h_adj = box_h - (0.35 if s_idx == 0 else 0.0)
            box_y0 = -box_h_adj * 0.5

            miter_ext = 0.60 if spec.bow_sheer_px >= 14.0 else 0.50
            ext_fore = 0.25 if i == 0 else miter_ext
            ext_aft = 0.25 if i == stations - 1 else miter_ext
            box_len_x = horiz_len + ext_fore + ext_aft
            box_x0 = -horiz_len * 0.5 - ext_fore
            uv_side = _uv_for_hull_family(spec, s_idx, strake_layers)

            eff_wall_t = min(wall_t, max(0.75, 0.5 * (hb0 + hb1) + 0.20))

            s_yaw = starboard_side.add_child(PartGroup(f"stbd_y_{i}_{s_idx}", offset=(xm, ym_anchor, zm_out), rotation=(0.0, ry_stbd, 0.0)))
            s_pit = s_yaw.add_child(PartGroup(f"stbd_p_{i}_{s_idx}", offset=(0.0, 0.0, 0.0), rotation=(0.0, 0.0, rz_slope)))
            s_pit.add_box(f"stbd_{i}_{s_idx}", box_x0, box_y0, -eff_wall_t, box_len_x, box_h_adj, eff_wall_t, *uv_side)

            p_yaw = port_side.add_child(PartGroup(f"port_y_{i}_{s_idx}", offset=(xm, ym_anchor, -zm_out), rotation=(0.0, ry_port, 0.0)))
            p_pit = p_yaw.add_child(PartGroup(f"port_p_{i}_{s_idx}", offset=(0.0, 0.0, 0.0), rotation=(0.0, 0.0, rz_slope)))
            p_pit.add_box(f"port_{i}_{s_idx}", box_x0, box_y0, 0.0, box_len_x, box_h_adj, eff_wall_t, *uv_side)

        # 4. Lofted Gunwale Cap Rail (continuous smooth sheer line overlapping top strake seamlessly)
        gz0 = hb0 + _flare_at(spec, t0, 0, strake_layers) + 0.30
        gz1 = hb1 + _flare_at(spec, t1, 0, strake_layers) + 0.30
        gzm = 0.5 * (gz0 + gz1)
        gdz = gz1 - gz0
        g_horiz = math.hypot(dx, gdz)
        g_ry = math.atan2(-gdz, dx)
        g_rz = math.atan2(top1 - top0, g_horiz)
        gm_y = 0.5 * (top0 + top1) - 0.40
        rail_w = wall_t + 0.60

        gs_yaw = gunwale.add_child(PartGroup(f"gun_sy_{i}", offset=(xm, gm_y, gzm), rotation=(0.0, g_ry, 0.0)))
        gs_pit = gs_yaw.add_child(PartGroup(f"gun_sp_{i}", offset=(0.0, 0.0, 0.0), rotation=(0.0, 0.0, g_rz)))
        gs_pit.add_box(f"gunwale_s_{i}", -g_horiz * 0.5 - 0.65, -0.75, -rail_w, g_horiz + 1.3, 1.65, rail_w, *UV_TRIM)

        gp_yaw = gunwale.add_child(PartGroup(f"gun_py_{i}", offset=(xm, gm_y, -gzm), rotation=(0.0, -g_ry, 0.0)))
        gp_pit = gp_yaw.add_child(PartGroup(f"gun_pp_{i}", offset=(0.0, 0.0, 0.0), rotation=(0.0, 0.0, g_rz)))
        gp_pit.add_box(f"gunwale_p_{i}", -g_horiz * 0.5 - 0.65, -0.75, 0.0, g_horiz + 1.3, 1.65, rail_w, *UV_TRIM)

        # Integrated outer cultural molding strip (recessed flush into top strake, never loud blocks)
        if spec.ornament_style in ("maya", "hausa", "guarani") and 1 <= i <= stations - 2:
            ts_yaw = gunwale.add_child(PartGroup(f"trim_sy_{i}", offset=(xm, gm_y + 1.1, gzm + 0.12), rotation=(0.0, g_ry, 0.0)))
            ts_pit = ts_yaw.add_child(PartGroup(f"trim_sp_{i}", offset=(0.0, 0.0, 0.0), rotation=(0.0, 0.0, g_rz)))
            ts_pit.add_box(f"trim_s_{i}", -g_horiz * 0.45, -0.45, -0.5, g_horiz * 0.90, 0.95, 0.5, *UV_CARVING)

            tp_yaw = gunwale.add_child(PartGroup(f"trim_py_{i}", offset=(xm, gm_y + 1.1, -gzm - 0.12), rotation=(0.0, -g_ry, 0.0)))
            tp_pit = tp_yaw.add_child(PartGroup(f"trim_pp_{i}", offset=(0.0, 0.0, 0.0), rotation=(0.0, 0.0, g_rz)))
            tp_pit.add_box(f"trim_p_{i}", -g_horiz * 0.45, -0.45, 0.0, g_horiz * 0.90, 0.95, 0.5, *UV_CARVING)

        # 5. Internal structural hull ribs resting on bottom floor
        if i % 2 == 1 and 0 < i < stations - 1:
            rib_span = max(1.6, (min_hb - wall_t * 0.5) * 2.0)
            _add_z_split_boxes(ribs, f"rib_{i}", xm - 0.5, bot_m - floor_thick - 0.7, 0.0, 1.0, 0.85, rib_span, UV_TRIM, max_d=14.0)

    # 6. Integrated Bow (-X) & Stern (+X) Stemposts / Cutwaters / Enclosed Transoms
    bow_top_y = sec_top_y[0]
    stern_top_y = sec_top_y[-1]
    bow_bot_y = sec_bot_y[0]
    stern_bot_y = sec_bot_y[-1]
    bow_hb = sec_hb[0]
    stern_hb = sec_hb[-1]

    if spec.hull_family == "dugout":
        # Monolithic carved solid prow overlapping fore terminal walls seamlessly
        prow_h = max(2.4, bow_bot_y - bow_top_y + 0.6)
        bow.add_box("bow_prow_base", -half_len - 1.8, bow_top_y - 0.2, -1.6, 3.0, prow_h, 3.2, *UV_HULL_OUTER)
        bow_rake = bow.add_child(PartGroup("bow_rake", offset=(-half_len - 1.3, bow_top_y + 0.6, 0.0), rotation=(0.0, 0.0, -0.30)))
        bow_rake.add_box("bow_tip", -2.2, -2.0, -1.1, 2.8, 2.4, 2.2, *UV_TRIM)
        stern_h = max(2.4, stern_bot_y - stern_top_y + 0.6)
        stern.add_box("stern_pad", half_len - 1.1, stern_top_y - 0.2, -1.65, 2.8, stern_h, 3.3, *UV_TRIM)
    elif spec.hull_family == "bark_canoe":
        # Graceful sweeping curved birch-bark ends integrated smoothly with terminal walls
        b_h = max(2.2, bow_bot_y - bow_top_y + 0.5)
        bow.add_box("bow_stem_low", -half_len - 1.6, bow_top_y, -1.25, 2.6, b_h, 2.5, *UV_HULL_OUTER)
        bow_curl = bow.add_child(PartGroup("bow_curl_grp", offset=(-half_len - 1.2, bow_top_y + 0.6, 0.0), rotation=(0.0, 0.0, -0.34)))
        bow_curl.add_box("bow_curl", -1.4, -3.4, -0.95, 2.2, 4.2, 1.9, *UV_TRIM)

        s_h = max(2.2, stern_bot_y - stern_top_y + 0.5)
        stern.add_box("stern_stem_low", half_len - 1.0, stern_top_y, -1.25, 2.6, s_h, 2.5, *UV_HULL_OUTER)
        stern_curl = stern.add_child(PartGroup("stern_curl_grp", offset=(half_len + 1.2, stern_top_y + 0.6, 0.0), rotation=(0.0, 0.0, 0.34)))
        stern_curl.add_box("stern_curl", -0.8, -3.2, -0.95, 2.2, 4.0, 1.9, *UV_TRIM)
    elif spec.hull_family in ("maya_canoe", "river_pirogue"):
        # Trapezoidal integrated swimhead/platform ends swept upward-forward (negative Z rot on bow)
        bow_w = max(3.6, min(14.0, (bow_hb + wall_t * 0.4) * 2.0))
        stern_w = max(4.2, min(15.0, (stern_hb + wall_t * 0.5) * 2.0))
        b_h = max(3.2, bow_bot_y - bow_top_y + 0.8)
        s_h = max(3.2, stern_bot_y - stern_top_y + 0.8)
        _add_z_split_boxes(bow, "bow_bulkhead", -half_len - 1.3, bow_top_y - 0.3, 0.0, 2.8, b_h, bow_w + 0.8, UV_HULL_OUTER, max_d=12.0)
        bow_nose = bow.add_child(PartGroup("bow_nose_grp", offset=(-half_len - 1.2, bow_top_y + 0.6, 0.0), rotation=(0.0, 0.0, -0.20)))
        bow_nose.add_box("bow_platform", -2.8, -1.0, -min(4.5, bow_w * 0.36), 3.4, 2.0, min(9.0, bow_w * 0.72), *UV_DECK)
        bow_nose.add_box("bow_stem", -3.4, -2.2, -1.1, 1.6, max(2.8, b_h * 0.72), 2.2, *UV_TRIM)
        _add_z_split_boxes(stern, "stern_transom", half_len - 1.2, stern_top_y - 0.2, 0.0, 2.4, s_h, stern_w, UV_HULL_OUTER, max_d=12.0)
        stern.add_box("stern_platform", half_len + 0.2, stern_top_y - 0.2, -min(4.5, stern_w * 0.34), 2.4, 2.0, min(9.0, stern_w * 0.68), *UV_DECK)
    elif spec.hull_family == "clinker":
        b_h = max(3.0, bow_bot_y - bow_top_y + 1.0)
        s_h = max(3.0, stern_bot_y - stern_top_y + 1.0)
        bow.add_box("bow_apron", -half_len - 1.4, bow_top_y - 0.4, -1.35, 2.8, b_h + 0.4, 2.7, *UV_TRIM)
        bow_post = bow.add_child(PartGroup("bow_post", offset=(-half_len - 0.6, bow_top_y + 2.2, 0.0), rotation=(0.0, 0.0, -0.24)))
        bow_post.add_box("stem_shaft", -1.4, -9.8, -1.05, 2.4, 11.2, 2.1, *UV_TRIM)
        if spec.ornament_style == "serpent":
            bow_post.add_box("dragon_crest", -2.8, -13.2, -1.2, 3.8, 3.8, 2.4, *UV_CARVING)

        stern.add_box("stern_apron", half_len - 1.4, stern_top_y - 0.4, -1.35, 2.8, s_h + 0.4, 2.7, *UV_TRIM)
        stern_post = stern.add_child(PartGroup("stern_post", offset=(half_len + 0.6, stern_top_y + 2.2, 0.0), rotation=(0.0, 0.0, 0.22)))
        stern_post.add_box("stern_shaft", -1.0, -8.5, -1.0, 2.2, 9.8, 2.0, *UV_TRIM)
        if spec.ornament_style == "serpent":
            stern_post.add_box("tail_coil", -0.4, -11.4, -1.1, 2.8, 3.2, 2.2, *UV_CARVING)
    else:
        # Ocean ship / Pirate forward-raked knee cutwater (negative Z rot sweeps stem forward toward bowsprit!)
        b_h = max(3.5, bow_bot_y - bow_top_y + 1.2)
        bow.add_box("bow_stem_knee", -half_len - 1.8, bow_top_y - 0.2, -1.35, 3.4, b_h + 0.4, 2.7, *UV_TRIM)
        bow_cw = bow.add_child(PartGroup("cutwater_grp", offset=(-half_len - 1.0, bow_bot_y - 0.4, 0.0), rotation=(0.0, 0.0, -0.34)))
        bow_cw.add_box("cutwater", -1.8, -b_h - 1.4, -1.05, 3.0, b_h + 1.8, 2.1, *UV_TRIM)
        bow_cw.add_box("figurehead", -3.4, -b_h - 2.6, -0.95, 2.4, 2.4, 1.9, *UV_CARVING)

        stern_w = min(15.0, (stern_hb + wall_t * 0.45) * 2.0)
        s_h = max(5.0, stern_bot_y - stern_top_y + 1.4)
        _add_z_split_boxes(stern, "transom", half_len - 1.3, stern_top_y - 0.8, 0.0, 2.6, s_h, stern_w, UV_HULL_OUTER, max_d=12.0)
        if spec.raised_quarterdeck_px > 0:
            gal_y = stern_top_y - spec.raised_quarterdeck_px * 0.38
            _add_z_split_boxes(stern, "stern_gallery", half_len - 0.6, gal_y, 0.0, 2.4, spec.raised_quarterdeck_px * 0.48 + 1.8, stern_w - 0.4, UV_CLINKER_DARK, max_d=12.0)
        if spec.cannon_ports_per_side > 0:
            _add_z_split_boxes(stern, "stern_lantern_trim", half_len + 1.0, stern_top_y - 2.2, 0.0, 1.2, 2.4, min(12.0, stern_w * 0.72), UV_CARVING, max_d=12.0)

    # 7. Viking Shields (mounted strictly in mid-bays BETWEEN oarlocks so zero clash!)
    if spec.shields_per_side > 0:
        if spec.oar_pairs >= 2:
            oar_span = spec.length_px * 0.44
            oar_step = oar_span / (spec.oar_pairs - 1)
            oar_locs = [-oar_span * 0.5 + oar_step * j for j in range(spec.oar_pairs)]
            # Candidate mid-bays: fore end bay, inner mid-bays between oars, aft end bay
            bays = [oar_locs[0] - oar_step * 0.5] + [0.5 * (oar_locs[j] + oar_locs[j + 1]) for j in range(len(oar_locs) - 1)] + [oar_locs[-1] + oar_step * 0.5]
            shield_xs = [bays[int(round(k * (len(bays) - 1) / max(1, spec.shields_per_side - 1)))] for k in range(spec.shields_per_side)] if spec.shields_per_side > 1 else [bays[len(bays) // 2]]
            if len(set(round(v, 2) for v in shield_xs)) < spec.shields_per_side:
                shield_xs = bays[:spec.shields_per_side]
        else:
            span_x = spec.length_px * 0.52
            shield_xs = [-span_x * 0.5 + span_x * (k / max(1, spec.shields_per_side - 1)) if spec.shields_per_side > 1 else 0.0 for k in range(spec.shields_per_side)]

        for k, sx in enumerate(shield_xs):
            t_sh = max(-0.88, min(0.88, sx / half_len))
            hb = _half_beam_at(spec, t_sh) + _flare_at(spec, t_sh, 0, strake_layers) + 0.45
            sy = -spec.freeboard_px * 0.55 - _sheer_at(spec, t_sh) + 1.85
            port_side.add_box(f"shield_p_{k}", sx - 1.75, sy, -hb - 0.55, 3.5, 3.5, 0.55, *UV_CARVING)
            starboard_side.add_box(f"shield_s_{k}", sx - 1.75, sy, hb, 3.5, 3.5, 0.55, *UV_CARVING)

    # 8. Recessed Pirate Broadside Gunports (distinct UV hatch inside timber frame)
    if spec.cannon_ports_per_side > 0:
        span_x = spec.length_px * 0.44
        for k in range(spec.cannon_ports_per_side):
            cx = -span_x * 0.5 + span_x * (k / max(1, spec.cannon_ports_per_side - 1)) if spec.cannon_ports_per_side > 1 else 0.0
            t_gp = max(-0.85, min(0.85, cx / half_len))
            hb = _half_beam_at(spec, t_gp) + _flare_at(spec, t_gp, 1 if strake_layers > 2 else 0, strake_layers) + 0.20
            cy = -spec.freeboard_px * 0.34 - _sheer_at(spec, t_gp) * 0.45
            port_side.add_box(f"gunport_p_{k}", cx - 1.6, cy, -hb - 0.45, 3.2, 2.6, 0.5, 110, 50)
            starboard_side.add_box(f"gunport_s_{k}", cx - 1.6, cy, hb - 0.05, 3.2, 2.6, 0.5, 110, 50)

    return hull


def _effective_deck_y(spec: VesselSpec) -> float:
    """Internal floor / weather deck Y coordinate inside hull, safely above ocean surface."""
    is_ship = spec.hull_family in ("ocean_ship", "clinker") and spec.freeboard_px >= 9.0
    if is_ship:
        return round(-spec.freeboard_px * 0.34, 2)
    return -0.7


def build_deck_group(spec: VesselSpec) -> PartGroup:
    """Build main planked deck, raised forecastle/quarterdeck, steering wheel/cabin & cargo pad."""
    deck = PartGroup("deck")
    main_deck = deck.add_child(PartGroup("main_deck"))
    raised_deck = deck.add_child(PartGroup("raised_deck"))
    cargo_area = deck.add_child(PartGroup("cargo_area"))

    half_len = spec.length_px * 0.5
    is_ship = spec.hull_family in ("ocean_ship", "clinker") and spec.freeboard_px >= 9.0
    deck_y = _effective_deck_y(spec)

    # Chunked main deck / slatted bottom walkway inside hull width
    stations = max(6, int(round(spec.length_px / 9.0)))
    span = spec.length_px * (0.84 if is_ship else 0.78)
    x_start = -span * 0.5
    seg_len = span / stations
    for i in range(stations):
        x0 = x_start + i * seg_len
        t_mid = (x0 + seg_len * 0.5) / half_len
        hb = _half_beam_at(spec, t_mid)
        plank_w = max(1.6, (hb - 0.65) * 2.0)
        _add_z_split_boxes(main_deck, f"deck_{i}", x0, deck_y, 0.0, seg_len + 0.35, 1.35, plank_w, UV_DECK, max_d=12.0)

    # Raised Quarterdeck & Forecastle + Helm / Rails on Ocean Sailing Ships
    if spec.raised_quarterdeck_px > 0:
        qx0 = half_len * 0.34
        qlen = half_len * 0.60
        qhb = max(3.6, _half_beam_at(spec, 0.68) - 0.55)
        qy = -spec.freeboard_px * 0.55 - spec.raised_quarterdeck_px * 0.35
        chunks = max(2, int(math.ceil(qlen / 14.0)))
        cw = qlen / chunks
        for c in range(chunks):
            c_hb = max(3.2, _half_beam_at(spec, (qx0 + (c + 0.5) * cw) / half_len) - 0.45)
            _add_z_split_boxes(raised_deck, f"qdeck_{c}", qx0 + c * cw, qy, 0.0, cw + 0.25, 1.5, c_hb * 2.0, UV_DECK, max_d=12.0)
        # Forward quarterdeck breastwork bulkhead (closes space cleanly down to main_deck!)
        bh_h = max(2.0, deck_y - qy)
        _add_z_split_boxes(raised_deck, "qdeck_bulkhead", qx0, qy + 0.6, 0.0, 1.3, bh_h, qhb * 1.9, UV_HULL_OUTER, max_d=12.0)
        _add_z_split_boxes(raised_deck, "qdeck_rail", qx0, qy - 2.2, 0.0, 1.2, 2.2, qhb * 1.85, UV_TRIM, max_d=12.0)
        # Ship wheel / helm post cleanly positioned aft of mizzenmast right in front of helmsman
        wheel_x = min(half_len - 18.0, max(qx0 + 4.0, (spec.masts[-1].x_px + 6.5) if len(spec.masts) >= 3 else (qx0 + 4.0)))
        raised_deck.add_box("helm_post", wheel_x, qy - 6.0, -0.8, 1.4, 6.2, 1.6, *UV_SPAR)
        raised_deck.add_box("helm_wheel", wheel_x - 0.6, qy - 7.8, -2.5, 1.0, 5.0, 5.0, *UV_TRIM)

    if spec.raised_forecastle_px > 0:
        fx0 = -half_len * 0.84
        flen = half_len * 0.36
        fhb = max(2.6, _half_beam_at(spec, -0.66) - 0.45)
        fy = -spec.freeboard_px * 0.55 - spec.raised_forecastle_px * 0.30
        _add_z_split_boxes(raised_deck, "fcastle", fx0, fy, 0.0, min(14.0, flen), 1.4, fhb * 2.0, UV_DECK, max_d=12.0)
        fbh_h = max(2.0, deck_y - fy)
        _add_z_split_boxes(raised_deck, "fcastle_bulkhead", fx0 + min(14.0, flen) - 1.1, fy + 0.6, 0.0, 1.2, fbh_h, fhb * 1.9, UV_HULL_OUTER, max_d=12.0)

    # Central cargo platform hatch / grating
    pad_w = max(2.4, min(14.0, spec.width_px * 0.42))
    cargo_area.add_box("cargo_pallet", -6.0, deck_y - 0.6, -pad_w * 0.5, 12.0, 0.7, pad_w, *UV_TRIM)
    return deck


def build_seating_group(spec: VesselSpec) -> PartGroup:
    """Create transverse benches (thwarts) across the open interior."""
    seating = PartGroup("seating")
    if spec.thwart_count <= 0:
        return seating
    half_len = spec.length_px * 0.5
    span = spec.length_px * 0.54
    # Calibrate bench height safely above floor top (+2.0..2.8 px above floor) for seated posture
    bench_y = min(_effective_deck_y(spec) - 1.6, -spec.freeboard_px * 0.34)
    for idx in range(spec.thwart_count):
        t_pos = 0.5 if spec.thwart_count == 1 else idx / (spec.thwart_count - 1)
        x = -span * 0.5 + span * t_pos
        hb = _half_beam_at(spec, x / half_len)
        bw = max(2.6, (hb - 0.85) * 2.0)
        seat = seating.add_child(PartGroup(f"seat_{idx}"))
        _add_z_split_boxes(seat, f"thwart_{idx}", x - 1.5, bench_y, 0.0, 3.0, 1.0, bw, UV_DECK, max_d=14.0)
    return seating


def build_propulsion_group(spec: VesselSpec) -> PartGroup:
    """Build Small Ships-compatible propulsion group: row_L_*, row_R_*, rudder, mast/yard."""
    propulsion = PartGroup("propulsion")
    half_len = spec.length_px * 0.5
    gunwale_y = -spec.freeboard_px * 0.55 - 0.5

    oar_xs: List[float] = []
    if spec.oar_pairs > 0:
        loom_len = 9.5 if spec.hull_family in ("dugout", "bark_canoe", "maya_canoe", "river_pirogue") else 13.5
        blade_len = 6.5 if spec.hull_family in ("dugout", "bark_canoe", "maya_canoe") else 8.0
        oar_span = spec.length_px * 0.44
        for idx in range(spec.oar_pairs):
            k = idx + 1
            frac = 0.5 if spec.oar_pairs == 1 else idx / (spec.oar_pairs - 1)
            ox = -oar_span * 0.5 + oar_span * frac
            oar_xs.append(ox)
            t_oar = max(-0.85, min(0.85, ox / half_len))
            hb = _half_beam_at(spec, t_oar) + 1.25
            local_gun_y = -spec.freeboard_px * 0.55 - _sheer_at(spec, t_oar) - 0.60

            row_l = propulsion.add_child(PartGroup(f"row_L_{k}", offset=(ox, local_gun_y, -hb), rotation=(0.2618, 0.0, 0.0)))
            row_l.add_box(f"oar_l_loom_{k}", -0.5, -0.5, -loom_len, 1.0, 1.0, loom_len, *UV_SPAR)
            row_l.add_box(f"oar_l_blade_{k}", -1.4, -0.6, -loom_len - blade_len, 2.8, 1.2, blade_len, *UV_SPAR)

            row_r = propulsion.add_child(PartGroup(f"row_R_{k}", offset=(ox, local_gun_y, hb), rotation=(-0.2618, 0.0, 0.0)))
            row_r.add_box(f"oar_r_loom_{k}", -0.5, -0.5, 0.0, 1.0, 1.0, loom_len, *UV_SPAR)
            row_r.add_box(f"oar_r_blade_{k}", -1.4, -0.6, loom_len, 2.8, 1.2, blade_len, *UV_SPAR)

    # Steering oar / Stern rudder (`rudder`, animated in ModelBase by rudder yaw)
    if spec.has_rudder:
        rudder_x = half_len - 1.2
        rudder_y = -spec.freeboard_px * 0.25
        rudder_z = _half_beam_at(spec, 0.85) + 0.8 if spec.hull_family == "clinker" else 0.0
        rudder = propulsion.add_child(PartGroup("rudder", offset=(rudder_x, rudder_y, rudder_z)))
        rudder.add_box("rudder_tiller", -3.2, -4.2, -0.6, 5.0, 1.2, 1.2, *UV_SPAR)
        rudder.add_box("rudder_blade", 0.5, -3.0, -0.8, 3.4, 11.2, 1.6, *UV_SPAR)

    # Masts, yards, gaffs, booms, bowsprit
    deck_base_y = _effective_deck_y(spec)
    if spec.bowsprit_px > 0:
        bow_sheer_y = -spec.freeboard_px * 0.55 - _sheer_at(spec, -1.0)
        bow_spar = propulsion.add_child(PartGroup("bowsprit", offset=(-half_len, bow_sheer_y + 0.5, 0.0), rotation=(0.0, 0.0, 0.40)))
        segs = max(2, int(math.ceil(spec.bowsprit_px / 14.0)))
        seg_l = spec.bowsprit_px / segs
        for s in range(segs):
            th = 2.0 if s == 0 else 1.5
            bow_spar.add_box(f"bowsprit_{s}", -(s + 1) * seg_l, -th * 0.5, -th * 0.5, seg_l + 0.25, th, th, *UV_SPAR)

    for m_idx, mast in enumerate(spec.masts):
        mast_grp = propulsion.add_child(PartGroup(f"mast_{m_idx}", offset=(mast.x_px, deck_base_y, 0.0)))
        m_segs = max(2, int(math.ceil(mast.height_px / 16.0)))
        m_h = mast.height_px / m_segs
        for s in range(m_segs):
            thick = 2.5 if s < m_segs // 2 else (1.9 if s < m_segs - 1 else 1.4)
            mast_grp.add_box(f"mast_post_{s}", -thick * 0.5, -(s + 1) * m_h, -thick * 0.5, thick, m_h + 0.25, thick, *UV_SPAR)

        if mast.sail_style == "gaff":
            gaff_len = mast.yard_width_px * 0.80
            gaff_spar = mast_grp.add_child(PartGroup(f"gaff_{m_idx}", offset=(0.0, -mast.height_px * 0.68, 0.0), rotation=(0.0, 0.0, -0.26)))
            g_segs = max(2, int(math.ceil(gaff_len / 14.0)))
            for s in range(g_segs):
                gaff_spar.add_box(f"gaff_seg_{s}", s * (gaff_len / g_segs), -0.7, -0.7, (gaff_len / g_segs) + 0.2, 1.4, 1.4, *UV_SPAR)

            boom = mast_grp.add_child(PartGroup(f"boom_{m_idx}", offset=(0.0, -mast.height_px * 0.22, 0.0)))
            b_len = mast.yard_width_px * 0.86
            b_segs = max(2, int(math.ceil(b_len / 14.0)))
            for s in range(b_segs):
                boom.add_box(f"boom_seg_{s}", s * (b_len / b_segs), -0.8, -0.8, (b_len / b_segs) + 0.2, 1.6, 1.6, *UV_SPAR)
        else:
            yard = mast_grp.add_child(PartGroup(f"yard_{m_idx}", offset=(0.0, -mast.height_px * 0.72, 0.0)))
            y_segs = max(2, int(math.ceil(mast.yard_width_px / 16.0)))
            y_w = mast.yard_width_px / y_segs
            for s in range(y_segs):
                yard.add_box(f"yard_seg_{s}", -1.7, -0.8, -mast.yard_width_px * 0.5 + s * y_w, 1.7, 1.6, y_w + 0.2, *UV_SPAR)

        if mast.topsail_height_px > 0 and mast.sail_style == "square":
            ty_w = mast.yard_width_px * 0.68
            top_y = -mast.height_px * 0.90
            _add_z_split_boxes(mast_grp, f"topyard_{m_idx}", -1.3, top_y, 0.0, 1.35, 1.35, ty_w, UV_SPAR, max_d=14.0)

        if mast.crows_nest:
            ny = -mast.height_px * 0.75
            mast_grp.add_box(f"crows_nest_{m_idx}", -3.2, ny - 2.0, -3.2, 6.4, 2.2, 6.4, *UV_TRIM)

    return propulsion


def build_rigging_group(spec: VesselSpec) -> PartGroup:
    """Standing stays, ratline shrouds, and forestay anchoring masts smoothly to gunwales/bowsprit."""
    rigging = PartGroup("rigging")
    if not spec.masts:
        return rigging

    half_len = spec.length_px * 0.5
    deck_base_y = _effective_deck_y(spec)
    for m_idx, mast in enumerate(spec.masts):
        t_m = max(-0.85, min(0.85, mast.x_px / half_len))
        gunwale_y = -spec.freeboard_px * 0.55 - _sheer_at(spec, t_m) - 0.5
        m_top_y = deck_base_y - mast.height_px * 0.84
        hb = _half_beam_at(spec, t_m) + 0.25
        dy_to_gun = gunwale_y - m_top_y
        stay_len = math.hypot(hb, dy_to_gun)
        tilt = math.atan2(hb, dy_to_gun)

        shroud_l = rigging.add_child(PartGroup(f"shroud_L_{m_idx}", offset=(mast.x_px, gunwale_y, -hb), rotation=(-tilt, 0.0, 0.0)))
        shroud_r = rigging.add_child(PartGroup(f"shroud_R_{m_idx}", offset=(mast.x_px, gunwale_y, hb), rotation=(tilt, 0.0, 0.0)))
        segs = max(3, int(math.ceil(stay_len / 18.0)))
        seg_h = stay_len / segs
        for s in range(segs):
            shroud_l.add_box(f"rope_l_{s}", -0.4, -(s + 1) * seg_h, -0.4, 0.8, seg_h + 0.15, 0.8, *UV_RIGGING)
            shroud_r.add_box(f"rope_r_{s}", -0.4, -(s + 1) * seg_h, -0.4, 0.8, seg_h + 0.15, 0.8, *UV_RIGGING)

        if m_idx == 0:
            bow_sheer_y = -spec.freeboard_px * 0.55 - _sheer_at(spec, -1.0)
            bow_anchor_x = -half_len - (spec.bowsprit_px * 0.72 * math.cos(0.40) if spec.bowsprit_px > 0 else 1.5)
            bow_anchor_y = bow_sheer_y - (spec.bowsprit_px * 0.72 * math.sin(0.40) if spec.bowsprit_px > 0 else 0.5)
            dx_f = mast.x_px - bow_anchor_x
            dy_f = bow_anchor_y - m_top_y
            f_len = math.hypot(dx_f, dy_f)
            f_tilt = math.atan2(dx_f, dy_f)
            forestay = rigging.add_child(PartGroup("forestay", offset=(bow_anchor_x, bow_anchor_y, 0.0), rotation=(0.0, 0.0, f_tilt)))
            f_segs = max(3, int(math.ceil(f_len / 18.0)))
            f_h = f_len / f_segs
            for s in range(f_segs):
                forestay.add_box(f"fstay_{s}", -0.4, -(s + 1) * f_h, -0.4, 0.8, f_h + 0.15, 0.8, *UV_RIGGING)
    return rigging


def build_canopy_group(spec: VesselSpec) -> PartGroup:
    """High-clearance arched pavilion thatch (Maya covered canoe) or woven awning (Hausa river merchant)."""
    canopy = PartGroup("canopy")
    if not spec.has_canopy:
        return canopy

    half_len = spec.length_px * 0.5
    gunwale_y = -spec.freeboard_px * 0.55 - 0.5
    if spec.canopy_style == "maya_thatch":
        cover_len = spec.length_px * 0.52
        cx_start = -cover_len * 0.44
        # Generous post height so seated villager head (~2.65b) clears eaves (>= 3.30b) comfortably!
        post_h = 20.5
        pillars = 4
    else:
        cover_len = spec.length_px * 0.34
        cx_start = half_len * 0.06
        post_h = 18.5
        pillars = 3

    cx_end = cx_start + cover_len
    eave_y = gunwale_y - post_h

    for p in range(pillars):
        px = cx_start + (cx_end - cx_start) * (p / (pillars - 1))
        t_p = max(-0.85, min(0.85, px / half_len))
        hb = _half_beam_at(spec, t_p) - 0.55
        p_gun_y = -spec.freeboard_px * 0.55 - _sheer_at(spec, t_p)
        cur_post_h = max(post_h - 1.5, p_gun_y - eave_y)
        canopy.add_box(f"pillar_p_{p}", px - 0.75, eave_y, -hb - 0.65, 1.5, cur_post_h + 1.2, 1.5, *UV_SPAR)
        canopy.add_box(f"pillar_s_{p}", px - 0.75, eave_y, hb - 0.85, 1.5, cur_post_h + 1.2, 1.5, *UV_SPAR)

        span = hb * 2.0 + 1.2
        _add_z_split_boxes(canopy, f"beam_{p}", px - 0.7, eave_y - 0.6, 0.0, 1.4, 1.2, span, UV_TRIM, max_d=14.0)
        # Raised curved tie-arch braces rising up toward ridgepole
        canopy.add_box(f"arch_p_{p}", px - 0.6, eave_y - 3.6, -hb * 0.65, 1.2, 3.2, 1.2, *UV_TRIM)
        canopy.add_box(f"arch_s_{p}", px - 0.6, eave_y - 3.6, hb * 0.65 - 1.2, 1.2, 3.2, 1.2, *UV_TRIM)

    roof_chunks = max(4, int(math.ceil(cover_len / 11.0)))
    rc_len = cover_len / roof_chunks
    mid_hb = _half_beam_at(spec, 0.1) + 2.2
    slope_w = min(14.0, mid_hb)
    ridge_y = eave_y - 5.2
    for c in range(roof_chunks):
        rx = cx_start + c * rc_len
        port_slope = canopy.add_child(PartGroup(f"roof_p_{c}", offset=(rx, ridge_y + 0.8, 0.0), rotation=(-0.27, 0.0, 0.0)))
        port_slope.add_box("thatch_p", -0.25, 0.0, -slope_w, rc_len + 0.55, 1.8, slope_w + 0.6, *UV_CANOPY)
        stbd_slope = canopy.add_child(PartGroup(f"roof_s_{c}", offset=(rx, ridge_y + 0.8, 0.0), rotation=(0.27, 0.0, 0.0)))
        stbd_slope.add_box("thatch_s", -0.25, 0.0, -0.6, rc_len + 0.55, 1.8, slope_w + 0.6, *UV_CANOPY)
        canopy.add_box(f"ridge_{c}", rx, ridge_y - 0.6, -1.2, rc_len + 0.4, 1.4, 2.4, *UV_TRIM)

    return canopy


def build_cargo_group(spec: VesselSpec) -> PartGroup:
    """Conditional container cargo groups chest_1..chest_4 matching Small Ships fill states."""
    cargo = PartGroup("cargo")
    deck_y = _effective_deck_y(spec)
    half_len = spec.length_px * 0.5

    anchors = [
        (-half_len * 0.18, -1.4),
        (half_len * 0.16, 1.4),
        (-half_len * 0.30, 1.8),
        (half_len * 0.28, -1.8),
    ]
    for idx in range(min(4, max(1, spec.cargo_clusters))):
        cx, cz = anchors[idx]
        if abs(cz) > _half_beam_at(spec, cx / half_len) * 0.45:
            cz = 0.0
        stage = cargo.add_child(PartGroup(f"chest_{idx + 1}", offset=(cx, deck_y, cz)))
        if spec.cargo_style in ("crates", "barrels"):
            stage.add_box(f"crate_{idx}", -2.8, -4.8, -2.4, 4.8, 4.8, 4.8, *UV_CARGO)
            stage.add_box(f"barrel_{idx}", 2.2, -4.4, -2.0, 4.0, 4.4, 4.0, UV_CARGO[0] + 16, UV_CARGO[1] + 4)
        elif spec.cargo_style == "ceramic":
            stage.add_box(f"jar_{idx}_a", -2.4, -4.4, -1.8, 3.4, 4.4, 3.4, UV_CARGO[0] + 32, UV_CARGO[1] + 2)
            stage.add_box(f"jar_{idx}_b", 1.2, -3.5, -1.0, 3.0, 3.5, 3.0, UV_CARGO[0] + 34, UV_CARGO[1] + 4)
            stage.add_box(f"bale_{idx}", -2.4, -3.4, 1.8, 4.6, 3.4, 3.4, UV_CARGO[0], UV_CARGO[1] + 2)
        else:
            stage.add_box(f"basket_{idx}", -2.4, -3.6, -1.8, 4.2, 3.6, 3.8, UV_CARGO[0] + 32, UV_CARGO[1] + 16)
            stage.add_box(f"bundle_{idx}", 1.8, -2.5, -1.4, 3.4, 2.5, 3.0, UV_CARGO[0] + 34, UV_CARGO[1] + 18)

    return cargo


def build_decoration_group(spec: VesselSpec) -> PartGroup:
    """Civilization-specific surface details (finials, stern lanterns, mooring bollards)."""
    deco = PartGroup("decoration")
    half_len = spec.length_px * 0.5
    bow_sheer_y = -spec.freeboard_px * 0.55 - _sheer_at(spec, -1.0)
    stern_sheer_y = -spec.freeboard_px * 0.55 - _sheer_at(spec, 1.0)
    if spec.ornament_style == "maya":
        deco.add_box("maya_prow_crest", -half_len - 4.4, bow_sheer_y - 2.6, -1.3, 2.2, 2.2, 2.6, *UV_CARVING)
    elif spec.ornament_style == "pirate" and spec.raised_quarterdeck_px > 0:
        lat_y = stern_sheer_y - spec.raised_quarterdeck_px * 0.35 - 4.5
        deco.add_box("stern_lantern_p", half_len + 1.2, lat_y, -3.2, 2.0, 3.0, 2.0, *UV_CARVING)
        deco.add_box("stern_lantern_s", half_len + 1.2, lat_y, 1.2, 2.0, 3.0, 2.0, *UV_CARVING)
    return deco


def build_vessel_model(spec: VesselSpec) -> PartGroup:
    """Build complete semantic root tree for one vessel."""
    root = PartGroup("root", offset=(0.0, 24.0, 0.0))
    root.add_child(build_hull_group(spec))
    root.add_child(build_deck_group(spec))
    root.add_child(build_seating_group(spec))
    root.add_child(build_propulsion_group(spec))
    root.add_child(build_rigging_group(spec))
    root.add_child(build_canopy_group(spec))
    root.add_child(build_cargo_group(spec))
    root.add_child(build_decoration_group(spec))
    return root


def build_sail_model(spec: VesselSpec) -> PartGroup:
    """Build smooth cambered Small Ships SailModel: rotated multi-band curves + angled diagonal jibs/gaffs."""
    sail_root = PartGroup("sail_root", offset=(0.0, 24.0, 0.0))
    sail_0 = sail_root.add_child(PartGroup("sail_0"))
    sail_1 = sail_root.add_child(PartGroup("sail_1"))
    sail_2 = sail_root.add_child(PartGroup("sail_2"))
    sail_3 = sail_root.add_child(PartGroup("sail_3"))
    sail_4 = sail_root.add_child(PartGroup("sail_4"))

    s1_bot = sail_1.add_child(PartGroup("sail_1_bottom"))
    s2_bot = sail_2.add_child(PartGroup("sail_2_bottom"))
    s3_bot = sail_3.add_child(PartGroup("sail_3_bottom"))

    deck_base_y = _effective_deck_y(spec)

    def add_cloth_band(
        target_group: PartGroup,
        name_prefix: str,
        pivot_x: float,
        pivot_y: float,
        rz_rad: float,
        w_z: float,
        band_h: float,
        thick_x: float = 0.85,
        ry_rad: float = 0.0,
    ) -> Tuple[float, float]:
        """Emit rotated cambered vertical strip anchored at (pivot_x, pivot_y), returning lower endpoint."""
        band = target_group.add_child(PartGroup(f"{name_prefix}_grp", offset=(pivot_x, pivot_y, 0.0), rotation=(0.0, ry_rad, rz_rad)))
        chunks = max(2, int(math.ceil(w_z / 16.0)))
        cw = w_z / chunks
        z_start = -w_z * 0.5
        for c in range(chunks):
            band.add_box(f"{name_prefix}_{c}", -thick_x * 0.5, -0.3, z_start + c * cw, thick_x, band_h + 0.65, cw + 0.15, *UV_SAIL_CLOTH)
        # Edge guide ropes tracking panel margins
        band.add_box(f"{name_prefix}_rp", -thick_x * 0.5 - 0.15, -0.2, z_start - 0.25, 0.6, band_h + 0.4, 0.6, *UV_SAIL_ROPE)
        band.add_box(f"{name_prefix}_rs", -thick_x * 0.5 - 0.15, -0.2, -z_start - 0.35, 0.6, band_h + 0.4, 0.6, *UV_SAIL_ROPE)
        next_x = pivot_x - band_h * math.sin(rz_rad)
        next_y = pivot_y + band_h * math.cos(rz_rad)
        return next_x, next_y

    for m_idx, mast in enumerate(spec.masts):
        yard_y = deck_base_y - mast.height_px * 0.72
        drop_h = mast.height_px * 0.45
        yw = mast.yard_width_px

        if mast.sail_style in ("square", "viking"):
            # Furled bundle lashed smoothly beneath yard
            furl_w = yw * 0.90
            furl_chunks = max(2, int(math.ceil(furl_w / 16.0)))
            fcw = furl_w / furl_chunks
            for c in range(furl_chunks):
                sail_0.add_box(f"furled_{m_idx}_{c}", mast.x_px - 3.0, yard_y + 0.8, -furl_w * 0.5 + c * fcw, 2.6, 2.8, fcw + 0.15, *UV_SAIL_CLOTH)

            # 4-band progressive aerodynamic curve (`zRot`: +0.26 -> +0.10 -> -0.10 -> -0.24 rad)
            q_arc = drop_h / 3.92
            cx, cy = mast.x_px - 1.9, yard_y + 1.4
            cx1, cy1 = add_cloth_band(sail_1, f"s1_{m_idx}", cx, cy, 0.28, yw * 0.96, q_arc, 0.85)
            add_cloth_band(s1_bot, f"s1b_{m_idx}", cx1, cy1 - 0.4, 0.15, yw * 0.94, 1.8, 1.8)

            cx2, cy2 = add_cloth_band(sail_2, f"s2_{m_idx}", cx1, cy1, 0.10, yw * 0.96, q_arc, 0.85)
            add_cloth_band(s2_bot, f"s2b_{m_idx}", cx2, cy2 - 0.4, 0.0, yw * 0.94, 1.8, 1.8)

            cx3, cy3 = add_cloth_band(sail_3, f"s3_{m_idx}", cx2, cy2, -0.10, yw * 0.96, q_arc, 0.85)
            add_cloth_band(s3_bot, f"s3b_{m_idx}", cx3, cy3 - 0.4, -0.15, yw * 0.92, 1.8, 1.8)

            add_cloth_band(sail_4, f"s4_{m_idx}", cx3, cy3, -0.25, yw * 0.92, q_arc, 0.85)

            if mast.topsail_height_px > 0:
                top_y = deck_base_y - mast.height_px * 0.90 + 1.0
                th = (yard_y + 1.6 - top_y) * 0.54
                tx1, ty1 = add_cloth_band(sail_3, f"top_{m_idx}_a", mast.x_px - 1.6, top_y, 0.22, yw * 0.64, th, 0.8)
                add_cloth_band(sail_4, f"top_{m_idx}_b", tx1, ty1, -0.18, yw * 0.68, th, 0.8)
        else:
            # Smooth fined gaff sail: 8 thin cambered strips + straight diagonal leech framing rope!
            gaff_y = deck_base_y - mast.height_px * 0.68
            boom_y = deck_base_y - mast.height_px * 0.22
            gaff_len = mast.yard_width_px * 0.80
            gaff_h = boom_y - gaff_y

            fg = sail_0.add_child(PartGroup(f"gfurl_grp_{m_idx}", offset=(mast.x_px + 1.0, gaff_y + 1.0, 0.0), rotation=(0.0, 0.0, -0.26)))
            f_chunks = max(2, int(math.ceil(gaff_len / 14.0)))
            fl = (gaff_len * 0.86) / f_chunks
            for c in range(f_chunks):
                fg.add_box(f"gfurled_{m_idx}_{c}", c * fl, 0.0, -1.1, fl + 0.15, 2.2, 2.2, *UV_SAIL_CLOTH)

            ribbon_specs = [
                (sail_1, s1_bot, 0.00, 0.14, 0.06, -0.26),
                (sail_1, None,   0.12, 0.26, 0.09, -0.22),
                (sail_2, s2_bot, 0.24, 0.38, 0.12, -0.17),
                (sail_2, None,   0.36, 0.50, 0.13, -0.12),
                (sail_3, s3_bot, 0.48, 0.63, 0.11, -0.08),
                (sail_3, None,   0.61, 0.76, 0.08, -0.04),
                (sail_4, None,   0.74, 0.88, 0.05, -0.01),
                (sail_4, None,   0.86, 1.00, 0.02, 0.00),
            ]
            for r_idx, (grp, bot_grp, u0, u1, belly_ry, slice_rz) in enumerate(ribbon_specs):
                ym_pivot = gaff_y + u0 * gaff_h
                strip_h = (u1 - u0) * gaff_h
                span_x = gaff_len * (0.76 + 0.28 * u1)
                band_grp = grp.add_child(PartGroup(f"gs_{r_idx}_{m_idx}_grp", offset=(mast.x_px + 0.6, ym_pivot + 0.4, 0.0), rotation=(0.0, belly_ry, slice_rz)))
                chunks = max(2, int(math.ceil(span_x / 14.0)))
                sx_step = span_x / chunks
                for c in range(chunks):
                    band_grp.add_box(f"gs_{r_idx}_{m_idx}_{c}", c * sx_step, -0.35, -0.45, sx_step + 0.2, strip_h + 0.75, 0.9, *UV_SAIL_CLOTH)
                if bot_grp is not None:
                    bot_band = bot_grp.add_child(PartGroup(f"gsb_{r_idx}_{m_idx}_grp", offset=(mast.x_px + 0.6, ym_pivot + strip_h - 0.4, 0.0), rotation=(0.0, belly_ry, slice_rz)))
                    bot_band.add_box(f"gsb_{r_idx}_{m_idx}", 0.0, -0.3, -0.6, min(14.0, span_x * 0.7), 1.4, 1.2, *UV_SAIL_CLOTH)

            # Continuous straight diagonal bolt-rope connecting gaff peak to boom end cleanly
            peak_x = mast.x_px + 0.6 + gaff_len * 0.80 * math.cos(-0.26)
            peak_y = gaff_y + gaff_len * 0.80 * math.sin(-0.26)
            clew_x = mast.x_px + 0.6 + gaff_len * 1.04
            clew_y = boom_y
            leech_len = math.hypot(clew_x - peak_x, clew_y - peak_y)
            leech_ang = math.atan2(clew_y - peak_y, clew_x - peak_x)
            leech_grp = sail_4.add_child(PartGroup(f"gaff_leech_{m_idx}_grp", offset=(peak_x, peak_y, 0.0), rotation=(0.0, 0.0, leech_ang)))
            gl_segs = max(2, int(math.ceil(leech_len / 16.0)))
            gl_step = leech_len / gl_segs
            for ls in range(gl_segs):
                leech_grp.add_box(f"gaff_leech_rope_{m_idx}_{ls}", ls * gl_step, -0.4, -0.55, gl_step + 0.2, 0.8, 1.1, *UV_SAIL_ROPE)

            if mast.topsail_height_px > 0:
                gtop_y = deck_base_y - mast.height_px * 0.88 + 1.0
                gtop_len = gaff_len * 0.56
                for gti, (tgrp, u0, u1, rot_z) in enumerate(((sail_3, 0.0, 0.52, 0.34), (sail_4, 0.45, 1.0, 0.06))):
                    gt = tgrp.add_child(PartGroup(f"gtop_{m_idx}_{gti}_grp", offset=(mast.x_px + 0.6, gtop_y + u0 * mast.topsail_height_px * 0.75, 0.0), rotation=(0.0, 0.08, rot_z)))
                    gt.add_box(f"gtop_{m_idx}_{gti}", 0.0, 0.0, -0.45, min(16.0, gtop_len * (0.68 + 0.28 * u1)), mast.topsail_height_px * 0.46, 0.9, *UV_SAIL_CLOTH)

    # Diagonal Triangle Jib Headsail — 8 smooth fine-stepped ribbons + continuous leech bolt-rope!
    if spec.bowsprit_px > 0 and spec.masts:
        first = spec.masts[0]
        half_len = spec.length_px * 0.5
        bow_sheer_y = -spec.freeboard_px * 0.55 - _sheer_at(spec, -1.0)
        bow_anchor_x = -half_len - spec.bowsprit_px * 0.72 * math.cos(0.40)
        bow_anchor_y = bow_sheer_y - spec.bowsprit_px * 0.72 * math.sin(0.40)
        top_stay_y = deck_base_y - first.height_px * 0.84
        dx_f = first.x_px - bow_anchor_x
        dy_f = bow_anchor_y - top_stay_y
        stay_len = math.hypot(dx_f, dy_f)
        stay_tilt = math.atan2(dx_f, dy_f)

        clew_depth = min(14.0, dx_f * 0.42)
        num_ribbons = 8
        for r in range(num_ribbons):
            f0 = 0.14 + (0.72 * r) / num_ribbons
            f1 = 0.14 + (0.72 * (r + 1)) / num_ribbons
            t_mid = (r + 0.5) / num_ribbons
            depth_frac = 0.15 + 0.85 * t_mid
            grp = sail_2 if r < 2 else (sail_3 if r < 5 else sail_4)
            y_start = -(stay_len * (1.0 - f0))
            seg_h = (f1 - f0) * stay_len
            w_strip = max(2.2, clew_depth * depth_frac)
            j_band = grp.add_child(PartGroup(f"jib_{r}_grp", offset=(bow_anchor_x, bow_anchor_y, 0.0), rotation=(0.0, 0.08 + 0.04 * math.sin(t_mid * math.pi), stay_tilt)))
            j_band.add_box(f"jib_{r}", -0.4, y_start, -0.45, w_strip, seg_h + 0.6, 0.9, *UV_SAIL_CLOTH)
            j_band.add_box(f"jib_{r}_luff", -0.55, y_start, -0.55, 0.6, seg_h + 0.4, 1.1, *UV_SAIL_ROPE)

        # Smooth straight diagonal leech bolt-rope along outer edge of jib triangle
        jib_leech_grp = sail_4.add_child(PartGroup("jib_leech_grp", offset=(bow_anchor_x, bow_anchor_y, 0.0), rotation=(0.0, 0.09, stay_tilt)))
        y_top_j = -(stay_len * 0.86)
        y_bot_j = -(stay_len * 0.14)
        dx_leech = clew_depth - (clew_depth * 0.15)
        dy_leech = y_bot_j - y_top_j
        jib_leech_len = math.hypot(dx_leech, dy_leech)
        jib_leech_ang = math.atan2(dx_leech, -dy_leech)
        jib_leech_sub = jib_leech_grp.add_child(PartGroup("jib_leech_sub", offset=(clew_depth * 0.15, y_top_j, 0.0), rotation=(0.0, 0.0, -jib_leech_ang)))
        jl_segs = max(2, int(math.ceil(jib_leech_len / 16.0)))
        jl_step = jib_leech_len / jl_segs
        for ls in range(jl_segs):
            jib_leech_sub.add_box(f"jib_leech_rope_{ls}", -0.35, ls * jl_step, -0.55, 0.7, jl_step + 0.2, 1.1, *UV_SAIL_ROPE)

    return sail_root
