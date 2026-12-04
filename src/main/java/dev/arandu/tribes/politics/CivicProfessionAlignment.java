package dev.arandu.tribes.politics;

import java.util.*;

/** Respect a citizen's existing Townstead role when the local Tribes job is
 * first assigned. Do not write MCA/Townstead profession data. Unknown professions
 * use the previous deterministic round-robin assignment. */
public final class CivicProfessionAlignment {
    private CivicProfessionAlignment(){}
    public static Optional<CivicDevelopment.Resource> specialty(String profession){
        if(profession==null||profession.isBlank())return Optional.empty();
        String id=profession.toLowerCase(Locale.ROOT).trim();
        if(!id.matches("[a-z0-9_.:-]{2,96}"))return Optional.empty();
        String terminal=id.substring(id.lastIndexOf(':')+1);
        String[] parts=terminal.split("[_-]");
        for(String part:parts) {
            switch(part) {
                case "farmer","fisherman","fisher","cook","butcher","shepherd","grower","brewer" -> {
                    return Optional.of(CivicDevelopment.Resource.FOOD);
                }
                case "mason","builder","carpenter","smith","armorer","armourer","weaver","fletcher","woodworker","toolsmith" -> {
                    return Optional.of(CivicDevelopment.Resource.MATERIALS);
                }
                case "librarian","cartographer","cleric","scholar","scribe","merchant","navigator" -> {
                    return Optional.of(CivicDevelopment.Resource.KNOWLEDGE);
                }
                default -> { }
            }
        }
        return Optional.empty();
    }
    public static Map<UUID,CivicDevelopment.Resource> preferences(Map<UUID,TownsteadWorkerBridge.Snapshot> nativeSnapshots){
        Map<UUID,CivicDevelopment.Resource> preferences=new LinkedHashMap<>();
        if(nativeSnapshots==null)return Map.of();
        nativeSnapshots.forEach((id,s)->{
            if(id==null||s==null||!s.known()||!s.civicWorkAllowed())return;
            specialty(s.profession()).ifPresent(resource->preferences.put(id,resource));
        });
        return Collections.unmodifiableMap(preferences);
    }
}
