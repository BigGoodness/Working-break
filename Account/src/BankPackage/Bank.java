package BankPackage;

import java.util.ArrayList;
import java.util.List;

public class Bank {
    private String name;
    private List <Account> accounts;

    public Bank(String name) {
        this.name = name;
        accounts = new ArrayList<>();
    }


    public void deposit(int accountNumber, int amount) {

}

public void withdraw(int amount, int accountNumber, String pin) {

}

public void transfer(int senderAccount, int receiverAccount, int amount, String pin) {

}

public int checkBalance(int accountNumber, String pin) {

}

public Account registerCustomer(String firstName, String lastName, String pin) {
    return Account;
}

public void removeAccount(int accountNumber, String pin) {
}

public int findAccount(int accountNumber) {

}
}