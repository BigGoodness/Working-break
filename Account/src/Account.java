import Exceptions.InsufficientFundsException;
import Exceptions.InvalidAmountException;
import Exceptions.InvalidPinException;

public class Account {
    private String name;
    private int balance;
    private String pin;
    private int number;

    public Account(String name, int balance, String pin,  int number) {
        this.name = name;
        this.balance = balance;
        this.pin = pin;
        this.number = number;
    }

    public void deposit(int amount) {
        if (amount <= 0) {
            throw new InvalidAmountException("You have deposited an invalid amount!!");
        }

            balance += amount;
    }

    public void withdraw(int amount, String pin) {

        if(!this.pin.equals(pin)) {
            throw new InvalidPinException("You have entered an invalid pin!!");
        }
        if  (amount <= 0) {
            throw new InvalidAmountException("You have deposited an invalid amount!!");
        }
        if (amount > balance) {
            throw new InsufficientFundsException("You have insufficient funds in your account!!");
        }
        balance -= amount;
    }

    public int checkBalance(String pin) {
        if (!this.pin.equals(pin)) {
            throw new InvalidPinException("You have entered an invalid pin!!");
        }

        return balance;
    }
}
