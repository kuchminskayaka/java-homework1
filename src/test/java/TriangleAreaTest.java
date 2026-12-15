import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TriangleAreaTest {

    @Test
    void testArea() {
        assertEquals(10.0, TriangleArea.calculate(5, 4), 0.001);
    }

    @Test
    void testNegativeInput() {
        assertThrows(IllegalArgumentException.class, () -> TriangleArea.calculate(-1, 5));
    }
}