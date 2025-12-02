import org.junit.Test;
import static org.junit.Assert.*;

public class TestMultiply {
    Calculator c = new Calculator();

    @Test
    public void testMultiplyNormal() {
        assertEquals(24, c.multiply(6,4));
    }

    @Test
    public void testMultiplyZero() {
        assertEquals(0, c.multiply(0,5));
    }
}
