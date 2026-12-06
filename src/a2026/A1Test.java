package a2026;

import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

class A1Test {

    @Test
    void getCount() {
        var number = List.of(57L,
                57L,
                55L,
                57L,
                76L,
                78L,
                57L,
                45L,
                43L,
                78L,
                43L,
                76L,
                43L,
                78L,
                57L,
                45L,
                57L,
                76L,
                43L,
                43L,
                76L);
        assertEquals(186276, A1.getMax(number));
    }
    @Test
    void getCount2() throws IOException {
        var res = Files.readString(new File("C:\\Users\\lieve\\Documents\\git\\adventofcode\\src\\a2026\\a1.txt").toPath());
        var lines = res.split("\r\n");
        var r = Arrays.stream(lines).filter(s -> !s.isEmpty()).map(Long::parseLong).toList();
        var re2 = A1.getMax(r);
        assertEquals(1,re2);
    }

    @Test
    void getCount3() throws IOException {
        var res = Files.readString(new File("C:\\Users\\lieve\\Documents\\git\\adventofcode\\src\\a2026\\a1.txt").toPath());
        var lines = res.split("\r\n");
        var r = Arrays.stream(lines).filter(s -> !s.isEmpty()).map(Long::parseLong).toList();
        var re2 = A1.getMin(r);
        assertEquals(1,re2);
    }
}