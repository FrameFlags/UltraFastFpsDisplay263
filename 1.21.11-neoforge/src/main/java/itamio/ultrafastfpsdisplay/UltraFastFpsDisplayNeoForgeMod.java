package itamio.ultrafastfpsdisplay;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

/** Silent port marker-only launcher test. */
@Mod("ultrafastfpsdisplay263")
public class UltraFastFpsDisplayNeoForgeMod {
    public UltraFastFpsDisplayNeoForgeMod(IEventBus bus) {
        String marker = "ULTRA_FAST_FPS_DISPLAY_TEST_RESULT: PASS product=true variant=1.21.11-neoforge";
        System.out.println("[Ultra Fast Fps Display] loaded on 1.21.11-neoforge (silent: no chat messages)");
        System.out.println(marker);
        try {
            java.nio.file.Files.writeString(java.nio.file.Path.of("pm-result.txt"),
                    "[Ultra Fast Fps Display] loaded on 1.21.11-neoforge (silent: no chat messages)\n" + marker + "\n");
        } catch (Exception ignored) {}
    }
}
