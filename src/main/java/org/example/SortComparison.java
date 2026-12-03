package org.example;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.IntStream;

public class SortComparison {
    public static void main(String[] args) throws Exception {
        int size = 1_000_000; // large array size
        int chunks = 1000;
        int[] array = IntStream.range(0, size)
                .map(i -> (int)(Math.random() * size))
                .toArray();

        int chunkSize = size / chunks; // divide into 10 chunks

        // --- Platform Threads ---
        long startPlatform = System.currentTimeMillis();
        try (ExecutorService executor = Executors.newFixedThreadPool(chunks)) {
            List<Future<int[]>> futures = IntStream.range(0, chunks)
                    .mapToObj(i -> executor.submit(() -> {
                        int start = i * chunkSize;
                        int end = (i == chunks - 1) ? size : (i + 1) * chunkSize;
                        int[] subArray = Arrays.copyOfRange(array, start, end);
                        Arrays.sort(subArray);
                        return subArray;
                    }))
                    .toList();

            int[][] sortedChunks = new int[chunks][];
            for (int i = 0; i < chunks; i++) {
                sortedChunks[i] = futures.get(i).get();
            }
            int[] sortedArray = mergeSortedChunks(sortedChunks);
            System.out.println("Platform threads sorted? " + isSorted(sortedArray));
        }
        long endPlatform = System.currentTimeMillis();
        System.out.println("Platform threads time: " + (endPlatform - startPlatform) + " ms");

        // --- Virtual Threads ---
        long startVirtual = System.currentTimeMillis();
        try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
            List<Future<int[]>> futures = IntStream.range(0, chunks)
                    .mapToObj(i -> executor.submit(() -> {
                        int start = i * chunkSize;
                        int end = (i == chunks - 1) ? size : (i + 1) * chunkSize;
                        int[] subArray = Arrays.copyOfRange(array, start, end);
                        Arrays.sort(subArray);
                        return subArray;
                    }))
                    .toList();

            int[][] sortedChunks = new int[chunks][];
            for (int i = 0; i < chunks; i++) {
                sortedChunks[i] = futures.get(i).get();
            }
            int[] sortedArray = mergeSortedChunks(sortedChunks);
            System.out.println("Virtual threads sorted? " + isSorted(sortedArray));
        }
        long endVirtual = System.currentTimeMillis();
        System.out.println("Virtual threads time: " + (endVirtual - startVirtual) + " ms");
    }

    // Merge sorted chunks into one sorted array
    private static int[] mergeSortedChunks(int[][] chunks) {
        return Arrays.stream(chunks)
                .flatMapToInt(Arrays::stream)
                .sorted()
                .toArray();
    }

    private static boolean isSorted(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i - 1] > arr[i]) return false;
        }
        return true;
    }
}

