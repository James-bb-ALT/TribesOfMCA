package dev.arandu.tribes.mixin;

import dev.arandu.tribes.SkinIdentifierOrder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/**
 * Standalone regression proving strict total-order stability for MCA SkinSelection sorting
 * across Random Clothes, Clothes Browser, Skins, and Hair under arbitrary mod mixes.
 */
public final class McaStandardFunctionsTest {
    public static void main(String[] args) throws Exception {
        testTransitivityOnKnownCrashCycle();
        testTotalOrderOverAllTribesAndEcosystemSkins();
        System.out.println("PASS McaStandardFunctionsTest (total-order comparator + multi-seed TimSort over all outfits)");
    }

    private static void testTransitivityOnKnownCrashCycle() {
        List<String> cycle = List.of(
            "mca:skins/clothing/normal/female/none/2.png",
            "townstead:skins/clothing/persona/village_builder/mill.png",
            "tribesofmca:skins/clothing/normal/male/nordic/civilian/variant_01.png"
        );
        for (String a : cycle) {
            for (String b : cycle) {
                int ab = SkinIdentifierOrder.compareTotalOrder(a, b);
                int ba = SkinIdentifierOrder.compareTotalOrder(b, a);
                assert Integer.signum(ab) == -Integer.signum(ba) : "Antisymmetry failed for " + a + " vs " + b;
                for (String c : cycle) {
                    int bc = SkinIdentifierOrder.compareTotalOrder(b, c);
                    int ac = SkinIdentifierOrder.compareTotalOrder(a, c);
                    if (ab < 0 && bc < 0) assert ac < 0 : "Transitivity failed for " + a + " < " + b + " < " + c;
                    if (ab > 0 && bc > 0) assert ac > 0 : "Transitivity failed for " + a + " > " + b + " > " + c;
                }
            }
        }
    }

    private static void testTotalOrderOverAllTribesAndEcosystemSkins() throws Exception {
        Set<String> allIds = new LinkedHashSet<>();

        // Always load all TribesOfMCA clothing JSONs from repository resources
        Path tribesSkinsDir = Paths.get("src", "main", "resources", "data", "tribesofmca", "skins", "clothing");
        if (Files.isDirectory(tribesSkinsDir)) {
            try (var stream = Files.list(tribesSkinsDir)) {
                for (Path p : stream.toList()) {
                    if (p.toString().endsWith(".json")) {
                        collectIds(Files.readString(p, StandardCharsets.UTF_8), allIds);
                    }
                }
            }
        }

        // Also include real MCA, Townstead & MCA Capitals JSON entries if present in Modrinth profile
        String appData = System.getenv("APPDATA");
        if (appData != null) {
            Path modsDir = Paths.get(appData, "ModrinthApp", "profiles", "Optimized fps", "mods");
            for (String jarPrefix : List.of("minecraft-comes-alive-", "townstead-", "mcacapitals-")) {
                if (Files.isDirectory(modsDir)) {
                    try (var ms = Files.list(modsDir)) {
                        ms.filter(p -> p.getFileName().toString().startsWith(jarPrefix) && p.toString().endsWith(".jar"))
                          .findFirst()
                          .ifPresent(jarPath -> loadSkinIdsFromJar(jarPath, allIds));
                    }
                }
            }
        }

        // Add adversarial synthetic mix (leading zeros, mixed letters/numbers, multi-mod namespaces)
        allIds.addAll(List.of(
            "mca:skins/clothing/normal/female/none/2.png",
            "mca:skins/clothing/normal/female/none/10.png",
            "mca:skins/clothing/normal/female/none/003.png",
            "townstead:skins/clothing/persona/village_builder/mill.png",
            "townstead:skins/clothing/persona/village_builder/harbor.png",
            "tribesofmca:skins/clothing/normal/male/nordic/civilian/variant_01.png",
            "custompack:skins/hair/curly_a.png",
            "custompack:skins/hair/curly_12.png"
        ));

        assert allIds.size() >= 100 : "Expected large outfit set, got " + allIds.size();

        List<String> baseline = new ArrayList<>(allIds);
        baseline.sort(SkinIdentifierOrder::compareTotalOrder);

        // Permute across 15 random seeds to stress Java TimSort (which throws on non-transitive comparators for len >= 32)
        for (int seed = 1; seed <= 15; seed++) {
            List<String> shuffled = new ArrayList<>(allIds);
            Collections.shuffle(shuffled, new Random(seed * 9973L));
            List<String> sorted = shuffled.stream().sorted(SkinIdentifierOrder::compareTotalOrder).toList();
            assert sorted.equals(baseline) : "Sorted order must be invariant across shuffles (seed=" + seed + ")";
        }
    }

    private static void loadSkinIdsFromJar(Path jarPath, Set<String> out) {
        try (ZipFile zip = new ZipFile(jarPath.toFile())) {
            Enumeration<? extends ZipEntry> entries = zip.entries();
            while (entries.hasMoreElements()) {
                ZipEntry e = entries.nextElement();
                if (!e.isDirectory() && e.getName().contains("/skins/") && e.getName().endsWith(".json")) {
                    try (var in = zip.getInputStream(e)) {
                        collectIds(new String(in.readAllBytes(), StandardCharsets.UTF_8), out);
                    }
                }
            }
        } catch (Exception ignored) {}
    }

    private static void collectIds(String jsonRaw, Set<String> out) {
        JsonElement el = JsonParser.parseString(jsonRaw);
        if (!el.isJsonArray()) return;
        JsonArray arr = el.getAsJsonArray();
        for (JsonElement item : arr) {
            if (item.isJsonObject()) {
                JsonObject obj = item.getAsJsonObject();
                if (obj.has("id")) out.add(obj.get("id").getAsString());
            }
        }
    }
}
