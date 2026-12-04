package dev.arandu.culturalships.ai.professions;

import dev.arandu.culturalships.ai.model.CrewRole;
import dev.arandu.culturalships.ai.model.NavalMissionType;
import dev.arandu.culturalships.ai.strategy.CulturalNavalProfile;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import org.jetbrains.annotations.Nullable;

import java.util.*;

/**
 * Persistent career profile per NPC, strictly separating:
 * (1) permanent profession, (2) specialization, (3) operational qualifications & skill XP,
 * (4) temporary aboard-ship CrewRole, plus vessel bonds, POI links, training, and history.
 */
public final class NavalCareerProfile {
    public enum VesselLinkType {
        NONE("Sem vínculo"),
        OWNER("Proprietário"),
        ASSIGNED_CAPTAIN("Capitão designado"),
        PERMANENT_CREW("Tripulante permanente"),
        TEMPORARY_CREW("Tripulante temporário"),
        MAINTENANCE_WORKER("Manutenção"),
        PASSENGER("Passageiro");

        private final String displayPt;

        VesselLinkType(String displayPt) {
            this.displayPt = displayPt;
        }

        public String displayPt() {
            return this.displayPt;
        }
    }

    public record TrainingAssignment(
        NavalProfession targetProfession,
        @Nullable NavalQualification targetQualification,
        @Nullable UUID mentorNpcId,
        String trainingPoiId,
        long startedTick,
        int progressTicks,
        int requiredTicks
    ) {
        public CompoundTag save() {
            CompoundTag t = new CompoundTag();
            t.putString("TargetProf", this.targetProfession.id());
            if (this.targetQualification != null) {
                t.putString("TargetQual", this.targetQualification.id());
            }
            if (this.mentorNpcId != null) {
                t.putUUID("Mentor", this.mentorNpcId);
            }
            t.putString("Poi", this.trainingPoiId != null ? this.trainingPoiId : "");
            t.putLong("Started", this.startedTick);
            t.putInt("Progress", this.progressTicks);
            t.putInt("Required", this.requiredTicks);
            return t;
        }

        public static TrainingAssignment load(CompoundTag t) {
            return new TrainingAssignment(
                NavalProfession.fromId(t.getString("TargetProf")),
                t.contains("TargetQual") ? NavalQualification.fromId(t.getString("TargetQual")) : null,
                t.hasUUID("Mentor") ? t.getUUID("Mentor") : null,
                t.getString("Poi"),
                t.getLong("Started"),
                t.getInt("Progress"),
                Math.max(1, t.getInt("Required"))
            );
        }
    }

    private final UUID npcId;
    private String npcName = "NPC";
    private String civilizationId = "guarani";
    private String homeSettlementId = "";
    private boolean adult = true;

    // 1. Permanent occupation & original profession anchor (used to restore land warriors cleanly)
    private NavalProfession permanentProfession = NavalProfession.NONE;
    private NavalProfession originalLandProfession = NavalProfession.NONE;
    private NavalSpecialization specialization = NavalSpecialization.RIVER_NAVIGATION;

    // 2. Operational qualifications & per-skill XP
    private final EnumSet<NavalQualification> qualifications = EnumSet.noneOf(NavalQualification.class);
    private final NavalSkillComponent skills = new NavalSkillComponent();

    // 3. Temporary mission assignment & role (never overwrites permanentProfession)
    private @Nullable CrewRole currentTemporaryRole;
    private @Nullable UUID currentShipId;
    private @Nullable NavalMissionType currentMission;
    private @Nullable BlockPos currentDestination;

    // 4. Persistent vessel bond & habitual crewmates
    private @Nullable UUID bondedVesselId;
    private VesselLinkType vesselLinkType = VesselLinkType.NONE;
    private final List<UUID> habitualCrewmates = new ArrayList<>();

    // 5. POI association & training state
    private String associatedPoiId = "";
    private @Nullable BlockPos associatedPoiPos;
    private @Nullable TrainingAssignment activeTraining;

    // 6. Health/loyalty factors & bounded career history + anti-exploit XP receipt ledger
    private double healthRatio = 1.0;
    private double loyalty = 0.75;
    private long lastActivityTick;
    private final List<String> careerHistory = new ArrayList<>();
    private final Deque<String> appliedReceipts = new ArrayDeque<>();

