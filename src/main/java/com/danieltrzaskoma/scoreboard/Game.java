package com.danieltrzaskoma.scoreboard;

class Game {
    final Team home;
    final Team away;
    int homeScore = 0;
    int awayScore = 0;
    final int order;

    Game(final Team home, Team away, int order) {
        this.home = home;
        this.away = away;
        this.order = order;
    }

    String display() {
        return home.name() + " " + homeScore + " - " +
            away.name() + " " + awayScore;
    }
}
