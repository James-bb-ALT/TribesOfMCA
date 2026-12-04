package dev.arandu.tribes.politics;

import java.util.List;
import java.util.Objects;

/** Strict clothing IDs for the six registered cultures. Does not change NPC appearance. */
public final class WardrobeCatalog {
    private WardrobeCatalog() {}
    public static final int CIVILIAN_VARIANTS = 50;
    public static final int BIRTH_VARIANTS = 70;
    public static final int REGISTERED_OUTFITS = 1393;
    public enum Variant { A, B }
    public enum Gender { MALE, FEMALE }
    /** For the five land cultures, textures are gender-neutral 128x128 resources. */
    public static String culturalOutfit(String culture, Variant variant) {
        CultureCatalog.require(culture);
        Objects.requireNonNull(variant, "variant");
        if (culture.equals("tribesofmca:pirates"))
            throw new IllegalArgumentException("Piratas usam o catalogo masculino/feminino proprio");
        return "tribesofmca:skins/clothing/normal/neutral/" +
            culture.substring("tribesofmca:".length()) + "/" + variant.name().toLowerCase() + ".png";
    }
    /** Stable birth selection. The original a/b IDs remain valid for old saves. */
    public static String culturalOutfit(String culture, int index) {
        CultureCatalog.require(culture);
        if (culture.equals("tribesofmca:pirates") || index < 0 || index >= CIVILIAN_VARIANTS)
            throw new IllegalArgumentException("Roupa cultural invalida");
        if (index < 2) return culturalOutfit(culture, index == 0 ? Variant.A : Variant.B);
        return "tribesofmca:skins/clothing/normal/neutral/" + culture.substring("tribesofmca:".length()) + "/variant_" + String.format(java.util.Locale.ROOT, "%02d", index-1) + ".png";
    }
    private static final List<String> PIRATE_CIVILIANS = List.of("deckhand", "fisherman_turned_pirate", "harbor_merchant", "rogue_navigator", "ships_cook", "smuggler", "tavern_raider", "the_cabin_boy", "the_corsair", "the_cursed_sailor", "the_dock_rat", "the_naval_deserter", "the_privateer", "weathered_sailor");
    public static String pirateCivilian(Gender gender, int index) {
        Objects.requireNonNull(gender, "gender");
        if(index<0 || index>=BIRTH_VARIANTS)throw new IllegalArgumentException("Roupa pirata invalida");
        String name=index<PIRATE_CIVILIANS.size()?PIRATE_CIVILIANS.get(index):"variant_"+String.format(java.util.Locale.ROOT,"%02d",index-PIRATE_CIVILIANS.size()+1);
        return "tribesofmca:skins/clothing/normal/"+gender.name().toLowerCase(java.util.Locale.ROOT)+"/pirates/civilian/"+name+".png";
    }
    public static String leaderOutfit(String culture, Gender gender) {
        CultureCatalog.require(culture);
        if (culture.equals("tribesofmca:pirates")) return pirateOutfit(gender, CommunityLedger.Role.CAPTAIN);
        return "tribesofmca:skins/clothing/normal/neutral/"+culture.substring("tribesofmca:".length())+"/leader.png";
    }
    public static int birthIndex(java.util.UUID id) {
        Objects.requireNonNull(id, "id");
        return Math.floorMod(id.hashCode(),BIRTH_VARIANTS);
    }
    /** Gender-specific civilian variants for each land culture. */
    public static String culturalCivilian(String culture, Gender gender, int index) {
        CultureCatalog.require(culture);Objects.requireNonNull(gender,"gender");
        if(culture.equals("tribesofmca:pirates"))return pirateCivilian(gender,index);
        if(index<0||index>=BIRTH_VARIANTS)throw new IllegalArgumentException("Roupa cultural invalida");
        return expandedPath(culture,gender)+"civilian/variant_"+String.format(java.util.Locale.ROOT,"%02d",index+1)+".png";
    }
    private static String expandedPath(String culture,Gender gender) {
        return "tribesofmca:skins/clothing/normal/"+gender.name().toLowerCase(java.util.Locale.ROOT)+"/"+culture.substring("tribesofmca:".length())+"/";
    }
    public static String leaderOutfit(String culture,Gender gender,java.util.UUID id) {
        CultureCatalog.require(culture);Objects.requireNonNull(gender);Objects.requireNonNull(id);
        int variant=Math.floorMod(id.hashCode(),3)+1;
        return expandedPath(culture,gender)+"leaders/leader_"+String.format(java.util.Locale.ROOT,"%02d",variant)+".png";
    }
    private static final java.util.Set<String> MINECRAFT_PROFESSIONS=java.util.Set.of(
        "armorer","butcher","cartographer","cleric","farmer","fisherman","fletcher","leatherworker",
        "librarian","mason","shepherd","toolsmith","weaponsmith");
    private static final java.util.Set<String> TOWNSTEAD_PROFESSIONS=java.util.Set.of(
        "baker","beverage_artisan","climatologist","cook","hunter","scribe","tailor","witch");
    /** Unknown mod professions deliberately fall back to the civilian outfit. */
    public static String professionOutfit(String culture,Gender gender,String profession) {
        CultureCatalog.require(culture);Objects.requireNonNull(gender);
        if(profession==null)return null;
        String id=profession.toLowerCase(java.util.Locale.ROOT).trim();
        String[] part=id.split(":",-1);if(part.length!=2)return null;
        if(part[0].equals("friendsandfoes") && part[1].equals("beekeeper")) {
            return expandedPath(culture,gender)+"professions/farmer.png";
        }
        boolean allowed=(part[0].equals("minecraft")&&MINECRAFT_PROFESSIONS.contains(part[1])) ||
            (part[0].equals("townstead")&&TOWNSTEAD_PROFESSIONS.contains(part[1])) ||
            (part[0].equals("toughasnails")&&part[1].equals("climatologist"));
        return allowed?expandedPath(culture,gender)+"professions/"+part[1]+".png":null;
    }
    public static String pirateOutfit(Gender gender, CommunityLedger.Role role) {
        Objects.requireNonNull(gender, "gender");
        Objects.requireNonNull(role, "role");
        String suffix=switch(role) {
            case CAPTAIN -> "captain/captain_civilian";
            case FIRST_MATE -> "officer/naval_officer_skin";
            case QUARTERMASTER -> "officer/boatswain";
            case GUARD -> "guard/gunner";
            case CREW -> "civilian/deckhand";
        };
        return "tribesofmca:skins/clothing/normal/" + gender.name().toLowerCase() + "/pirates/" + suffix + ".png";
    }
    /** All 10 owned presets, not the entire 38-texture pirate wardrobe. */
    public static List<String> pirateRolePresets() {
        return java.util.Arrays.stream(Gender.values())
            .flatMap(g -> java.util.Arrays.stream(CommunityLedger.Role.values())
                .map(r -> pirateOutfit(g, r))).toList();
    }
    public static String travelerOutfit(String culture, Gender gender) {
        CultureCatalog.require(culture); Objects.requireNonNull(gender);
        return expandedPath(culture, gender) + "professions/traveler.png";
    }
    public static String cartographerOutfit(String culture, Gender gender) {
        CultureCatalog.require(culture); Objects.requireNonNull(gender);
        return expandedPath(culture, gender) + "professions/cartographer.png";
    }
    public static List<String> allLandOutfits() {
        return CultureCatalog.ids().stream().filter(c -> !c.equals("tribesofmca:pirates"))
            .flatMap(c -> java.util.stream.IntStream.range(0,CIVILIAN_VARIANTS).mapToObj(i -> culturalOutfit(c,i))).toList();
    }
}
