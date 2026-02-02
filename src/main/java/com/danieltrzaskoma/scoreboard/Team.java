package com.danieltrzaskoma.scoreboard;

import java.util.List;
import java.util.Map;

record Team(String name, Continent continent) {

    public Team(final String name) {
        this(capitalize(name), getContinent(name));
    }

    private static boolean isInvalidName(String name) {
        return name == null || name.isBlank() || !name.chars().allMatch(Character::isLetter);
    }

    private static String capitalize(String name) {
        if (isInvalidName(name)) {
            throw new IllegalArgumentException("Team name cannot be null, blank, or contain non-letters");
        }
        return name.substring(0, 1).toUpperCase() + name.substring(1).toLowerCase();
    }

    private static Continent getContinent(String name) {
        var teamName = capitalize(name);
        return mapOfTeams().entrySet()
            .stream()
            .filter(continentListEntry -> continentListEntry.getValue().contains(teamName))
            .findFirst()
            .get()
            .getKey();
    }

    // DO REFACTOR
    private static Map<Continent, List<String>> mapOfTeams() {
        return Map.of(
            Continent.EUROPE, List.of("Poland", "Germany", "France", "Italy", "Spain"),
            Continent.ASIA, List.of("China", "India"),
            Continent.NORTH_AM, List.of("Canada", "America", "Mexico"),
            Continent.SOUTH_AM, List.of("Brazil", "Argentina", "Uruguay"),
            Continent.AUSTRALIA, List.of("Australia")
        );
    }
}
