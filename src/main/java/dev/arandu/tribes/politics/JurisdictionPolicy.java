package dev.arandu.tribes.politics;

import java.util.Optional;

/**
 * Prevent ambiguous political titles: a Tribes captain is a community officer,
 * not an MCA Capitals sovereign or an MCA Kingdoms recognized head of state.
 * This only classifies public external facts and does NOT issue writes.
 */
public final class JurisdictionPolicy {
    private JurisdictionPolicy() {}
    public enum Scope { LOCAL_TRIBES, KINGDOMS_RECOGNIZED, CAPITALS_RECOGNIZED, DUAL_EXTERNAL }
    public record Status(Scope scope,boolean externalSovereignty,
                         boolean playerIsExternalSovereign,String explanation) {}
    public static Status evaluate(Optional<KingdomsCivicReader.Identity> kingdoms,
                                  Optional<CapitalJurisdictionReader.Snapshot> capitals,
                                  java.util.UUID player){
        boolean kingdom=kingdoms!=null&&kingdoms.filter(i->
            !i.residenceKingdom().isBlank()||!i.originKingdom().isBlank()).isPresent();
        boolean capital=capitals!=null&&capitals.isPresent();
        boolean playerSovereign=capital&&player!=null&&capitals.get().playerRuled()&&
            player.equals(capitals.get().playerSovereign());
        Scope scope=capital&&kingdom?Scope.DUAL_EXTERNAL:capital?Scope.CAPITALS_RECOGNIZED:
                    kingdom?Scope.KINGDOMS_RECOGNIZED:Scope.LOCAL_TRIBES;
        String message=switch(scope){
            case LOCAL_TRIBES -> "Lideranca apenas local do Tribes; nenhuma soberania externa reconhecida na consulta";
            case KINGDOMS_RECOGNIZED -> "Assentamento/reino MCA Kingdoms externo; capitao Tribes nao altera o governo";
            case CAPITALS_RECOGNIZED -> "Monarquia MCA Capitals externa; capitão Tribes nao e soberano por este comando";
            case DUAL_EXTERNAL -> "Kingdoms e Capitals reconhecem autoridades externas; nenhuma sucessao alterada pelo Tribes";
        };
        return new Status(scope,kingdom||capital,playerSovereign,message);
    }
}
