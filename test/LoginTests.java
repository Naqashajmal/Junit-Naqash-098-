import org.junit.Test;
import static org.junit.Assert.*;

public class LoginTests {
    Login login = new Login();

    @Test
    public void testSuccessfulLogin() {
        assertTrue(login.authenticate("admin", "1234"));
    }

    @Test
    public void testFailedLogin() {
        assertFalse(login.authenticate("admin", "wrong"));
        assertFalse(login.authenticate("user", "1234"));
    }

    @Test
    public void testEmptyInput() {
        assertFalse(login.authenticate("", "1234"));
        assertFalse(login.authenticate("admin", ""));
        assertFalse(login.authenticate("", ""));
    }
}
