package com.danieltrzaskoma.scoreboard;

record Team(String name) {
    public Team(final String name) {
        if (isInvalidName(name)) {
            throw new IllegalArgumentException("Team name cannot be null, blank, or contain non-letters");
        }
        this.name = capitalize(name);
    }

    private static boolean isInvalidName(String name) {
        return name == null || name.isBlank() || !name.chars().allMatch(Character::isLetter);
    }

    private static String capitalize(String name) {
        return name.substring(0, 1).toUpperCase() + name.substring(1).toLowerCase();
    }
}
