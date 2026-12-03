package org.example;

import java.util.concurrent.Executors;

public class VirtualThread1 {

    public static void main(String[] args) throws InterruptedException {

        final Runnable task = () -> System.out.println("Running the thread: " + Thread.currentThread());

        Thread thread1 = Thread.ofPlatform()
                .name("Platform Thread")
                .unstarted(task);

        thread1.start();
        thread1.join();

        Thread thread2 = new Thread(task);
        thread2.start();
        thread2.join();

        Thread thread3 = Thread.ofVirtual()
                .name("Virtual Thread")
                .unstarted(task);
        thread3.start();
        thread3.join();

        System.out.println("-------------------------------------");

        try (var es1 = Executors.newCachedThreadPool()) {
            //es1.submit(thread1);
            //es1.submit(thread2);
            es1.submit(task);
        }

        System.out.println("-------------------------------------");

        try (var es1 = Executors.newVirtualThreadPerTaskExecutor()) {
            //es1.submit(thread1);
            //es1.submit(thread2);
            es1.submit(task);
        }
    }
}
