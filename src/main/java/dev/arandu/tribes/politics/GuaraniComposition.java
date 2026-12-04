package dev.arandu.tribes.politics;

import java.util.SplittableRandom;

/** Seeded Guarani composition; the caller still validates terrain and available lots. */
public final class GuaraniComposition {
    public record Counts(int homes, int kitchens, int granaries, int farms) {}
    private GuaraniComposition() {}
    public static Counts choose(long seed, int chunkX, int chunkZ) {
        long mixed = seed ^ ((long) chunkX * 341873128712L) ^ ((long) chunkZ * 132897987541L) ^ 0x47554152414E494CL;
        var random = new SplittableRandom(mixed);
        return new Counts(1 + random.nextInt(4), random.nextInt(4), random.nextInt(3), random.nextInt(3));
    }
}
