package dev.arandu.culturalships.ai.professions;

import net.minecraft.nbt.CompoundTag;

import java.util.EnumMap;
import java.util.Locale;
import java.util.Map;

/**
 * Independent per-skill experience tracking and rank calculation (Levels 1-5).
 * XP in one discipline (e.g. FISHING) never inflates unrelated navigation or leadership skills.
 */
public final class NavalSkillComponent {
    public enum Skill {
        FISHING("fishing", "Pesca"),
        ROWING("rowing", "Remo"),
        RIVER_NAVIGATION("river_navigation", "Navegação fluvial"),
        COASTAL_NAVIGATION("coastal_navigation", "Navegação costeira"),
        OCEAN_NAVIGATION("ocean_navigation", "Navegação oceânica"),
        SAIL_OPERATION("sail_operation", "Operação de velas"),
        CARGO_HANDLING("cargo_handling", "Logística e carga"),
        SHIPBUILDING("shipbuilding", "Construção naval"),
        SAILMAKING("sailmaking", "Velame"),
        NAVAL_COMBAT("naval_combat", "Combate naval"),
        LEADERSHIP("leadership", "Liderança naval");

        private final String id;
        private final String displayPt;

        Skill(String id, String displayPt) {
            this.id = id;
            this.displayPt = displayPt;
        }

        public String id() {
            return this.id;
        }

        public String displayPt() {
            return this.displayPt;
        }

        public static Skill fromId(String raw) {
            if (raw == null || raw.isBlank()) {
                return null;
            }
            String norm = raw.trim().toLowerCase(Locale.ROOT);
            for (Skill s : values()) {
                if (s.id.equals(norm) || s.name().equalsIgnoreCase(norm)) {
                    return s;
                }
            }
            return null;
        }
    }

    public enum Rank {
        APPRENTICE(1, 0, "Aprendiz"),
        QUALIFIED_BEGINNER(2, 120, "Iniciante qualificado"),
        PROFESSIONAL(3, 350, "Profissional"),
        EXPERIENCED(4, 750, "Experiente"),
        MASTER(5, 1400, "Mestre");

        private final int level;
        private final int minXp;
        private final String titlePt;

        Rank(int level, int minXp, String titlePt) {
            this.level = level;
            this.minXp = minXp;
            this.titlePt = titlePt;
        }

        public int level() {
            return this.level;
        }

        public int minXp() {
            return this.minXp;
        }

        public String titlePt() {
            return this.titlePt;
        }

        public static Rank fromXp(int xp) {
            Rank best = APPRENTICE;
            for (Rank r : values()) {
                if (xp >= r.minXp) {
                    best = r;
                }
            }
            return best;
        }
    }

    private final EnumMap<Skill, Integer> skillXp = new EnumMap<>(Skill.class);

    public int xp(Skill skill) {
        return skill == null ? 0 : this.skillXp.getOrDefault(skill, 0);
    }

    public void setXp(Skill skill, int xp) {
        if (skill != null) {
            this.skillXp.put(skill, Math.max(0, Math.min(20000, xp)));
        }
    }

    public int addXp(Skill skill, int delta) {
        if (skill == null || delta <= 0) {
            return xp(skill);
        }
        int next = Math.min(20000, xp(skill) + delta);
        this.skillXp.put(skill, next);
        return next;
    }

    public int level(Skill skill) {
        return Rank.fromXp(xp(skill)).level();
    }

    public Rank rank(Skill skill) {
        return Rank.fromXp(xp(skill));
    }

    public int highestLevel() {
        int max = 1;
        for (Skill s : Skill.values()) {
            max = Math.max(max, level(s));
        }
        return max;
    }

    public Rank primaryRank(NavalProfession profession) {
        Skill primary = primarySkillFor(profession);
        return rank(primary);
    }

    public static Skill primarySkillFor(NavalProfession profession) {
        if (profession == null) {
            return Skill.ROWING;
        }
        return switch (profession) {
            case FISHERMAN -> Skill.FISHING;
            case CANOEIST -> Skill.ROWING;
            case RIVER_MERCHANT -> Skill.RIVER_NAVIGATION;
            case MARITIME_MERCHANT -> Skill.COASTAL_NAVIGATION;
            case SAILOR -> Skill.SAIL_OPERATION;
            case NAVIGATOR, NAVAL_EXPLORER -> Skill.OCEAN_NAVIGATION;
            case CANOE_BUILDER, SHIPWRIGHT -> Skill.SHIPBUILDING;
            case SAILMAKER -> Skill.SAILMAKING;
            case DOCKWORKER, BOATSWAIN -> Skill.CARGO_HANDLING;
            case MERCHANT_CAPTAIN, WARSHIP_CAPTAIN, PIRATE_CAPTAIN -> Skill.LEADERSHIP;
            case PIRATE, LAND_WARRIOR -> Skill.NAVAL_COMBAT;
            case NONE -> Skill.ROWING;
        };
    }

    // Moderate, grounded benefits that never break ship physical limits:

    public double fishingYieldMultiplier() {
        return 1.0 + (level(Skill.FISHING) - 1) * 0.05; // 1.00 .. 1.20 (+20% at Mestre)
    }

    public double tradeLogisticsMultiplier() {
        return 1.0 + (Math.max(level(Skill.CARGO_HANDLING), level(Skill.RIVER_NAVIGATION)) - 1) * 0.04; // 1.00 .. 1.16
    }

    public double discoveryRadiusBonusBlocks() {
        int navLvl = Math.max(level(Skill.RIVER_NAVIGATION), Math.max(level(Skill.COASTAL_NAVIGATION), level(Skill.OCEAN_NAVIGATION)));
        return (navLvl - 1) * 8.0; // +0 .. +32 blocks perception/charting radius, ZERO speed bonus
    }

    public double routePlanningDiscipline() {
        int navLvl = Math.max(level(Skill.COASTAL_NAVIGATION), level(Skill.OCEAN_NAVIGATION));
        return Math.max(0.75, 1.0 - (navLvl - 1) * 0.05);
    }

    public double shipbuildingMaterialWasteReduction() {
        return Math.min(0.15, (level(Skill.SHIPBUILDING) - 1) * 0.0375); // up to 15% material savings
    }

    public double repairQualityBonus() {
        return 1.0 + (level(Skill.SHIPBUILDING) - 1) * 0.08;
    }

    public Map<Skill, Integer> snapshot() {
        return Map.copyOf(this.skillXp);
    }

    public CompoundTag save() {
        CompoundTag t = new CompoundTag();
        for (var e : this.skillXp.entrySet()) {
            if (e.getValue() > 0) {
                t.putInt(e.getKey().id(), e.getValue());
            }
        }
        return t;
    }

    public void load(CompoundTag t) {
        this.skillXp.clear();
        if (t == null) {
            return;
        }
        for (String key : t.getAllKeys()) {
            Skill s = Skill.fromId(key);
            if (s != null) {
                setXp(s, t.getInt(key));
            }
        }
    }
}
