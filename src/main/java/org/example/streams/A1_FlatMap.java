package org.example.streams;

import java.util.List;

public class A1_FlatMap {

    static void main() {

        record City(String name) {}
        record State(String name, List<City> cities) {}

        var newYorkCity = new City("New York City");
        var losAngeles = new City("Los Angeles");
        var chicago = new City("Chicago");
        var houston = new City("Houston");
        var sanAntonio = new City("San Antonio");
        var sanDiego = new City("San Diego");
        var dallas = new City("Dallas");

        var newYork = new State("New York", List.of(newYorkCity));
        var california = new State("California", List.of(losAngeles, sanDiego));
        var illinois = new State("Illinois", List.of(chicago));
        var texas = new State("Texas", List.of(houston, sanAntonio, dallas));

        var states = List.of(newYork, california, illinois, texas);

        var cities = states.stream()
                .map(State::cities)
                .toList();

        var cities2 = states.stream()
                .flatMap(state -> state.cities.stream())
                .toList();

        IO.println(cities);
        IO.println(cities2);

    }
}
