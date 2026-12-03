package org.example;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executors;

public class ThreadVsVirtualThreadDemo {
    public static void main(String[] args) throws InterruptedException {
        int taskCount = 5_000_000_0;

        var list = List.of("dfs", "rfw", "ihekd", "AFDASwsse", "343jii");
        // Benchmark with traditional platform threads
        long startPlatform = System.currentTimeMillis();
        try (var executor = Executors.newFixedThreadPool(100)) {
            for (int i = 0; i < taskCount; i++) {
                executor.submit(() -> {
                    // Simulate small task
                    //Thread.sleep(10);
                    Collections.sort(list);
                });
            }
        }
        long endPlatform = System.currentTimeMillis();
        System.out.println("Platform threads time: " + (endPlatform - startPlatform) + " ms");

        // Benchmark with virtual threads
        long startVirtual = System.currentTimeMillis();
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < taskCount; i++) {
                executor.submit(() -> {
                    // Simulate small task
                    //Thread.sleep(10);
                    Collections.sort(list);
                });
            }
        }
        long endVirtual = System.currentTimeMillis();
        System.out.println("Virtual threads time: " + (endVirtual - startVirtual) + " ms");
    }
}

