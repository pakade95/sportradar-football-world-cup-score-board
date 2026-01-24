package com.danieltrzaskoma.scoreboard;

import java.util.Comparator;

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

    void updateScore(final int homeScore, final int awayScore) {
        if (homeScore < 0 || homeScore > 100 || awayScore < 0 || awayScore > 100) {
            throw new IllegalArgumentException("Score must be between 0 and 100");
        }

        this.homeScore = homeScore;
        this.awayScore = awayScore;
    }

    static final Comparator<Game> SUMMARY_ORDER = Comparator
        .comparingInt(Game::totalScore).reversed()
        .thenComparing((game, nextGame) -> Integer.compare(nextGame.order, game.order));

    private int totalScore() {
        return homeScore + awayScore;
    }
}
