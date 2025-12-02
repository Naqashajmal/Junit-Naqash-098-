import org.junit.Test;
import static org.junit.Assert.*;

public class BankAccountTests {

    @Test
    public void testValidDepositAndWithdraw() {
        BankAccount account = new BankAccount(100);
        account.deposit(50);
        assertEquals(150, account.getBalance(), 0.001);
        account.withdraw(70);
        assertEquals(80, account.getBalance(), 0.001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidDeposit() {
        BankAccount account = new BankAccount(100);
        account.deposit(-10);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidWithdraw() {
        BankAccount account = new BankAccount(100);
        account.withdraw(200); 
    }
}
