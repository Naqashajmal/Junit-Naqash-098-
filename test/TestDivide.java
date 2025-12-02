import org.junit.Test;
import static org.junit.Assert.*;

public class TestDivide {
    Calculator c = new Calculator();

    @Test
    public void testDivideNormal() {
        assertEquals(2, c.divide(8,4));
    }

    @Test(expected = ArithmeticException.class)
    public void testDivideByZero() {
        c.divide(6,0);
    }
}
