package org.example.streams;

import java.text.ParseException;
import java.util.stream.Stream;

public class A2_FlatMap {

    static void main() {
        var numbers = """
                # numbers
                1
                2
                3
                // other comments
                4
                5
                @@@@@@@@@@@@@@@@
                """;

        var ints = numbers.lines()
                .flatMap(line -> {
                    try {
                        return Stream.of(Integer.parseInt(line));
                    } catch (NumberFormatException pe) {
                        return Stream.empty();
                    }
                })
                .toList();

        var ints2 = numbers.lines()
                .mapMulti((line, downstream) -> {
                    try {
                        downstream.accept(Integer.parseInt(line));
                    } catch (NumberFormatException ne) {
                        // do nothing
                    }
        }).toList();

        var sum = ints.stream()
                .reduce(0, Integer::sum);

        var product = ints.stream()
                .reduce(1, (i1, i2) -> i1 * i2);

        IO.println(ints);
        IO.println(ints2);
        IO.println(sum);
        IO.println(product);
    }
}
