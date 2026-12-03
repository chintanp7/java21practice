package org.example.streams;

import java.util.List;
import java.util.stream.Gatherer;

public class B_FilteringGatherer {

    static void main() {
        var numStrings = List.of("one", "two", "three", "four", "five");

        Gatherer<String, ?, String> length = Gatherer.of(
                (_, element, downstream) -> {
                    if (element.length() >= 4) {
                        return downstream.push(element);
                    } else {
                        return true;
                    }
                });

        var list = numStrings.stream().gather(length).toList();

        IO.println(list);
    }
}
