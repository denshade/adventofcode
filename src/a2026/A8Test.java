package a2026;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class A8Test {
    @Test
    void check() {
        assertEquals("dceacbed",A8.getPassword("abcde" , 60, 8));
    }

    @Test
    void check2() {
        assertEquals("dceacbed",A8.getPassword("vgbkdrqc" , 1279, 16));
    }
}