package com.danieltrzaskoma.scoreboard;

record Team(String name) {
    public Team(final String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Team name cannot be empty!");
        }

        if (!name.chars().allMatch(Character::isLetter)) {
            throw new IllegalArgumentException("Team name must contain only letters!");
        }

        String lower = name.toLowerCase();
        this.name = Character.toUpperCase(lower.charAt(0)) + lower.substring(1);
    }
}
