package dev.arandu.tribes.politics;

public final class GuaraniCompositionTest {
    public static void main(String[] args) {
        boolean noKitchen = false, threeKitchens = false, different = false;
        var first = GuaraniComposition.choose(1, 0, 0);
        for (int seed = 0; seed < 1000; seed++) {
            var counts = GuaraniComposition.choose(seed, 17, -12);
            if (!counts.equals(GuaraniComposition.choose(seed, 17, -12))) throw new AssertionError("non-deterministic");
            if (counts.homes() < 1 || counts.homes() > 4 || counts.kitchens() < 0 || counts.kitchens() > 3
                || counts.granaries() < 0 || counts.granaries() > 2 || counts.farms() < 0 || counts.farms() > 2)
                throw new AssertionError("invalid thresholds");
            noKitchen |= counts.kitchens() == 0;
            threeKitchens |= counts.kitchens() == 3;
            different |= !first.equals(counts);
        }
        if (!noKitchen || !threeKitchens || !different) throw new AssertionError("missing variation");
        System.out.println("GuaraniCompositionTest: deterministic counts, required housing and optional kitchens OK");
    }
}
