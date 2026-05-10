public class AccountTest {

    class Amount {
        private int balance = 0;
        private String pin = "0000";


        public void deposit(int amount) {
            if (amount <= 0)
                return;
            balance += amount;
        }
            public void withdraw ( int amount){
                if (amount <= 0)
                    return;

                if (amount > balance)
                    return;

                balance = balance - amount;
                ;
            }

            public int checkBalance() {
                return balance;
            }
        }

        private void checkBalance() {
        }
    }
}