package a2026;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class A12Test {
    private static String s = """
            Room "T":
            
            92tt9
            2929t
            TTt2T
            ttt29
            99t9t
            
            ##.##
            ##..#
            ..#..
            #...#
            ##.##
            
            
            Room "t":
            
            t9tt9
            9t2tt
            t9t9t
            tt22t
            9tt29
            
            ##.##
            ##..#
            ..#..
            #..##
            ##.##
            
            
            Room "9":
            
            92229
            ttt9t
            t2ttt
            t9t29
            9tt9t
            
            ##.##
            ###.#
            ..#..
            #.###
            ##.##
            
            
            Room "2":
            
            92299
            222t2
            222t2
            9t222
            29229
            
            ##.##
            #..##
            ..#..
            ##..#
            ##.##
            """;

    @Test
    public void l() {
        A12.parseBoards(s);
    }

    @Test
    public void print() {
        for (int y = 0; y < 100; y++) {
            for (int x = 0; x < 100; x++) {
                System.out.print(A12.recurse(A12.parseBoards(s), y, x, 8));
            }
            System.out.println();
        }
    }

    @Test
    public void search() {
        assertEquals(Long.MAX_VALUE, A12.search(A12.parseBoards(s)));
    }

}