    public NavalCareerProfile(UUID npcId, String npcName, String civId, String homeSettlementId, boolean adult) {
        this.npcId = Objects.requireNonNull(npcId);
        if (npcName != null && !npcName.isBlank()) {
            this.npcName = npcName;
        }
        this.civilizationId = CulturalNavalProfile.normalizeCultureKey(civId);
        this.homeSettlementId = homeSettlementId != null ? homeSettlementId : "";
        this.adult = adult;
    }

    public UUID npcId() {
        return this.npcId;
    }

    public String npcName() {
        return this.npcName;
    }

    public void setNpcName(String npcName) {
        if (npcName != null && !npcName.isBlank()) {
            this.npcName = npcName;
        }
    }

    public String civilizationId() {
        return this.civilizationId;
    }

    public void setCivilizationId(String civId) {
        this.civilizationId = CulturalNavalProfile.normalizeCultureKey(civId);
    }

    public String homeSettlementId() {
        return this.homeSettlementId;
    }

    public void setHomeSettlementId(String homeSettlementId) {
        this.homeSettlementId = homeSettlementId != null ? homeSettlementId : "";
    }

    public boolean isAdult() {
        return this.adult;
    }

    public void setAdult(boolean adult) {
        this.adult = adult;
    }

    public NavalProfession permanentProfession() {
        return this.permanentProfession;
    }

    public void setPermanentProfession(NavalProfession profession, long nowTick, String reason) {
        NavalProfession next = profession != null ? profession : NavalProfession.NONE;
        if (this.permanentProfession == next) {
            return;
        }
        if (next.isCombatOrHazardous() && !this.adult) {
            return;
        }
        if (next == NavalProfession.LAND_WARRIOR || this.originalLandProfession == NavalProfession.NONE) {
            this.originalLandProfession = next == NavalProfession.LAND_WARRIOR ? NavalProfession.LAND_WARRIOR : this.originalLandProfession;
        }
        this.permanentProfession = next;
        this.specialization = next.defaultSpecialization();
        this.qualifications.addAll(next.baseQualifications());
        recordHistory(nowTick, "Profissao=" + next.id() + (reason != null && !reason.isBlank() ? " (" + reason + ")" : ""));
    }

    public NavalProfession originalLandProfession() {
        return this.originalLandProfession;
    }

    public void setOriginalLandProfession(NavalProfession profession) {
        this.originalLandProfession = profession != null ? profession : NavalProfession.NONE;
    }

    public NavalSpecialization specialization() {
        return this.specialization;
    }

    public void setSpecialization(NavalSpecialization specialization) {
        if (specialization != null) {
            this.specialization = specialization;
        }
    }

    public Set<NavalQualification> qualifications() {
        return Collections.unmodifiableSet(this.qualifications);
    }

    public boolean hasQualification(NavalQualification q) {
        return q != null && this.qualifications.contains(q);
    }

    public boolean hasAllQualifications(Collection<NavalQualification> required) {
        if (required == null || required.isEmpty()) {
            return true;
        }
        for (NavalQualification q : required) {
            if (!this.qualifications.contains(q)) {
                return false;
            }
        }
        return true;
    }

    public boolean grantQualification(NavalQualification q, long tick, String source) {
        if (q == null || (!this.adult && (q == NavalQualification.MILITARY_EMBARKATION || q == NavalQualification.NAVAL_COMBAT || q == NavalQualification.FLEET_COMMAND))) {
            return false;
        }
        if (this.qualifications.add(q)) {
            recordHistory(tick, "+Qual=" + q.id() + (source != null ? " [" + source + "]" : ""));
            return true;
        }
        return false;
    }

    public NavalSkillComponent skills() {
        return this.skills;
    }

    public @Nullable CrewRole currentTemporaryRole() {
        return this.currentTemporaryRole;
    }

    public @Nullable UUID currentShipId() {
        return this.currentShipId;
    }

    public @Nullable NavalMissionType currentMission() {
        return this.currentMission;
    }

    public @Nullable BlockPos currentDestination() {
        return this.currentDestination;
    }

    public void assignTemporaryMissionDuty(
        UUID shipId,
        CrewRole role,
        NavalMissionType mission,
        @Nullable BlockPos destination,
        long tick
    ) {
        this.currentShipId = shipId;
        this.currentTemporaryRole = role;
        this.currentMission = mission;
        this.currentDestination = destination != null ? destination.immutable() : null;
        this.lastActivityTick = tick;
        if (role != null && role != CrewRole.PASSENGER && this.bondedVesselId == null) {
            this.bondedVesselId = shipId;
            this.vesselLinkType = role == CrewRole.CAPTAIN ? VesselLinkType.ASSIGNED_CAPTAIN : VesselLinkType.TEMPORARY_CREW;
        }
    }

