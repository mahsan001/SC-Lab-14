package lab14.task4;

public class Client extends Thread {
    BankAccount account;

    public Client(BankAccount account) {
        this.account = account;
    }

    public void run() {
        for (int i = 0; i < 5; i++) {
            account.deposit(100);
            account.withdraw(50);
        }
    }
}
