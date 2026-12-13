package a2026;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class A3Test {

    @Test
    void check() {
        assertEquals(1, A3.numberSquares("""
                .#..#
                .....
                .....
                .#..#
                .....
                """));
    }
}