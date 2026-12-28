package a2026;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class A9Test {

    private static String s = """
            ...#..
            ......
            F...F.
            L..7..
            ......
            ...#..
            """;

    @Test
    void checkMap() {
        assertEquals(6, A9.Map.fromString(s).terrains.length);
    }

    @Test
    void checkGuessMap() {
        A9.Map.fromString(s).guessBoard();
    }


}