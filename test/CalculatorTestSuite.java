import org.junit.runner.RunWith;
import org.junit.runners.Suite;

@RunWith(Suite.class)
@Suite.SuiteClasses({
    TestAdd.class,
    TestSubtract.class,
    TestMultiply.class,
    TestDivide.class
})
public class CalculatorTestSuite { }
