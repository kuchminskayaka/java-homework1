import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class NumberComparatorTest {

    @Test
    public void testGreater() {
        assertEquals(NumberComparator.compare(5, 3), "greater");
    }

    @Test
    public void testLess() {
        assertEquals(NumberComparator.compare(3, 5), "less");
    }

    @Test
    public void testEqual() {
        assertEquals(NumberComparator.compare(4, 4), "equal");
    }
}