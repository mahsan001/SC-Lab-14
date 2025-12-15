package lab14.task3;

import java.util.concurrent.CopyOnWriteArrayList;

public class MainTask3 {
    public static void main(String[] args) throws InterruptedException {

        CopyOnWriteArrayList<String> list = new CopyOnWriteArrayList<>();

        Runnable writer = () -> {
            for (int i = 0; i < 3; i++) {
                list.add(Thread.currentThread().getName() + "-Data" + i);
                System.out.println("Written by " + Thread.currentThread().getName());
            }
        };

        Runnable reader = () -> {
            for (String item : list) {
                System.out.println("Read by " + Thread.currentThread().getName()
                        + " -> " + item);
            }
        };

        Thread t1 = new Thread(writer, "Writer-1");
        Thread t2 = new Thread(writer, "Writer-2");
        Thread t3 = new Thread(reader, "Reader-1");
        Thread t4 = new Thread(reader, "Reader-2");

        t1.start();
        t2.start();
        t3.start();
        t4.start();

        t1.join();
        t2.join();
        t3.join();
        t4.join();

        System.out.println("Final List Content: " + list);
    }
}
