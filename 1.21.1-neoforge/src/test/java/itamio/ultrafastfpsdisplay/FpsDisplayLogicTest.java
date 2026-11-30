
package itamio.ultrafastfpsdisplay;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FpsDisplayLogicTest {
    @Test void fpsMath() {
        assertEquals(60, FpsDisplayLogic.fpsFromFrameNanos(16_666_666L));
        assertEquals(0, FpsDisplayLogic.fpsFromFrameNanos(0));
    }
    @Test void smoothingConverges() {
        assertEquals(20.0, FpsDisplayLogic.smoothed(20, 20, 10), 1e-9);
        assertTrue(FpsDisplayLogic.smoothed(20, 40, 2) > 20.0);
        assertEquals(40.0, FpsDisplayLogic.smoothed(10, 40, 1), 1e-9);
    }
    @Test void formatting() {
        assertEquals("60 FPS", FpsDisplayLogic.format(60));
        assertEquals("0 FPS", FpsDisplayLogic.format(-3));
    }
}
