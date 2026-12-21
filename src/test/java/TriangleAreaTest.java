import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class TriangleAreaTest {

    @Test
    public void testArea() {
        assertEquals(TriangleArea.calculate(5, 4), 10.0, 0.001);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testNegativeInput() {
        TriangleArea.calculate(-1, 5);
    }
}