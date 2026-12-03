package org.example.streams;

import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class A1_Mapping {

    static void main() {
        var strings = List.of("one", "two", "three", "four", "five", "six", "seven");

        Function<String, String> mapper1 = String::toUpperCase;
        Function<String, Integer> mapper2 = String::length;
        Predicate<String> predicate1 = s -> s.length() > 3;

        var result = strings.stream()
                .filter(predicate1)
                .map(mapper1)
                .toList();

        IO.println(result);
    }
}
