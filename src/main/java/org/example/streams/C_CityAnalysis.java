package org.example.streams;

import java.util.Comparator;

public class C_CityAnalysis {

    static void main() {

        var cities = B_ReadCities.readCities();
        var cityWithMostPopulation = cities.stream()
                .max(Comparator.comparing(B_ReadCities.City::population2026))
                .orElseThrow();

        IO.println(cityWithMostPopulation);
    }
}
