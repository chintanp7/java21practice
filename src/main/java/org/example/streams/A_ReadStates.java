package org.example.streams;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class A_ReadStates {

    public record State(String postalAbbreviation, String name) {
        public static State of(String line) {
            var elements = line.split(" ");
            var postalAbbreviation = elements[0].trim();
            var name = line.substring(elements[0].length()).trim();
            return new State(postalAbbreviation, name);
        }
    }

    public static List<State> readStates() {
        var path = Path.of("files/states.txt");
        try (var lines = Files.lines(path)) {
            return lines
                    .filter(line -> !line.startsWith("#"))
                    .map(State::of)
                    .toList();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static void main() {
        var states = readStates();
        IO.println("# States: " + states.size());
    }
}
