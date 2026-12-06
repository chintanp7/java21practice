package org.example.streams;

import java.util.Comparator;
import java.util.stream.Collectors;

public class D_CityWithMaxGrowth {

    static void main() {

        var cities = B_ReadCities.readCities();

        var maxGrowth = cities.stream()
                .max(Comparator.comparing(city -> city.population2026() - city.population2020()))
                .orElseThrow();

        IO.println(maxGrowth);

        var maxGrowthPercentage = cities.stream()
                .max(Comparator.comparing(city -> (city.population2026() - city.population2020()) * 100 / city.population2020()))
                .orElseThrow();


        IO.println(maxGrowthPercentage);
    }
}
