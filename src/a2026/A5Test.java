package a2026;

import a2022.NoOpCommand;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class A5Test {

    @Test
    void testBackSpace() {
        assertEquals(0, A5.bksp(9));
        assertEquals(9, A5.bksp(90));
    }

    @Test
    void testAdd9() {
        assertEquals(9, A5.append9(0));
        assertEquals(99, A5.append9(9));
    }

    @Test
    void testDiv2() {
        assertEquals(2, A5.div2(4));
    }

    @Test
    void replace1By9() {
        assertEquals(9, A5.replace1By9(1));
        assertEquals(0, A5.replace1By9(0));
        assertEquals(909, A5.replace1By9(101));
    }

    @Test
    void testOct() {
        assertEquals(173, A5.oct(123));
    }

    @Test
    void doOperations() {
        assertEquals(0, A5.doOperations(List.of(A5.Operation.NO_OP)));
        assertEquals(1, A5.doOperations(List.of(A5.Operation.ADD9,A5.Operation.OCT, A5.Operation.BKSP)));
    }

}