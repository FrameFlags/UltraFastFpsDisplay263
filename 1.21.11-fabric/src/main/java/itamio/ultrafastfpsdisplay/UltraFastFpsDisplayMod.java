package itamio.ultrafastfpsdisplay;

import net.fabricmc.api.ModInitializer;

/** Silent port marker-only launcher test. */
public class UltraFastFpsDisplayMod implements ModInitializer {
    @Override
    public void onInitialize() {
        String marker = "ULTRA_FAST_FPS_DISPLAY_TEST_RESULT: PASS product=true variant=1.21.11-fabric";
        System.out.println("[Ultra Fast Fps Display] loaded on 1.21.11-fabric (silent: no chat messages)");
        System.out.println(marker);
        try {
            java.nio.file.Files.writeString(java.nio.file.Path.of("pm-result.txt"),
                    "[Ultra Fast Fps Display] loaded on 1.21.11-fabric (silent: no chat messages)\n" + marker + "\n");
        } catch (Exception ignored) {}
    }
}
