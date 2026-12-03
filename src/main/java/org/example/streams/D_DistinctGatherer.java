package org.example.streams;

import java.util.Random;

public class D_DistinctGatherer {

    static void main() {

        var random = new Random(314L);

        var result = random.ints(1000, 0, 10)
                .boxed()
                .distinct()
                .sorted()
                .toList();

        IO.println(result);
    }
}
