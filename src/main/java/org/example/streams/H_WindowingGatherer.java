package org.example.streams;

import java.util.List;
import java.util.stream.Gatherer;
import java.util.stream.IntStream;

public class H_WindowingGatherer {

    static void main() {

        var ints = List.of(1, 2, 3, 4, 5, 6, 7, 8);
        Gatherer<Integer, ?, List<Integer>> windowing =
                Gatherer.ofSequential(
                        () -> new Object() {

                            int[] buffer = new int[3];
                            int index = 0;

                            void add(int value) {
                                if (index < 3) {
                                    buffer[index] = value;
                                } else {
                                    var newBuffer = new int[3];
                                    System.arraycopy(buffer, 1, newBuffer, 0, 2);
                                    newBuffer[buffer.length - 1] = value;
                                    buffer = newBuffer;
                                }
                            }

                            List<Integer> list() {
                                return IntStream.of(buffer).boxed().toList();
                            }
                        },
                        (state, element, downstream) -> {
                            if (state.index < 3) {
                                state.index++;
                                state.add(element);
                                return true;
                            } else {
                                var accepted = downstream.push(state.list());
                                if (accepted) {
                                    state.index++;
                                    state.add(element);
                                    return true;
                                } else {
                                    return false;
                                }
                            }
                        },
                        (state, downstream) -> {
                            downstream.push(state.list());
                        }
                );

        IO.println(ints.stream().gather(windowing).toList());
    }
}
