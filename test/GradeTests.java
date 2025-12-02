import org.junit.Test;
import static org.junit.Assert.*;

public class GradeTests {
    GradeCalculator gc = new GradeCalculator();

    @Test
    public void testValidGrades() {
        assertEquals('A', gc.getGrade(95));
        assertEquals('B', gc.getGrade(85));
        assertEquals('C', gc.getGrade(75));
        assertEquals('D', gc.getGrade(65));
        assertEquals('F', gc.getGrade(50));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNegativeMarks() {
        gc.getGrade(-10);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testMarksAbove100() {
        gc.getGrade(120);
    }
}
