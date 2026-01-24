package com.danieltrzaskoma.scoreboard;

class Game {
    final Team home;
    final Team away;
    int homeScore = 0;
    int awayScore = 0;
    final int order;

    Game(final Team home, Team away, int order) {
        if (home.equals(away)) {
            throw new IllegalArgumentException("Team cannot play itself");
        }

        this.home = home;
        this.away = away;
        this.order = order;
    }

    String display() {
        return home.name() + " " + homeScore + " - " +
            away.name() + " " + awayScore;
    }
}
