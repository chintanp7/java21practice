package org.example.streams;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class B_ReadCities {

    public record City(String name, String postalAbbreviation, int population2020, int population2026, double landArea) {

        public static City of (String line) {
            var elements = line.split(";");

            var name = elements[0].trim();
            var postalAbbreviation = elements[1].trim();
            var strPopulation2020 = elements[2].trim();
            int population2020 = Integer.parseInt(strPopulation2020);
            var strPopulation2026 = elements[3].trim();
            int population2026 = Integer.parseInt(strPopulation2026);
            var strLandArea = elements[4].trim();
            double landArea = Double.parseDouble(strLandArea);

            return new City(name, postalAbbreviation, population2020, population2026, landArea);
        }
    }

    public static List<City> readCities() {
        var path = Path.of("files/cities.txt");
        try (var lines = Files.lines(path)) {
            return lines.filter(line -> !line.startsWith("#"))
                    .map(City::of)
                    .toList();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static void main() {
        var cities = readCities();
        IO.println("# cities: " + cities.size());

        var countPostalAbbreviation = cities.stream()
                .map(City::postalAbbreviation)
                .distinct()
                .count();

        IO.println("# Postal Abbreviation: " + countPostalAbbreviation);
    }
}
