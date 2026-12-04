package dev.arandu.tribes.chronicle;

import dev.arandu.tribes.events.DomainEventType;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;

import java.util.*;

/**
 * Generates dynamic, paginated, NBT-safe Minecraft written-book volumes (Tomos) directly from
 * persistent WorldChronicle data and diegetic knowledge scopes.
 * Keeps pure CompoundTag serialization separate from live ItemStack creation for headless safety.
 */
public final class HistoricalBookBuilder {
    public static final int MAX_CHARS_PER_PAGE = 235;
    public static final int MAX_PAGES_PER_VOLUME = 90;

    public enum BookKind {
        WORLD_CHRONICLE("Cronica Geral do Mundo"),
        SETTLEMENT_ANNALS("Anais do Assentamento"),
        CULTURAL_HISTORY("Historia Cultural"),
        ROUTE_ATLAS("Atlas das Rotas e Pontes"),
        RUINS_AND_DISCOVERIES("Livro das Ruinas e Descobertas"),
        CARTOGRAPHER_JOURNAL("Diario dos Cartografos"),
        PERSONAL_ADVENTURE_LOG("Registro de Aventuras");

        public final String defaultTitle;

        BookKind(String defaultTitle) {
            this.defaultTitle = defaultTitle;
        }
    }

    public record BookVolume(
        BookKind kind,
        int volumeNumber,
        String title,
        String author,
        List<String> pages
    ) {
        /**
         * Builds the exact vanilla WrittenBookItem CompoundTag payload without touching Items registry.
         */
        public CompoundTag toWrittenBookTag() {
            CompoundTag tag = new CompoundTag();
            String safeTitle = title.length() > 32 ? title.substring(0, 32) : title;
            tag.putString("title", safeTitle);
            tag.putString("author", author);
            tag.putInt("generation", 0);
            ListTag pagesTag = new ListTag();
            for (String p : pages) {
                String jsonText = "{\"text\":\"" + escapeJson(p) + "\"}";
                pagesTag.add(StringTag.valueOf(jsonText));
            }
            tag.put("pages", pagesTag);
            return tag;
        }
    }

    private HistoricalBookBuilder() {}

    public static List<BookVolume> buildVolumes(
        WorldChronicle chronicle,
        BookKind kind,
        String scopeId,
        String authorName
    ) {
        List<ChronicleEntry> selected = switch (kind) {
            case WORLD_CHRONICLE -> chronicle.allEntries();
            case SETTLEMENT_ANNALS -> chronicle.entriesForSettlement(scopeId, true);
            case CULTURAL_HISTORY -> chronicle.entriesForCivilization(scopeId);
            case ROUTE_ATLAS -> chronicle.entriesByTypes(EnumSet.of(
                DomainEventType.ROUTE_ESTABLISHED, DomainEventType.ROAD_DISCOVERED,
                DomainEventType.ROAD_ESTABLISHED, DomainEventType.ROAD_UPGRADED,
                DomainEventType.BRIDGE_PLANNED, DomainEventType.BRIDGE_OPENED,
                DomainEventType.BRIDGE_COMPLETED, DomainEventType.CARAVAN_LAUNCHED,
                DomainEventType.CARAVAN_ARRIVED
            ));
            case RUINS_AND_DISCOVERIES -> chronicle.entriesByTypes(EnumSet.of(
                DomainEventType.RUIN_DISCOVERED, DomainEventType.SETTLEMENT_ABANDONED,
                DomainEventType.SETTLEMENT_DESTROYED, DomainEventType.SETTLEMENT_REOCCUPIED,
                DomainEventType.SETTLEMENT_REPAIRED
            ));
            case CARTOGRAPHER_JOURNAL -> chronicle.entriesByTypes(EnumSet.of(
                DomainEventType.CARTOGRAPHER_DISCOVERED_SETTLEMENT, DomainEventType.OBSTACLE_DISCOVERED,
                DomainEventType.SETTLEMENT_DISCOVERED, DomainEventType.REGIONAL_ROUTE_CONNECTED
            ));
            case PERSONAL_ADVENTURE_LOG -> chronicle.entriesByTypes(EnumSet.of(
                DomainEventType.EXPEDITION_STARTED, DomainEventType.EXPEDITION_COMPLETED,
                DomainEventType.EXPEDITION_DEPARTED, DomainEventType.EXPEDITION_RETURNED,
                DomainEventType.CARAVAN_ARRIVED, DomainEventType.RUIN_DISCOVERED
            ));
        };

        List<String> allPages = new ArrayList<>();
        String scopeLabel = (scopeId != null && !scopeId.isBlank()) ? (" - " + scopeId) : "";
        allPages.add(kind.defaultTitle + scopeLabel + "\n\nRegistros conhecidos: " + selected.size()
            + "\nResumos anuais: " + chronicle.annualDigests().size());

        for (var ad : chronicle.annualDigests()) {
            StringBuilder sb = new StringBuilder();
            sb.append("[Resumo Ano ").append(ad.worldYear()).append(" - ").append(ad.eventCount()).append(" eventos]\n");
            for (String h : ad.majorHeadlines()) {
                sb.append("- ").append(h).append('\n');
            }
            appendWrappedPages(allPages, sb.toString());
        }

        for (ChronicleEntry ce : selected) {
            StringBuilder block = new StringBuilder();
            block.append('[').append(ce.formattedDate()).append("] ");
            block.append(ce.headline);
            if (ce.coalescedCount > 1) block.append(" (x").append(ce.coalescedCount).append(')');
            block.append('\n').append(ce.narrativeText);
            appendWrappedPages(allPages, block.toString());
        }

        if (allPages.size() == 1 && selected.isEmpty()) {
            allPages.add("Nenhum marco historico registrado nesta camada ate o momento.");
        }

        List<BookVolume> volumes = new ArrayList<>();
        int vol = 1;
        for (int i = 0; i < allPages.size(); i += MAX_PAGES_PER_VOLUME) {
            int end = Math.min(allPages.size(), i + MAX_PAGES_PER_VOLUME);
            String title = volumes.isEmpty() && end == allPages.size()
                ? kind.defaultTitle
                : (kind.defaultTitle + " T." + vol);
            volumes.add(new BookVolume(kind, vol++, title, authorName != null ? authorName : "Cronista de Tribes",
                new ArrayList<>(allPages.subList(i, end))));
        }
        return volumes;
    }

    private static void appendWrappedPages(List<String> pages, String text) {
        String clean = text == null ? "" : text.trim();
        while (!clean.isEmpty()) {
            if (clean.length() <= MAX_CHARS_PER_PAGE) {
                pages.add(clean);
                break;
            }
            int cut = clean.lastIndexOf(' ', MAX_CHARS_PER_PAGE);
            if (cut <= MAX_CHARS_PER_PAGE / 2) cut = MAX_CHARS_PER_PAGE;
            pages.add(clean.substring(0, cut).trim());
            clean = clean.substring(cut).trim();
        }
    }

    private static String escapeJson(String s) {
        return s.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n").replace("\r", "");
    }
}
