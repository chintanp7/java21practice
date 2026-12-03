package org.example.streams;

import java.util.List;
import java.util.TreeSet;
import java.util.stream.Gatherer;

public class F_SortingGatherer {

    static void main() {

        var numStrings = List.of("one", "two", "three", "four", "five", "six", "seven", "eight", "nine", "ten");

        Gatherer<String, TreeSet<String>, String> sortingGatherer =
                Gatherer.ofSequential(
                        TreeSet::new,
                        (set, element, _) -> {
                            set.add(element);
                            return true;
                        },
                        (set, downstream) -> {
                            set.forEach(downstream::push);
                        }


                );

        var sortedList = numStrings.stream()
                .gather(sortingGatherer)
                .toList();

        IO.println(sortedList);
    }
}
