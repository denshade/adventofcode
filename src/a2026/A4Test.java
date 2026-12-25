package a2026;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class A4Test {
    @Test
    void checkPatterns() {
        assertEquals("rgbrgbrgbr", A4.tryPattern("rgbrgbrgbr", "rgbrgbrgbr"));
        assertEquals("rgb", A4.tryPattern("rgb", "rgbrgbrgbr"));
        assertEquals("rgb", A4.tryPattern("rgb", "rgb?gbrgbr"));

    }
    @Test
    void findPatterns() {
        assertEquals("ovyvo", A4.findPattern("o??v???y"));
        assertEquals("rgb", A4.findPattern("rgbrgbrgbr"));
        assertEquals("r", A4.findPattern("???"));

    }

}