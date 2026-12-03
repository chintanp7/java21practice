package org.example.streams;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class D_Parallel {

    static void main() {

        var map = IntStream.range(0, 1_000_851)
                .parallel()
                .mapToObj(_ -> Thread.currentThread().getName())
                .collect(Collectors.groupingBy(
                        Function.identity(), Collectors.counting()
                ));

        map.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(entry -> IO.println(entry.getKey() + " -> " + entry.getValue()));
    }

}