    public void clearTemporaryDuty(long tick) {
        this.currentTemporaryRole = null;
        this.currentShipId = null;
        this.currentMission = null;
        this.currentDestination = null;
        this.lastActivityTick = tick;
    }

    public @Nullable UUID bondedVesselId() {
        return this.bondedVesselId;
    }

    public VesselLinkType vesselLinkType() {
        return this.vesselLinkType;
    }

    public void bindToVessel(@Nullable UUID vesselId, VesselLinkType type) {
        this.bondedVesselId = vesselId;
        this.vesselLinkType = vesselId != null && type != null ? type : VesselLinkType.NONE;
    }

    public List<UUID> habitualCrewmates() {
        return Collections.unmodifiableList(this.habitualCrewmates);
    }

    public void recordCrewmate(UUID mateId) {
        if (mateId != null && !mateId.equals(this.npcId) && !this.habitualCrewmates.contains(mateId)) {
            this.habitualCrewmates.add(mateId);
            if (this.habitualCrewmates.size() > 16) {
                this.habitualCrewmates.remove(0);
            }
        }
    }

    public String associatedPoiId() {
        return this.associatedPoiId;
    }

    public @Nullable BlockPos associatedPoiPos() {
        return this.associatedPoiPos;
    }

    public void assignPoi(String poiId, @Nullable BlockPos pos) {
        this.associatedPoiId = poiId != null ? poiId : "";
        this.associatedPoiPos = pos != null ? pos.immutable() : null;
    }

    public @Nullable TrainingAssignment activeTraining() {
        return this.activeTraining;
    }

    public void setActiveTraining(@Nullable TrainingAssignment training) {
        this.activeTraining = training;
    }

    public double healthRatio() {
        return this.healthRatio;
    }

    public void setHealthRatio(double healthRatio) {
        this.healthRatio = Math.max(0.0, Math.min(1.0, healthRatio));
    }

    public double loyalty() {
        return this.loyalty;
    }

    public void setLoyalty(double loyalty) {
        this.loyalty = Math.max(0.0, Math.min(1.0, loyalty));
    }

    public long lastActivityTick() {
        return this.lastActivityTick;
    }

    public void setLastActivityTick(long tick) {
        this.lastActivityTick = tick;
    }

    public List<String> careerHistory() {
        return Collections.unmodifiableList(this.careerHistory);
    }

    public void recordHistory(long tick, String entry) {
        if (entry == null || entry.isBlank()) {
            return;
        }
        this.careerHistory.add("[" + tick + "] " + entry);
        if (this.careerHistory.size() > 24) {
            this.careerHistory.remove(0);
        }
    }

    public boolean markReceiptIfNew(String receiptKey) {
        if (receiptKey == null || receiptKey.isBlank()) {
            return true;
        }
        if (this.appliedReceipts.contains(receiptKey)) {
            return false;
        }
        this.appliedReceipts.addLast(receiptKey);
        while (this.appliedReceipts.size() > 64) {
            this.appliedReceipts.removeFirst();
        }
        return true;
    }

    public boolean isShoreArtisan() {
        return this.permanentProfession == NavalProfession.CANOE_BUILDER
            || this.permanentProfession == NavalProfession.SHIPWRIGHT
            || this.permanentProfession == NavalProfession.SAILMAKER
            || this.permanentProfession == NavalProfession.DOCKWORKER;
    }

