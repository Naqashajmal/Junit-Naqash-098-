import org.junit.runner.JUnitCore;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;

public class TestRunnerAll {
    public static void main(String[] args) {
        Class[] suites = { 
            CalculatorTestSuite.class,
            LoginTestSuite.class,
            BankAccountTestSuite.class,
            GradeTestSuite.class
        };

        for (Class suite : suites) {
            System.out.println("Running suite: " + suite.getSimpleName());
            Result result = JUnitCore.runClasses(suite);

            for (Failure f : result.getFailures()) {
                System.out.println(f);
            }

            System.out.println("Success: " + result.wasSuccessful() + "\n");
        }
    }
}
