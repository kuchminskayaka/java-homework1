import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NumberComparatorTest {

    @Test
    void testGreater() {
        assertEquals("greater", NumberComparator.compare(5, 3));
    }

    @Test
    void testLess() {
        assertEquals("less", NumberComparator.compare(3, 5));
    }

    @Test
    void testEqual() {
        assertEquals("equal", NumberComparator.compare(4, 4));
    }
}