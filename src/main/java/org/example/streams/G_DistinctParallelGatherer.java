package org.example.streams;

import java.util.HashSet;
import java.util.Random;
import java.util.stream.Gatherer;

public class G_DistinctParallelGatherer {

    static void main() {

        Gatherer<Integer, ?, Integer> distinct =
                Gatherer.of(
                        () -> new HashSet<Integer>(),
                        (set, element, _) -> {
                            set.add(element);
                            return true;

                        },
                        (set1, set2) -> {
                            set1.addAll(set2);
                            return set1;
                        },
                        (set, downstream) ->
                                set.stream().allMatch(downstream::push)
                );

        var random = new Random(314L);
        var result = random.ints(1_000, 0, 10)
                .parallel()
                .boxed()
                .gather(distinct)
                .toList();

        IO.println(result);
    }
}