    public CompoundTag save() {
        CompoundTag t = new CompoundTag();
        t.putUUID("NpcId", this.npcId);
        t.putString("Name", this.npcName);
        t.putString("Civ", this.civilizationId);
        t.putString("Home", this.homeSettlementId);
        t.putBoolean("Adult", this.adult);
        t.putString("Prof", this.permanentProfession.id());
        t.putString("OrigLand", this.originalLandProfession.id());
        t.putString("Spec", this.specialization.id());

        ListTag qList = new ListTag();
        for (NavalQualification q : this.qualifications) {
            qList.add(StringTag.valueOf(q.id()));
        }
        t.put("Quals", qList);
        t.put("Skills", this.skills.save());

        if (this.currentTemporaryRole != null) {
            t.putString("TempRole", this.currentTemporaryRole.name());
        }
        if (this.currentShipId != null) {
            t.putUUID("CurShip", this.currentShipId);
        }
        if (this.currentMission != null) {
            t.putString("CurMission", this.currentMission.name());
        }
        if (this.currentDestination != null) {
            t.putLong("CurDest", this.currentDestination.asLong());
        }
        if (this.bondedVesselId != null) {
            t.putUUID("BondedVessel", this.bondedVesselId);
            t.putString("BondType", this.vesselLinkType.name());
        }
        ListTag mates = new ListTag();
        for (UUID m : this.habitualCrewmates) {
            CompoundTag mt = new CompoundTag();
            mt.putUUID("Id", m);
            mates.add(mt);
        }
        t.put("Crewmates", mates);

        t.putString("PoiId", this.associatedPoiId);
        if (this.associatedPoiPos != null) {
            t.putLong("PoiPos", this.associatedPoiPos.asLong());
        }
        if (this.activeTraining != null) {
            t.put("Training", this.activeTraining.save());
        }
        t.putDouble("Health", this.healthRatio);
        t.putDouble("Loyalty", this.loyalty);
        t.putLong("LastTick", this.lastActivityTick);

        ListTag hist = new ListTag();
        for (String h : this.careerHistory) {
            hist.add(StringTag.valueOf(h));
        }
        t.put("History", hist);

        ListTag receipts = new ListTag();
        for (String r : this.appliedReceipts) {
            receipts.add(StringTag.valueOf(r));
        }
        t.put("Receipts", receipts);
        return t;
    }

    public static NavalCareerProfile load(CompoundTag t) {
        NavalCareerProfile p = new NavalCareerProfile(
            t.getUUID("NpcId"),
            t.getString("Name"),
            t.getString("Civ"),
            t.getString("Home"),
            !t.contains("Adult") || t.getBoolean("Adult")
        );
        p.permanentProfession = NavalProfession.fromId(t.getString("Prof"));
        p.originalLandProfession = NavalProfession.fromId(t.getString("OrigLand"));
        p.specialization = NavalSpecialization.fromId(t.getString("Spec"));

        ListTag qList = t.getList("Quals", Tag.TAG_STRING);
        for (int i = 0; i < qList.size(); i++) {
            NavalQualification q = NavalQualification.fromId(qList.getString(i));
            if (q != null) {
                p.qualifications.add(q);
            }
        }
        p.qualifications.addAll(p.permanentProfession.baseQualifications());
        p.skills.load(t.getCompound("Skills"));

        if (t.contains("TempRole")) {
            try {
                p.currentTemporaryRole = CrewRole.valueOf(t.getString("TempRole"));
            } catch (IllegalArgumentException ignored) {
            }
        }
        if (t.hasUUID("CurShip")) {
            p.currentShipId = t.getUUID("CurShip");
        }
        if (t.contains("CurMission")) {
            try {
                p.currentMission = NavalMissionType.valueOf(t.getString("CurMission"));
            } catch (IllegalArgumentException ignored) {
            }
        }
        if (t.contains("CurDest")) {
            p.currentDestination = BlockPos.of(t.getLong("CurDest"));
        }
        if (t.hasUUID("BondedVessel")) {
            p.bondedVesselId = t.getUUID("BondedVessel");
            try {
                p.vesselLinkType = VesselLinkType.valueOf(t.getString("BondType"));
            } catch (IllegalArgumentException ignored) {
                p.vesselLinkType = VesselLinkType.PERMANENT_CREW;
            }
        }
        ListTag mates = t.getList("Crewmates", Tag.TAG_COMPOUND);
        for (int i = 0; i < mates.size(); i++) {
            CompoundTag mt = mates.getCompound(i);
            if (mt.hasUUID("Id")) {
                p.habitualCrewmates.add(mt.getUUID("Id"));
            }
        }
        p.associatedPoiId = t.getString("PoiId");
        if (t.contains("PoiPos")) {
            p.associatedPoiPos = BlockPos.of(t.getLong("PoiPos"));
        }
        if (t.contains("Training")) {
            p.activeTraining = TrainingAssignment.load(t.getCompound("Training"));
        }
        if (t.contains("Health")) {
            p.healthRatio = t.getDouble("Health");
        }
        if (t.contains("Loyalty")) {
            p.loyalty = t.getDouble("Loyalty");
        }
        p.lastActivityTick = t.getLong("LastTick");

        ListTag hist = t.getList("History", Tag.TAG_STRING);
        for (int i = 0; i < hist.size(); i++) {
            p.careerHistory.add(hist.getString(i));
        }
        ListTag receipts = t.getList("Receipts", Tag.TAG_STRING);
        for (int i = 0; i < receipts.size(); i++) {
            p.appliedReceipts.addLast(receipts.getString(i));
        }
        return p;
    }
}
