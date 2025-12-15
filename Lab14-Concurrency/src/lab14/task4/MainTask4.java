package lab14.task4;

public class MainTask4 {
    public static void main(String[] args) throws InterruptedException {
        BankAccount account = new BankAccount();

        Thread c1 = new Client(account);
        Thread c2 = new Client(account);
        Thread c3 = new Client(account);

        c1.start();
        c2.start();
        c3.start();

        c1.join();
        c2.join();
        c3.join();

        System.out.println("Final Account Balance: " + account.getBalance());
    }
}
