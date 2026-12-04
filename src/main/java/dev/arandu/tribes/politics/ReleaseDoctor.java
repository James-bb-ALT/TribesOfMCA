package dev.arandu.tribes.politics;

import java.util.*;

/** Pure-Java server diagnostic snapshot. No actions or mutations. The Forge
 * command collects dependency status and resource-registry counts separately.
 */
public final class ReleaseDoctor {
    private ReleaseDoctor() {}
    public record Report(int communities,int members,int activeBrawls,int seaposts,
                         Map<String,Long> byCulture,List<String> warnings) { }
    public static Report inspect(CommunityLedger ledger, SeapostRegistry posts, int outfitsLoaded) {
        Objects.requireNonNull(ledger);
        var counts=new LinkedHashMap<String,Long>();
        for(String culture:CultureCatalog.ids())counts.put(culture,0L);
        var warnings=new ArrayList<String>();
        ledger.validate();
        for(var c:ledger.communities())counts.put(c.culture,counts.getOrDefault(c.culture,0L)+1L);
        if(posts==null)warnings.add("Registo dos postos Fish of Thieves indisponivel");
        if(outfitsLoaded<0)warnings.add("API de roupas MCA indisponivel");
        else if(outfitsLoaded!=WardrobeCatalog.REGISTERED_OUTFITS)warnings.add("Roupas MCA registradas: "+outfitsLoaded+"/"+WardrobeCatalog.REGISTERED_OUTFITS);
        var report=new Report(ledger.communities().size(),ledger.members().size(),
            ledger.activeBrawlCount(),posts==null?-1:posts.count(),
            Collections.unmodifiableMap(counts),List.copyOf(warnings));
        return report;
    }
}
