import org.junit.Test;
import static org.junit.Assert.*;

public class TestAdd {
    Calculator c = new Calculator();

    @Test
    public void testAdditionNormal() {
        assertEquals(10, c.add(6,4));
    }

    @Test
    public void testAdditionBoundary() {
        assertEquals(0, c.add(0,0));
    }
}
