import org.junit.Test;
import static org.junit.Assert.*;

public class TestSubtract {
    Calculator c = new Calculator();

    @Test
    public void testSubtractionNormal() {
        assertEquals(2, c.subtract(6,4));
    }

    @Test
    public void testSubtractionBoundary() {
        assertEquals(-1, c.subtract(0,1));
    }
}
