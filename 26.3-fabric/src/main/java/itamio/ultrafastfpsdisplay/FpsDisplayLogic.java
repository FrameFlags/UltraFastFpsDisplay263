
package itamio.ultrafastfpsdisplay;

/** Pure formatting/caching rules for the ultra-fast FPS HUD port. */
public final class FpsDisplayLogic {
    private FpsDisplayLogic() {}
    private static final long NANOS_PER_SECOND = 1_000_000_000L;

    /** FPS from an averaged frame time in nanoseconds (0 -> 0). */
    public static int fpsFromFrameNanos(long frameNanos) {
        return frameNanos <= 0 ? 0 : (int) (NANOS_PER_SECOND / frameNanos);
    }

    /** Smoothly averaged frame time; early frames are weighted less. */
    public static double smoothed(long previousNanos, long sampleNanos, int samples) {
        if (samples <= 1) return sampleNanos;
        double alpha = 2.0 / (samples + 1.0);
        return previousNanos + alpha * (sampleNanos - previousNanos);
    }

    /** HUD text, refreshed only when the displayed integer changes. */
    public static String format(int fps) { return Math.max(0, fps) + " FPS"; }
}
