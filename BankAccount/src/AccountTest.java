import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AccountTest {
@Test
     public void testThatAmountIsDepositedIntoAccount() {
    Account account = new Account();
    account.deposit(500);
    account.deposit(-200);
    assertEquals(500, Account.checkBalance(500));
    }

    public void testThatAmountIsWithdrawnFromAcoount() {
    Account account = new Account();
    account.withdraw(600);
    account.withdraw(600);
    assertEquals(300, Account.checkBalance(500));
    }

//    public void  testThatZeroAmountIsWithdrawnFromAccount() {
//    Account account = new Account();
//    account.deposit(0);

    }
}