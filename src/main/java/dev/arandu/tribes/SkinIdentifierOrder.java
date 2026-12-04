package dev.arandu.tribes;

/**
 * Pure strict-total-order comparator replacing MCA SkinListEntry.compareIdentifiers
 * to eliminate TimSort transitivity cycles when vanilla numeric skin/clothing IDs
 * mix with modded non-numeric clothing/hair identifiers (e.g. Townstead, TribesOfMCA).
 */
public final class SkinIdentifierOrder {
    private SkinIdentifierOrder() {}

    public static int compareTotalOrder(String a, String b) {
        if (a == b) return 0;
        if (a == null) return -1;
        if (b == null) return 1;

        int slashA = a.lastIndexOf('/');
        int slashB = b.lastIndexOf('/');
        String tailA = slashA >= 0 ? a.substring(slashA) : a;
        String tailB = slashB >= 0 ? b.substring(slashB) : b;

        String digitsA = extractDigits(tailA);
        String digitsB = extractDigits(tailB);
        boolean hasDigitsA = !digitsA.isEmpty();
        boolean hasDigitsB = !digitsB.isEmpty();

        if (hasDigitsA != hasDigitsB) {
            return hasDigitsA ? -1 : 1;
        }
        if (hasDigitsA) {
            String normA = stripLeadingZeroes(digitsA);
            String normB = stripLeadingZeroes(digitsB);
            int lenCmp = Integer.compare(normA.length(), normB.length());
            if (lenCmp != 0) return lenCmp;
            int numCmp = normA.compareTo(normB);
            if (numCmp != 0) return numCmp;
        }
        return a.compareTo(b);
    }

    private static String extractDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch >= '0' && ch <= '9') sb.append(ch);
        }
        return sb.toString();
    }

    private static String stripLeadingZeroes(String digits) {
        int i = 0;
        while (i < digits.length() - 1 && digits.charAt(i) == '0') {
            i++;
        }
        return digits.substring(i);
    }
}
