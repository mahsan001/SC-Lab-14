package lab14.task1;

public class MainTask1 {
    public static void main(String[] args) {
        NumberThread t1 = new NumberThread();
        Thread t2 = new Thread(new SquareThread());

        t1.start();
        t2.start();
    }
}
