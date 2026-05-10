package BankAccount;

import org.junit.jupiter.api.Test;

import static org.testng.AssertJUnit.assertEquals;

public class AccountTest {


    @Test
        void Testdepositvalidamount(){
        String name = "John";
        String pin = "1234";
        int balance = 0;

        Account account = new Account(name, pin, balance);
        AccountTest.deposit(500);
        assertEquals(500, account.checkBalance(500));
    }

//    @Test
//    public void Testdepositinvalidamount(){
//        String name = "John";
//        String pin = "1234";
//        int balance = 0;
//        int expected = Account.deposit(-100);
//        assertTrue(balance == 0);
//    }
//
//    @Test
//    public void Testwithdrawalvalidamount(){
//        String name = "John";
//        String
//    }
}