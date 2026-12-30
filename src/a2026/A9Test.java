package a2026;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class A9Test {

    private static String s = """
            ..........
            .|.F..|...
            ..|....-..
            ...L.F-..J
            L...#...-.
            .....-...|
            ..7#L..|..
            |.........
            ..||..-.-.
            ..........
            """;

    @Test
    void checkMap() {
        assertEquals(6, A9.Map.fromString(s).terrains.length);
    }

    @Test
    void checkGuessMap() {
        A9.Map.fromString(s).guessBoard();
    }

    @Test
    void calculate() {
        assertEquals(50104, A9.Map.fromString("""
                F-7
                |#|
                L-J
                """).calculatePrice().intValue());
    }


}